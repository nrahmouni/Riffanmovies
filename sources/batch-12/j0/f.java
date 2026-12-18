package j0;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class f implements a {
    public final a a;
    public n0.a b;

    @Override // j0.a
    public boolean a() {
        return this.a.a();
    }

    @Override // j0.a
    public void b() {
        this.a.b();
    }

    @Override // j0.a
    public boolean c() {
        return this.a.c();
    }

    @Override // j0.a
    public String d() {
        return null;
    }

    @Override // j0.a
    public void destroy() {
        this.b = null;
        this.a.destroy();
    }

    @Override // j0.a
    public final String e() {
        return this.a.e();
    }

    @Override // j0.a
    public boolean f() {
        return this.a.f();
    }

    @Override // j0.a
    public Context g() {
        return this.a.g();
    }

    @Override // j0.a
    public String i() {
        return null;
    }

    @Override // j0.a
    public boolean j() {
        return false;
    }

    @Override // j0.a
    public void a(String str) {
        n0.a aVar = this.b;
        if (aVar != null) {
            aVar.onIgniteServiceAuthenticationFailed(str);
        }
    }

    @Override // j0.a
    public void b(String str) {
        n0.a aVar = this.b;
        if (aVar != null) {
            aVar.onIgniteServiceConnectionFailed(str);
        }
    }

    @Override // j0.a
    public void c(String str) {
        n0.a aVar = this.b;
        if (aVar != null) {
            aVar.onIgniteServiceAuthenticated(str);
        }
    }

    @Override // j0.a
    public void e(ComponentName componentName, IBinder iBinder) {
        n0.a aVar = this.b;
        if (aVar != null) {
            aVar.onIgniteServiceConnected(componentName, iBinder);
        }
    }

    @Override // j0.a
    public final void f(a aVar) {
        this.a.f(aVar);
    }

    @Override // j0.a
    public final void g(a aVar) {
        this.a.g(aVar);
    }

    @Override // j0.a
    public boolean h() {
        return this.a.h();
    }

    @Override // j0.a
    public IIgniteServiceAPI k() {
        return this.a.k();
    }

    @Override // j0.a
    public void l() {
        this.a.l();
    }

    public void onCredentialsRequestFailed(String str) {
        this.a.onCredentialsRequestFailed(str);
    }

    public void onCredentialsRequestSuccess(String str, String str2) {
        this.a.onCredentialsRequestSuccess(str, str2);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.onServiceConnected(componentName, iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.a.onServiceDisconnected(componentName);
    }

    public f(a aVar, n0.a aVar2) {
        this.a = aVar;
        this.b = aVar2;
        aVar.g(this);
        aVar.f(this);
    }
}
