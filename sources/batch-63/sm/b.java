package sm;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: ReLinker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b {

    /* JADX INFO: compiled from: ReLinker.java */
    public interface a {
        void a(Context context, String[] strArr, String str, File file, sm.c cVar);
    }

    /* JADX INFO: renamed from: sm.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReLinker.java */
    public interface InterfaceC0019b {
        String a(String str);

        String[] b();

        void c(String str);

        void d(String str);

        String e(String str);
    }

    /* JADX INFO: compiled from: ReLinker.java */
    public interface c {
        void a(Throwable th);

        void success();
    }

    /* JADX INFO: compiled from: ReLinker.java */
    public interface d {
        void e(String str);
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new sm.c().f(context, str, str2, cVar);
    }
}
