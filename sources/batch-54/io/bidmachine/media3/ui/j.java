package io.bidmachine.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class j implements View.OnClickListener {
    public final /* synthetic */ PlayerControlView.d a;
    public final /* synthetic */ int b;

    public /* synthetic */ j(PlayerControlView.d dVar, int i) {
        this.a = dVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerControlView.d.c(this.a, this.b, view);
    }
}
