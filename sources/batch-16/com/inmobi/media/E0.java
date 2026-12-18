package com.inmobi.media;

import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class E0 {
    @UiThread
    public void a(int i, int i2, Ya ya) {
    }

    public abstract void a(AdMetaInfo adMetaInfo);

    public abstract void a(InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void a(B1 b1);

    public abstract void a(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void a(rc rcVar);

    public abstract void a(String str);

    public abstract void a(Map map);

    public void a(boolean z) {
    }

    public abstract void a(byte[] bArr);

    public boolean a() {
        return true;
    }

    public abstract void b();

    public abstract void b(AdMetaInfo adMetaInfo);

    public abstract void b(InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void b(Map map);

    public void c() {
    }

    public abstract void c(AdMetaInfo adMetaInfo);

    public void d() {
    }

    public abstract void e();

    public void f() {
    }

    public void g() {
    }

    public abstract void h();

    public void i() {
    }

    public void a(Y y, x0 x0Var) {
        wh.p.g(y, "placement");
        wh.p.g(x0Var, "adSet");
    }
}
