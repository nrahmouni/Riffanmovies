package h0;

import android.content.Context;
import j0.e;
import j0.f;
import j0.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements n0.b {
    public f a;
    public c b;

    public a(p0.a aVar, l0.a aVar2) {
        p0.b.b.a = aVar;
        l0.b.b.a = aVar2;
    }

    public void destroy() {
        this.b = null;
        this.a.destroy();
    }

    public void authenticate() {
        r0.c.a.execute(new b(this));
    }

    public String getOdt() {
        c cVar = this.b;
        return cVar != null ? cVar.a : "";
    }

    public boolean isAuthenticated() {
        return this.a.h();
    }

    public boolean isConnected() {
        return this.a.a();
    }

    public void onCredentialsRequestFailed(String str) {
        this.a.onCredentialsRequestFailed(str);
    }

    public void onCredentialsRequestSuccess(String str, String str2) {
        this.a.onCredentialsRequestSuccess(str, str2);
    }

    public a(Context context, p0.a aVar, boolean z, n0.a aVar2) {
        this(aVar, null);
        this.a = new h(new e(context), false, z, aVar2, this);
    }
}
