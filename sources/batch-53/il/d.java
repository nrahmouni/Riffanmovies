package il;

import java.util.Date;

/* JADX INFO: compiled from: ExpirationDetails.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {
    public static String c = "d";
    public int a;
    public long b;

    public d() {
        this.a = 0;
        this.b = a();
    }

    public boolean d() {
        return e(false);
    }

    public long a() {
        return new Date().getTime() / 1000;
    }

    public int b() {
        return this.a;
    }

    public long c() {
        int i = this.a;
        if (i == 0) {
            return 2147483647L;
        }
        return (this.b + ((long) i)) - a();
    }

    public boolean e(boolean z) {
        int i = this.a;
        if (i != 0) {
            if (this.b + ((long) (i / (z ? 2 : 1))) < a()) {
                return true;
            }
        }
        return false;
    }

    public void f(long j) {
        this.b = j;
    }

    public String toString() {
        return "(" + c + ") MAX AGE: " + this.a;
    }

    public void g() {
        f(a());
    }

    public d(int i) {
        this.a = 0;
        this.b = a();
        this.a = i;
    }
}
