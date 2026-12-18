package t1;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o1.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: EventDeactivationManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static boolean b;
    public static final a a = new a();
    public static final List<C0029a> c = new ArrayList();
    public static final Set<String> d = new HashSet();

    /* JADX INFO: renamed from: t1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventDeactivationManager.kt */
    public static final class C0029a {
        public String a;
        public List<String> b;

        public C0029a(String str, List<String> list) {
            p.g(str, "eventName");
            p.g(list, "deprecateParams");
            this.a = str;
            this.b = list;
        }

        public final List<String> a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }

        public final void c(List<String> list) {
            p.g(list, "<set-?>");
            this.b = list;
        }
    }

    public final synchronized void b() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            q qVarN = FetchedAppSettingsManager.n(t.m(), false);
            if (qVarN == null) {
                return;
            }
            String strG = qVarN.g();
            if (strG != null) {
                if (strG.length() > 0) {
                    JSONObject jSONObject = new JSONObject(strG);
                    c.clear();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (jSONObject2 != null) {
                            if (jSONObject2.optBoolean("is_deprecated_event")) {
                                Set<String> set = d;
                                p.f(next, "key");
                                set.add(next);
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                                p.f(next, "key");
                                C0029a c0029a = new C0029a(next, new ArrayList());
                                if (jSONArrayOptJSONArray != null) {
                                    c0029a.c(j0.m(jSONArrayOptJSONArray));
                                }
                                c.add(c0029a);
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public static final void a() {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            b = true;
            a.b();
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public static final void c(Map<String, String> map, String str) {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            p.g(map, "parameters");
            p.g(str, "eventName");
            if (b) {
                ArrayList<String> arrayList = new ArrayList(map.keySet());
                for (C0029a c0029a : new ArrayList(c)) {
                    if (p.b(c0029a.b(), str)) {
                        for (String str2 : arrayList) {
                            if (c0029a.a().contains(str2)) {
                                map.remove(str2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public static final void d(List<AppEvent> list) {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            p.g(list, "events");
            if (b) {
                Iterator<AppEvent> it = list.iterator();
                while (it.hasNext()) {
                    if (d.contains(it.next().getName())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }
}
