package j7;

import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

/* JADX INFO: compiled from: FileDownloadServiceProxy.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class n implements v {
    public final v a;

    /* JADX INFO: compiled from: FileDownloadServiceProxy.java */
    public static final class b {
        public static final n a = new n();
    }

    @Override // j7.v
    public boolean d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        return this.a.d(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    public n() {
        this.a = t7.e.a().d ? new o() : new p();
    }

    @Override // j7.v
    public boolean a(int i) {
        return this.a.a(i);
    }

    @Override // j7.v
    public void b(boolean z) {
        this.a.b(z);
    }

    @Override // j7.v
    public byte c(int i) {
        return this.a.c(i);
    }

    @Override // j7.v
    public boolean isConnected() {
        return this.a.isConnected();
    }

    @Override // j7.v
    public boolean m() {
        return this.a.m();
    }

    @Override // j7.v
    public void n(Context context, Runnable runnable) {
        this.a.n(context, runnable);
    }

    @Override // j7.v
    public void o(Context context) {
        this.a.o(context);
    }

    public static r7.e.a e() {
        if (f().a instanceof o) {
            return (r7.e.a) f().a;
        }
        return null;
    }

    public static n f() {
        return b.a;
    }
}
