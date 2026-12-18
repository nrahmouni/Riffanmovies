package com.fyber.inneractive.sdk.web;

import android.media.MediaScannerConnection;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.AbstractC0022o;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0055x implements com.fyber.inneractive.sdk.network.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f277a;

    public C0055x(I i) {
        this.f277a = i;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        if (exc != null || TextUtils.isEmpty(str)) {
            com.fyber.inneractive.sdk.util.r.b.post(new RunnableC0054w(this));
            return;
        }
        I i = this.f277a;
        if (AbstractC0022o.a(i.b) != null) {
            A a2 = new A(str);
            MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(AbstractC0022o.a(i.b).getApplicationContext(), a2);
            a2.b = mediaScannerConnection;
            mediaScannerConnection.connect();
        }
    }
}
