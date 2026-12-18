package sg.bigo.ads.core.e;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.u.a.e;
import sg.bigo.ads.common.u.b.c;
import sg.bigo.ads.common.u.g;
import sg.bigo.ads.common.u.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {

    public interface a {
        void a();

        boolean a(int i);

        void b();
    }

    private static void a(int i, String str, @NonNull sg.bigo.ads.common.u.a aVar, String str2, boolean z, int i2, int i3, Map<String, String> map) {
        b(i, str, "start", aVar, str2, z, i2, i3, map, 0, HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public static void a(Context context, int i, String str, @NonNull sg.bigo.ads.common.u.a aVar, String str2, int i2, Map<String, String> map, a aVar2) {
        a(context, i, str, aVar, str2, i2, false, 0, map, aVar2);
    }

    public static void a(Context context, final int i, final String str, @NonNull final sg.bigo.ads.common.u.a aVar, final String str2, final int i2, final boolean z, final int i3, final Map<String, String> map, final a aVar2) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "track url = " + aVar.a());
        if (i.a.n().a(9) && URLUtil.isHttpUrl(aVar.a())) {
            b(i, str, "failure", aVar, str2, z, i3, i2, map, 901, "Invalid http url");
            return;
        }
        a(i, str, aVar, str2, z, i3, i2, map);
        sg.bigo.ads.common.u.b.a aVar3 = new sg.bigo.ads.common.u.b.a(aVar, context);
        ((c) aVar3).k = e.g();
        g.a(aVar3, new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.a>() { // from class: sg.bigo.ads.core.e.b.1

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private final List<Integer> f29k = new ArrayList();
            private int l = -1;
            private boolean m = false;

            private boolean a(@NonNull sg.bigo.ads.common.u.b.a aVar4) {
                Iterator<Integer> it = this.f29k.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    a aVar5 = aVar2;
                    if ((aVar5 != null && aVar5.a(iIntValue)) || super.a(aVar4, iIntValue)) {
                        this.l = iIntValue;
                        this.m = true;
                        return true;
                    }
                }
                return false;
            }

            public final /* bridge */ /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar4) {
                return aVar4;
            }

            public final /* synthetic */ void a(@NonNull c cVar, @Nullable String str3, int i4) {
                super.a((sg.bigo.ads.common.u.b.a) cVar, str3, i4);
                this.f29k.add(Integer.valueOf(i4));
            }

            public final /* synthetic */ void a(@NonNull c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
                sg.bigo.ads.common.u.c.a aVar4 = (sg.bigo.ads.common.u.c.a) cVar2;
                a aVar5 = aVar2;
                if (aVar5 != null) {
                    aVar5.b();
                }
                b.b(i, str, "success", aVar, str2, z, i3, i2, map, aVar4.a, "success");
            }

            public final /* synthetic */ void a(@NonNull c cVar, @NonNull h hVar) {
                int i4;
                String str3;
                sg.bigo.ads.common.u.a aVar4;
                String str4;
                boolean z2;
                int i5;
                int i6;
                Map map2;
                int i7;
                String str5;
                String message;
                sg.bigo.ads.common.u.b.a aVar5 = (sg.bigo.ads.common.u.b.a) cVar;
                if (this.m || a(aVar5)) {
                    a aVar6 = aVar2;
                    if (aVar6 != null) {
                        aVar6.b();
                    }
                    i4 = i;
                    str3 = str;
                    aVar4 = aVar;
                    str4 = str2;
                    z2 = z;
                    i5 = i3;
                    i6 = i2;
                    map2 = map;
                    i7 = this.l;
                    str5 = "success";
                    message = "Something wrong occurs when handling the request, but it is still successful";
                } else {
                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "track onError e=" + hVar.getMessage());
                    a aVar7 = aVar2;
                    if (aVar7 != null) {
                        aVar7.a();
                    }
                    i4 = i;
                    str3 = str;
                    aVar4 = aVar;
                    str4 = str2;
                    z2 = z;
                    i5 = i3;
                    i6 = i2;
                    map2 = map;
                    i7 = hVar.a;
                    message = hVar.getMessage();
                    str5 = "failure";
                }
                b.b(i4, str3, str5, aVar4, str4, z2, i5, i6, map2, i7, message);
            }

            public final /* synthetic */ boolean a(@NonNull c cVar, int i4) {
                this.f29k.add(Integer.valueOf(i4));
                return a((sg.bigo.ads.common.u.b.a) cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i, String str, String str2, @NonNull sg.bigo.ads.common.u.a aVar, String str3, boolean z, int i2, int i3, Map<String, String> map, int i4, String str4) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        HashMap map2 = new HashMap(map);
        map2.put("action", str);
        map2.put("track_url", aVar.a());
        map2.put("domain_front", aVar.e() ? aVar.d() : HttpUrl.FRAGMENT_ENCODE_SET);
        map2.put("track_name", str3);
        map2.put("states", str2);
        map2.put("src", z ? "1" : "0");
        map2.put("res_code", String.valueOf(i4));
        if (str4 == null) {
            str4 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        map2.put("res_msg", str4);
        map2.put("retry", String.valueOf(i2));
        map2.put("out_ad", String.valueOf(i3));
        map2.put("replace", String.valueOf(i));
        str.hashCode();
        switch (str) {
            case "va_cpn_cli":
            case "va_cli":
            case "click_track":
                sg.bigo.ads.core.d.b.b(map2);
                break;
            case "va_cpn_imp":
            case "impl_track":
            case "va_show":
                sg.bigo.ads.core.d.b.a(map2);
                break;
            default:
                sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "reportTrack dont report action =".concat(str));
                break;
        }
    }
}
