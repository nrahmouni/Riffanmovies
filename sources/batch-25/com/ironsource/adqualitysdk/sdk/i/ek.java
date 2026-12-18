package com.ironsource.adqualitysdk.sdk.i;

import java.math.BigDecimal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class ek extends ef {
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo886(int i);

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo887(Object obj, Object obj2);

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract boolean mo888(String str, String str2);

    public ek(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        Object objM832 = m878().m873(drVar, cpVar).m832();
        Object objM833 = m877().m873(drVar, cpVar).m832();
        try {
            return new du(Boolean.valueOf(mo886(new BigDecimal(objM832.toString()).compareTo(new BigDecimal(objM833.toString())))));
        } catch (Exception unused) {
            if ((objM832 instanceof String) && (objM833 instanceof String)) {
                return new du(Boolean.valueOf(mo888((String) objM832, (String) objM833)));
            }
            return new du(Boolean.valueOf(mo887(objM832, objM833)));
        }
    }
}
