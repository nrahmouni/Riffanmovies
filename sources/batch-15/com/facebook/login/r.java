package com.facebook.login;

import fi.b0;

/* JADX INFO: compiled from: NonceUtil.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class r {
    public static final r a = new r();

    public static final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !(b0.h0(str, ' ', 0, false, 6, null) >= 0);
    }
}
