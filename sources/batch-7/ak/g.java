package ak;

import android.text.TextUtils;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: KLog.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class g {
    public static boolean a;
    public static final String b = System.getProperty("line.separator");

    public static void a(Object obj) {
        f(2, null, obj);
    }

    public static void b(Object obj) {
        f(5, null, obj);
    }

    public static void c(String str, Object obj) {
        f(5, str, obj);
    }

    public static void d(boolean z) {
        a = z;
    }

    public static void e(String str, boolean z) {
        if (z) {
            Log.w(str, "╔═══════════════════════════════════════════════════════════════════════════════════════");
        } else {
            Log.w(str, "╚═══════════════════════════════════════════════════════════════════════════════════════");
        }
    }

    public static void f(int i, String str, Object obj) {
        if (a) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sb = new StringBuilder();
            sb.append("[ (");
            sb.append(fileName);
            sb.append(":");
            sb.append(lineNumber);
            sb.append(")#");
            sb.append(str2);
            sb.append(" ] ");
            String string = obj == null ? "Log with null Object" : obj.toString();
            if (string != null && i != 7) {
                sb.append(string);
            }
            String string2 = sb.toString();
            switch (i) {
                case 1:
                    Log.v(str, string2);
                    break;
                case 2:
                    Log.d(str, string2);
                    break;
                case 3:
                    Log.i(str, string2);
                    break;
                case 4:
                    Log.w(str, string2);
                    break;
                case 5:
                    Log.e(str, string2);
                    break;
                case 6:
                    Log.wtf(str, string2);
                    break;
                case 7:
                    if (TextUtils.isEmpty(string)) {
                        Log.d(str, "Empty or Null json content");
                    } else {
                        String string3 = null;
                        try {
                            if (string.startsWith("{")) {
                                string3 = new JSONObject(string).toString(4);
                            } else if (string.startsWith("[")) {
                                string3 = new JSONArray(string).toString(4);
                            }
                            e(str, true);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string2);
                            String str3 = b;
                            sb2.append(str3);
                            sb2.append(string3);
                            String[] strArrSplit = sb2.toString().split(str3);
                            StringBuilder sb3 = new StringBuilder();
                            for (String str4 : strArrSplit) {
                                sb3.append("║ ");
                                sb3.append(str4);
                                sb3.append(b);
                            }
                            if (sb3.toString().length() > 3200) {
                                Log.w(str, "jsonContent.length = " + sb3.toString().length());
                                int length = sb3.toString().length() / 3200;
                                int i2 = 0;
                                while (i2 <= length) {
                                    int i3 = i2 + 1;
                                    int i4 = i3 * 3200;
                                    if (i4 >= sb3.toString().length()) {
                                        Log.w(str, sb3.toString().substring(i2 * 3200));
                                    } else {
                                        Log.w(str, sb3.toString().substring(i2 * 3200, i4));
                                    }
                                    i2 = i3;
                                }
                            } else {
                                Log.w(str, sb3.toString());
                            }
                            e(str, false);
                        } catch (JSONException e) {
                            c(str, e.getCause().getMessage() + "\n" + string);
                            return;
                        }
                    }
                    break;
            }
        }
    }
}
