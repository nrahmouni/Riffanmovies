package j3;

/* JADX INFO: compiled from: DefaultControlDispatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g implements f {
    @Override // j3.f
    public boolean a(m0 m0Var, int i, long j2) {
        m0Var.seekTo(i, j2);
        return true;
    }

    @Override // j3.f
    public boolean b(m0 m0Var, boolean z) {
        m0Var.setPlayWhenReady(z);
        return true;
    }

    @Override // j3.f
    public boolean c(m0 m0Var, int i) {
        m0Var.setRepeatMode(i);
        return true;
    }

    @Override // j3.f
    public boolean d(m0 m0Var, boolean z) {
        m0Var.setShuffleModeEnabled(z);
        return true;
    }
}
