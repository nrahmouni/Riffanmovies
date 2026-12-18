package g6;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h {
    public final String a;
    public SymbolShapeHint b;
    public w5.c c;
    public w5.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StringBuilder f54e;
    public int f;
    public int g;
    public k h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f55i;

    public void j() {
        this.g = -1;
    }

    public void k() {
        this.h = null;
    }

    public int a() {
        return this.f54e.length();
    }

    public StringBuilder b() {
        return this.f54e;
    }

    public char c() {
        return this.a.charAt(this.f);
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.g;
    }

    public k g() {
        return this.h;
    }

    public final int h() {
        return this.a.length() - this.f55i;
    }

    public boolean i() {
        return this.f < h();
    }

    public void l(w5.c cVar, w5.c cVar2) {
        this.c = cVar;
        this.d = cVar2;
    }

    public void m(int i2) {
        this.f55i = i2;
    }

    public void n(SymbolShapeHint symbolShapeHint) {
        this.b = symbolShapeHint;
    }

    public void o(int i2) {
        this.g = i2;
    }

    public void q(int i2) {
        k kVar = this.h;
        if (kVar == null || i2 > kVar.a()) {
            this.h = k.l(i2, this.b, this.c, this.d, true);
        }
    }

    public void r(char c) {
        this.f54e.append(c);
    }

    public void s(String str) {
        this.f54e.append(str);
    }

    public h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i2 = 0; i2 < length; i2++) {
            char c = (char) (bytes[i2] & 255);
            if (c == '?' && str.charAt(i2) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.a = sb.toString();
        this.b = SymbolShapeHint.FORCE_NONE;
        this.f54e = new StringBuilder(str.length());
        this.g = -1;
    }

    public int f() {
        return h() - this.f;
    }

    public void p() {
        q(a());
    }
}
