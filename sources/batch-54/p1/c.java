package p1;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import fi.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Regex;
import wh.p;

/* JADX INFO: compiled from: MetadataMatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public static final c a = new c();

    public static final List<String> a(View view) {
        if (g2.a.d(c.class)) {
            return null;
        }
        try {
            p.g(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupJ = s1.d.j(view);
            if (viewGroupJ != null) {
                for (View view2 : s1.d.b(viewGroupJ)) {
                    if (view != view2) {
                        arrayList.addAll(a.c(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return null;
        }
    }

    public static final List<String> b(View view) {
        if (g2.a.d(c.class)) {
            return null;
        }
        try {
            p.g(view, "view");
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(s1.d.i(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    p.f(resourceName, "resourceName");
                    Object[] array = new Regex("/").split(resourceName, 0).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if ((str.length() > 0) && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return null;
        }
    }

    public static final boolean e(List<String> list, List<String> list2) {
        if (g2.a.d(c.class)) {
            return false;
        }
        try {
            p.g(list, "indicators");
            p.g(list2, "keys");
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (a.d(it.next(), list2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return false;
        }
    }

    public static final boolean f(String str, String str2) {
        if (g2.a.d(c.class)) {
            return false;
        }
        try {
            p.g(str, "text");
            p.g(str2, "rule");
            return new Regex(str2).matches(str);
        } catch (Throwable th) {
            g2.a.b(th, c.class);
            return false;
        }
    }

    public final List<String> c(View view) {
        boolean z;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                }
                return arrayList;
            }
            Iterator it = s1.d.b(view).iterator();
            while (it.hasNext()) {
                arrayList.addAll(c((View) it.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final boolean d(String str, List<String> list) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (b0.U(str, it.next(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
