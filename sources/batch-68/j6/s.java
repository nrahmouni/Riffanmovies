package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* JADX INFO: compiled from: UPCAReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class s extends x {
    public final x i = new h();

    @Override // j6.q
    public w5.i a(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return r(this.i.a(bVar, map));
    }

    @Override // j6.x, j6.q
    public w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return r(this.i.b(i, aVar, map));
    }

    @Override // j6.x
    public int k(a6.a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.i.k(aVar, iArr, sb);
    }

    @Override // j6.x
    public w5.i l(int i, a6.a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return r(this.i.l(i, aVar, iArr, map));
    }

    @Override // j6.x
    public BarcodeFormat p() {
        return BarcodeFormat.UPC_A;
    }

    public static w5.i r(w5.i iVar) throws FormatException {
        String strF = iVar.f();
        if (strF.charAt(0) == '0') {
            w5.i iVar2 = new w5.i(strF.substring(1), null, iVar.e(), BarcodeFormat.UPC_A);
            if (iVar.d() != null) {
                iVar2.g(iVar.d());
            }
            return iVar2;
        }
        throw FormatException.getFormatInstance();
    }
}
