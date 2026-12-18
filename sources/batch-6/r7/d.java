package r7;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FileDownloadService;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: FDServiceSeparateHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends o7.b.a implements p7.c.b, j {
    public final RemoteCallbackList<o7.a> a = new RemoteCallbackList<>();
    public final g b;
    public final WeakReference<FileDownloadService> c;

    public void d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
        this.b.n(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // r7.j
    public void f(Intent intent, int i, int i2) {
    }

    public final synchronized int l(MessageSnapshot messageSnapshot) {
        int iBeginBroadcast;
        RemoteCallbackList<o7.a> remoteCallbackList;
        iBeginBroadcast = this.a.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                try {
                    ((o7.a) this.a.getBroadcastItem(i)).e(messageSnapshot);
                } catch (RemoteException e) {
                    t7.d.c(this, e, "callback error", new Object[0]);
                    remoteCallbackList = this.a;
                    remoteCallbackList.finishBroadcast();
                    return iBeginBroadcast;
                }
            } catch (Throwable th2) {
                this.a.finishBroadcast();
                throw th2;
            }
        }
        remoteCallbackList = this.a;
        remoteCallbackList.finishBroadcast();
        return iBeginBroadcast;
    }

    @Override // r7.j
    public IBinder onBind(Intent intent) {
        return this;
    }

    public boolean a(int i) throws RemoteException {
        return this.b.k(i);
    }

    public void b(boolean z) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.c.get().stopForeground(z);
    }

    public byte c(int i) throws RemoteException {
        return this.b.f(i);
    }

    public boolean p() throws RemoteException {
        return this.b.j();
    }

    public void q() throws RemoteException {
        this.b.c();
    }

    public long r(int i) throws RemoteException {
        return this.b.g(i);
    }

    public void s() throws RemoteException {
        this.b.l();
    }

    public void t(o7.a aVar) throws RemoteException {
        this.a.unregister(aVar);
    }

    public void u(o7.a aVar) throws RemoteException {
        this.a.register(aVar);
    }

    public boolean v(String str, String str2) throws RemoteException {
        return this.b.i(str, str2);
    }

    public void w(int i, Notification notification) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.c.get().startForeground(i, notification);
    }

    public boolean x(int i) throws RemoteException {
        return this.b.m(i);
    }

    public boolean y(int i) throws RemoteException {
        return this.b.d(i);
    }

    public long z(int i) throws RemoteException {
        return this.b.e(i);
    }

    public d(WeakReference<FileDownloadService> weakReference, g gVar) {
        this.c = weakReference;
        this.b = gVar;
        p7.c.a().c(this);
    }

    public void g(MessageSnapshot messageSnapshot) {
        l(messageSnapshot);
    }
}
