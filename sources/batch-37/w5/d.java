package w5;

/* JADX INFO: compiled from: LuminanceSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class d {
    public final int a;
    public final int b;

    public abstract byte[] b();

    public abstract byte[] c(int i, byte[] bArr);

    public boolean e() {
        return false;
    }

    public final int a() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public d f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c;
        int i = this.a;
        byte[] bArrC = new byte[i];
        StringBuilder sb = new StringBuilder(this.b * (i + 1));
        for (int i2 = 0; i2 < this.b; i2++) {
            bArrC = c(i2, bArrC);
            for (int i3 = 0; i3 < this.a; i3++) {
                int i4 = bArrC[i3] & 255;
                if (i4 < 64) {
                    c = '#';
                } else if (i4 < 128) {
                    c = '+';
                } else {
                    c = i4 < 192 ? '.' : ' ';
                }
                sb.append(c);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public d(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
