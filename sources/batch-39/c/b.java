package c;

import com.yk.e.pl.BaseAdPlayer;

/* JADX INFO: compiled from: MainRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements BaseAdPlayer.IPreparedCallback {
    public final /* synthetic */ v a;

    public b(v vVar) {
        this.a = vVar;
    }

    @Override // com.yk.e.pl.BaseAdPlayer.IPreparedCallback
    public final void onPrepared() {
        this.a.G();
    }
}
