package d2;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.GraphRequest;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.j0;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import o1.t;
import o1.y;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: ExceptionAnalyzer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {
    public static final b a = new b();
    public static boolean b;

    public static final void b() {
        b = true;
        if (t.p()) {
            a.e();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static final boolean d() {
        return false;
    }

    public static final void c(Throwable th) {
        if (!b || d() || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        p.f(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            FeatureManager featureManager = FeatureManager.a;
            String className = stackTraceElement.getClassName();
            p.f(className, "it.className");
            FeatureManager.Feature featureD = FeatureManager.d(className);
            if (featureD != FeatureManager.Feature.Unknown) {
                FeatureManager.c(featureD);
                hashSet.add(featureD.toString());
            }
        }
        if (t.p() && (!hashSet.isEmpty())) {
            InstrumentData.a aVar = InstrumentData.a.a;
            InstrumentData.a.c(new JSONArray((Collection) hashSet)).g();
        }
    }

    public static final void f(InstrumentData instrumentData, z zVar) {
        p.g(instrumentData, "$instrumentData");
        p.g(zVar, "response");
        try {
            if (zVar.b() == null) {
                JSONObject jSONObjectD = zVar.d();
                if (p.b(jSONObjectD == null ? null : Boolean.valueOf(jSONObjectD.getBoolean("success")), Boolean.TRUE)) {
                    instrumentData.a();
                }
            }
        } catch (JSONException unused) {
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void e() {
        if (j0.U()) {
            return;
        }
        File[] fileArrN = j.n();
        ArrayList arrayList = new ArrayList();
        int length = fileArrN.length;
        int i = 0;
        while (i < length) {
            File file = fileArrN[i];
            i++;
            final InstrumentData instrumentDataD = InstrumentData.a.d(file);
            if (instrumentDataD.f()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", instrumentDataD.toString());
                    GraphRequest.c cVar = GraphRequest.n;
                    v vVar = v.a;
                    String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{t.m()}, 1));
                    p.f(str, "java.lang.String.format(format, *args)");
                    arrayList.add(cVar.A(null, str, jSONObject, new GraphRequest.b() { // from class: d2.a
                        public final void a(z zVar) {
                            b.f(instrumentDataD, zVar);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new y(arrayList).j();
    }
}
