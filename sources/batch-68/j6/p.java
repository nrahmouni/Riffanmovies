package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatUPCEANReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class p extends q {
    public static final x[] b = new x[0];
    public final x[] a;

    @Override // j6.q
    public void reset() {
        for (x xVar : this.a) {
            xVar.reset();
        }
    }

    public p(Map<DecodeHintType, ?> map) {
        Collection collection;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new h());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new s());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new j());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new z());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new h());
            arrayList.add(new j());
            arrayList.add(new z());
        }
        this.a = (x[]) arrayList.toArray(b);
    }

    @Override // j6.q
    public w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z;
        Collection collection;
        boolean z2;
        int[] iArrO = x.o(aVar);
        for (x xVar : this.a) {
            try {
                w5.i iVarL = xVar.l(i, aVar, iArrO, map);
                if (iVarL.b() == BarcodeFormat.EAN_13 && iVarL.f().charAt(0) == '0') {
                    z = true;
                } else {
                    z = false;
                }
                if (map == null) {
                    collection = null;
                } else {
                    collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                }
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z && z2) {
                    w5.i iVar = new w5.i(iVarL.f().substring(1), iVarL.c(), iVarL.e(), BarcodeFormat.UPC_A);
                    iVar.g(iVarL.d());
                    return iVar;
                }
                return iVarL;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
