package i0;

import com.digitalturbine.ignite.authenticator.events.d;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends IIgniteServiceCallback.Stub {
    public final j0.a c;

    public final void onProgress(String str) {
    }

    public final void onScheduled(String str) {
    }

    public final void onStart(String str) {
    }

    public final void onError(String str) {
        this.c.a(str);
    }

    public final void onSuccess(String str) {
        String string;
        try {
            string = new JSONObject(str).getJSONObject(f.B).getString("token");
        } catch (Exception e) {
            l0.b.a(d.ONE_DT_GENERAL_ERROR, e);
            p0.b.b("%s : resolveClientToken : %s", new Object[]{"IgniteAuthenticationCallback", e.toString()});
            string = null;
        }
        this.c.c(string);
    }

    public a(j0.a aVar) {
        this.c = aVar;
    }
}
