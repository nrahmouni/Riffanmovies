package xi;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v extends ui.a {
    public final a a;
    public final yi.c b;

    public v(a aVar, wi.a aVar2) {
        wh.p.g(aVar, "lexer");
        wh.p.g(aVar2, "json");
        this.a = aVar;
        this.b = aVar2.a();
    }

    public byte H() {
        a aVar = this.a;
        String strS = aVar.s();
        try {
            return fi.i0.a(strS);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'UByte' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public yi.c a() {
        return this.b;
    }

    public long i() {
        a aVar = this.a;
        String strS = aVar.s();
        try {
            return fi.i0.g(strS);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'ULong' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public short k() {
        a aVar = this.a;
        String strS = aVar.s();
        try {
            return fi.i0.j(strS);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'UShort' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public int p(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }

    public int w() {
        a aVar = this.a;
        String strS = aVar.s();
        try {
            return fi.i0.d(strS);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'UInt' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
