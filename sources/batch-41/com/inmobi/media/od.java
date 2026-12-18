package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class od extends md {
    public final t7 e;
    public Ya f;
    public final f5 g;
    public final String h;
    public boolean i;

    @Override // com.inmobi.media.md
    public final void a(byte b) {
    }

    @Override // com.inmobi.media.md
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
    }

    @Override // com.inmobi.media.md
    public final void a(HashMap map) {
    }

    @Override // com.inmobi.media.md
    public final void e() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(t7 t7Var, Ya ya, f5 f5Var) {
        super(t7Var);
        wh.p.g(t7Var, "mNativeAdContainer");
        this.e = t7Var;
        this.f = ya;
        this.g = f5Var;
        this.h = "InMobi";
    }

    @Override // com.inmobi.media.md
    public final void a(Context context, byte b) {
        wh.p.g(context, "context");
    }

    @Override // com.inmobi.media.md
    public final void a(View view) {
        wh.p.g(view, "childView");
    }

    @Override // com.inmobi.media.md
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        Context contextJ;
        wh.p.g(viewGroup, "parent");
        if (this.i || (contextJ = this.e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.d;
        t7 t7Var = this.e;
        P7 p7 = t7Var.b;
        wh.p.e(p7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        this.b = new X7(contextJ, adConfig, t7Var, p7, this.g);
        f5 f5Var = this.g;
        if (f5Var != null) {
            ((g5) f5Var).b(this.h, "Ad markup loaded into the container will be inflated into a View.");
        }
        X7 x7 = this.b;
        this.c = new WeakReference(x7 != null ? x7.a(view, viewGroup, z, this.f) : null);
        t7 t7Var2 = this.e;
        t7Var2.getClass();
        q4.a(new j7(t7Var2, t7Var2), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.md
    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        X7 x7 = this.b;
        if (x7 != null) {
            d8 d8Var = x7.e;
            d8Var.n = true;
            d8Var.i.clear();
            d8Var.p = null;
            l8 l8Var = d8Var.j;
            if (l8Var != null) {
                l8Var.destroy();
            }
            d8Var.j = null;
            if (!x7.a) {
                x7.a = true;
            }
        }
        this.b = null;
        Ya ya = this.f;
        if (ya != null) {
            ya.b();
        }
        this.f = null;
        super.a();
    }
}
