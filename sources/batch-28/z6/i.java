package z6;

import com.inmobi.media.B6;
import com.inmobi.media.Ca;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ Ca a;
    public final /* synthetic */ B6 b;
    public final /* synthetic */ JSONObject c;

    public /* synthetic */ i(Ca ca, B6 b6, JSONObject jSONObject) {
        this.a = ca;
        this.b = b6;
        this.c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Ca.a(this.a, this.b, this.c);
    }
}
