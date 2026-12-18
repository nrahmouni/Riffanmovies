package com.fyber.inneractive.sdk.flow.endcard;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x extends a {
    public Bitmap c;
    public final ImageView d;
    public final ViewGroup e;

    @Override // com.fyber.inneractive.sdk.flow.endcard.l
    public final View b() {
        return this.e;
    }

    public x(w wVar) {
        super(wVar);
        ImageView imageView = new ImageView(IAConfigManager.O.v.a());
        imageView.setId(R.id.ia_inneractive_vast_endcard_static);
        this.d = imageView;
        this.e = a.a(imageView);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.l
    public final void destroy() {
        com.fyber.inneractive.sdk.util.t.a(b());
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.c = null;
        this.d.setImageBitmap(null);
    }
}
