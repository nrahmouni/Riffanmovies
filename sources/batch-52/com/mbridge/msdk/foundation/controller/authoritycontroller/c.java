package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: compiled from: SDKAuthorityController.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c extends b {
    private static volatile c j;

    public static void c(boolean z) {
    }

    public static boolean l() {
        return true;
    }

    public static c m() {
        if (j == null) {
            synchronized (c.class) {
                if (j == null) {
                    j = new c();
                }
            }
        }
        return j;
    }

    @Override // com.mbridge.msdk.foundation.controller.authoritycontroller.b
    public int a(g gVar, String str) {
        if (gVar == null) {
            gVar = h.b().a();
        }
        if (str.equals("authority_general_data")) {
            return gVar.t0();
        }
        if (str.equals("authority_device_id")) {
            return gVar.s0();
        }
        if (str.equals("authority_serial_id")) {
            return gVar.u0();
        }
        return -1;
    }

    private c() {
        h();
    }

    public boolean c(String str) {
        boolean z;
        boolean z2;
        g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        if (gVarD == null) {
            gVarD = h.b().a();
            z = true;
        } else {
            z = false;
        }
        int iH0 = gVarD.h0();
        if (iH0 != 0 ? !(iH0 != 1 || a(gVarD, str) != 1) : !(a(str) != 1 || a(gVarD, str) != 1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (str.equals("authority_other")) {
            if (a(str) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (str.equals("authority_device_id") && m().e() == 2) {
            if (gVarD.E0() || z || a(str) != 1) {
                return false;
            }
            return true;
        }
        return z2;
    }
}
