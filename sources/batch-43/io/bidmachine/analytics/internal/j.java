package io.bidmachine.analytics.internal;

import android.content.Context;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class j<Config> {
    public static final a c = new a(null);
    private final Object a = new Object();
    private b b = b.EMPTY;

    public enum b {
        EMPTY,
        CREATED,
        ENABLED,
        DISABLED,
        DESTROYED
    }

    public abstract String a();

    public final void a(Config config) {
        synchronized (this.a) {
            b bVar = this.b;
            if (bVar == b.CREATED || bVar == b.DISABLED) {
                b(config);
                this.b = b.DISABLED;
                ih.s sVar = ih.s.a;
            }
        }
    }

    public abstract void b(Config config);

    public abstract void d(Context context);

    public abstract void e(Context context);

    public abstract void f(Context context);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final void a(Context context) {
        synchronized (this.a) {
            if (this.b != b.EMPTY) {
                return;
            }
            d(context);
            this.b = b.CREATED;
            ih.s sVar = ih.s.a;
        }
    }

    public final void b(Context context) {
        synchronized (this.a) {
            if (this.b != b.ENABLED) {
                return;
            }
            try {
                Result.a aVar = Result.Companion;
                e(context);
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
            this.b = b.DISABLED;
            ih.s sVar = ih.s.a;
        }
    }

    public final void c(Context context) {
        synchronized (this.a) {
            if (this.b != b.DISABLED) {
                return;
            }
            try {
                Result.a aVar = Result.Companion;
                f(context);
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
            this.b = b.ENABLED;
            ih.s sVar = ih.s.a;
        }
    }
}
