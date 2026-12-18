package r6;

/* JADX INFO: compiled from: BarcodeRow.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public final byte[] a;
    public int b = 0;

    public void a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.b;
            this.b = i3 + 1;
            c(i3, z);
        }
    }

    public byte[] b(int i) {
        int length = this.a.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.a[i2 / i];
        }
        return bArr;
    }

    public final void c(int i, boolean z) {
        this.a[i] = z ? (byte) 1 : (byte) 0;
    }

    public b(int i) {
        this.a = new byte[i];
    }
}
