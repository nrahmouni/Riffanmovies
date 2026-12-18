package xj;

import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import me.goldze.mvvmhabit.http.interceptor.logging.Level;
import okhttp3.FormBody;
import okhttp3.Request;
import okio.Buffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Printer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d {
    public static final String a;
    public static final String b;
    public static final String[] c;
    public static final String[] d;

    public static void g(int i, String str, String[] strArr, b bVar, boolean z) {
        for (String str2 : strArr) {
            int length = str2.length();
            int i2 = z ? 110 : length;
            int i3 = 0;
            while (i3 <= length / i2) {
                int i4 = i3 * i2;
                i3++;
                int length2 = i3 * i2;
                if (length2 > str2.length()) {
                    length2 = str2.length();
                }
                if (bVar == null) {
                    a.a(i, str, "│ " + str2.substring(i4, length2));
                } else {
                    bVar.a(i, str, str2.substring(i4, length2));
                }
            }
        }
    }

    public static void h(c.b bVar, Request request) {
        String strG = bVar.g(true);
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "┌────── Request ────────────────────────────────────────────────────────────────────────");
        }
        g(bVar.getType(), strG, new String[]{"URL: " + request.url()}, bVar.f(), false);
        g(bVar.getType(), strG, d(request, bVar.e()), bVar.f(), true);
        if (request.body() instanceof FormBody) {
            StringBuilder sb = new StringBuilder();
            FormBody formBody = (FormBody) request.body();
            if (formBody != null && formBody.size() != 0) {
                for (int i = 0; i < formBody.size(); i++) {
                    sb.append(formBody.encodedName(i) + "=" + formBody.encodedValue(i) + "&");
                }
                sb.delete(sb.length() - 1, sb.length());
                g(bVar.getType(), strG, new String[]{sb.toString()}, bVar.f(), true);
            }
        }
        if (bVar.e() == Level.BASIC || bVar.e() == Level.BODY) {
            g(bVar.getType(), strG, d, bVar.f(), true);
        }
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "└───────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    public static void i(c.b bVar, long j, boolean z, int i, String str, List<String> list) {
        String strG = bVar.g(false);
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "┌────── Response ───────────────────────────────────────────────────────────────────────");
        }
        g(bVar.getType(), strG, e(str, j, i, z, bVar.e(), list), bVar.f(), true);
        g(bVar.getType(), strG, c, bVar.f(), true);
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "└───────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    static {
        String property = System.getProperty("line.separator");
        a = property;
        b = property + property;
        c = new String[]{property, "Omitted response body"};
        d = new String[]{property, "Omitted request body"};
    }

    public static String b(String str) {
        String str2;
        String[] strArrSplit = str.split(a);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (strArrSplit.length > 1) {
            while (i < strArrSplit.length) {
                if (i == 0) {
                    str2 = "┌ ";
                } else {
                    str2 = i == strArrSplit.length - 1 ? "└ " : "├ ";
                }
                sb.append(str2);
                sb.append(strArrSplit[i]);
                sb.append("\n");
                i++;
            }
        } else {
            int length = strArrSplit.length;
            while (i < length) {
                String str3 = strArrSplit[i];
                sb.append("─ ");
                sb.append(str3);
                sb.append("\n");
                i++;
            }
        }
        return sb.toString();
    }

    public static String c(String str) {
        try {
            if (str.startsWith("{")) {
                str = new JSONObject(str).toString(3);
            } else if (str.startsWith("[")) {
                str = new JSONArray(str).toString(3);
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    public static String[] e(String str, long j, int i, boolean z, Level level, List<String> list) {
        String str2;
        boolean z2 = level == Level.HEADERS || level == Level.BASIC;
        String strL = l(list);
        StringBuilder sb = new StringBuilder();
        String str3 = "";
        if (TextUtils.isEmpty(strL)) {
            str2 = "";
        } else {
            str2 = strL + " - ";
        }
        sb.append(str2);
        sb.append("is success : ");
        sb.append(z);
        sb.append(" - ");
        sb.append("Received in: ");
        sb.append(j);
        sb.append("ms");
        String str4 = b;
        sb.append(str4);
        sb.append("Status Code: ");
        sb.append(i);
        sb.append(str4);
        if (!f(str) && z2) {
            str3 = "Headers:" + a + b(str);
        }
        sb.append(str3);
        return sb.toString().split(a);
    }

    public static void j(c.b bVar, Request request) {
        StringBuilder sb = new StringBuilder();
        String str = a;
        sb.append(str);
        sb.append("Body:");
        sb.append(str);
        sb.append(a(request));
        String string = sb.toString();
        String strG = bVar.g(true);
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "┌────── Request ────────────────────────────────────────────────────────────────────────");
        }
        g(bVar.getType(), strG, new String[]{"URL: " + request.url()}, bVar.f(), false);
        g(bVar.getType(), strG, d(request, bVar.e()), bVar.f(), true);
        if (request.body() instanceof FormBody) {
            StringBuilder sb2 = new StringBuilder();
            FormBody formBody = (FormBody) request.body();
            if (formBody != null && formBody.size() != 0) {
                for (int i = 0; i < formBody.size(); i++) {
                    sb2.append(formBody.encodedName(i) + "=" + formBody.encodedValue(i) + "&");
                }
                sb2.delete(sb2.length() - 1, sb2.length());
                g(bVar.getType(), strG, new String[]{sb2.toString()}, bVar.f(), true);
            }
        }
        if (bVar.e() == Level.BASIC || bVar.e() == Level.BODY) {
            g(bVar.getType(), strG, string.split(a), bVar.f(), true);
        }
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "└───────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    public static void k(c.b bVar, long j, boolean z, int i, String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder();
        String str3 = a;
        sb.append(str3);
        sb.append("Body:");
        sb.append(str3);
        sb.append(c(str2));
        String string = sb.toString();
        String strG = bVar.g(false);
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "┌────── Response ───────────────────────────────────────────────────────────────────────");
        }
        g(bVar.getType(), strG, e(str, j, i, z, bVar.e(), list), bVar.f(), true);
        if (bVar.e() == Level.BASIC || bVar.e() == Level.BODY) {
            g(bVar.getType(), strG, string.split(str3), bVar.f(), true);
        }
        if (bVar.f() == null) {
            a.a(bVar.getType(), strG, "└───────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    public static String l(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append("/");
            sb.append(str);
        }
        return sb.toString();
    }

    public static String a(Request request) {
        try {
            Request requestBuild = request.newBuilder().build();
            Buffer buffer = new Buffer();
            if (requestBuild.body() == null) {
                return "";
            }
            requestBuild.body().writeTo(buffer);
            return c(buffer.readUtf8());
        } catch (IOException e) {
            return "{\"err\": \"" + e.getMessage() + "\"}";
        }
    }

    public static String[] d(Request request, Level level) {
        boolean z;
        String string = request.headers().toString();
        if (level != Level.HEADERS && level != Level.BASIC) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Method: @");
        sb.append(request.method());
        sb.append(b);
        String str = "";
        if (!f(string) && z) {
            str = "Headers:" + a + b(string);
        }
        sb.append(str);
        return sb.toString().split(a);
    }

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str) && !"\n".equals(str) && !"\t".equals(str) && !TextUtils.isEmpty(str.trim())) {
            return false;
        }
        return true;
    }
}
