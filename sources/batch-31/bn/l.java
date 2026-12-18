package bn;

/* JADX INFO: compiled from: MainPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l implements Runnable {
    public final /* synthetic */ o a;

    public l(o oVar) {
        this.a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.a;
        if (oVar.H) {
            return;
        }
        oVar.I = true;
        oVar.m("视频缓冲超时");
    }
}
