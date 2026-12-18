package w0;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {
    public a a;
    public j1.b b;

    public void a(String str) {
        g(3, str);
    }

    public void b(String str) {
        g(6, str);
    }

    public void c(String str, Throwable th) {
        h(6, str, th);
    }

    public void d(String str, Object... objArr) {
        i(6, str, objArr);
    }

    public void f(String str) {
        g(4, str);
    }

    public void k(String str) {
        g(5, str);
    }

    public final String e(String str, Object... objArr) {
        if (str != null) {
            return String.format(str, objArr);
        }
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(objArr[i]);
        }
        return sb.toString();
    }

    public void g(int i, String str) {
        if (i < this.a.a) {
            return;
        }
        j(i, str);
    }

    public final void h(int i, String str, Throwable th) {
        String str2;
        if (i < this.a.a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (str == null || str.length() == 0) {
            str2 = "";
        } else {
            str2 = str + h1.c.a;
        }
        sb.append(str2);
        sb.append(this.a.j.a(th));
        j(i, sb.toString());
    }

    public final void i(int i, String str, Object... objArr) {
        if (i < this.a.a) {
            return;
        }
        j(i, e(str, objArr));
    }

    public final void j(int i, String str) {
        String strA;
        String string;
        a aVar = this.a;
        String str2 = aVar.b;
        String strA2 = aVar.c ? aVar.k.a(Thread.currentThread()) : null;
        a aVar2 = this.a;
        if (aVar2.d) {
            e1.b bVar = aVar2.l;
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            a aVar3 = this.a;
            strA = bVar.a(i1.a.b(stackTrace, aVar3.e, aVar3.f));
        } else {
            strA = null;
        }
        if (this.a.o != null) {
            b bVar2 = new b(i, str2, strA2, strA, str);
            for (g1.a aVar4 : this.a.o) {
                bVar2 = aVar4.a(bVar2);
                if (bVar2 == null) {
                    return;
                }
                if (bVar2.b == null || bVar2.c == null) {
                    throw new IllegalStateException("Interceptor " + aVar4 + " should not remove the tag or message of a log, if you don't want to print this log, just return a null when intercept.");
                }
            }
            i = bVar2.a;
            str2 = bVar2.b;
            strA2 = bVar2.d;
            strA = bVar2.e;
            str = bVar2.c;
        }
        j1.b bVar3 = this.b;
        a aVar5 = this.a;
        if (aVar5.g) {
            string = aVar5.m.a(new String[]{strA2, strA, str});
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(strA2 != null ? strA2 + h1.c.a : "");
            sb.append(strA != null ? strA + h1.c.a : "");
            sb.append(str);
            string = sb.toString();
        }
        bVar3.a(i, str2, string);
    }

    public d(a aVar, j1.b bVar) {
        this.a = aVar;
        this.b = bVar;
    }
}
