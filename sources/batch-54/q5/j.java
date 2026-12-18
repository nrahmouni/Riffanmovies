package q5;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class j extends h {
    public final LinkedTreeMap<String, h> a = new LinkedTreeMap<>();

    public Set<Map.Entry<String, h>> entrySet() {
        return this.a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof j) && ((j) obj).a.equals(this.a));
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void l(String str, h hVar) {
        if (hVar == null) {
            hVar = i.a;
        }
        this.a.put(str, hVar);
    }
}
