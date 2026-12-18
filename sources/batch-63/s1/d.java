package s1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.annotation.RestrictTo;
import com.facebook.internal.j0;
import io.bidmachine.media3.extractor.ts.DtsReader;
import io.bidmachine.unified.UnifiedMediationParams;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: ViewHierarchy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {
    public static final d a = new d();
    public static final String b = d.class.getCanonicalName();
    public static WeakReference<View> c = new WeakReference<>(null);
    public static Method d;

    public static final View a(View view) {
        if (g2.a.d(d.class)) {
            return null;
        }
        while (view != null) {
            try {
                if (!a.q(view)) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                } else {
                    return view;
                }
            } catch (Throwable th) {
                g2.a.b(th, d.class);
            }
        }
        return null;
    }

    public static final List<View> b(View view) {
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                int i = 0;
                if (childCount > 0) {
                    while (true) {
                        int i2 = i + 1;
                        arrayList.add(((ViewGroup) view).getChildAt(i));
                        if (i2 >= childCount) {
                            break;
                        }
                        i = i2;
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public static final int c(View view) {
        if (g2.a.d(d.class)) {
            return 0;
        }
        try {
            p.g(view, "view");
            int i = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i |= 32;
            }
            if (o(view)) {
                i |= 512;
            }
            if (view instanceof TextView) {
                int i2 = i | 1024 | 1;
                if (view instanceof Button) {
                    i2 |= 4;
                    if (view instanceof Switch) {
                        i2 |= 8192;
                    } else if (view instanceof CheckBox) {
                        i2 |= 32768;
                    }
                }
                return view instanceof EditText ? i2 | 2048 : i2;
            }
            if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                if (view instanceof RatingBar) {
                    return i | 65536;
                }
                if (view instanceof RadioGroup) {
                    return i | 16384;
                }
                return ((view instanceof ViewGroup) && a.p(view, c.get())) ? i | 64 : i;
            }
            return i | DtsReader.EXTSS_HEADER_SIZE_MAX;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return 0;
        }
    }

    public static final JSONObject d(View view) {
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            p.g(view, "view");
            if (p.b(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                c = new WeakReference<>(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                s(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                List<View> listB = b(view);
                int i = 0;
                int size = listB.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i2 = i + 1;
                        jSONArray.put(d(listB.get(i)));
                        if (i2 > size) {
                            break;
                        }
                        i = i2;
                    }
                }
                jSONObject.put("childviews", jSONArray);
            } catch (JSONException e) {
                Log.e(b, "Failed to create JSONObject for view.", e);
            }
            return jSONObject;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public static final View.OnClickListener g(View view) {
        Field declaredField;
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnClickListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public static final View.OnTouchListener h(View view) {
        Field declaredField;
        try {
            if (g2.a.d(d.class)) {
                return null;
            }
            try {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                        return null;
                    }
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (obj2 != null) {
                        return (View.OnTouchListener) obj2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");
                } catch (IllegalAccessException e) {
                    j0 j0Var = j0.a;
                    j0.d0(b, e);
                    return null;
                }
            } catch (ClassNotFoundException e2) {
                j0 j0Var2 = j0.a;
                j0.d0(b, e2);
                return null;
            } catch (NoSuchFieldException e3) {
                j0 j0Var3 = j0.a;
                j0.d0(b, e3);
                return null;
            }
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public static final String i(View view) {
        CharSequence hint;
        String string;
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                hint = ((EditText) view).getHint();
            } else {
                hint = view instanceof TextView ? ((TextView) view).getHint() : null;
            }
            return (hint == null || (string = hint.toString()) == null) ? kf.b.ANONYMOUS_REGION_ID : string;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public static final ViewGroup j(View view) {
        if (g2.a.d(d.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x010a */
    public static final String k(View view) {
        CharSequence charSequenceValueOf;
        Object selectedItem;
        String string;
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner)) {
                    int i = 0;
                    if (!(view instanceof DatePicker)) {
                        if (!(view instanceof TimePicker)) {
                            if (!(view instanceof RadioGroup)) {
                                if (!(view instanceof RatingBar)) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
                            } else {
                                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                                int childCount = ((RadioGroup) view).getChildCount();
                                if (childCount <= 0) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                while (true) {
                                    int i2 = i + 1;
                                    View childAt = ((RadioGroup) view).getChildAt(i);
                                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                                        charSequenceValueOf = ((RadioButton) childAt).getText();
                                        break;
                                    }
                                    if (i2 >= childCount) {
                                        charSequenceValueOf = null;
                                        break;
                                    }
                                    i = i2;
                                }
                            }
                        } else {
                            Integer currentHour = ((TimePicker) view).getCurrentHour();
                            p.f(currentHour, "view.currentHour");
                            int iIntValue = currentHour.intValue();
                            Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                            p.f(currentMinute, "view.currentMinute");
                            int iIntValue2 = currentMinute.intValue();
                            v vVar = v.a;
                            charSequenceValueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}, 2));
                            p.f(charSequenceValueOf, "java.lang.String.format(format, *args)");
                        }
                    } else {
                        int year = ((DatePicker) view).getYear();
                        int month = ((DatePicker) view).getMonth();
                        int dayOfMonth = ((DatePicker) view).getDayOfMonth();
                        v vVar2 = v.a;
                        charSequenceValueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(dayOfMonth)}, 3));
                        p.f(charSequenceValueOf, "java.lang.String.format(format, *args)");
                    }
                } else {
                    if (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) {
                        charSequenceValueOf = null;
                        break;
                    }
                    charSequenceValueOf = selectedItem.toString();
                }
            } else {
                charSequenceValueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    charSequenceValueOf = ((Switch) view).isChecked() ? "1" : "0";
                }
            }
            return (charSequenceValueOf == null || (string = charSequenceValueOf.toString()) == null) ? kf.b.ANONYMOUS_REGION_ID : string;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public static final boolean o(View view) {
        if (g2.a.d(d.class)) {
            return false;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof AdapterView) {
                return true;
            }
            d dVar = a;
            Class<?> clsF = dVar.f("android.support.v4.view.NestedScrollingChild");
            if (clsF != null && clsF.isInstance(parent)) {
                return true;
            }
            Class<?> clsF2 = dVar.f("androidx.core.view.NestedScrollingChild");
            return clsF2 != null && clsF2.isInstance(parent);
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return false;
        }
    }

    public static final void r(View view, View.OnClickListener onClickListener) {
        Field declaredField;
        Field declaredField2;
        if (g2.a.d(d.class)) {
            return;
        }
        try {
            p.g(view, "view");
            Object obj = null;
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (Exception unused2) {
                    return;
                }
            } catch (ClassNotFoundException | NoSuchFieldException unused3) {
                declaredField = null;
            }
            if (declaredField == null || declaredField2 == null) {
                view.setOnClickListener(onClickListener);
                return;
            }
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            try {
                declaredField.setAccessible(true);
                obj = declaredField.get(view);
            } catch (IllegalAccessException unused4) {
            }
            if (obj == null) {
                view.setOnClickListener(onClickListener);
            } else {
                declaredField2.set(obj, onClickListener);
            }
        } catch (Throwable th) {
            g2.a.b(th, d.class);
        }
    }

    public static final void s(View view, JSONObject jSONObject) {
        if (g2.a.d(d.class)) {
            return;
        }
        try {
            p.g(view, "view");
            p.g(jSONObject, "json");
            try {
                String strK = k(view);
                String strI = i(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                jSONObject.put("classname", view.getClass().getCanonicalName());
                jSONObject.put("classtypebitmask", c(view));
                jSONObject.put(kf.b.ATTR_ID, view.getId());
                if (b.g(view)) {
                    jSONObject.put(kf.b.RUBY_TEXT, kf.b.ANONYMOUS_REGION_ID);
                    jSONObject.put("is_user_input", true);
                } else {
                    jSONObject.put(kf.b.RUBY_TEXT, j0.k(j0.A0(strK), kf.b.ANONYMOUS_REGION_ID));
                }
                jSONObject.put("hint", j0.k(j0.A0(strI), kf.b.ANONYMOUS_REGION_ID));
                if (tag != null) {
                    jSONObject.put("tag", j0.k(j0.A0(tag.toString()), kf.b.ANONYMOUS_REGION_ID));
                }
                if (contentDescription != null) {
                    jSONObject.put(UnifiedMediationParams.KEY_DESCRIPTION, j0.k(j0.A0(contentDescription.toString()), kf.b.ANONYMOUS_REGION_ID));
                }
                jSONObject.put("dimension", a.e(view));
            } catch (JSONException e) {
                j0 j0Var = j0.a;
                j0.d0(b, e);
            }
        } catch (Throwable th) {
            g2.a.b(th, d.class);
        }
    }

    public final JSONObject e(View view) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("top", view.getTop());
                jSONObject.put(kf.b.LEFT, view.getLeft());
                jSONObject.put(UnifiedMediationParams.KEY_WIDTH, view.getWidth());
                jSONObject.put(UnifiedMediationParams.KEY_HEIGHT, view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
            } catch (JSONException e) {
                Log.e(b, "Failed to create JSONObject for dimension.", e);
            }
            return jSONObject;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final Class<?> f(String str) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final View l(float[] fArr, View view) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            n();
            Method method = d;
            if (method != null && view != null) {
                try {
                    if (method != null) {
                        Object objInvoke = method.invoke(null, fArr, view);
                        if (objInvoke != null) {
                            View view2 = (View) objInvoke;
                            if (view2.getId() > 0) {
                                Object parent = view2.getParent();
                                if (parent != null) {
                                    return (View) parent;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                } catch (IllegalAccessException e) {
                    j0 j0Var = j0.a;
                    j0.d0(b, e);
                } catch (InvocationTargetException e2) {
                    j0 j0Var2 = j0.a;
                    j0.d0(b, e2);
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final float[] m(View view) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return new float[]{iArr[0], iArr[1]};
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final void n() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (d != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                d = declaredMethod;
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            } catch (ClassNotFoundException e) {
                j0 j0Var = j0.a;
                j0.d0(b, e);
            } catch (NoSuchMethodException e2) {
                j0 j0Var2 = j0.a;
                j0.d0(b, e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final boolean p(View view, View view2) {
        View viewL;
        if (g2.a.d(this)) {
            return false;
        }
        try {
            p.g(view, "view");
            if (!p.b(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") || (viewL = l(m(view), view2)) == null || viewL.getId() != view.getId()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean q(View view) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            return p.b(view.getClass().getName(), "com.facebook.react.ReactRootView");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
