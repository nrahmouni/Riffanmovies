package j0;

import okhttp3.HttpUrl;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ e b;

    public c(e eVar, d dVar) {
        this.b = eVar;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0.a aVarA;
        e eVar = this.b;
        if (eVar.a()) {
            try {
                aVarA = q0.a.a(new JSONObject(eVar.f3j.version()));
            } catch (Exception e) {
                l0.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_GENERAL_ERROR, e);
                p0.b.b("%s: resolveIgniteServiceVersion : unable to resolve version : %s", new Object[]{"IgniteAuthenticationComponent", e.toString()});
                aVarA = new k0.a(false, HttpUrl.FRAGMENT_ENCODE_SET);
            }
        } else {
            aVarA = new k0.a(false, HttpUrl.FRAGMENT_ENCODE_SET);
        }
        eVar.i = aVarA;
        r0.c.b.post(this.a);
    }
}
