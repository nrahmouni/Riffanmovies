package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class q4 {
    public static final boolean a(String str) {
        return str == null || fi.b0.e1(str).toString().length() == 0 || !(fi.y.O(str, "http://", false, 2, null) || fi.y.O(str, "https://", false, 2, null));
    }

    public static final void a(Thread thread, String str) {
        wh.p.g(thread, "<this>");
        wh.p.g(str, "name");
        try {
            thread.start();
        } catch (InternalError e) {
            e.toString();
        }
    }
}
