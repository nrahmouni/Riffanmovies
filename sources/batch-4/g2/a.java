package g2;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.instrument.InstrumentData;
import d2.b;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: CrashShieldHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static final a a = new a();
    public static final Set<Object> b = Collections.newSetFromMap(new WeakHashMap());
    public static boolean c;

    /* JADX INFO: renamed from: g2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrashShieldHandler.kt */
    public static final class RunnableC0005a implements Runnable {
        public final /* synthetic */ Throwable a;

        public RunnableC0005a(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.d(this)) {
                return;
            }
            try {
                throw new RuntimeException(this.a);
            } catch (Throwable th) {
                a.b(th, this);
            }
        }
    }

    public static final void a() {
        c = true;
    }

    @VisibleForTesting
    public static final boolean c() {
        return false;
    }

    public static final void b(Throwable th, Object obj) {
        p.g(obj, "o");
        if (c) {
            b.add(obj);
            if (t.p()) {
                b.c(th);
                InstrumentData.a aVar = InstrumentData.a.a;
                InstrumentData.a.b(th, InstrumentData.Type.CrashShield).g();
            }
            e(th);
        }
    }

    public static final boolean d(Object obj) {
        p.g(obj, "o");
        return b.contains(obj);
    }

    @VisibleForTesting
    public static final void e(Throwable th) {
        if (c()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0005a(th));
        }
    }
}
