package z6;

import com.inmobi.media.Pc;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class w1 implements Runnable {
    public final /* synthetic */ InMobiUnifiedIdInterface a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ Error c;

    public /* synthetic */ w1(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, JSONObject jSONObject, Error error) {
        this.a = inMobiUnifiedIdInterface;
        this.b = jSONObject;
        this.c = error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pc.b(this.a, this.b, this.c);
    }
}
