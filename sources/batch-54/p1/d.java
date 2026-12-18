package p1;

import androidx.annotation.RestrictTo;
import fi.b0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: MetadataRule.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {
    public static final a d = new a(null);
    public static final Set<d> e = new CopyOnWriteArraySet();
    public final String a;
    public final String b;
    public final List<String> c;

    /* JADX INFO: compiled from: MetadataRule.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final Set<String> b() {
            HashSet hashSet = new HashSet();
            Iterator it = d.a().iterator();
            while (it.hasNext()) {
                hashSet.add(((d) it.next()).c());
            }
            return hashSet;
        }

        public final Set<d> c() {
            return new HashSet(d.a());
        }

        public final void d(String str) {
            p.g(str, "rulesFromServer");
            try {
                d.a().clear();
                a(new JSONObject(str));
            } catch (JSONException unused) {
            }
        }

        public final void a(JSONObject jSONObject) {
            boolean z;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("k");
                    String strOptString2 = jSONObjectOptJSONObject.optString("v");
                    p.f(strOptString, "k");
                    if (strOptString.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        Set setA = d.a();
                        p.f(next, "key");
                        List listK0 = b0.K0(strOptString, new String[]{","}, false, 0, 6, null);
                        p.f(strOptString2, "v");
                        setA.add(new d(next, listK0, strOptString2, null));
                    }
                }
            }
        }
    }

    public d(String str, List<String> list, String str2) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public /* synthetic */ d(String str, List list, String str2, i iVar) {
        this(str, list, str2);
    }

    public static final /* synthetic */ Set a() {
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public final List<String> b() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return new ArrayList(this.c);
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final String c() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final String d() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return this.b;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
