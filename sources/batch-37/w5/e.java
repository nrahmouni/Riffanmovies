package w5;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import j6.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e implements h {
    public static final h[] c = new h[0];
    public Map<DecodeHintType, ?> a;
    public h[] b;

    public final i b(b bVar) throws NotFoundException {
        h[] hVarArr = this.b;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                try {
                    return hVar.a(bVar, this.a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public i c(b bVar) throws NotFoundException {
        if (this.b == null) {
            d(null);
        }
        return b(bVar);
    }

    public void d(Map<DecodeHintType, ?> map) {
        this.a = map;
        boolean z = true;
        boolean z3 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z3) {
                arrayList.add(new o(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new s6.a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new d6.a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new x5.b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new n6.b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new h6.a());
            }
            if (z && z3) {
                arrayList.add(new o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z3) {
                arrayList.add(new o(map));
            }
            arrayList.add(new s6.a());
            arrayList.add(new d6.a());
            arrayList.add(new x5.b());
            arrayList.add(new n6.b());
            arrayList.add(new h6.a());
            if (z3) {
                arrayList.add(new o(map));
            }
        }
        this.b = (h[]) arrayList.toArray(c);
    }

    @Override // w5.h
    public void reset() {
        h[] hVarArr = this.b;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                hVar.reset();
            }
        }
    }

    @Override // w5.h
    public i a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        d(map);
        return b(bVar);
    }
}
