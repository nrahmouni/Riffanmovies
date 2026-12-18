package u1;

import android.content.Context;
import androidx.annotation.RestrictTo;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseAutoLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f {
    public static final f a = new f();

    public static final void d(Context context) {
        h.b bVar;
        h hVarC;
        if (g2.a.d(f.class)) {
            return;
        }
        try {
            p.g(context, "context");
            if (m.a("com.android.billingclient.api.Purchase") == null || (hVarC = (bVar = h.s).c(context)) == null || !bVar.f().get()) {
                return;
            }
            if (j.d()) {
                hVarC.p("inapp", new Runnable() { // from class: u1.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.e();
                    }
                });
            } else {
                hVarC.o("inapp", new Runnable() { // from class: u1.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.f();
                    }
                });
            }
        } catch (Throwable th2) {
            g2.a.b(th2, f.class);
        }
    }

    public static final void e() {
        if (g2.a.d(f.class)) {
            return;
        }
        try {
            a.c();
        } catch (Throwable th2) {
            g2.a.b(th2, f.class);
        }
    }

    public static final void f() {
        if (g2.a.d(f.class)) {
            return;
        }
        try {
            a.c();
        } catch (Throwable th2) {
            g2.a.b(th2, f.class);
        }
    }

    public final void c() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            j jVar = j.a;
            h.b bVar = h.s;
            j.e(bVar.d(), bVar.e());
            bVar.d().clear();
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
