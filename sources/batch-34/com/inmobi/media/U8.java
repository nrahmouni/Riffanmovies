package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U8 extends R8 {
    public final /* synthetic */ d9 e;

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        wh.p.g(context, "context");
        return new x4(context.getApplicationContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U8(d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 d7, AdConfig adConfig) {
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof x4) {
            x4 x4Var = (x4) view;
            this.e.getClass();
            HashMap map = d9.c;
            x4Var.setLayoutParams(new ViewGroup.LayoutParams(N8.a(d7.d.a.x), N8.a(d7.d.a.y)));
            x4Var.setContentMode(d7.d.g);
            wh.p.e(d7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeGifAsset");
            x4Var.setGifImpl((v4) ((S7) d7).y.getValue());
            N8.a(x4Var, d7.d);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        wh.p.g(view, "view");
        if (view instanceof x4) {
            ((x4) view).setGifImpl(null);
            super.a(view);
        }
    }
}
