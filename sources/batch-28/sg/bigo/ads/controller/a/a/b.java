package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.n;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.controller.a.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b implements sg.bigo.ads.common.f {
    public C0023b a;
    public C0023b b;
    public int c;
    private final String d;
    private final String e;
    private Map<a, C0023b> f;
    private Map<a, List<C0023b>> g;
    private int h = 3;
    private Map<a, C0023b> i = a();
    private Map<a, List<C0023b>> j;

    public static class a implements sg.bigo.ads.common.f {
        private static final sg.bigo.ads.common.f.a<a> c = new sg.bigo.ads.common.f.a<a>() { // from class: sg.bigo.ads.controller.a.a.b.a.1
            public final /* synthetic */ sg.bigo.ads.common.f a() {
                return new a("", 0);
            }
        };
        public String a;
        public int b;

        public a(String str, int i) {
            this.a = TextUtils.isEmpty(str) ? "all" : str.toLowerCase();
            this.b = i;
        }

        public final void a(@NonNull Parcel parcel) {
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
        }

        public final void b(@NonNull Parcel parcel) {
            this.a = n.a(parcel, "");
            this.b = n.a(parcel, 0);
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.a, aVar.a) && this.b == aVar.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.a + "_" + this.b).hashCode();
        }

        @NonNull
        public final String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.a.a.b$b, reason: collision with other inner class name */
    public static class C0023b extends j implements sg.bigo.ads.common.f {
        private static final sg.bigo.ads.common.f.a<C0023b> e = new sg.bigo.ads.common.f.a<C0023b>() { // from class: sg.bigo.ads.controller.a.a.b.b.1
            public final /* synthetic */ sg.bigo.ads.common.f a() {
                return new C0023b("", "", 0);
            }
        };
        public boolean d;
        private int f;
        private long g;
        private int h;

        public C0023b(String str, String str2, int i) {
            super(str, str2, i);
            this.d = true;
            this.f = 0;
            this.g = 0L;
            this.h = 0;
        }

        public static /* synthetic */ int c(C0023b c0023b) {
            c0023b.h = 0;
            return 0;
        }

        public static /* synthetic */ int e(C0023b c0023b) {
            int i = c0023b.f;
            c0023b.f = i + 1;
            return i;
        }

        public static /* synthetic */ int f(C0023b c0023b) {
            c0023b.f = 0;
            return 0;
        }

        public static /* synthetic */ int g(C0023b c0023b) {
            int i = c0023b.h;
            c0023b.h = i + 1;
            return i;
        }

        public final void a(@NonNull Parcel parcel) {
            parcel.writeString(((j) this).a);
            parcel.writeInt(((j) this).c);
            n.a(parcel, this.d);
            parcel.writeString(((j) this).b);
            parcel.writeInt(this.f);
            parcel.writeLong(this.g);
            parcel.writeInt(this.h);
        }

        public final void a(String str) {
            ((j) this).b = str;
        }

        public final void b(@NonNull Parcel parcel) {
            ((j) this).a = n.a(parcel, "");
            ((j) this).c = n.a(parcel, 1);
            this.d = n.b(parcel, true);
            ((j) this).b = n.a(parcel, "");
            this.f = n.a(parcel, 0);
            this.g = n.a(parcel, 0L);
            this.h = n.a(parcel, 0);
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof j) {
                return TextUtils.equals(((j) this).a, ((j) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            String str = ((j) this).a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
    }

    public b(@NonNull String str, @Nullable String str2) {
        this.d = str;
        this.e = str2;
    }

    @NonNull
    private static List<a> a(@NonNull a aVar) {
        ArrayList arrayList = new ArrayList();
        a aVar2 = new a("all", 0);
        if (aVar2.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar2);
        a aVar3 = new a("all", aVar.b);
        if (aVar3.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar3);
        a aVar4 = new a(aVar.a, 0);
        if (aVar4.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar4);
        arrayList.add(0, aVar);
        return arrayList;
    }

    @NonNull
    private Map<a, C0023b> a() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.d)) {
            map.put(new a("all", 0), new C0023b(this.d, "", 0));
        }
        if (!TextUtils.isEmpty(this.e)) {
            map.put(new a("ru", 0), new C0023b(this.e, "", 0));
        }
        return map;
    }

    @Nullable
    private static C0023b a(Map<a, C0023b> map, a aVar) {
        if (!k.a(map) && aVar != null) {
            Iterator<a> it = a(aVar).iterator();
            while (it.hasNext()) {
                C0023b c0023b = map.get(it.next());
                if (a(c0023b)) {
                    return c0023b;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034 */
    @Nullable
    private C0023b a(a aVar, boolean z) {
        boolean z2;
        C0023b c0023bA = a(this.f, aVar);
        if (a(c0023bA)) {
            z2 = true;
        } else {
            c0023bA = b(this.g, aVar);
            if (a(c0023bA)) {
                z2 = true;
            } else {
                c0023bA = a(this.i, aVar);
                if (a(c0023bA)) {
                    z2 = true;
                } else {
                    c0023bA = b(this.j, aVar);
                    if (a(c0023bA)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("getBestHost ");
        sb.append(z2 ? "success" : "fail");
        sb.append(z ? " after reset" : "");
        sb.append(", countryKey=");
        sb.append(aVar);
        sb.append(", currentHost=");
        sb.append(this.b);
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBanHost", sb.toString());
        if (a(c0023bA)) {
            return c0023bA;
        }
        return null;
    }

    private void a(Map<a, C0023b> map, Map<a, List<C0023b>> map2, String str, int i) {
        C0023b value;
        C0023b c0023b;
        synchronized (this) {
            if (!k.a(this.f) && !k.a(map)) {
                for (Map.Entry<a, C0023b> entry : this.f.entrySet()) {
                    a key = entry.getKey();
                    if (key != null && (value = entry.getValue()) != null && (c0023b = map.get(key)) != null && value.equals(c0023b)) {
                        value.a(c0023b.b());
                    }
                }
            }
            if (!k.a(this.g) && !k.a(map2)) {
                for (Map.Entry<a, List<C0023b>> entry2 : this.g.entrySet()) {
                    a key2 = entry2.getKey();
                    if (key2 != null) {
                        List<C0023b> value2 = entry2.getValue();
                        if (!k.a(value2)) {
                            List<C0023b> list = map2.get(key2);
                            if (!k.a(list)) {
                                for (C0023b c0023b2 : value2) {
                                    if (c0023b2 != null) {
                                        for (C0023b c0023b3 : list) {
                                            if (c0023b2.equals(c0023b3)) {
                                                c0023b2.a(c0023b3.b());
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C0023b c0023b4 = this.b;
            if (c0023b4 != null) {
                if (c0023b4.d() != 1) {
                    if (this.b.d() == 2) {
                        List<C0023b> list2 = this.g.get(new a(str, i));
                        if (!k.a(list2)) {
                            for (C0023b c0023b5 : list2) {
                                if (this.b.equals(c0023b5)) {
                                    this.b.a(c0023b5.b());
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    C0023b c0023b6 = this.f.get(new a(str, i));
                    if (this.b.equals(c0023b6)) {
                        this.b.a(c0023b6.b());
                    }
                }
            }
        }
    }

    private static boolean a(C0023b c0023b) {
        return c0023b != null && c0023b.d;
    }

    @Nullable
    private C0023b b(Map<a, List<C0023b>> map, a aVar) {
        if (!k.a(map) && aVar != null) {
            Iterator<a> it = a(aVar).iterator();
            while (it.hasNext()) {
                C0023b c0023b = (C0023b) k.a(k.a(map.get(it.next()), new Comparable<C0023b>() { // from class: sg.bigo.ads.controller.a.a.b.1
                    @Override // java.lang.Comparable
                    public final /* bridge */ /* synthetic */ int compareTo(C0023b c0023b2) {
                        C0023b c0023b3 = c0023b2;
                        return (c0023b3 == null || !c0023b3.d) ? 0 : 1;
                    }
                }));
                if (a(c0023b)) {
                    return c0023b;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0081 */
    public final Pair<String, Integer> a(sg.bigo.ads.api.a.h hVar) {
        synchronized (this) {
            if (k.a(this.f)) {
                return null;
            }
            if (hVar == null) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<a, C0023b>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                C0023b value = it.next().getValue();
                if (!value.d) {
                    if (value.f % hVar.y() == 0) {
                        C0023b.c(value);
                        if (value.g != 0 && Math.round(Math.abs(jCurrentTimeMillis - value.g) / 8.64E7f) <= hVar.A()) {
                            value = null;
                        }
                    } else if (Math.round(Math.abs(jCurrentTimeMillis - value.g) / 60000.0f) <= hVar.z()) {
                        value = null;
                    }
                    if (value != null) {
                        value.g = jCurrentTimeMillis;
                        C0023b.e(value);
                        return new Pair<>(value.a(), Integer.valueOf(value.f));
                    }
                }
            }
            return null;
        }
    }

    @NonNull
    public final sg.bigo.ads.controller.a.e a(String str, int i) {
        boolean z;
        synchronized (this) {
            C0023b c0023b = this.b;
            if (c0023b != null && this.c < this.h) {
                return new sg.bigo.ads.controller.a.e(c0023b, false, false);
            }
            a aVar = new a(str, i);
            C0023b c0023bA = a(aVar, false);
            if (a(c0023bA)) {
                z = false;
            } else {
                Map<a, C0023b> map = this.f;
                if (map != null) {
                    Iterator<Map.Entry<a, C0023b>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        C0023b value = it.next().getValue();
                        if (value != null) {
                            value.d = true;
                        }
                    }
                }
                Map<a, List<C0023b>> map2 = this.g;
                if (map2 != null) {
                    Iterator<Map.Entry<a, List<C0023b>>> it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        List<C0023b> value2 = it2.next().getValue();
                        if (!k.a(value2)) {
                            Iterator<C0023b> it3 = value2.iterator();
                            while (it3.hasNext()) {
                                it3.next().d = true;
                            }
                        }
                    }
                }
                Map<a, List<C0023b>> map3 = this.j;
                if (map3 != null) {
                    Iterator<Map.Entry<a, List<C0023b>>> it4 = map3.entrySet().iterator();
                    while (it4.hasNext()) {
                        List<C0023b> value3 = it4.next().getValue();
                        if (!k.a(value3)) {
                            Iterator<C0023b> it5 = value3.iterator();
                            while (it5.hasNext()) {
                                it5.next().d = true;
                            }
                        }
                    }
                }
                Map<a, C0023b> map4 = this.i;
                if (map4 != null) {
                    Iterator<Map.Entry<a, C0023b>> it6 = map4.entrySet().iterator();
                    while (it6.hasNext()) {
                        C0023b value4 = it6.next().getValue();
                        if (value4 != null) {
                            value4.d = true;
                        }
                    }
                }
                this.a = this.b;
                this.b = null;
                this.c = 0;
                c0023bA = a(aVar, true);
                z = true;
            }
            if (a(c0023bA)) {
                c0023bA.d = false;
                this.a = this.b;
                this.b = new C0023b(c0023bA.a(), c0023bA.b(), c0023bA.d());
                this.c = 0;
            }
            if (this.b == null) {
                this.b = new C0023b(this.d, "", 0);
            }
            return new sg.bigo.ads.controller.a.e(this.b, z, true);
        }
    }

    @CallSuper
    public void a(@NonNull Parcel parcel) {
        synchronized (this) {
            n.a(parcel, this.f);
            n.b(parcel, this.g);
            parcel.writeInt(this.h);
            n.a(parcel, this.i);
            n.b(parcel, this.j);
            n.a(parcel, this.a);
            n.a(parcel, this.b);
            parcel.writeInt(this.c);
        }
    }

    public void a(@NonNull JSONObject jSONObject, boolean z, String str, int i) {
        synchronized (this) {
            HashMap map = new HashMap();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("country_hosts");
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("host", "");
                        if (sg.bigo.ads.controller.a.d.a(strOptString)) {
                            map.put(new a(jSONObjectOptJSONObject.optString("country", "all"), jSONObjectOptJSONObject.optInt("app_flag", 0)), new C0023b(strOptString, jSONObjectOptJSONObject.optString("domain_front", ""), 1));
                        }
                    }
                }
            }
            HashMap map2 = new HashMap();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("backup_hosts");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                    if (jSONObjectOptJSONObject2 != null) {
                        a aVar = new a(jSONObjectOptJSONObject2.optString("country", "all"), jSONObjectOptJSONObject2.optInt("app_flag", 0));
                        List<C0023b> arrayList = map2.get(aVar);
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            map2.put(aVar, arrayList);
                        }
                        String strOptString2 = jSONObjectOptJSONObject2.optString("domain_front", "");
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("hosts");
                        if (jSONArrayOptJSONArray3 != null) {
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                                String strOptString3 = jSONArrayOptJSONArray3.optString(i4, "");
                                if (sg.bigo.ads.controller.a.d.a(strOptString3)) {
                                    C0023b c0023b = new C0023b(strOptString3, strOptString2, 2);
                                    if (!arrayList.contains(c0023b)) {
                                        arrayList.add(c0023b);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (z) {
                a(map, map2, str, i);
            } else {
                int iOptInt = jSONObject.optInt("threshold", 3);
                this.f = map;
                this.g = map2;
                this.h = iOptInt;
                this.j = new HashMap();
                this.i = a();
                this.a = this.b;
                this.b = null;
                this.c = 0;
            }
        }
    }

    public final boolean a(String str, String str2) {
        synchronized (this) {
            if (!sg.bigo.ads.controller.a.d.a(str2)) {
                return false;
            }
            a aVar = new a(str, 0);
            if (this.j == null) {
                this.j = new HashMap();
            }
            List<C0023b> arrayList = this.j.get(aVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.j.put(aVar, arrayList);
            }
            C0023b c0023b = new C0023b(str2, "", 3);
            if (arrayList.contains(c0023b)) {
                return false;
            }
            arrayList.add(c0023b);
            return true;
        }
    }

    public final boolean a(String str, String str2, int i, sg.bigo.ads.api.a.h hVar, boolean z) {
        Map<a, C0023b> map;
        Map<a, List<C0023b>> map2;
        boolean z2;
        synchronized (this) {
            if (!TextUtils.isEmpty(str) && (map = this.f) != null && hVar != null) {
                C0023b c0023b = null;
                Iterator<Map.Entry<a, C0023b>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    C0023b value = it.next().getValue();
                    if (!TextUtils.equals(value.a(), str)) {
                        z2 = false;
                    } else {
                        if (z) {
                            C0023b.c(value);
                            C0023b.f(value);
                            break;
                        }
                        C0023b.g(value);
                        z2 = true;
                    }
                    if (z2 && value.h != 0 && value.h % hVar.y() == 0) {
                        c0023b = value;
                        break;
                    }
                }
                if (c0023b == null) {
                    return false;
                }
                C0023b.c(c0023b);
                C0023b.f(c0023b);
                C0023b c0023bA = a(this.f, new a(str2, i));
                if (c0023bA != null) {
                    c0023b = c0023bA;
                }
                C0023b c0023b2 = this.b;
                if (c0023b2 != null) {
                    synchronized (this) {
                        ArrayList arrayList = new ArrayList();
                        int iD = c0023b2.d();
                        if (iD == 0) {
                            Map<a, C0023b> map3 = this.i;
                            if (map3 != null) {
                                for (C0023b c0023b3 : map3.values()) {
                                    if (c0023b3 != null && TextUtils.equals(c0023b3.a(), c0023b2.a())) {
                                        arrayList.add(c0023b3);
                                    }
                                }
                            }
                        } else if (iD == 1) {
                            Map<a, C0023b> map4 = this.f;
                            if (map4 != null) {
                                for (C0023b c0023b4 : map4.values()) {
                                    if (c0023b4 != null && TextUtils.equals(c0023b4.a(), c0023b2.a())) {
                                        arrayList.add(c0023b4);
                                    }
                                }
                            }
                        } else if (iD == 2) {
                            Map<a, List<C0023b>> map5 = this.g;
                            if (map5 != null) {
                                Iterator<List<C0023b>> it2 = map5.values().iterator();
                                while (it2.hasNext()) {
                                    for (C0023b c0023b5 : it2.next()) {
                                        if (c0023b5 != null && TextUtils.equals(c0023b5.a(), c0023b2.a())) {
                                            arrayList.add(c0023b5);
                                        }
                                    }
                                }
                            }
                        } else if (iD == 3 && (map2 = this.j) != null) {
                            Iterator<List<C0023b>> it3 = map2.values().iterator();
                            while (it3.hasNext()) {
                                for (C0023b c0023b6 : it3.next()) {
                                    if (c0023b6 != null && TextUtils.equals(c0023b6.a(), c0023b2.a())) {
                                        arrayList.add(c0023b6);
                                    }
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                ((C0023b) it4.next()).d = true;
                            }
                        }
                    }
                }
                this.a = this.b;
                this.b = c0023b;
                this.c = 0;
                return true;
            }
            return false;
        }
    }

    @CallSuper
    public void b(@NonNull Parcel parcel) {
        synchronized (this) {
            this.f = n.a(parcel, a.c, C0023b.e);
            this.g = n.b(parcel, a.c, C0023b.e);
            this.h = n.a(parcel, 3);
            Map mapA = n.a(parcel, a.c, C0023b.e);
            this.j = n.b(parcel, a.c, C0023b.e);
            this.a = (C0023b) n.b(parcel, C0023b.e);
            this.b = (C0023b) n.b(parcel, C0023b.e);
            this.c = n.a(parcel, 0);
            this.i = a();
            HashSet hashSet = new HashSet();
            for (C0023b c0023b : this.i.values()) {
                hashSet.add(c0023b.a());
                if (!k.a(mapA)) {
                    for (C0023b c0023b2 : mapA.values()) {
                        if (TextUtils.equals(c0023b.a(), c0023b2.a())) {
                            c0023b.d = c0023b2.d;
                        }
                    }
                }
            }
            C0023b c0023b3 = this.b;
            if (c0023b3 != null && c0023b3.d() == 0 && !hashSet.contains(this.b.a())) {
                this.a = this.b;
                this.b = null;
                this.c = 0;
            }
        }
    }

    @NonNull
    public String toString() {
        return super.toString();
    }
}
