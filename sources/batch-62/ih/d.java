package ih;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d {
    public static final void a(Throwable th, Throwable th2) {
        wh.p.g(th, "<this>");
        wh.p.g(th2, "exception");
        if (th != th2) {
            qh.b.a.a(th, th2);
        }
    }

    public static final String b(Throwable th) {
        wh.p.g(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }
}
