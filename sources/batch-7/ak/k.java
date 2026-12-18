package ak;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SpUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k {
    public SharedPreferences a;
    public SharedPreferences.Editor b;

    public static k h(Context context) {
        return new k(context, "default_sp");
    }

    public boolean a(String str, boolean z) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences == null ? z : sharedPreferences.getBoolean(str, z);
    }

    public <T> List<T> b(String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferences = this.a;
        String string = sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
        if (o.c(string)) {
            return arrayList;
        }
        Gson gson = new Gson();
        Iterator<T> it = new q5.k().c(string).c().iterator();
        while (it.hasNext()) {
            arrayList.add(gson.fromJson((q5.h) it.next(), cls));
        }
        return arrayList;
    }

    public int c(String str, int i) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences == null ? i : sharedPreferences.getInt(str, i);
    }

    public long e(String str, long j) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences == null ? j : sharedPreferences.getLong(str, j);
    }

    public String g(String str, String str2) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences == null ? "" : sharedPreferences.getString(str, str2);
    }

    public void i(String str, boolean z) {
        SharedPreferences.Editor editor = this.b;
        if (editor == null) {
            return;
        }
        editor.putBoolean(str, z);
        this.b.commit();
    }

    public void j(String str, int i) {
        SharedPreferences.Editor editor = this.b;
        if (editor == null) {
            return;
        }
        editor.putInt(str, i);
        this.b.commit();
    }

    public void k(String str, long j) {
        SharedPreferences.Editor editor = this.b;
        if (editor == null) {
            return;
        }
        editor.putLong(str, j);
        this.b.commit();
    }

    public void m(String str, String str2) {
        SharedPreferences.Editor editor = this.b;
        if (editor == null) {
            return;
        }
        editor.putString(str, str2);
        this.b.commit();
    }

    public <T> void n(String str, List<T> list) {
        if (list == null || list.size() < 0) {
            return;
        }
        this.b.putString(str, new Gson().toJson(list));
        this.b.commit();
    }

    public k(Context context, String str) {
        if (context != null) {
            this.a = context.getApplicationContext().getSharedPreferences(str, 0);
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            this.b = sharedPreferences.edit();
        }
    }

    public String d(Class<?> cls) {
        return cls.getName();
    }

    public <T> T f(Class<T> cls) {
        String strG = g(d(cls), null);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        try {
            return (T) new Gson().fromJson(strG, cls);
        } catch (Exception unused) {
            return null;
        }
    }

    public void l(Object obj) {
        m(d(obj.getClass()), new Gson().toJson(obj));
    }
}
