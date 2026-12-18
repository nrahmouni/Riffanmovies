package a2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.appevents.x;
import com.facebook.internal.j0;
import fi.y;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: ViewOnClickListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class j implements View.OnClickListener {
    public static final a e = new a(null);
    public static final Set<Integer> f = new HashSet();
    public final View.OnClickListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<View> f12b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<View> f13c;
    public final String d;

    /* JADX INFO: compiled from: ViewOnClickListener.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public static final void g(String str, String str2) {
            p.g(str, "$queriedEvent");
            p.g(str2, "$buttonText");
            j.e.e(str, str2, new float[0]);
        }

        public final void d(View view, View view2, String str) {
            p.g(view, "hostView");
            p.g(view2, "rootView");
            p.g(str, "activityName");
            int iHashCode = view.hashCode();
            if (j.b().contains(Integer.valueOf(iHashCode))) {
                return;
            }
            s1.d dVar = s1.d.a;
            s1.d.r(view, new j(view, view2, str, null));
            j.b().add(Integer.valueOf(iHashCode));
        }

        public final void h(String str, String str2, float[] fArr) {
            Bundle bundle = new Bundle();
            try {
                bundle.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                int length = fArr.length;
                int i = 0;
                while (i < length) {
                    float f = fArr[i];
                    i++;
                    sb.append(f);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                GraphRequest.c cVar = GraphRequest.n;
                v vVar = v.a;
                String str3 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{t.m()}, 1));
                p.f(str3, "java.lang.String.format(locale, format, *args)");
                GraphRequest graphRequestA = cVar.A(null, str3, null, null);
                graphRequestA.G(bundle);
                graphRequestA.k();
            } catch (JSONException unused) {
            }
        }

        public final void e(String str, String str2, float[] fArr) {
            if (e.f(str)) {
                new x(t.l()).e(str, str2);
            } else if (e.e(str)) {
                h(str, str2, fArr);
            }
        }

        public final boolean f(String str, final String str2) {
            final String strD = b.d(str);
            if (strD == null) {
                return false;
            }
            if (!p.b(strD, "other")) {
                j0 j0Var = j0.a;
                j0.w0(new Runnable() { // from class: a2.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a.g(strD, str2);
                    }
                });
                return true;
            }
            return true;
        }
    }

    public j(View view, View view2, String str) {
        this.a = s1.d.g(view);
        this.f12b = new WeakReference<>(view2);
        this.f13c = new WeakReference<>(view);
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase();
        p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.d = y.K(lowerCase, "activity", "", false, 4, null);
    }

    public /* synthetic */ j(View view, View view2, String str, wh.i iVar) {
        this(view, view2, str);
    }

    public static final /* synthetic */ Set b() {
        if (g2.a.d(j.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            g2.a.b(th, j.class);
            return null;
        }
    }

    public static final void d(JSONObject jSONObject, String str, j jVar, String str2) {
        if (g2.a.d(j.class)) {
            return;
        }
        try {
            p.g(jSONObject, "$viewData");
            p.g(str, "$buttonText");
            p.g(jVar, "this$0");
            p.g(str2, "$pathID");
            try {
                j0 j0Var = j0.a;
                String strU = j0.u(t.l());
                if (strU == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strU.toLowerCase();
                p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                float[] fArrA = a2.a.a(jSONObject, lowerCase);
                String strC = a2.a.c(str, jVar.d, lowerCase);
                if (fArrA == null) {
                    return;
                }
                ModelManager modelManager = ModelManager.a;
                String[] strArrQ = ModelManager.q(ModelManager.Task.MTML_APP_EVENT_PREDICTION, new float[][]{fArrA}, new String[]{strC});
                if (strArrQ == null) {
                    return;
                }
                String str3 = strArrQ[0];
                b.a(str2, str3);
                if (p.b(str3, "other")) {
                    return;
                }
                e.e(str3, str, fArrA);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, j.class);
        }
    }

    public final void c(final String str, final String str2, final JSONObject jSONObject) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            j0 j0Var = j0.a;
            j0.w0(new Runnable() { // from class: a2.h
                @Override // java.lang.Runnable
                public final void run() {
                    j.d(jSONObject, str2, this, str);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void e() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            View view = this.f12b.get();
            View view2 = this.f13c.get();
            if (view != null && view2 != null) {
                try {
                    String strD = c.d(view2);
                    String strB = b.b(view2, strD);
                    if (strB == null || e.f(strB, strD)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", c.b(view, view2));
                    jSONObject.put("screenname", this.d);
                    c(strB, strD, jSONObject);
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                p.g(view, "view");
                View.OnClickListener onClickListener = this.a;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                e();
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
