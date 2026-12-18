package com.fyber.inneractive.sdk.flow.endcard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a implements l {
    public final String a = IAlog.a(this);
    public final b b;

    public static ViewGroup a(View view) {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(view.getContext()).inflate(R.layout.ia_endcard_container, (ViewGroup) null);
        viewGroup.addView(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        view.setLayoutParams(layoutParams);
        return viewGroup;
    }

    public a(b bVar) {
        this.b = bVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public void destroy() {
        a();
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public void a() {
        com.fyber.inneractive.sdk.util.t.a(b());
    }
}
