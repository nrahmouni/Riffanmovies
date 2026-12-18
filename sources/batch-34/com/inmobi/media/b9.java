package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b9 extends R8 {
    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        wh.p.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "getApplicationContext(...)");
        return new Ib(applicationContext);
    }

    public b9(d9 d9Var) {
        super(d9Var);
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 d7, AdConfig adConfig) {
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        HashMap map = d9.c;
        N8.a(view, d7.d);
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        wh.p.g(view, "view");
        ((Ib) view).g = null;
        super.a(view);
    }
}
