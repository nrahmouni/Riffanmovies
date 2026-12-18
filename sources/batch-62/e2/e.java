package e2;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import ci.i;
import com.facebook.GraphRequest;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.j0;
import d2.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import jh.b0;
import jh.g0;
import o1.t;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: ANRHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {
    public static final e a = new e();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static final synchronized void c() {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            if (b.getAndSet(true)) {
                return;
            }
            if (t.p()) {
                d();
            }
            b.d();
            return;
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return;
        }
        throw th;
    }

    @VisibleForTesting
    public static final void d() {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            if (j0.U()) {
                return;
            }
            File[] fileArrL = j.l();
            ArrayList arrayList = new ArrayList(fileArrL.length);
            for (File file : fileArrL) {
                arrayList.add(InstrumentData.a.d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((InstrumentData) obj).f()) {
                    arrayList2.add(obj);
                }
            }
            final List listV0 = b0.v0(arrayList2, new Comparator() { // from class: e2.c
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return e.e((InstrumentData) obj2, (InstrumentData) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = i.k(0, Math.min(listV0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listV0.get(((g0) it).nextInt()));
            }
            j jVar = j.a;
            j.s("anr_reports", jSONArray, new GraphRequest.b() { // from class: e2.d
                public final void a(z zVar) {
                    e.f(listV0, zVar);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final int e(InstrumentData instrumentData, InstrumentData instrumentData2) {
        if (g2.a.d(e.class)) {
            return 0;
        }
        try {
            p.f(instrumentData2, "o2");
            return instrumentData.b(instrumentData2);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return 0;
        }
    }

    public static final void f(List list, z zVar) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            p.g(list, "$validReports");
            p.g(zVar, "response");
            try {
                if (zVar.b() == null) {
                    JSONObject jSONObjectD = zVar.d();
                    if (p.b(jSONObjectD == null ? null : Boolean.valueOf(jSONObjectD.getBoolean("success")), Boolean.TRUE)) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InstrumentData) it.next()).a();
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }
}
