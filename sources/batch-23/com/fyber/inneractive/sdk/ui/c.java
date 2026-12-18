package com.fyber.inneractive.sdk.ui;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c implements View.OnLayoutChangeListener {
    public final /* synthetic */ FyberAdIdentifierLocal a;

    public c(FyberAdIdentifierLocal fyberAdIdentifierLocal) {
        this.a = fyberAdIdentifierLocal;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        FyberAdIdentifierLocal fyberAdIdentifierLocal = this.a;
        fyberAdIdentifierLocal.q = this.a.n.getWidth() + fyberAdIdentifierLocal.n.getWidth();
        FyberAdIdentifierLocal fyberAdIdentifierLocal2 = this.a;
        IFyberAdIdentifier.Corner corner = ((IFyberAdIdentifier) fyberAdIdentifierLocal2).k;
        if (corner == IFyberAdIdentifier.Corner.TOP_LEFT || corner == IFyberAdIdentifier.Corner.BOTTOM_LEFT) {
            fyberAdIdentifierLocal2.q *= -1.0f;
        }
        fyberAdIdentifierLocal2.n.setTranslationX(fyberAdIdentifierLocal2.q);
        FyberAdIdentifierLocal fyberAdIdentifierLocal3 = this.a;
        if (fyberAdIdentifierLocal3.o) {
            fyberAdIdentifierLocal3.a();
        }
    }
}
