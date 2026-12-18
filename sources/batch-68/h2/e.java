package h2;

import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.j0;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import d2.j;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import jh.w;
import kotlin.text.Regex;
import o1.t;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: ErrorReportHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {
    public static final e a = new e();

    public static final boolean f(File file, String str) {
        p.f(str, RewardPlus.NAME);
        v vVar = v.a;
        String str2 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        p.f(str2, "java.lang.String.format(format, *args)");
        return new Regex(str2).matches(str);
    }

    public static final void g(String str) {
        try {
            new a(str).e();
        } catch (Exception unused) {
        }
    }

    public static final int i(a aVar, a aVar2) {
        p.f(aVar2, "o2");
        return aVar.b(aVar2);
    }

    public static final void j(ArrayList arrayList, z zVar) {
        p.g(arrayList, "$validReports");
        p.g(zVar, "response");
        try {
            if (zVar.b() == null) {
                JSONObject jSONObjectD = zVar.d();
                if (p.b(jSONObjectD == null ? null : Boolean.valueOf(jSONObjectD.getBoolean("success")), Boolean.TRUE)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).a();
                    }
                }
            }
        } catch (JSONException unused) {
        }
    }

    public static final void d() {
        if (t.p()) {
            h();
        }
    }

    public static final File[] e() {
        File fileF = j.f();
        if (fileF == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileF.listFiles(new FilenameFilter() { // from class: h2.d
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return e.f(file, str);
            }
        });
        p.f(fileArrListFiles, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
        return fileArrListFiles;
    }

    public static final void h() {
        if (j0.U()) {
            return;
        }
        File[] fileArrE = e();
        final ArrayList arrayList = new ArrayList();
        int length = fileArrE.length;
        int i = 0;
        while (i < length) {
            File file = fileArrE[i];
            i++;
            a aVar = new a(file);
            if (aVar.d()) {
                arrayList.add(aVar);
            }
        }
        w.v(arrayList, new Comparator() { // from class: h2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.i((a) obj, (a) obj2);
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < arrayList.size() && i3 < 1000; i3++) {
            jSONArray.put(arrayList.get(i3));
        }
        j jVar = j.a;
        j.s("error_reports", jSONArray, new GraphRequest.b() { // from class: h2.c
            public final void a(z zVar) {
                e.j(arrayList, zVar);
            }
        });
    }
}
