package io.bidmachine.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class h implements View.OnLayoutChangeListener {
    public final /* synthetic */ PlayerControlView a;

    public /* synthetic */ h(PlayerControlView playerControlView) {
        this.a = playerControlView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        PlayerControlView.b(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
    }
}
