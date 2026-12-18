package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class R7 implements View.OnLongClickListener {
    public final /* synthetic */ fq A00;
    public final /* synthetic */ Zm A01;

    public R7(fq fqVar, Zm zm) {
        this.A00 = fqVar;
        this.A01 = zm;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (fq.A00(this.A00) != null) {
            this.A01.setBounds(0, 0, fq.A00(this.A00).getWidth(), fq.A00(this.A00).getHeight());
            this.A01.A0D(!this.A01.A0E());
        }
        return true;
    }
}
