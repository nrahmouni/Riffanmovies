package tk;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AttributesMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c implements b {
    public final Map<String, Object> a = new HashMap();

    @Override // tk.b
    public void a(String str, Object obj) {
        if (obj == null) {
            this.a.remove(str);
        } else {
            this.a.put(str, obj);
        }
    }

    public Set<Map.Entry<String, Object>> b() {
        return this.a.entrySet();
    }

    public Enumeration<String> c() {
        return Collections.enumeration(this.a.keySet());
    }

    @Override // tk.b
    public Object getAttribute(String str) {
        return this.a.get(str);
    }

    @Override // tk.b
    public void removeAttribute(String str) {
        this.a.remove(str);
    }

    public String toString() {
        return this.a.toString();
    }

    @Override // tk.b
    public void x() {
        this.a.clear();
    }
}
