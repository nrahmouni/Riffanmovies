package em;

/* JADX INFO: compiled from: PositionInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d {
    public org.fourthline.cling.model.types.b a;
    public String b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f52e;
    public String f;
    public int g;
    public int h;

    public d() {
        this.a = new org.fourthline.cling.model.types.b(0L);
        this.b = "00:00:00";
        this.c = "NOT_IMPLEMENTED";
        this.d = "";
        this.f52e = "00:00:00";
        this.f = "00:00:00";
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
    }

    public String b() {
        return this.f52e;
    }

    public org.fourthline.cling.model.types.b c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public String g() {
        return this.c;
    }

    public String h() {
        return this.d;
    }

    public String toString() {
        return "(PositionInfo) Track: " + c() + " RelTime: " + b() + " Duration: " + d() + " Percent: " + a();
    }

    public int a() {
        long jF = f();
        long jE = e();
        if (jF != 0 && jE != 0) {
            return new Double(jF / (jE / 100.0d)).intValue();
        }
        return 0;
    }

    public long e() {
        if (d() == null) {
            return 0L;
        }
        return il.f.c(d());
    }

    public long f() {
        if (b() != null && !b().equals("NOT_IMPLEMENTED")) {
            return il.f.c(b());
        }
        return 0L;
    }

    public d(long j, String str, String str2, String str3, String str4) {
        this.a = new org.fourthline.cling.model.types.b(0L);
        this.b = "00:00:00";
        this.c = "NOT_IMPLEMENTED";
        this.d = "";
        this.f52e = "00:00:00";
        this.f = "00:00:00";
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
        this.a = new org.fourthline.cling.model.types.b(j);
        this.b = str;
        this.d = str2;
        this.f52e = str3;
        this.f = str4;
    }

    public d(long j, String str, String str2) {
        this.a = new org.fourthline.cling.model.types.b(0L);
        this.b = "00:00:00";
        this.c = "NOT_IMPLEMENTED";
        this.d = "";
        this.f52e = "00:00:00";
        this.f = "00:00:00";
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
        this.a = new org.fourthline.cling.model.types.b(j);
        this.c = str;
        this.d = str2;
    }
}
