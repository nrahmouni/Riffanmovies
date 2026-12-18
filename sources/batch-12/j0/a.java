package j0;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a extends ServiceConnection, n0.b {
    void a(String str);

    boolean a();

    void b();

    void b(String str);

    void c(String str);

    boolean c();

    String d();

    void destroy();

    String e();

    void e(ComponentName componentName, IBinder iBinder);

    void f(a aVar);

    boolean f();

    Context g();

    void g(a aVar);

    boolean h();

    String i();

    boolean j();

    IIgniteServiceAPI k();

    void l();
}
