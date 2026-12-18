package com.ironsource;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class oo implements no {
    private z5 a;
    private WeakReference<b6> b = new WeakReference<>(null);

    public final void a(b6 b6Var) {
        wh.p.g(b6Var, "showListener");
        this.b = new WeakReference<>(b6Var);
    }

    public final void a(z5 z5Var) {
        wh.p.g(z5Var, "loadListener");
        this.a = z5Var;
    }

    @Override // com.ironsource.no
    public void onBannerClick() {
        b6 b6Var = this.b.get();
        if (b6Var != null) {
            b6Var.onBannerClick();
        }
    }

    @Override // com.ironsource.no
    public void onBannerInitFailed(String str) {
    }

    @Override // com.ironsource.no
    public void onBannerInitSuccess() {
    }

    @Override // com.ironsource.no
    public void onBannerLoadFail(String str) {
        wh.p.g(str, "description");
        z5 z5Var = this.a;
        if (z5Var != null) {
            z5Var.onBannerLoadFail(str);
        }
    }

    @Override // com.ironsource.no
    public void onBannerLoadSuccess(vj vjVar, zg zgVar) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(zgVar, "adContainer");
        z5 z5Var = this.a;
        if (z5Var != null) {
            z5Var.onBannerLoadSuccess(vjVar, zgVar);
        }
    }

    @Override // com.ironsource.no
    public void onBannerShowSuccess() {
        b6 b6Var = this.b.get();
        if (b6Var != null) {
            b6Var.onBannerShowSuccess();
        }
    }
}
