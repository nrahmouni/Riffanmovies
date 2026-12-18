package ci;

import java.lang.Comparable;
import wh.p;

/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface d<T extends Comparable<? super T>> {

    /* JADX INFO: compiled from: Range.kt */
    public static final class a {
        public static <T extends Comparable<? super T>> boolean a(d<T> dVar, T t) {
            p.g(t, "value");
            return t.compareTo(dVar.getStart()) >= 0 && t.compareTo(dVar.getEndInclusive()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean b(d<T> dVar) {
            if (dVar.getStart().compareTo(dVar.getEndInclusive()) > 0) {
                return true;
            }
            return false;
        }
    }

    T getEndInclusive();

    T getStart();
}
