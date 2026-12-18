package j6;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;

/* JADX INFO: compiled from: UPCEANExtensionSupport.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class w {
    public static final int[] c = {1, 1, 2};
    public final u a = new u();
    public final v b = new v();

    public w5.i a(int i, a6.a aVar, int i3) throws NotFoundException {
        int[] iArrM = x.m(aVar, i3, false, c);
        try {
            return this.b.b(i, aVar, iArrM);
        } catch (ReaderException unused) {
            return this.a.b(i, aVar, iArrM);
        }
    }
}
