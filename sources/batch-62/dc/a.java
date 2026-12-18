package dc;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;

/* JADX INFO: compiled from: QueryInfoCallback.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends QueryInfoGenerationCallback {
    public String b;
    public zb.a c;

    public void onFailure(String str) {
        this.c.onFailure(str);
    }

    public void onSuccess(QueryInfo queryInfo) {
        this.c.a(this.b, queryInfo.getQuery(), queryInfo);
    }

    public a(String str, zb.a aVar) {
        this.b = str;
        this.c = aVar;
    }
}
