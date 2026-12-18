package com.inmobi.media;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class T8 extends R8 {
    public final /* synthetic */ d9 e;

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        wh.p.g(context, "context");
        return new Button(context.getApplicationContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T8(d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 d7, AdConfig adConfig) {
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        wh.p.g(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof Button) {
            d9.a(this.e, (Button) view, d7);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        wh.p.g(view, "view");
        if (view instanceof Button) {
            HashMap map = d9.c;
            TextView textView = (TextView) view;
            textView.setTypeface(Typeface.DEFAULT, 0);
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
            textView.setPaintFlags(textView.getPaintFlags() & (-9));
            super.a(view);
        }
    }
}
