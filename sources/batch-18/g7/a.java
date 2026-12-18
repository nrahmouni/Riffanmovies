package g7;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Callable;
import lg.q;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static final CallableC0010a a;
    public static final Callable<Boolean> b;
    public static final q<Object> c;

    /* JADX INFO: renamed from: g7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Functions.java */
    public static final class CallableC0010a implements Callable<Boolean>, q<Object> {
        public final Boolean a;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            return this.a;
        }

        public boolean test(Object obj) throws Exception {
            return this.a.booleanValue();
        }

        public CallableC0010a(Boolean bool) {
            this.a = bool;
        }
    }

    static {
        CallableC0010a callableC0010a = new CallableC0010a(Boolean.TRUE);
        a = callableC0010a;
        b = callableC0010a;
        c = callableC0010a;
    }
}
