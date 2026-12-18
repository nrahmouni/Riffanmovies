package j7;

import android.os.IBinder;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FileDownloadService;

/* JADX INFO: compiled from: FileDownloadServiceUIGuard.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class p extends r7.a<a, o7.b> {

    /* JADX INFO: compiled from: FileDownloadServiceUIGuard.java */
    public static class a extends o7.a.a {
        public void e(MessageSnapshot messageSnapshot) throws RemoteException {
            p7.c.a().b(messageSnapshot);
        }
    }

    public p() {
        super(FileDownloadService.SeparateProcessService.class);
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public a p() {
        return new a();
    }

    public boolean a(int i) {
        if (!isConnected()) {
            return t7.a.c(i);
        }
        try {
            return ((o7.b) q()).a(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void b(boolean z) {
        if (!isConnected()) {
            t7.a.e(z);
            return;
        }
        try {
            try {
                ((o7.b) q()).b(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } finally {
            ((r7.a) this).d = false;
        }
    }

    public byte c(int i) {
        if (!isConnected()) {
            return t7.a.a(i);
        }
        try {
            return ((o7.b) q()).c(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return (byte) 0;
        }
    }

    public boolean d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!isConnected()) {
            return t7.a.d(str, str2, z);
        }
        try {
            ((o7.b) q()).d(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public o7.b h(IBinder iBinder) {
        return o7.b.a.j(iBinder);
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public void r(o7.b bVar, a aVar) throws RemoteException {
        bVar.u(aVar);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void t(o7.b bVar, a aVar) throws RemoteException {
        bVar.t(aVar);
    }
}
