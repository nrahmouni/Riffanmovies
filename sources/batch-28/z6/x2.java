package z6;

import com.inmobi.media.S7;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class x2 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ S7 b;
    public final /* synthetic */ JSONObject c;
    public final /* synthetic */ String d;

    public /* synthetic */ x2(String str, S7 s7, JSONObject jSONObject, String str2) {
        this.a = str;
        this.b = s7;
        this.c = jSONObject;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S7.a(this.a, this.b, this.c, this.d);
    }
}
