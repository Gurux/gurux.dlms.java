// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// This file is part of Gurux Device Framework.
//
// Commit: $Format:%H$
// Date:   $Format:%cI$
//
// This software is available under either of the following licenses:
//
// 1. GNU General Public License, version 2 only (GPL-2.0-only).
//    See the LICENSE file included with this distribution.
//
// 2. A commercial license granted by Gurux Ltd under a separate written
//    agreement. Use under this option requires a valid commercial license
//    and is governed by the terms of that agreement.
//
// If you have not obtained a commercial license from Gurux Ltd,
// use of this software is governed by GPL-2.0-only.
//
// Commercial licensing: https://www.gurux.fi/
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------

package gurux.dlms.asn;

import gurux.dlms.ecdsa.GXEcdsa;

// DER profile used by Security Setup method 6. No operating system trust store.
/** Checks the DLMS certificate profile using caller-supplied DER pins or trust anchors. */
public final class GXCertificateTrust {
    /** Prevent instantiation of this utility class. */
    private GXCertificateTrust() {}

    /**
     * Copy a bounded region of an encoded field.
     * @param data input bytes for this operation
     * @param start first byte offset
     * @param count number of bytes to copy
     * @return a detached byte array
     */
    private static byte[] part(byte[] data, int start, int count) {
        return java.util.Arrays.copyOfRange(data, start, start + count);
    }

    /**
     * Compare two encoded values without normalization.
     * @param a first byte sequence
     * @param b second byte sequence
     * @return true if the contents match
     */
    private static boolean same(byte[] a, byte[] b) {
        return java.util.Arrays.equals(a, b);
    }

    /**
     * Compare the octets of an encoded identifier with unsigned constants.
     * @param a first byte sequence
     * @param values expected unsigned octets
     * @return true for an exact match
     */
    private static boolean matches(byte[] a, int... values) {
        if (a.length != values.length) {
            return false;
        }
        for (int i = 0; i < a.length; ++i) {
            if ((a[i] & 255) != values[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Reject malformed or unsupported certificate input.
     * @param valid required certificate invariant
     */
    private static void require(boolean valid) {
        if (!valid) {
            throw new IllegalArgumentException("Invalid DLMS certificate");
        }
    }

    /** Tracks the unread portion of a definite-length DER value. */
    private static final class Reader {
        /** DER bytes borrowed for the lifetime of this reader. */
        private byte[] data;
        /** Offset of the next tag or the end of the value. */
        private int pos;
        /**
         * Wrap the supplied bytes for processing.
         * @param value encoded input value
         */
        private Reader(byte[] value) {
            data = value;
        }
        /**
         * Check for unconsumed octets.
         * @return true if a tag remains
         */
        private boolean more() {
            return pos < data.length;
        }
        /**
         * Inspect the next tag without consuming it.
         * @return the unsigned DER tag
         */
        private int peek() {
            require(more());
            return data[pos] & 255;
        }

        /**
         * Consume a tagged field and check its canonical length.
         * @param tag expected DER tag
         * @return a copy of the value octets without the tag or length
         */
        private byte[] take(int tag) {
            require(peek() == tag && data.length - pos >= 2);
            ++pos;
            int n = data[pos++] & 255;
            if (n >= 128) {
                int count = n & 127;
                require(count > 0 && count <= 2 && count <= data.length - pos && peek() != 0);
                n = data[pos++] & 255;
                if (count == 2) {
                    n = 256 * n + (data[pos++] & 255);
                }
                require(n >= 128);
            }
            require(n <= data.length - pos);
            byte[] result = part(data, pos, n);
            pos += n;
            return result;
        }

        /**
         * Consume a DER sequence.
         * @return a reader limited to the sequence contents
         */
        private Reader sequence() {
            return new Reader(take(48));
        }
        /** Reject trailing bytes after the expected fields. */
        private void end() {
            require(!more());
        }
        /**
         * Decode a bounded nonnegative DER integer.
         * @return the decoded path length
         */
        private int smallNumber() {
            byte[] raw = take(2);
            require(raw.length > 0 && raw.length <= 2 && (raw[0] & 128) == 0);
            if (raw.length == 1) {
                return raw[0] & 255;
            }
            require(raw[0] != 0 || (raw[1] & 128) != 0);
            return 256 * (raw[0] & 255) + (raw[1] & 255);
        }

        /**
         * Parse a UTC or generalized certificate time in UTC.
         * @return seconds since the Unix epoch
         */
        private long date() {
            int tag = peek();
            require(tag == 23 || tag == 24);
            byte[] value = take(tag);
            require(value.length == (tag == 23 ? 13 : 15) && value[value.length - 1] == 90);
            int year = 0;
            for (int i = 0; i < value.length - 1; ++i) {
                require(value[i] >= 48 && value[i] <= 57);
            }
            int i0 = value.length - 11;
            for (int i = 0; i < i0; ++i) {
                year = year * 10 + value[i] - 48;
            }
            if (tag == 23) {
                year += year < 50 ? 2000 : 1900;
            }
            int month = pair(value, i0), day = pair(value, i0 + 2);
            int hour = pair(value, i0 + 4), minute = pair(value, i0 + 6), second = pair(value, i0 + 8);
            return java.time.LocalDateTime.of(year, month, day, hour, minute, second)
                    .toEpochSecond(java.time.ZoneOffset.UTC);
        }

        /**
         * Decode two adjacent decimal digits.
         * @param value encoded input value
         * @param i offset of the first digit
         * @return the two-digit number
         */
        private static int pair(byte[] value, int i) {
            return 10 * (value[i] - 48) + value[i + 1] - 48;
        }
    }

    /**
     * Check that the subject has a single common name encoding a system title.
     * @param subject DER subject name
     * @return true for a 16-digit hexadecimal title
     */
    private static boolean title(byte[] subject) {
        Reader name = new Reader(subject);
        int count = 0;
        while (name.more()) {
            Reader set = new Reader(name.take(49));
            while (set.more()) {
                Reader field = set.sequence();
                if (!matches(field.take(6), 85, 4, 3)) {
                    continue;
                }
                ++count;
                int tag = field.peek();
                if (tag != 12 && tag != 19) {
                    return false;
                }
                byte[] cn = field.take(tag);
                field.end();
                if (cn.length != 16) {
                    return false;
                }
                for (int i = 0; i < cn.length; ++i) {
                    int c = cn[i];
                    if (!(c >= 48 && c <= 57 || c >= 65 && c <= 70 || c >= 97 && c <= 102)) {
                        return false;
                    }
                }
            }
        }
        return count == 1;
    }

    /** Certificate fields used during bounded issuer traversal. */
    private static final class Cert {
        /** Encoded subject name used for exact issuer matching. */
        private byte[] subject;
        /** Encoded issuer name from the signed certificate. */
        private byte[] issuer;
        /** Uncompressed EC public point including the format octet. */
        private byte[] point;
        /** Original signed DER bytes of the TBSCertificate. */
        private byte[] tbs;
        /** Fixed-width ECDSA integers in DLMS order. */
        private byte[] signature;
        /** Whether the basic constraints extension identifies a CA. */
        private boolean ca;
        /** Whether the supplied validation time lies in the validity interval. */
        private boolean current;
        /** Whether this issuer was loaded from the local trust store. */
        private boolean anchor;
        /** Whether the issuer has already been reached at its shortest depth. */
        private boolean visited;
        /** Key usage bits from the certificate. */
        private int usage;
        /** Maximum subordinate CA count allowed by the path constraint. */
        private int limit = 65535;
        /** Number of subordinate CAs on the current path. */
        private int depth;

        /**
         * Check critical extensions and record key usage and CA restrictions.
         * @param items reader over the extension sequence
         */
        private void extensions(Reader items) {
            java.util.Set<String> seen = new java.util.HashSet<>();
            while (items.more()) {
                Reader ext = items.sequence();
                byte[] oid = ext.take(6);
                require(seen.add(java.util.Arrays.toString(oid)));
                boolean critical = ext.peek() == 1;
                if (critical) {
                    require(matches(ext.take(1), 255));
                }
                Reader value = new Reader(ext.take(4));
                ext.end();
                if (matches(oid, 85, 29, 19)) {
                    Reader flags = value.sequence();
                    value.end();
                    if (flags.more()) {
                        require(matches(flags.take(1), 255));
                        ca = true;
                        if (flags.more()) {
                            limit = flags.smallNumber();
                        }
                    }
                    flags.end();
                } else if (matches(oid, 85, 29, 15)) {
                    byte[] bits = value.take(3);
                    value.end();
                    require(bits.length == 2 && (bits[0] & 255) < 8);
                    usage = bits[1] & 255;
                    require((usage & ((1 << bits[0]) - 1)) == 0);
                } else {
                    require(!critical && !matches(oid, 85, 29, 30));
                }
            }
        }

        /**
         * Parse and validate the DLMS certificate structure.
         * @param raw original DER certificate
         * @param now validation time in Unix seconds
         */
        private Cert(byte[] raw, long now) {
            require(raw.length > 0 && raw.length <= 8192);
            Reader input = new Reader(raw);
            Reader body = input.sequence();
            input.end();
            Reader fields = body.sequence();
            tbs = part(body.data, 0, body.pos);
            require(matches(fields.take(160), 2, 1, 2));
            byte[] serial = fields.take(2);
            require(serial.length > 0 && serial.length <= 21 && (serial[0] & 128) == 0);
            byte[] algorithm = fields.take(48);
            require(same(algorithm, body.take(48)));
            Reader alg = new Reader(algorithm);
            byte[] id = alg.take(6);
            alg.end();
            int width = matches(id, 42, 134, 72, 206, 61, 4, 3, 2) ? 32 : 48;
            require(width == 32 || matches(id, 42, 134, 72, 206, 61, 4, 3, 3));
            issuer = fields.take(48);
            Reader times = fields.sequence();
            long start = times.date(), end = times.date();
            times.end();
            current = now >= start && now <= end;
            subject = fields.take(48);
            require(issuer.length != 0 && subject.length != 0);
            Reader key = fields.sequence();
            Reader curve = key.sequence();
            require(matches(curve.take(6), 42, 134, 72, 206, 61, 2, 1));
            byte[] named = curve.take(6);
            curve.end();
            int size = matches(named, 42, 134, 72, 206, 61, 3, 1, 7) ? 32 : 48;
            require(size == 32 || matches(named, 43, 129, 4, 0, 34));
            byte[] keyBits = key.take(3);
            key.end();
            require(keyBits.length == 2 * size + 2 && keyBits[0] == 0 && keyBits[1] == 4);
            point = part(keyBits, 1, keyBits.length - 1);
            require(GXEcdsa.validate(point));
            Reader wrapper = new Reader(fields.take(163));
            fields.end();
            extensions(wrapper.sequence());
            wrapper.end();
            byte[] sig = body.take(3);
            body.end();
            require(sig.length > 1 && sig[0] == 0);
            signature = GXEcdsa.derToRaw(part(sig, 1, sig.length - 1), width);
        }

        /**
         * Check the issuer name and verify the original signed bytes.
         * @param parent proposed issuing authority
         * @return true for a valid signature from the candidate issuer
         */
        private boolean issuedBy(Cert parent) {
            return same(issuer, parent.subject) && signature.length + 1 == parent.point.length
                    && GXEcdsa.verifyRaw(parent.point, tbs, signature);
        }
    }

    /**
     * Check DER against one exact pin or a chain to explicit local CA roots.
     * The caller supplies all certificates. The method performs no network lookup.
     * @param der candidate certificate of up to 8192 bytes
     * @param bits expected end-entity key size, 256 or 384
     * @param pin exact DER pin for direct trust, or null for chain verification
     * @param roots local trust anchors for chain verification
     * @param intermediates untrusted issuer candidates
     * @return true only when the profile and selected trust policy accept the certificate
     */
    public static boolean accept(
            byte[] der, int bits, byte[] pin, Iterable<byte[]> roots, Iterable<byte[]> intermediates) {
        try {
            long now = System.currentTimeMillis() / 1000L;
            Cert target = new Cert(der, now);
            if (!target.current || (bits != 256 && bits != 384)) {
                return false;
            }
            if (target.ca) {
                if (pin != null || (target.usage & 4) == 0 || same(target.issuer, target.subject)) {
                    return false;
                }
                target.depth = 1;
            } else if (target.point.length != 1 + bits / 4 || !title(target.subject)
                    || (target.usage != 128 && target.usage != 8 && target.usage != 136)) {
                return false;
            }
            if (pin != null) {
                return same(der, pin);
            }
            java.util.ArrayList<Cert> parents = new java.util.ArrayList<Cert>();
            for (int kind = 0; kind < 2; ++kind) {
                for (byte[] raw : (kind == 0 ? roots : intermediates)) {
                    Cert parent = new Cert(raw, now);
                    if (!parent.ca || !parent.current || (parent.usage & 4) == 0) {
                        continue;
                    }
                    parent.anchor = kind == 0;
                    parents.add(parent);
                }
            }
            // Breadth first ensures each CA is visited at the smallest possible depth.
            java.util.ArrayList<Cert> pending = new java.util.ArrayList<Cert>();
            pending.add(target);
            for (int i = 0; i < pending.size(); ++i) {
                Cert child = pending.get(i);
                for (Cert parent : parents) {
                    if (parent.visited || parent.limit < child.depth || !child.issuedBy(parent)) {
                        continue;
                    }
                    parent.visited = true;
                    if (parent.anchor) {
                        if (parent.issuedBy(parent)) {
                            return true;
                        }
                    } else if (child.depth < 16) {
                        parent.depth = child.depth + 1;
                        pending.add(parent);
                    }
                }
            }
        } catch (RuntimeException ex) {
            return false;
        }
        return false;
    }
}
