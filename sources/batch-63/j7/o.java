package j7;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FileDownloadService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FileDownloadServiceSharedTransmit.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class o implements v, r7.e.a {
    public static final Class<?> d = FileDownloadService.SharedMainProcessService.class;
    public boolean a = false;
    public final ArrayList<Runnable> b = new ArrayList<>();
    public r7.e c;

    @Override // j7.v
    public void o(Context context) {
        n(context, null);
    }

    public void e(r7.e eVar) {
        this.c = eVar;
        List list = (List) this.b.clone();
        this.b.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        f.e().b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, d));
    }

    @Override // j7.v
    public boolean isConnected() {
        return this.c != null;
    }

    @Override // j7.v
    public boolean m() {
        return this.a;
    }

    @Override // j7.v
    public void n(Context context, Runnable runnable) {
        if (runnable != null && !this.b.contains(runnable)) {
            this.b.add(runnable);
        }
        Intent intent = new Intent(context, d);
        boolean zP = t7.f.P(context);
        this.a = zP;
        intent.putExtra("is_foreground", zP);
        if (!this.a) {
            context.startService(intent);
            return;
        }
        if (t7.d.a) {
            t7.d.a(this, "start foreground service", new Object[0]);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            androidx.core.content.b.a(context, intent);
        }
    }

    @Override // j7.v
    public boolean a(int i) {
        if (!isConnected()) {
            return t7.a.c(i);
        }
        return this.c.a(i);
    }

    @Override // j7.v
    public void b(boolean z) {
        if (!isConnected()) {
            t7.a.e(z);
        } else {
            this.c.b(z);
            this.a = false;
        }
    }

    @Override // j7.v
    public byte c(int i) {
        if (!isConnected()) {
            return t7.a.a(i);
        }
        return this.c.c(i);
    }

    @Override // j7.v
    public boolean d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!isConnected()) {
            return t7.a.d(str, str2, z);
        }
        this.c.d(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
        return true;
    }
}
