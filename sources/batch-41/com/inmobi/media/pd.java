package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pd extends md {
    public final A8 e;
    public final f5 f;
    public boolean g;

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
    public pd(A8 a8, f5 f5Var) {
        super(a8);
        wh.p.g(a8, "mNativeVideoAdContainer");
        this.e = a8;
        this.f = f5Var;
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
        if (this.g || (contextJ = this.e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.d;
        A8 a8 = this.e;
        P7 p7 = ((t7) a8).b;
        wh.p.e(p7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        X7 x7 = new X7(contextJ, adConfig, a8, p7, this.f);
        this.b = x7;
        this.c = new WeakReference(x7.a(view, viewGroup, false, null));
        A8 a9 = this.e;
        a9.getClass();
        q4.a(new j7(a9, a9), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.md
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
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
        super.a();
    }
}
