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

import gurux.dlms.enums.ErrorCode;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.internal.GXDataInfo;
import gurux.dlms.objects.GXDLMSObject;
import gurux.dlms.objects.IGXDLMSBase;

/** Internal bridge for Register table capture callbacks in both server APIs. */
public final class GXDLMSRegisterTableCaptureSupport {
    /** Prevents construction. */
    private GXDLMSRegisterTableCaptureSupport() {}

    /**
     * Reads and snapshots a source attribute through server callbacks.
     *
     * @param settings Protocol settings.
     * @param server Server instance, server base, or null without callbacks.
     * @param target Source object.
     * @param index Source attribute index.
     * @return Deep typed snapshot of the source attribute.
     * @throws Exception Read callbacks, access checks, or serialization failed.
     */
    public static Object readCell(
            final GXDLMSSettings settings,
            final Object server,
            final GXDLMSObject target,
            final int index)
            throws Exception {
        ValueEventArgs e =
                server instanceof GXDLMSServerBase
                        ? new ValueEventArgs((GXDLMSServerBase) server, target, index, 0, null)
                        : new ValueEventArgs(settings, target, index, 0, null);
        ValueEventArgs[] args = {e};
        if (server instanceof GXDLMSServerBase) {
            ((GXDLMSServerBase) server).notifyRead(args);
        } else if (server instanceof GXDLMSServer2) {
            ((GXDLMSServer2) server).onPreRead(args);
        } else if (server instanceof GXDLMSServer) {
            ((GXDLMSServer) server).read(args);
        }
        if (e.getError() != ErrorCode.OK) {
            throw new GXDLMSException(e.getError().getValue());
        }
        Object value = e.getHandled() ? e.getValue() : ((IGXDLMSBase) target).getValue(settings, e);
        e.setValue(value);
        if (server instanceof GXDLMSServerBase) {
            ((GXDLMSServerBase) server).notifyPostRead(args);
        } else if (server instanceof GXDLMSServer2) {
            ((GXDLMSServer2) server).onPostRead(args);
        }
        if (e.getError() != ErrorCode.OK) {
            throw new GXDLMSException(e.getError().getValue());
        }
        value = e.getValue();
        GXByteBuffer data;
        if (e.isByteArray() && value instanceof byte[]) {
            data = new GXByteBuffer((byte[]) value);
        } else {
            data = new GXByteBuffer();
            GXCommon.setData(settings, data, target.getDataType(index), value);
        }
        GXDataInfo info = new GXDataInfo();
        Object ret = GXCommon.getData(settings, data, info);
        if (!info.isComplete() || data.available() != 0) {
            throw new GXDLMSException(ErrorCode.UNMATCHED_TYPE.getValue());
        }
        return ret;
    }
}
