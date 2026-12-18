package com.inmobi.media;

import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.io.BufferedOutputStream;
import java.io.File;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.inmobi.media.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0028m {
    public static final /* synthetic */ int b = 0;
    public final l1 a;

    public C0028m(l1 l1Var) {
        wh.p.g(l1Var, "mResultListener");
        this.a = l1Var;
    }

    public static void a(File file, HttpURLConnection httpURLConnection, BufferedOutputStream bufferedOutputStream) {
        try {
            if (file.exists()) {
                file.delete();
                wh.p.f("m", "TAG");
            }
            InMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            p9.a(bufferedOutputStream);
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
