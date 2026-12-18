package vj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.goldze.mvvmhabit.http.cookie.store.SerializableHttpCookie;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: PersistentCookieStore.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements a {
    public final HashMap<String, ConcurrentHashMap<String, Cookie>> a;
    public final SharedPreferences b;

    public final String e(SerializableHttpCookie serializableHttpCookie) {
        if (serializableHttpCookie == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(serializableHttpCookie);
            return c(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            Log.d("PersistentCookieStore", "IOException in encodeCookie", e);
            return null;
        }
    }

    @Override // vj.a
    public List<Cookie> a(HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        if (this.a.containsKey(httpUrl.host())) {
            for (Cookie cookie : this.a.get(httpUrl.host()).values()) {
                if (h(cookie)) {
                    i(httpUrl, cookie);
                } else {
                    arrayList.add(cookie);
                }
            }
        }
        return arrayList;
    }

    @Override // vj.a
    public void b(HttpUrl httpUrl, List<Cookie> list) {
        if (!this.a.containsKey(httpUrl.host())) {
            this.a.put(httpUrl.host(), new ConcurrentHashMap<>());
        }
        for (Cookie cookie : list) {
            if (h(cookie)) {
                i(httpUrl, cookie);
            } else {
                j(httpUrl, cookie, f(cookie));
            }
        }
    }

    public final String c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString().toUpperCase(Locale.US);
    }

    public final Cookie d(String str) {
        try {
            return ((SerializableHttpCookie) new ObjectInputStream(new ByteArrayInputStream(g(str))).readObject()).getCookie();
        } catch (IOException e) {
            Log.d("PersistentCookieStore", "IOException in decodeCookie", e);
            return null;
        } catch (ClassNotFoundException e2) {
            Log.d("PersistentCookieStore", "ClassNotFoundException in decodeCookie", e2);
            return null;
        }
    }

    public final String f(Cookie cookie) {
        return cookie.name() + "@" + cookie.domain();
    }

    public final void j(HttpUrl httpUrl, Cookie cookie, String str) {
        this.a.get(httpUrl.host()).put(str, cookie);
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putString(httpUrl.host(), TextUtils.join(",", this.a.get(httpUrl.host()).keySet()));
        editorEdit.putString("cookie_" + str, e(new SerializableHttpCookie(cookie)));
        editorEdit.apply();
    }

    public b(Context context) {
        Cookie cookieD;
        SharedPreferences sharedPreferences = context.getSharedPreferences("habit_cookie", 0);
        this.b = sharedPreferences;
        this.a = new HashMap<>();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            if (entry.getValue() != null && !entry.getKey().startsWith("cookie_")) {
                for (String str : TextUtils.split((String) entry.getValue(), ",")) {
                    String string = this.b.getString("cookie_" + str, null);
                    if (string != null && (cookieD = d(string)) != null) {
                        if (!this.a.containsKey(entry.getKey())) {
                            this.a.put(entry.getKey(), new ConcurrentHashMap<>());
                        }
                        this.a.get(entry.getKey()).put(str, cookieD);
                    }
                }
            }
        }
    }

    public static boolean h(Cookie cookie) {
        if (cookie.expiresAt() < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public final byte[] g(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public boolean i(HttpUrl httpUrl, Cookie cookie) {
        String strF = f(cookie);
        if (this.a.containsKey(httpUrl.host()) && this.a.get(httpUrl.host()).containsKey(strF)) {
            this.a.get(httpUrl.host()).remove(strF);
            SharedPreferences.Editor editorEdit = this.b.edit();
            if (this.b.contains("cookie_" + strF)) {
                editorEdit.remove("cookie_" + strF);
            }
            editorEdit.putString(httpUrl.host(), TextUtils.join(",", this.a.get(httpUrl.host()).keySet()));
            editorEdit.apply();
            return true;
        }
        return false;
    }
}
