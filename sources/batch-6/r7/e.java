package r7;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FileDownloadService;
import j7.n;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: FDServiceSharedHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends o7.b.a implements j {
    public final g a;
    public final WeakReference<FileDownloadService> b;

    /* JADX INFO: compiled from: FDServiceSharedHandler.java */
    public interface a {
        void e(e eVar);
    }

    public void d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        this.a.n(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // r7.j
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void t(o7.a aVar) {
    }

    public void u(o7.a aVar) {
    }

    public boolean a(int i) {
        return this.a.k(i);
    }

    public void b(boolean z) {
        WeakReference<FileDownloadService> weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.b.get().stopForeground(z);
    }

    public byte c(int i) {
        return this.a.f(i);
    }

    public boolean p() {
        return this.a.j();
    }

    public void q() {
        this.a.c();
    }

    public long r(int i) {
        return this.a.g(i);
    }

    public void s() {
        this.a.l();
    }

    public boolean v(String str, String str2) {
        return this.a.i(str, str2);
    }

    public void w(int i, Notification notification) {
        WeakReference<FileDownloadService> weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.b.get().startForeground(i, notification);
    }

    public boolean x(int i) {
        return this.a.m(i);
    }

    public boolean y(int i) {
        return this.a.d(i);
    }

    public long z(int i) {
        return this.a.e(i);
    }

    public e(WeakReference<FileDownloadService> weakReference, g gVar) {
        this.b = weakReference;
        this.a = gVar;
    }

    @Override // r7.j
    public void f(Intent intent, int i, int i2) {
        n.e().e(this);
    }
}
