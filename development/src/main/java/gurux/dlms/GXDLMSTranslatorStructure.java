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
package gurux.dlms;

import java.util.HashMap;

import gurux.dlms.enums.DataType;
import gurux.dlms.enums.TranslatorOutputType;
import gurux.dlms.internal.GXCommon;

/**
 * This class is used internally in GXDLMSTranslator to save generated XML.
 */
public class GXDLMSTranslatorStructure {
    // Is comment added already. Nested comments are not allowed in a XML.
    int commentsIndex = 0;
    private StringBuilder sb = new StringBuilder();
    private HashMap<Integer, String> tags;

    private final TranslatorOutputType outputType;
    /**
     * Are numeric values shows as hex.
     */
    private boolean showNumericsAsHex;

    /**
     * Name space is omit.
     */
    private boolean omitNameSpace;

    /**
     * Is string serialized as hex.
     */
    private boolean showStringAsHex;

    /**
     * Amount of spaces.
     */
    private int offset;
    /**
     * Add comments.
     */
    private boolean comments;

    /**
     * Returns the output type.
     * @return Amount of spaces.
     */
    public final TranslatorOutputType getOutputType() {
        return outputType;
    }

    /**
     * Returns the offset.
     * @return Amount of spaces.
     */
    public final int getOffset() {
        return offset;
    }

    /**
     * Sets the offset.
     * @param value
     *            Amount of spaces.
     */
    public final void setOffset(final int value) {
        if (value < 0) {
            throw new IllegalArgumentException("offset");
        }
        offset = value;
    }

    /**
     * Returns the show string as hex.
     * @return Show string as hex.
     */
    public final boolean getShowStringAsHex() {
        return showStringAsHex;
    }

    final void setShowStringAsHex(final boolean value) {
        showStringAsHex = value;
    }

    /*
     * Constructor.
     * @param list List of tags.
     */
    GXDLMSTranslatorStructure(final TranslatorOutputType type, final boolean omitNS, final boolean numericAshex,
            final boolean hex, final boolean addComments, final HashMap<Integer, String> list) {
        outputType = type;
        omitNameSpace = omitNS;
        showNumericsAsHex = numericAshex;
        setShowStringAsHex(hex);
        tags = list;
        comments = addComments;
    }

    @Override
    public final String toString() {
        return sb.toString();
    }

    /**
     * Returns the data type.
     * @param type Type identifier.
     * @return Data type.
     */
    public final String getDataType(final DataType type) {
        return getTag(GXDLMS.DATA_TYPE_OFFSET + type.getValue());
    }

    /**
     * Append spaces to the buffer.
     * 
     * @param count
     *            Amount of spaces.
     */
    private static void appendSpaces(final StringBuilder sb, final int count) {
        for (int pos = 0; pos != count; ++pos) {
            sb.append(' ');
        }
    }

    private String getTag(final int tag) {
        String tmp = tags.get(tag);
        if (getOutputType() == TranslatorOutputType.SIMPLE_XML || omitNameSpace) {
            return tmp;
        }
        return "x:" + tmp;
    }

    /**
     * Appends a line to the XML output.
     * @param str Input text.
     */
    public final void appendLine(final String str) {
        appendSpaces(sb, 2 * offset);
        sb.append(str);
        sb.append('\r');
        sb.append('\n');
    }

    /**
     * Appends a line to the XML output.
     * @param tag Tag identifier.
     * @param name Element name.
     * @param value Value to process.
     */
    public final void appendLine(final int tag, final String name, final Object value) {
        String tmp = getTag(tag);
        if (tmp == null) {
            throw new IllegalArgumentException("Tag");
        }
        appendLine(tmp, name, value);
    }

    /**
     * Appends a line to the XML output.
     * @param tag Tag identifier.
     * @param name Element name.
     * @param value Value to process.
     */
    public final void appendLine(final String tag, final String name, final Object value) {
        appendSpaces(sb, 2 * offset);
        sb.append('<');
        sb.append(tag);
        if (outputType == TranslatorOutputType.SIMPLE_XML) {
            sb.append(' ');
            if (name == null) {
                sb.append("Value");
            } else {
                sb.append(name);
            }
            sb.append("=\"");
        } else {
            sb.append('>');
        }
        sb.append(value==null?"":String.valueOf(value).replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace(String.valueOf((char)34),"&quot;"));
        if (outputType == TranslatorOutputType.SIMPLE_XML) {
            sb.append("\" />");
        } else {
            sb.append("</");
            sb.append(tag);
            sb.append('>');
        }
        sb.append('\r');
        sb.append('\n');
    }

    /**
     * Append comment.
     * 
     * @param comment
     *            Comment to add.
     */
    public final void appendComment(final String comment) {
        if (comments) {
            appendSpaces(sb, 2 * offset);
            if (commentsIndex == 0) {
                sb.append("<!-- ");
                sb.append(comment);
                sb.append(" -->");
            } else {
                sb.append("# ");
                sb.append(comment);
            }
            sb.append('\r');
            sb.append('\n');
        }
    }

    /**
     * Start comment section.
     * 
     * @param comment
     *            Comment to add.
     */
    public void startComment(final String comment) {
        if (comments) {
            appendSpaces(sb, 2 * offset);
            if (commentsIndex == 0) {
                sb.append("<!-- ");
            } else {
                sb.append("# ");
            }
            ++commentsIndex;
            sb.append(comment);
            sb.append('\r');
            sb.append('\n');
            ++offset;
        }
    }

    /**
     * End comment section.
     */
    public final void endComment() {
        if (comments) {
            --offset;
            --commentsIndex;
            if (commentsIndex == 0) {
                appendSpaces(sb, 2 * offset);
                sb.append("-->");
            }
            sb.append('\r');
            sb.append('\n');
        }
    }

    /**
     * Appends content to the XML output.
     * @param value Value to process.
     */
    public final void append(final String value) {
        sb.append(value);
    }

    /**
     * Appends content to the XML output.
     * @param tag Tag identifier.
     * @param start Whether this is the opening tag.
     */
    public final void append(final int tag, final boolean start) {
        if (start) {
            appendSpaces(sb, 2 * offset);
            sb.append('<');
        } else {
            sb.append("</");
        }
        sb.append(getTag(tag));
        sb.append('>');
    }

    /**
     * Writes an opening XML tag.
     * @param tag Tag identifier.
     * @param name Element name.
     * @param value Value to process.
     */
    public final void appendStartTag(final int tag, final String name, final String value) {
        appendStartTag(getTag(tag), name, value);
    }

    /**
     * Writes an opening XML tag.
     * @param tag Tag identifier.
     * @param name Element name.
     * @param value Value to process.
     */
    public final void appendStartTag(final String tag, final String name, final String value) {
        appendSpaces(sb, 2 * offset);
        sb.append('<');
        sb.append(tag);
        if (outputType == TranslatorOutputType.SIMPLE_XML && name != null) {
            sb.append(' ');
            sb.append(name);
            sb.append("=\"");
            sb.append(value);
            sb.append("\" >");
        } else {
            sb.append('>');
        }
        sb.append('\r');
        sb.append('\n');
        ++offset;
    }

    /**
     * Writes an opening XML tag.
     * @param tag Tag identifier.
     */
    public final void appendStartTag(final int tag) {
        appendStartTag(tag, false);
    }

    /**
     * Writes an opening XML tag.
     * @param tag Tag identifier.
     * @param plain Plain.
     */
    public final void appendStartTag(final int tag, final boolean plain) {
        String tmp = getTag(tag);
        if (tmp == null) {
            throw new IllegalArgumentException("appendStartTag");
        }
        appendSpaces(sb, 2 * offset);
        sb.append("<");
        sb.append(tmp);
        sb.append('>');
        if (!plain) {
            sb.append('\r');
            sb.append('\n');
        }
        ++offset;
    }

    /**
     * Writes an opening XML tag.
     * @param cmd Cmd.
     * @param type Type identifier.
     */
    public final void appendStartTag(final int cmd, final byte type) {
        appendStartTag(cmd << 8 | type);
    }

    /**
     * Writes a closing XML tag.
     * @param cmd Cmd.
     * @param type Type identifier.
     */
    public final void appendEndTag(final int cmd, final byte type) {
        appendEndTag(cmd << 8 | type);
    }

    /**
     * Writes a closing XML tag.
     * @param tag Tag identifier.
     * @param plain Plain.
     */
    public final void appendEndTag(final int tag, final boolean plain) {
        appendEndTag(getTag(tag), plain);
    }

    /**
     * Writes a closing XML tag.
     * @param tag Tag identifier.
     */
    public final void appendEndTag(final int tag) {
        appendEndTag(getTag(tag));
    }

    /**
     * Writes a closing XML tag.
     * @param tag Tag identifier.
     */
    public final void appendEndTag(final String tag) {
        appendEndTag(tag, false);
    }

    /**
     * Writes a closing XML tag.
     * @param tag Tag identifier.
     * @param plain Plain.
     */
    public final void appendEndTag(final String tag, final boolean plain) {
        setOffset(getOffset() - 1);
        if (!plain) {
            appendSpaces(sb, 2 * offset);
        }
        sb.append("</");
        sb.append(tag);
        sb.append('>');
        sb.append('\r');
        sb.append('\n');
    }

    /**
     * Writes an empty XML element.
     * @param tag Tag identifier.
     */
    public final void appendEmptyTag(final int tag) {
        appendEmptyTag(getTag(tag));
    }

    /**
     * Writes an empty XML element.
     * @param tag Tag identifier.
     */
    public final void appendEmptyTag(final String tag) {
        appendSpaces(sb, 2 * offset);
        sb.append("<");
        sb.append(tag);
        sb.append('/');
        sb.append('>');
        sb.append('\r');
        sb.append('\n');
    }

    /**
     * Removes the trailing two-character line terminator; empty output is unchanged.
     */
    public final void trim() {
        if (sb.length()>=2) {sb.setLength(sb.length() - 2);}
    }

    /**
     * Returns the XML length.
     * @return XML Length.
     */
    public final int getXmlLength() {
        return sb.length();
    }

    /**
     * Sets the XML length.
     * @param value
     *            Set XML Length.
     */
    public final void setXmlLength(final int value) {
        sb.setLength(value);
    }

    /**
     * Convert integer to string.
     * 
     * @param value
     *            Converted value.
     * @param desimals
     *            Amount of decimals.
     * @return Integer as text.
     */
    public final String integerToHex(final long value, final int desimals) {
        return integerToHex(value, desimals, false);
    }

    /**
     * Convert integer to string.
     * 
     * @param value
     *            Converted value.
     * @param desimals
     *            Amount of decimals.
     * @param forceHex
     *            Force value as hex.
     * @return Integer as text.
     */
    public final String integerToHex(final long value, final int desimals, final boolean forceHex) {
        if (forceHex || (showNumericsAsHex && outputType == TranslatorOutputType.SIMPLE_XML)) {
            return GXCommon.integerToHex(value, desimals);
        }
        return String.valueOf(value);
    }

    /**
     * Convert integer to string.
     * 
     * @param value
     *            Converted value.
     * @param desimals
     *            Amount of decimals.
     * @return Integer as text.
     */
    public final String integerToHex(final Object value, final int desimals) {
        if (showNumericsAsHex && outputType == TranslatorOutputType.SIMPLE_XML) {
            return GXCommon.integerToHex(value, desimals);
        }
        return String.valueOf(value);
    }

    /**
     * Checks whether the comments flag is set.
     * @return Are comments added.
     */
    public boolean isComments() {
        return comments;
    }

    /**
     * Sets the comments.
     * @param value
     *            Are comments added.
     */
    public void setComments(final boolean value) {
        comments = value;
    }
}
