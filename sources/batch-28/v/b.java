package v;

import android.util.Log;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static boolean f;
    public final String a;
    public static final a b = new a(null);
    public static String c = "DLNA_";
    public static boolean d = true;
    public static int e = 30;
    public static InterfaceC0030b g = new v.a();

    /* JADX INFO: compiled from: Logger.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final b a(String str) {
            p.g(str, "tag");
            return new b(str);
        }
    }

    /* JADX INFO: renamed from: v.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Logger.kt */
    public interface InterfaceC0030b {
        void a(int i, String str, CharSequence charSequence, Throwable th);
    }

    public b(String str) {
        p.g(str, "tag");
        this.a = str;
    }

    public static /* synthetic */ void c(b bVar, CharSequence charSequence, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        bVar.b(charSequence, th);
    }

    public static /* synthetic */ void f(b bVar, CharSequence charSequence, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        bVar.e(charSequence, th);
    }

    public static final void g(int i, String str, CharSequence charSequence, Throwable th) {
        p.g(str, "tag");
        p.g(charSequence, "message");
        if (th != null) {
            if (i == 10) {
                Log.v(str, charSequence.toString(), th);
                return;
            }
            if (i == 20) {
                Log.d(str, charSequence.toString(), th);
                return;
            }
            if (i == 30) {
                Log.i(str, charSequence.toString(), th);
                return;
            } else if (i == 40) {
                Log.w(str, charSequence.toString(), th);
                return;
            } else {
                if (i != 50) {
                    return;
                }
                Log.e(str, charSequence.toString(), th);
                return;
            }
        }
        if (i == 10) {
            Log.v(str, charSequence.toString());
            return;
        }
        if (i == 20) {
            Log.d(str, charSequence.toString());
            return;
        }
        if (i == 30) {
            Log.i(str, charSequence.toString());
        } else if (i == 40) {
            Log.w(str, charSequence.toString());
        } else {
            if (i != 50) {
                return;
            }
            Log.e(str, charSequence.toString());
        }
    }

    public static /* synthetic */ void i(b bVar, CharSequence charSequence, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        bVar.h(charSequence, th);
    }

    public final void b(CharSequence charSequence, Throwable th) {
        p.g(charSequence, "message");
        if (!d || 50 < e) {
            return;
        }
        g.a(50, d(), charSequence, th);
    }

    public final String d() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        sb.append(this.a);
        if (f) {
            str = '[' + Thread.currentThread().getName() + ']';
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    public final void e(CharSequence charSequence, Throwable th) {
        p.g(charSequence, "message");
        if (!d || 30 < e) {
            return;
        }
        g.a(30, d(), charSequence, th);
    }

    public final void h(CharSequence charSequence, Throwable th) {
        p.g(charSequence, "message");
        if (!d || 40 < e) {
            return;
        }
        g.a(40, d(), charSequence, th);
    }
}
