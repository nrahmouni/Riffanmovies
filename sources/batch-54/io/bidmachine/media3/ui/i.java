package io.bidmachine.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class i implements View.OnClickListener {
    public final /* synthetic */ PlayerControlView.b a;

    public /* synthetic */ i(PlayerControlView.b bVar) {
        this.a = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerControlView.b.d(this.a, view);
    }
}
