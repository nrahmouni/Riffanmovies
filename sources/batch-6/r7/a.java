package r7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import j7.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: BaseFileServiceUIGuard.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<CALLBACK extends Binder, INTERFACE extends IInterface> implements v, ServiceConnection {
    public volatile INTERFACE b;
    public final Class<?> c;
    public boolean d = false;
    public final HashMap<String, Object> e = new HashMap<>();
    public final List<Context> f = new ArrayList();
    public final ArrayList<Runnable> g = new ArrayList<>();
    public final CALLBACK a = (CALLBACK) p();

    public abstract INTERFACE h(IBinder iBinder);

    public void o(Context context) {
        n(context, null);
    }

    public abstract CALLBACK p();

    public abstract void r(INTERFACE r1, CALLBACK callback) throws RemoteException;

    public abstract void t(INTERFACE r1, CALLBACK callback) throws RemoteException;

    public boolean m() {
        return this.d;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (t7.d.a) {
            t7.d.a(this, "onServiceDisconnected %s %s", new Object[]{componentName, this.b});
        }
        s(true);
    }

    public INTERFACE q() {
        return this.b;
    }

    public final void s(boolean z) {
        if (!z && this.b != null) {
            try {
                t(this.b, this.a);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (t7.d.a) {
            t7.d.a(this, "release connect resources %s", new Object[]{this.b});
        }
        this.b = null;
        j7.f.e().b(new DownloadServiceConnectChangedEvent(z ? DownloadServiceConnectChangedEvent.ConnectStatus.lost : DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, this.c));
    }

    public a(Class<?> cls) {
        this.c = cls;
    }

    public boolean isConnected() {
        if (q() != null) {
            return true;
        }
        return false;
    }

    public void n(Context context, Runnable runnable) {
        if (!t7.f.J(context)) {
            if (t7.d.a) {
                t7.d.a(this, "bindStartByContext %s", new Object[]{context.getClass().getSimpleName()});
            }
            Intent intent = new Intent(context, this.c);
            if (runnable != null && !this.g.contains(runnable)) {
                this.g.add(runnable);
            }
            if (!this.f.contains(context)) {
                this.f.add(context);
            }
            boolean zP = t7.f.P(context);
            this.d = zP;
            intent.putExtra("is_foreground", zP);
            context.bindService(intent, this, 1);
            if (this.d) {
                if (t7.d.a) {
                    t7.d.a(this, "start foreground service", new Object[0]);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    androidx.core.content.b.a(context, intent);
                    return;
                }
                return;
            }
            context.startService(intent);
            return;
        }
        throw new IllegalStateException("Fatal-Exception: You can't bind the FileDownloadService in :filedownloader process.\n It's the invalid operation and is likely to cause unexpected problems.\n Maybe you want to use non-separate process mode for FileDownloader, More detail about non-separate mode, please move to wiki manually: https://github.com/lingochamp/FileDownloader/wiki/filedownloader.properties");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.b = (INTERFACE) h(iBinder);
        if (t7.d.a) {
            t7.d.a(this, "onServiceConnected %s %s", new Object[]{componentName, this.b});
        }
        try {
            r(this.b, this.a);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        List list = (List) this.g.clone();
        this.g.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        j7.f.e().b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.c));
    }
}
