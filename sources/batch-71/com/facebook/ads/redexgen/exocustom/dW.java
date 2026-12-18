package com.facebook.ads.redexgen.exocustom;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class dW extends ViewOutlineProvider {
    public final /* synthetic */ float A00;
    public final /* synthetic */ dY A01;

    public dW(dY dYVar, float f) {
        this.A01 = dYVar;
        this.A00 = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.A00);
    }
}
