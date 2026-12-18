package z6;

import com.inmobi.media.aa;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j4 implements Runnable {
    public final /* synthetic */ JSONObject a;

    public /* synthetic */ j4(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aa.b(this.a);
    }
}
