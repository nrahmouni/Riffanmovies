package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Z8 extends R8 {
    public final /* synthetic */ d9 e;

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        wh.p.g(context, "context");
        return new t8(context.getApplicationContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z8(d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 d7, AdConfig adConfig) {
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof t8) {
            this.e.getClass();
            d9.a((t8) view, d7);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        wh.p.g(view, "view");
        if (view instanceof t8) {
            super.a(view);
        }
    }
}
