package z6;

import com.inmobi.media.Q0;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c2 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ c2(Q0 q0, JSONObject jSONObject) {
        this.a = q0;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q0.a(this.a, this.b);
    }
}
