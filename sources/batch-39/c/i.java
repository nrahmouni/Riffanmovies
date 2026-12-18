package c;

/* JADX INFO: compiled from: ApplovinRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i implements Runnable {
    public final /* synthetic */ y a;

    public i(y yVar) {
        this.a = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.a;
        if (yVar.C) {
            return;
        }
        yVar.B("load ad time out!");
        this.a.D = true;
    }
}
