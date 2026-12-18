package i;

import com.yk.e.I1I;
import org.json.JSONArray;

/* JADX INFO: compiled from: AdRefreshEntity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public int a;
    public String b = "";
    public JSONArray c;

    public final String a() {
        return this.b;
    }

    public final void b(int i2) {
        this.a = i2;
    }

    public final void c(String str) {
        this.b = str;
    }

    public final void d(JSONArray jSONArray) {
        this.c = jSONArray;
    }

    public final JSONArray e() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sbIL1Iii = I1I.IL1Iii("AdRefreshEntity{adType=");
        sbIL1Iii.append(this.a);
        sbIL1Iii.append(", adPlcID='");
        sbIL1Iii.append(this.b);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", jsonArray=");
        sbIL1Iii.append(this.c);
        sbIL1Iii.append('}');
        return sbIL1Iii.toString();
    }
}
