package zb;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SignalsResult.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class f {
    public Map<String, String> a = new HashMap();
    public String b = null;

    public void a(String str, String str2) {
        this.a.put(str, str2);
    }

    public String b() {
        return this.b;
    }

    public Map<String, String> c() {
        return this.a;
    }

    public void d(String str) {
        this.b = str;
    }
}
