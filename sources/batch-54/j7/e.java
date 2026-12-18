package j7;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;

/* JADX INFO: compiled from: FileDownloadConnectListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class e extends n7.c {
    public DownloadServiceConnectChangedEvent.ConnectStatus a;

    public abstract void e();

    public abstract void f();

    public boolean d(n7.b bVar) {
        if (!(bVar instanceof DownloadServiceConnectChangedEvent)) {
            return false;
        }
        DownloadServiceConnectChangedEvent.ConnectStatus connectStatusB = ((DownloadServiceConnectChangedEvent) bVar).b();
        this.a = connectStatusB;
        if (connectStatusB == DownloadServiceConnectChangedEvent.ConnectStatus.connected) {
            e();
            return false;
        }
        f();
        return false;
    }

    public DownloadServiceConnectChangedEvent.ConnectStatus g() {
        return this.a;
    }
}
