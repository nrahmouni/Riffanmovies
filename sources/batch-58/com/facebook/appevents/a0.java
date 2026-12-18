package com.facebook.appevents;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import androidx.annotation.RestrictTo;
import com.facebook.internal.j0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import jh.p0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: UserDataStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a0 {
    public static SharedPreferences c;
    public static final a0 a = new a0();
    public static final String b = a0.class.getSimpleName();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> f = new ConcurrentHashMap<>();

    public final synchronized void d() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(o1.t.l());
            wh.p.f(defaultSharedPreferences, "getDefaultSharedPreferences(FacebookSdk.getApplicationContext())");
            c = defaultSharedPreferences;
            if (defaultSharedPreferences == null) {
                wh.p.y("sharedPreferences");
                throw null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences = c;
            if (sharedPreferences == null) {
                wh.p.y("sharedPreferences");
                throw null;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            e.putAll(j0.c0(string));
            f.putAll(j0.c0(string2));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public static final String b() {
        if (g2.a.d(a0.class)) {
            return null;
        }
        try {
            if (!d.get()) {
                a.d();
            }
            HashMap map = new HashMap();
            map.putAll(e);
            map.putAll(a.c());
            return j0.g0(map);
        } catch (Throwable th) {
            g2.a.b(th, a0.class);
            return null;
        }
    }

    public static final void e() {
        if (g2.a.d(a0.class)) {
            return;
        }
        try {
            if (d.get()) {
                return;
            }
            a.d();
        } catch (Throwable th) {
            g2.a.b(th, a0.class);
        }
    }

    public static final void g(Map<String, String> map) {
        List listSplit;
        if (g2.a.d(a0.class)) {
            return;
        }
        try {
            wh.p.g(map, "ud");
            if (!d.get()) {
                a.d();
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                j0 j0Var = j0.a;
                a0 a0Var = a;
                int i = 1;
                int length = value.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = wh.p.i(value.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String strA0 = j0.A0(a0Var.f(key, value.subSequence(i2, length + 1).toString()));
                ConcurrentHashMap<String, String> concurrentHashMap = f;
                if (concurrentHashMap.containsKey(key)) {
                    String str = concurrentHashMap.get(key);
                    String[] strArr = null;
                    if (str != null && (listSplit = new Regex(",").split(str, 0)) != null) {
                        Object[] array = listSplit.toArray(new String[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        strArr = (String[]) array;
                    }
                    if (strArr == null) {
                        strArr = new String[0];
                    }
                    Set setD = p0.d(Arrays.copyOf(strArr, strArr.length));
                    if (setD.contains(strA0)) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (strArr.length == 0) {
                        sb.append(strA0);
                    } else if (strArr.length < 5) {
                        sb.append(str);
                        sb.append(",");
                        sb.append(strA0);
                    } else {
                        while (true) {
                            int i3 = i + 1;
                            sb.append(strArr[i]);
                            sb.append(",");
                            if (i3 >= 5) {
                                break;
                            } else {
                                i = i3;
                            }
                        }
                        sb.append(strA0);
                        setD.remove(strArr[0]);
                    }
                    f.put(key, sb.toString());
                } else {
                    concurrentHashMap.put(key, strA0);
                }
            }
            a0 a0Var2 = a;
            j0 j0Var2 = j0.a;
            a0Var2.h("com.facebook.appevents.UserDataStore.internalUserData", j0.g0(f));
        } catch (Throwable th) {
            g2.a.b(th, a0.class);
        }
    }

    public static final void i(String str, String str2) {
        if (g2.a.d(a0.class)) {
            return;
        }
        try {
            wh.p.g(str, "$key");
            wh.p.g(str2, "$value");
            if (!d.get()) {
                a.d();
            }
            SharedPreferences sharedPreferences = c;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(str, str2).apply();
            } else {
                wh.p.y("sharedPreferences");
                throw null;
            }
        } catch (Throwable th) {
            g2.a.b(th, a0.class);
        }
    }

    public final Map<String, String> c() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Set setB = p1.d.d.b();
            for (String str : f.keySet()) {
                if (setB.contains(str)) {
                    map.put(str, f.get(str));
                }
            }
            return map;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final String f(String str, String str2) {
        boolean z;
        String strSubstring;
        int i;
        boolean z2;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                if (!z3) {
                    i = i2;
                } else {
                    i = length;
                }
                if (wh.p.i(str2.charAt(i), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length--;
                }
            }
            String string = str2.subSequence(i2, length + 1).toString();
            if (string != null) {
                String lowerCase = string.toLowerCase();
                wh.p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (wh.p.b("em", str)) {
                    if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                        Log.e(b, "Setting email failure: this is not a valid email address");
                        return "";
                    }
                    return lowerCase;
                }
                if (wh.p.b("ph", str)) {
                    return new Regex("[^0-9]").replace(lowerCase, "");
                }
                if (wh.p.b("ge", str)) {
                    if (lowerCase.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        strSubstring = "";
                    } else if (lowerCase != null) {
                        strSubstring = lowerCase.substring(0, 1);
                        wh.p.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    if (!wh.p.b("f", strSubstring) && !wh.p.b("m", strSubstring)) {
                        Log.e(b, "Setting gender failure: the supported value for gender is f or m");
                        return "";
                    }
                    return strSubstring;
                }
                return lowerCase;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final void h(final String str, final String str2) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            o1.t.t().execute(new Runnable() { // from class: com.facebook.appevents.z
                @Override // java.lang.Runnable
                public final void run() {
                    a0.i(str, str2);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
