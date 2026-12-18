package d2;

import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.j0;
import fi.y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.text.Regex;
import o1.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: InstrumentUtility.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class j {
    public static final j a = new j();

    public static final String h(Throwable th) {
        Throwable th2 = null;
        if (th == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        while (th != null && th != th2) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            p.f(stackTrace, "t.stackTrace");
            int i = 0;
            int length = stackTrace.length;
            while (i < length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                i++;
                jSONArray.put(stackTraceElement.toString());
            }
            th2 = th;
            th = th.getCause();
        }
        return jSONArray.toString();
    }

    public static final boolean j(Throwable th) {
        if (th == null) {
            return false;
        }
        Throwable th2 = null;
        while (th != null && th != th2) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            p.f(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i = 0;
            while (i < length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                i++;
                p.f(stackTraceElement, "element");
                if (i(stackTraceElement)) {
                    return true;
                }
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    public static final boolean k(Thread thread) {
        StackTraceElement[] stackTrace;
        if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                p.f(stackTraceElement, "element");
                if (i(stackTraceElement)) {
                    String className = stackTraceElement.getClassName();
                    p.f(className, "element.className");
                    if (!y.O(className, "com.facebook.appevents.codeless", false, 2, null)) {
                        String className2 = stackTraceElement.getClassName();
                        p.f(className2, "element.className");
                        if (!y.O(className2, "com.facebook.appevents.suggestedevents", false, 2, null)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    p.f(methodName, "element.methodName");
                    if (y.O(methodName, "onClick", false, 2, null)) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        p.f(methodName2, "element.methodName");
                        if (y.O(methodName2, "onItemClick", false, 2, null)) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            p.f(methodName3, "element.methodName");
                            if (!y.O(methodName3, "onTouch", false, 2, null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final String e(Throwable th) {
        if (th == null) {
            return null;
        }
        return th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
    }

    public static final String g(Thread thread) {
        p.g(thread, "thread");
        StackTraceElement[] stackTrace = thread.getStackTrace();
        JSONArray jSONArray = new JSONArray();
        p.f(stackTrace, "stackTrace");
        int length = stackTrace.length;
        int i = 0;
        while (i < length) {
            StackTraceElement stackTraceElement = stackTrace[i];
            i++;
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }

    public static final boolean i(StackTraceElement stackTraceElement) {
        p.g(stackTraceElement, "element");
        String className = stackTraceElement.getClassName();
        p.f(className, "element.className");
        if (!y.O(className, "com.facebook", false, 2, null)) {
            String className2 = stackTraceElement.getClassName();
            p.f(className2, "element.className");
            if (!y.O(className2, "com.meta", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean m(File file, String str) {
        p.f(str, "name");
        v vVar = v.a;
        String str2 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1));
        p.f(str2, "java.lang.String.format(format, *args)");
        return new Regex(str2).matches(str);
    }

    public static final boolean o(File file, String str) {
        p.f(str, "name");
        v vVar = v.a;
        String str2 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1));
        p.f(str2, "java.lang.String.format(format, *args)");
        return new Regex(str2).matches(str);
    }

    public static final boolean q(File file, String str) {
        p.f(str, "name");
        v vVar = v.a;
        String str2 = String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
        p.f(str2, "java.lang.String.format(format, *args)");
        return new Regex(str2).matches(str);
    }

    public static final void s(String str, JSONArray jSONArray, GraphRequest.b bVar) {
        p.g(jSONArray, "reports");
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject jSONObjectA = j0.A();
            if (jSONObjectA != null) {
                Iterator<String> itKeys = jSONObjectA.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectA.get(next));
                }
            }
            GraphRequest.c cVar = GraphRequest.n;
            v vVar = v.a;
            String str2 = String.format("%s/instruments", Arrays.copyOf(new Object[]{t.m()}, 1));
            p.f(str2, "java.lang.String.format(format, *args)");
            cVar.A(null, str2, jSONObject, bVar).l();
        } catch (JSONException unused) {
        }
    }

    public static final boolean d(String str) {
        File fileF = f();
        if (fileF != null && str != null) {
            return new File(fileF, str).delete();
        }
        return false;
    }

    public static final File f() {
        File file = new File(t.l().getCacheDir(), "instrument");
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file;
    }

    public static final File[] l() {
        File fileF = f();
        if (fileF == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileF.listFiles(new FilenameFilter() { // from class: d2.i
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return j.m(file, str);
            }
        });
        if (fileArrListFiles == null) {
            return new File[0];
        }
        return fileArrListFiles;
    }

    public static final File[] n() {
        File fileF = f();
        if (fileF == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileF.listFiles(new FilenameFilter() { // from class: d2.h
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return j.o(file, str);
            }
        });
        if (fileArrListFiles == null) {
            return new File[0];
        }
        return fileArrListFiles;
    }

    public static final File[] p() {
        File fileF = f();
        if (fileF == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileF.listFiles(new FilenameFilter() { // from class: d2.g
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return j.q(file, str);
            }
        });
        if (fileArrListFiles == null) {
            return new File[0];
        }
        return fileArrListFiles;
    }

    public static final JSONObject r(String str, boolean z) {
        File fileF = f();
        if (fileF != null && str != null) {
            try {
                return new JSONObject(j0.n0(new FileInputStream(new File(fileF, str))));
            } catch (Exception unused) {
                if (z) {
                    d(str);
                }
            }
        }
        return null;
    }

    public static final void t(String str, String str2) {
        File fileF = f();
        if (fileF != null && str != null && str2 != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(fileF, str));
                byte[] bytes = str2.getBytes(fi.c.b);
                p.f(bytes, "(this as java.lang.String).getBytes(charset)");
                fileOutputStream.write(bytes);
                fileOutputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
