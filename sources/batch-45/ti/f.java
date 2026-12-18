package ti;

import java.lang.annotation.Annotation;
import java.util.List;
import jh.s;

/* JADX INFO: compiled from: SerialDescriptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface f {
    boolean b();

    int c(String str);

    f d(int i);

    int e();

    String f(int i);

    List<Annotation> g(int i);

    List<Annotation> getAnnotations();

    h getKind();

    String h();

    boolean i(int i);

    boolean isInline();

    /* JADX INFO: compiled from: SerialDescriptor.kt */
    public static final class a {
        public static boolean b(f fVar) {
            return false;
        }

        public static boolean c(f fVar) {
            return false;
        }

        public static List<Annotation> a(f fVar) {
            return s.h();
        }
    }
}
