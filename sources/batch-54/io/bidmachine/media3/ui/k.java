package io.bidmachine.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class k implements View.OnClickListener {
    public final /* synthetic */ PlayerControlView.e a;

    public /* synthetic */ k(PlayerControlView.e eVar) {
        this.a = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerControlView.e.b(this.a, view);
    }
}
