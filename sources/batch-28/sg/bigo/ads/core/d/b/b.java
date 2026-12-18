package sg.bigo.ads.core.d.b;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.g;
import sg.bigo.ads.common.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public final sg.bigo.ads.core.d.a.a a;
    public sg.bigo.ads.core.d.c.a.b b = null;

    @NonNull
    public final c c;
    public final g d;
    public final Context e;
    private final j f;

    public b(Context context, sg.bigo.ads.core.d.a.a aVar, j jVar, g gVar) {
        this.e = context;
        this.c = new c(aVar);
        this.a = aVar;
        this.f = jVar;
        this.d = gVar;
    }

    public static /* synthetic */ void a(b bVar) {
        if (bVar.c.b() >= bVar.a.a) {
            bVar.a();
        } else {
            bVar.b();
        }
    }

    public static a b(String str, Map<String, String> map) {
        return new a(str, map);
    }

    public final void a() {
        sg.bigo.ads.core.d.c.a.a(this.b);
        this.b = null;
        final List<sg.bigo.ads.common.g.b.b> listA = this.c.a();
        if (listA.isEmpty()) {
            sg.bigo.ads.common.t.a.b("Stats", "sendGeneralStats but event list is empty!!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (sg.bigo.ads.common.g.b.b bVar : listA) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event_id", bVar.b);
                jSONObject.put("event_info", bVar.c);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException unused) {
        }
        HashMap map = new HashMap();
        map.put("sdk_events", jSONArray);
        this.f.a(map, new j.a() { // from class: sg.bigo.ads.core.d.b.b.3
            public final void a() {
                sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        b.this.c.a(listA, true);
                        b.this.c.d();
                        b.this.b();
                    }
                });
            }

            public final void a(int i, int i2, String str) {
                sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        b.this.c.a(listA, false);
                        b.this.b();
                    }
                });
            }
        });
    }

    public final void a(@NonNull final String str, @NonNull final Map<String, String> map) {
        sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.core.d.a.a.a aVar = (sg.bigo.ads.core.d.a.a.a) b.this.a.c.get(str);
                boolean z = aVar == null ? true : aVar.c;
                sg.bigo.ads.core.d.a.a.a aVar2 = (sg.bigo.ads.core.d.a.a.a) b.this.a.c.get(str);
                long jCurrentTimeMillis = ((long) (aVar2 == null ? 3600000 : aVar2.d)) + System.currentTimeMillis();
                a aVarB = b.b(str, map);
                b bVar = b.this;
                bVar.c.a(aVarB.a(bVar.d, jCurrentTimeMillis));
                if (z) {
                    sg.bigo.ads.common.t.a.a(0, 3, "Stats", "SendDefer -> eventId=" + str + ", events=" + map);
                    b.a(b.this);
                    return;
                }
                sg.bigo.ads.common.t.a.a(0, 3, "Stats", "SendImmediately -> eventId=" + str + ", events=" + map);
                b.this.a();
            }
        });
    }

    public final void b() {
        if (this.b != null) {
            return;
        }
        if (this.c.c()) {
            sg.bigo.ads.common.t.a.a(0, 3, "Stats", "no events waitting for sending");
        } else {
            this.b = sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (sg.bigo.ads.common.aa.c.b(b.this.e)) {
                        b.this.a();
                        return;
                    }
                    b bVar = b.this;
                    bVar.b = null;
                    bVar.b();
                }
            }, this.a.b);
        }
    }
}
