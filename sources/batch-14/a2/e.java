package a2;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.q;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import o1.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: SuggestedEventsManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {
    public static final e a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f5b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<String> f6c = new LinkedHashSet();
    public static final Set<String> d = new LinkedHashSet();

    public static final synchronized void b() {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            t.t().execute(new Runnable() { // from class: a2.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.c();
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void c() {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f5b;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            a.d();
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final boolean e(String str) {
        if (g2.a.d(e.class)) {
            return false;
        }
        try {
            p.g(str, "event");
            return d.contains(str);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return false;
        }
    }

    public static final boolean f(String str) {
        if (g2.a.d(e.class)) {
            return false;
        }
        try {
            p.g(str, "event");
            return f6c.contains(str);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return false;
        }
    }

    public static final void h(Activity activity) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            p.g(activity, "activity");
            try {
                if (f5b.get() && a.f() && (!f6c.isEmpty() || !d.isEmpty())) {
                    g.d.a(activity);
                } else {
                    g.d.b(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void g(String str) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        if (g2.a.d(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    Set<String> set = f6c;
                    String string = jSONArray2.getString(i2);
                    p.f(string, "jsonArray.getString(i)");
                    set.add(string);
                    if (i3 >= length2) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i4 = i + 1;
                Set<String> set2 = d;
                String string2 = jSONArray.getString(i);
                p.f(string2, "jsonArray.getString(i)");
                set2.add(string2);
                if (i4 >= length) {
                    return;
                } else {
                    i = i4;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void d() {
        String strK;
        if (g2.a.d(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            q qVarN = FetchedAppSettingsManager.n(t.m(), false);
            if (qVarN == null || (strK = qVarN.k()) == null) {
                return;
            }
            g(strK);
            if ((!f6c.isEmpty()) || (!d.isEmpty())) {
                ModelManager modelManager = ModelManager.a;
                File fileL = ModelManager.l(ModelManager.Task.MTML_APP_EVENT_PREDICTION);
                if (fileL == null) {
                    return;
                }
                a.d(fileL);
                Activity activityL = w1.f.l();
                if (activityL != null) {
                    h(activityL);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
