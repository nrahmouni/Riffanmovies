package m6;

/* JADX INFO: compiled from: AI01weightDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class i extends h {
    public abstract void h(StringBuilder sb, int i);

    public abstract int i(int i);

    public i(a6.a aVar) {
        super(aVar);
    }

    public final void j(StringBuilder sb, int i, int i2) {
        int iF = b().f(i, i2);
        h(sb, iF);
        int i3 = i(iF);
        int i4 = 100000;
        for (int i5 = 0; i5 < 5; i5++) {
            if (i3 / i4 == 0) {
                sb.append('0');
            }
            i4 /= 10;
        }
        sb.append(i3);
    }
}
