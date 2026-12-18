package c;

/* JADX INFO: compiled from: MainRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r implements Runnable {
    public final /* synthetic */ v a;

    public r(v vVar) {
        this.a = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.a;
        if (vVar.D) {
            return;
        }
        vVar.E = true;
        vVar.m("视频缓冲超时");
    }
}
