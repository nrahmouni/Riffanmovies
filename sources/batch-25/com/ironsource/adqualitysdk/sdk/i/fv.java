package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fv extends fq {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private el f868;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private fk f869;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private fk f870;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fv.class == obj.getClass()) {
            fv fvVar = (fv) obj;
            fk fkVar = this.f869;
            if (fkVar == null ? fvVar.f869 != null : !fkVar.equals(fvVar.f869)) {
                return false;
            }
            fk fkVar2 = this.f870;
            if (fkVar2 == null ? fvVar.f870 != null : !fkVar2.equals(fvVar.f870)) {
                return false;
            }
            el elVar = this.f868;
            el elVar2 = fvVar.f868;
            if (elVar != null) {
                return elVar.equals(elVar2);
            }
            if (elVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        fk fkVar = this.f869;
        int iHashCode = (fkVar != null ? fkVar.hashCode() : 0) * 31;
        fk fkVar2 = this.f870;
        int iHashCode2 = (iHashCode + (fkVar2 != null ? fkVar2.hashCode() : 0)) * 31;
        el elVar = this.f868;
        return iHashCode2 + (elVar != null ? elVar.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        try {
            fk fkVar = this.f869;
            if (fkVar != null) {
                return fkVar.mo908(new dr(drVar), cpVar);
            }
        } catch (Throwable th) {
            if (this.f870 != null) {
                HashMap map = new HashMap();
                el elVar = this.f868;
                if (elVar != null) {
                    map.put(dw.m840(elVar.m890()), th);
                }
                return this.f870.mo908(new dr(map, drVar), cpVar);
            }
        }
        return new du(null);
    }

    public fv(fk fkVar, fk fkVar2, el elVar) {
        this.f869 = fkVar;
        this.f870 = fkVar2;
        this.f868 = elVar;
    }
}
