package com.facebook.appevents.ml;

import a2.e;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.j0;
import fi.b0;
import fi.y;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jh.g0;
import jh.s;
import kotlin.NoWhenBranchMatchedException;
import o1.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w1.j;
import wh.i;
import wh.p;
import x1.c;
import x1.d;
import x1.f;
import x1.g;

/* JADX INFO: compiled from: ModelManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class ModelManager {
    public static final ModelManager a = new ModelManager();
    public static final Map<String, a> b = new ConcurrentHashMap();
    public static final List<String> c = s.k(new String[]{"other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout"});
    public static final List<String> d = s.k(new String[]{"none", "address", "health"});

    /* JADX INFO: compiled from: ModelManager.kt */
    public enum Task {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        /* JADX INFO: compiled from: ModelManager.kt */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Task.valuesCustom().length];
                iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Task[] valuesCustom() {
            Task[] taskArrValuesCustom = values();
            return (Task[]) Arrays.copyOf(taskArrValuesCustom, taskArrValuesCustom.length);
        }

        public final String toKey() {
            int i = a.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return "integrity_detect";
            }
            if (i == 2) {
                return "app_event_pred";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final String toUseCase() {
            int i = a.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: ModelManager.kt */
    public static final class a {
        public static final C0019a i = new C0019a(null);
        public String a;
        public String b;
        public String c;
        public int d;
        public float[] e;
        public File f;
        public x1.b g;
        public Runnable h;

        /* JADX INFO: renamed from: com.facebook.appevents.ml.ModelManager$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelManager.kt */
        public static final class C0019a {
            public C0019a() {
            }

            public /* synthetic */ C0019a(i iVar) {
                this();
            }

            public final a c(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String string = jSONObject.getString("use_case");
                    String string2 = jSONObject.getString("asset_uri");
                    String strOptString = jSONObject.optString("rules_uri", null);
                    int i = jSONObject.getInt("version_id");
                    float[] fArrD = ModelManager.d(ModelManager.a, jSONObject.getJSONArray("thresholds"));
                    p.f(string, "useCase");
                    p.f(string2, "assetUri");
                    return new a(string, string2, strOptString, i, fArrD);
                } catch (Exception unused) {
                    return null;
                }
            }

            public static final void g(List list, File file) {
                p.g(list, "$slaves");
                p.g(file, "file");
                x1.b bVarA = x1.b.m.a(file);
                if (bVarA != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a aVar = (a) it.next();
                        a.i.e(aVar.e(), aVar.g() + '_' + aVar.h() + "_rule", new g(aVar, bVarA));
                    }
                }
            }

            public static final void h(a aVar, x1.b bVar, File file) {
                p.g(aVar, "$slave");
                p.g(file, "file");
                aVar.i(bVar);
                aVar.k(file);
                Runnable runnable = aVar.h;
                if (runnable == null) {
                    return;
                }
                runnable.run();
            }

            public final void e(String str, String str2, j.a aVar) {
                File file = new File(x1.i.a(), str2);
                if (str == null || file.exists()) {
                    aVar.a(file);
                } else {
                    new j(str, file, aVar).execute(new String[0]);
                }
            }

            public final void f(a aVar, List<a> list) {
                p.g(aVar, "master");
                p.g(list, "slaves");
                d(aVar.g(), aVar.h());
                e(aVar.b(), aVar.g() + '_' + aVar.h(), new f(list));
            }

            public final void d(String str, int i) {
                File[] fileArrListFiles;
                boolean z;
                File fileA = x1.i.a();
                if (fileA != null && (fileArrListFiles = fileA.listFiles()) != null) {
                    if (fileArrListFiles.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        String str2 = str + '_' + i;
                        int length = fileArrListFiles.length;
                        int i2 = 0;
                        while (i2 < length) {
                            File file = fileArrListFiles[i2];
                            i2++;
                            String name = file.getName();
                            p.f(name, "name");
                            if (y.O(name, str, false, 2, null) && !y.O(name, str2, false, 2, null)) {
                                file.delete();
                            }
                        }
                    }
                }
            }
        }

        public a(String str, String str2, String str3, int i2, float[] fArr) {
            p.g(str, "useCase");
            p.g(str2, "assetUri");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = i2;
            this.e = fArr;
        }

        public final String b() {
            return this.b;
        }

        public final x1.b c() {
            return this.g;
        }

        public final File d() {
            return this.f;
        }

        public final String e() {
            return this.c;
        }

        public final float[] f() {
            return this.e;
        }

        public final String g() {
            return this.a;
        }

        public final int h() {
            return this.d;
        }

        public final void i(x1.b bVar) {
            this.g = bVar;
        }

        public final a j(Runnable runnable) {
            this.h = runnable;
            return this;
        }

        public final void k(File file) {
            this.f = file;
        }
    }

    /* JADX INFO: compiled from: ModelManager.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Task.valuesCustom().length];
            iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ float[] d(ModelManager modelManager, JSONArray jSONArray) {
        if (g2.a.d(ModelManager.class)) {
            return null;
        }
        try {
            return modelManager.o(jSONArray);
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
            return null;
        }
    }

    public static final void f() {
        if (g2.a.d(ModelManager.class)) {
            return;
        }
        try {
            j0 j0Var = j0.a;
            j0.w0(new c());
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
        }
    }

    public static final void g() {
        JSONObject jSONObject;
        if (g2.a.d(ModelManager.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            if (string == null) {
                jSONObject = new JSONObject();
            } else {
                if (string.length() == 0) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(string);
                }
            }
            long j = sharedPreferences.getLong("model_request_timestamp", 0L);
            FeatureManager featureManager = FeatureManager.a;
            if (!FeatureManager.g(FeatureManager.Feature.ModelRequest) || jSONObject.length() == 0 || !a.n(j)) {
                jSONObject = a.k();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            }
            ModelManager modelManager = a;
            modelManager.e(jSONObject);
            modelManager.h();
        } catch (Exception unused) {
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
        }
    }

    public static final void i() {
        if (g2.a.d(ModelManager.class)) {
            return;
        }
        try {
            e.b();
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
        }
    }

    public static final void j() {
        if (g2.a.d(ModelManager.class)) {
            return;
        }
        try {
            v1.a.a();
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
        }
    }

    public static final File l(Task task) {
        if (g2.a.d(ModelManager.class)) {
            return null;
        }
        try {
            p.g(task, "task");
            a aVar = b.get(task.toUseCase());
            if (aVar == null) {
                return null;
            }
            return aVar.d();
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
            return null;
        }
    }

    public static final String[] q(Task task, float[][] fArr, String[] strArr) {
        if (g2.a.d(ModelManager.class)) {
            return null;
        }
        try {
            p.g(task, "task");
            p.g(fArr, "denses");
            p.g(strArr, "texts");
            a aVar = b.get(task.toUseCase());
            x1.b bVarC = aVar == null ? null : aVar.c();
            if (bVarC == null) {
                return null;
            }
            float[] fArrF = aVar.f();
            int length = strArr.length;
            int length2 = fArr[0].length;
            x1.a aVar2 = new x1.a(new int[]{length, length2});
            if (length > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    System.arraycopy(fArr[i], 0, aVar2.a(), i * length2, length2);
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            x1.a aVarB = bVarC.b(aVar2, strArr, task.toKey());
            if (aVarB != null && fArrF != null) {
                if (!(aVarB.a().length == 0)) {
                    if (!(fArrF.length == 0)) {
                        int i3 = b.$EnumSwitchMapping$0[task.ordinal()];
                        if (i3 == 1) {
                            return a.s(aVarB, fArrF);
                        }
                        if (i3 == 2) {
                            return a.r(aVarB, fArrF);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, ModelManager.class);
            return null;
        }
    }

    public final JSONObject p(JSONObject jSONObject) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int i = 0;
                int length = jSONArray.length();
                if (length <= 0) {
                    return jSONObject2;
                }
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                    if (i2 >= length) {
                        return jSONObject2;
                    }
                    i = i2;
                }
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
        g2.a.b(th, this);
        return null;
    }

    public final void e(JSONObject jSONObject) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    a aVarC = a.i.c(jSONObject.getJSONObject(itKeys.next()));
                    if (aVarC != null) {
                        b.put(aVarC.g(), aVarC);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void h() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strB = null;
            int iMax = 0;
            for (Map.Entry<String, a> entry : b.entrySet()) {
                String key = entry.getKey();
                a value = entry.getValue();
                if (p.b(key, Task.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    String strB2 = value.b();
                    int iMax2 = Math.max(iMax, value.h());
                    FeatureManager featureManager = FeatureManager.a;
                    if (FeatureManager.g(FeatureManager.Feature.SuggestedEvents) && m()) {
                        arrayList.add(value.j(new d()));
                    }
                    strB = strB2;
                    iMax = iMax2;
                }
                if (p.b(key, Task.MTML_INTEGRITY_DETECT.toUseCase())) {
                    strB = value.b();
                    iMax = Math.max(iMax, value.h());
                    FeatureManager featureManager2 = FeatureManager.a;
                    if (FeatureManager.g(FeatureManager.Feature.IntelligentIntegrity)) {
                        arrayList.add(value.j(new x1.e()));
                    }
                }
            }
            if (strB != null && iMax > 0 && !arrayList.isEmpty()) {
                a.i.f(new a("MTML", strB, null, iMax, null), arrayList);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final JSONObject k() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            GraphRequest graphRequestX = GraphRequest.n.x(null, "app/model_asset", null);
            graphRequestX.G(bundle);
            JSONObject jSONObjectC = graphRequestX.k().c();
            if (jSONObjectC == null) {
                return null;
            }
            return p(jSONObjectC);
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final boolean m() {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            Locale localeJ = j0.J();
            if (localeJ != null) {
                String language = localeJ.getLanguage();
                p.f(language, "locale.language");
                if (!b0.U(language, "en", false, 2, null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean n(long j) {
        if (g2.a.d(this) || j == 0) {
            return false;
        }
        try {
            if (System.currentTimeMillis() - j >= 259200000) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final float[] o(JSONArray jSONArray) {
        if (g2.a.d(this) || jSONArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jSONArray.length()];
            int i = 0;
            int length = jSONArray.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    try {
                        String string = jSONArray.getString(i);
                        p.f(string, "jsonArray.getString(i)");
                        fArr[i] = Float.parseFloat(string);
                    } catch (JSONException unused) {
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            return fArr;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final String[] r(x1.a aVar, float[] fArr) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB2 != fArr.length) {
                return null;
            }
            ci.g gVarK = ci.i.k(0, iB);
            ArrayList arrayList = new ArrayList(jh.t.r(gVarK, 10));
            Iterator it = gVarK.iterator();
            while (it.hasNext()) {
                int iNextInt = ((g0) it).nextInt();
                String str = "none";
                int length = fArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    if (fArrA[(iNextInt * iB2) + i2] >= fArr[i]) {
                        str = d.get(i2);
                    }
                    i++;
                    i2 = i3;
                }
                arrayList.add(str);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final String[] s(x1.a aVar, float[] fArr) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB2 != fArr.length) {
                return null;
            }
            ci.g gVarK = ci.i.k(0, iB);
            ArrayList arrayList = new ArrayList(jh.t.r(gVarK, 10));
            Iterator it = gVarK.iterator();
            while (it.hasNext()) {
                int iNextInt = ((g0) it).nextInt();
                String str = "other";
                int length = fArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    if (fArrA[(iNextInt * iB2) + i2] >= fArr[i]) {
                        str = c.get(i2);
                    }
                    i++;
                    i2 = i3;
                }
                arrayList.add(str);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
