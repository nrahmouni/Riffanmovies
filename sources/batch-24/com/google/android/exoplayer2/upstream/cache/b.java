package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import c5.h;
import com.google.android.exoplayer2.upstream.DataSourceException;
import d5.c;
import java.io.IOException;

/* JADX INFO: compiled from: CacheUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static final d5.a a = new c();

    public static boolean c(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).reason == 0) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ String d(h hVar) {
        String str = hVar.h;
        return str != null ? str : b(hVar.a);
    }

    public static String b(Uri uri) {
        return uri.toString();
    }
}
