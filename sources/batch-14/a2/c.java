package a2;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: SuggestedEventViewHierarchy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<Class<? extends View>> f4b = s.k(new Class[]{Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class});

    public static final List<View> a(View view) {
        if (g2.a.d(c.class)) {
            return null;
        }
        try {
            p.g(view, "view");
            ArrayList arrayList = new ArrayList();
            Iterator<Class<? extends View>> it = f4b.iterator();
            while (it.hasNext()) {
                if (it.next().isInstance(view)) {
                    return arrayList;
                }
            }
            if (view.isClickable()) {
                arrayList.add(view);
            }
            Iterator it2 = s1.d.b(view).iterator();
            while (it2.hasNext()) {
                arrayList.addAll(a((View) it2.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return null;
        }
    }

    public static final JSONObject b(View view, View view2) {
        if (g2.a.d(c.class)) {
            return null;
        }
        try {
            p.g(view, "view");
            p.g(view2, "clickedView");
            JSONObject jSONObject = new JSONObject();
            try {
                if (view == view2) {
                    jSONObject.put("is_interacted", true);
                }
                e(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                Iterator it = s1.d.b(view).iterator();
                while (it.hasNext()) {
                    jSONArray.put(b((View) it.next(), view2));
                }
                jSONObject.put("childviews", jSONArray);
            } catch (JSONException unused) {
            }
            return jSONObject;
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return null;
        }
    }

    public static final String d(View view) {
        if (g2.a.d(c.class)) {
            return null;
        }
        try {
            p.g(view, "hostView");
            String strK = s1.d.k(view);
            if (strK.length() > 0) {
                return strK;
            }
            String strJoin = TextUtils.join(" ", a.c(view));
            p.f(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return null;
        }
    }

    public static final void e(View view, JSONObject jSONObject) {
        if (g2.a.d(c.class)) {
            return;
        }
        try {
            p.g(view, "view");
            p.g(jSONObject, "json");
            try {
                String strK = s1.d.k(view);
                String strI = s1.d.i(view);
                jSONObject.put("classname", view.getClass().getSimpleName());
                jSONObject.put("classtypebitmask", s1.d.c(view));
                boolean z = true;
                if (strK.length() > 0) {
                    jSONObject.put("text", strK);
                }
                if (strI.length() <= 0) {
                    z = false;
                }
                if (z) {
                    jSONObject.put("hint", strI);
                }
                if (view instanceof EditText) {
                    jSONObject.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, c.class);
        }
    }

    public final List<String> c(View view) {
        boolean z;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : s1.d.b(view)) {
                String strK = s1.d.k(view2);
                if (strK.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(strK);
                }
                arrayList.addAll(c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
