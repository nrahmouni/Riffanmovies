package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.n;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.controller.a.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e extends g implements sg.bigo.ads.common.f {
    public static final long a = r.d.a(1);
    public static final long b = r.b.a(30);
    private long g;
    private long h;
    private List<a> f = c();
    private long d = a;
    private long e = b;

    private static List<a> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("google", "https://drive.google.com/uc?export=download&id=1ms4F7Cn_aInE9oFMMaZEiwMIuMKt1DZc", true));
        return arrayList;
    }

    @Override // sg.bigo.ads.controller.a.a.g
    @Nullable
    public final k a(String str) {
        synchronized (this) {
            if (sg.bigo.ads.common.utils.k.a(this.f)) {
                return null;
            }
            a aVarA = g.a((List<a>) sg.bigo.ads.common.utils.k.a(this.f, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.e.1
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
                    a aVar2 = aVar;
                    return (aVar2 == null || !aVar2.d || ((k) aVar2).b) ? 0 : 1;
                }
            }));
            if (aVarA != null) {
                return aVarA;
            }
            a aVarA2 = g.a((List<a>) sg.bigo.ads.common.utils.k.a(this.f, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.e.2
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
                    a aVar2 = aVar;
                    return (aVar2 != null && aVar2.d && ((k) aVar2).b) ? 1 : 0;
                }
            }));
            if (aVarA2 != null) {
                return aVarA2;
            }
            return null;
        }
    }

    public final void a(@NonNull Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.d);
            parcel.writeLong(this.e);
            n.a(parcel, this.f);
            parcel.writeLong(this.g);
            parcel.writeLong(this.h);
        }
    }

    public final void a(@NonNull JSONObject jSONObject) {
        synchronized (this) {
            long jOptLong = jSONObject.optLong("suc_interval", a / 1000) * 1000;
            long j = g.c;
            long jMax = Math.max(jOptLong, j);
            long jMax2 = Math.max(jSONObject.optLong("fail_interval", b / 1000) * 1000, j);
            List<a> listC = c();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject.optString("name", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString("url", "");
                    if (URLUtil.isNetworkUrl(strOptString2)) {
                        listC.add(new a(strOptString, strOptString2, false));
                    }
                }
            }
            this.d = jMax;
            this.e = jMax2;
            this.f = listC;
        }
    }

    @Override // sg.bigo.ads.controller.a.a.g
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            this.h = System.currentTimeMillis();
        }
    }

    public final boolean a() {
        long j = this.g;
        long j2 = this.h;
        if (j == j2) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > j2) {
            return Math.abs(jCurrentTimeMillis - this.g) > this.e;
        }
        return Math.abs(jCurrentTimeMillis - this.h) > this.d;
    }

    public final void b() {
        this.g = System.currentTimeMillis();
        synchronized (this) {
            if (sg.bigo.ads.common.utils.k.a(this.f)) {
                return;
            }
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().d = true;
            }
        }
    }

    public final void b(@NonNull Parcel parcel) {
        synchronized (this) {
            this.d = n.a(parcel, a);
            this.e = n.a(parcel, b);
            List<a> listA = n.a(parcel, a.c);
            this.f = listA;
            if (sg.bigo.ads.common.utils.k.a(listA)) {
                this.f = c();
            }
            this.g = n.a(parcel, 0L);
            this.h = n.a(parcel, 0L);
        }
    }
}
