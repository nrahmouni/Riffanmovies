package q7;

import android.content.ContentValues;
import java.util.List;
import t7.f;

/* JADX INFO: compiled from: ConnectionModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;

    public String toString() {
        return f.o("id[%d] index[%d] range[%d, %d) current offset(%d)", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.e), Long.valueOf(this.d)});
    }

    public long a() {
        return this.d;
    }

    public long b() {
        return this.e;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public long e() {
        return this.c;
    }

    public void g(long j2) {
        this.d = j2;
    }

    public void h(long j2) {
        this.e = j2;
    }

    public void i(int i) {
        this.a = i;
    }

    public void j(int i) {
        this.b = i;
    }

    public void k(long j2) {
        this.c = j2;
    }

    public ContentValues l() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.a));
        contentValues.put("connectionIndex", Integer.valueOf(this.b));
        contentValues.put("startOffset", Long.valueOf(this.c));
        contentValues.put("currentOffset", Long.valueOf(this.d));
        contentValues.put("endOffset", Long.valueOf(this.e));
        return contentValues;
    }

    public static long f(List<a> list) {
        long jA = 0;
        for (a aVar : list) {
            jA += aVar.a() - aVar.e();
        }
        return jA;
    }
}
