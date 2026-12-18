package dj;

/* JADX INFO: compiled from: UpdateThread.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class i extends Thread {
    public volatile boolean a;

    public void c() {
        this.a = true;
    }

    public boolean a() {
        return this.a;
    }

    public i(String str) {
        super(str);
    }
}
