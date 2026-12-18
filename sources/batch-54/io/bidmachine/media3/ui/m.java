package io.bidmachine.media3.ui;

import android.view.View;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.TrackGroup;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class m implements View.OnClickListener {
    public final /* synthetic */ PlayerControlView.j a;
    public final /* synthetic */ Player b;
    public final /* synthetic */ TrackGroup c;
    public final /* synthetic */ PlayerControlView.i d;

    public /* synthetic */ m(PlayerControlView.j jVar, Player player, TrackGroup trackGroup, PlayerControlView.i iVar) {
        this.a = jVar;
        this.b = player;
        this.c = trackGroup;
        this.d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerControlView.j.c(this.a, this.b, this.c, this.d, view);
    }
}
