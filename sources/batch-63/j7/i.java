package j7;

/* JADX INFO: compiled from: FileDownloadListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class i {
    public i() {
    }

    public void blockComplete(a aVar) throws Throwable {
    }

    public abstract void completed(a aVar);

    public void connected(a aVar, String str, boolean z, int i, int i2) {
    }

    public abstract void error(a aVar, Throwable th);

    public boolean isInvalid() {
        return false;
    }

    public abstract void paused(a aVar, int i, int i2);

    public abstract void pending(a aVar, int i, int i2);

    public abstract void progress(a aVar, int i, int i2);

    public void retry(a aVar, Throwable th, int i, int i2) {
    }

    public void started(a aVar) {
    }

    public abstract void warn(a aVar);

    public i(int i) {
        t7.d.i(this, "not handle priority any more", new Object[0]);
    }
}
