package j0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements a {
    public Context e;
    public String f;
    public String g;
    public final String h;
    public k0.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IIgniteServiceAPI f3j;
    public a n;
    public a o;
    public boolean a = false;
    public boolean b = false;
    public long c = 0L;
    public boolean d = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f4k = new Bundle();
    public final Object l = new Object();
    public String p = null;
    public final b q = new b(this);
    public final i0.a m = new i0.a(this);

    @Override // j0.a
    public final boolean a() {
        IIgniteServiceAPI iIgniteServiceAPI;
        return this.d && (iIgniteServiceAPI = this.f3j) != null && iIgniteServiceAPI.asBinder().isBinderAlive();
    }

    @Override // j0.a
    public final void b() {
        if (!(!TextUtils.isEmpty(this.h))) {
            p0.b.b("%s : unable to authenticate - there is no ignite on the device", new Object[]{"IgniteAuthenticationComponent"});
            return;
        }
        if (!a()) {
            r0.c.a.execute(this.q);
            return;
        }
        if (!this.a || f()) {
            m();
            return;
        }
        Object[] objArr = {"IgniteAuthenticationComponent"};
        p0.a aVar = p0.b.b.a;
        if (aVar != null) {
            aVar.i("%s : already authenticated", objArr);
        }
    }

    @Override // j0.a
    public final void c(String str) {
        String str2;
        p0.b.a("%s: onAuthenticationSuccess", new Object[]{"IgniteAuthenticationComponent"});
        this.b = false;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.p = str;
        this.f4k.putString("clientToken", str);
        this.a = true;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str3 = HttpUrl.FRAGMENT_ENCODE_SET;
        if (zIsEmpty) {
            str2 = HttpUrl.FRAGMENT_ENCODE_SET;
        } else {
            try {
                str2 = new String(Base64.decode(str.split("\\.")[1], 8), "UTF-8");
            } catch (Exception e) {
                p0.b.b("%s : decodeJwtBody : %s", new Object[]{"JwtUtil", e.toString()});
                str2 = HttpUrl.FRAGMENT_ENCODE_SET;
            }
        }
        if (!str2.isEmpty()) {
            try {
                long jOptLong = new JSONObject(str2).optLong("exp");
                this.c = jOptLong;
                long millis = TimeUnit.SECONDS.toMillis(jOptLong);
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(millis);
                    str3 = simpleDateFormat.format(calendar.getTime());
                } catch (Exception unused) {
                }
                p0.b.a("%s : Ignite session will exp in: %s", new Object[]{"IgniteAuthenticationComponent", str3});
            } catch (Exception e2) {
                l0.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_GENERAL_ERROR, e2);
                p0.b.b("%s: resolveSessionExpiryTime : unable resolve session expiration : %s", new Object[]{"IgniteAuthenticationComponent", e2.toString()});
            }
        }
        a aVar = this.n;
        if (aVar != null) {
            aVar.c(str);
        }
    }

    @Override // j0.a
    public final String e() {
        return this.p;
    }

    @Override // j0.a
    public final boolean f() {
        return this.c > 0 && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) > this.c;
    }

    @Override // j0.a
    public final Context g() {
        return this.e;
    }

    public final void onCredentialsRequestFailed(String str) {
        p0.b.b("%s: onCredentialsRequestFailed: %s", new Object[]{"IgniteAuthenticationComponent", str});
        b(str);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        p0.b.a("%s : onIgniteConnected", new Object[]{"IgniteAuthenticationComponent"});
        this.f3j = IIgniteServiceAPI.Stub.asInterface(iBinder);
        this.d = true;
        r0.c.a.execute(new c(this, new d(this, componentName, iBinder)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.d = false;
        this.c = 0L;
        b("Service : " + (componentName != null ? componentName.getClassName() : "Ignite") + " disconnected");
    }

    @Override // j0.a
    public final void a(String str) {
        p0.b.b("%s : onAuthenticationFailed : %s", new Object[]{"IgniteAuthenticationComponent", str});
        this.b = false;
        a aVar = this.n;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    @Override // j0.a
    public final String d() {
        return this.h;
    }

    @Override // j0.a
    public final void destroy() {
        if (this.e != null && a()) {
            this.e.unbindService(this);
            this.e = null;
        }
        this.o = null;
        this.n = null;
        this.f3j = null;
    }

    @Override // j0.a
    public final void e(ComponentName componentName, IBinder iBinder) {
        a aVar = this.o;
        if (aVar != null) {
            aVar.e(componentName, iBinder);
        }
    }

    @Override // j0.a
    public final void f(a aVar) {
        this.n = aVar;
    }

    @Override // j0.a
    public final void g(a aVar) {
        this.o = aVar;
    }

    @Override // j0.a
    public final boolean h() {
        return this.a;
    }

    @Override // j0.a
    public final String i() {
        return this.i.a;
    }

    @Override // j0.a
    public final boolean j() {
        return this.i.b;
    }

    @Override // j0.a
    public final IIgniteServiceAPI k() {
        return this.f3j;
    }

    public final void onCredentialsRequestSuccess(String str, String str2) {
        this.f = str;
        this.g = str2;
        m();
    }

    public e(Context context) {
        String str = null;
        this.e = context.getApplicationContext();
        Intent intent = new Intent("com.digitalturbine.ignite.cl.IgniteRemoteService");
        Context context2 = this.e;
        if (context2 != null) {
            List<ResolveInfo> listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices.size() > 0) {
                str = listQueryIntentServices.get(0).serviceInfo.packageName;
            }
        }
        this.h = str;
        this.i = new k0.a(false, HttpUrl.FRAGMENT_ENCODE_SET);
    }

    @Override // j0.a
    public final void l() {
        b();
    }

    public final void m() {
        if (a()) {
            String str = this.f;
            String str2 = this.g;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !this.b) {
                if ((f() || !this.a) && this.f3j != null) {
                    try {
                        this.b = true;
                        this.f4k.putInt("sdkFlowTypeKey", 1);
                        this.f3j.authenticate(this.f, this.g, this.f4k, this.m);
                    } catch (RemoteException e) {
                        this.b = false;
                        l0.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_AUTHENTICATION_ERROR, e);
                        p0.b.b("%s: startAuthenticationProcess: unable to start authentication : %s", new Object[]{"IgniteAuthenticationComponent", e.toString()});
                    }
                }
            }
        }
    }

    @Override // j0.a
    public final void b(String str) {
        p0.b.b("%s : onIgniteFailedToConnect : %s", new Object[]{"IgniteAuthenticationComponent", str});
        a aVar = this.o;
        if (aVar != null) {
            aVar.b(str);
        }
    }

    @Override // j0.a
    public final boolean c() {
        return f() || !a();
    }
}
