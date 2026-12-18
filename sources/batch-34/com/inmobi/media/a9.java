package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a9 extends R8 {
    public final /* synthetic */ d9 e;

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        wh.p.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "getApplicationContext(...)");
        return new M8(applicationContext);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 d7, AdConfig adConfig) {
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof M8) {
            M8 m8 = (M8) view;
            this.e.getClass();
            HashMap map = d9.c;
            N8.a(m8, d7.d);
            Object obj = d7.u;
            if (obj instanceof Bitmap) {
                m8.setPosterImage((Bitmap) obj);
            }
            m8.getProgressBar().setVisibility(0);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        wh.p.g(view, "view");
        if (view instanceof M8) {
            M8 m8 = (M8) view;
            m8.getProgressBar().setVisibility(8);
            m8.setPosterImage(null);
            m8.getVideoView().f();
            super.a(view);
        }
    }
}
