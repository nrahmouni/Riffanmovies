package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: compiled from: LibraryLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h {

    @SuppressLint({"StaticFieldLeak"})
    public static Context a;

    public static void a() {
        try {
            System.loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            sm.b.a(getContext(), "pl_droidsonroids_gif");
        }
    }

    private static Context getContext() {
        if (a == null) {
            try {
                a = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e);
            }
        }
        return a;
    }
}
