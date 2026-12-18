package k;

import com.yk.e.pl.BaseAdPlayer;

/* JADX INFO: compiled from: MainSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a0 implements BaseAdPlayer.IPreparedCallback {
    public final /* synthetic */ x a;

    public a0(x xVar) {
        this.a = xVar;
    }

    public final void onPrepared() {
        x xVar = this.a;
        xVar.N = true;
        xVar.G();
    }
}
