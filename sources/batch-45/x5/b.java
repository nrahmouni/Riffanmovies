package x5;

import a6.d;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.aztec.decoder.Decoder;
import java.util.List;
import java.util.Map;
import w5.h;
import w5.i;
import w5.j;
import w5.k;

/* JADX INFO: compiled from: AztecReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements h {
    public void reset() {
    }

    public i a(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        NotFoundException e;
        j[] jVarArrB;
        FormatException e2;
        j[] jVarArrB2;
        FormatException formatException;
        k kVar;
        y5.a aVar = new y5.a(bVar.a());
        d dVarC = null;
        try {
            a aVarA = aVar.a(false);
            jVarArrB = aVarA.b();
            try {
                jVarArrB2 = jVarArrB;
                formatException = null;
                dVarC = new Decoder().c(aVarA);
                e = null;
            } catch (FormatException e3) {
                e2 = e3;
                jVarArrB2 = jVarArrB;
                formatException = e2;
                e = null;
            } catch (NotFoundException e4) {
                e = e4;
                jVarArrB2 = jVarArrB;
                formatException = null;
            }
        } catch (FormatException e5) {
            e2 = e5;
            jVarArrB = null;
        } catch (NotFoundException e6) {
            e = e6;
            jVarArrB = null;
        }
        if (dVarC == null) {
            try {
                a aVarA2 = aVar.a(true);
                jVarArrB2 = aVarA2.b();
                dVarC = new Decoder().c(aVarA2);
            } catch (FormatException | NotFoundException e7) {
                if (e != null) {
                    throw e;
                }
                if (formatException != null) {
                    throw formatException;
                }
                throw e7;
            }
        }
        j[] jVarArr = jVarArrB2;
        if (map != null && (kVar = (k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (j jVar : jVarArr) {
                kVar.a(jVar);
            }
        }
        i iVar = new i(dVarC.h(), dVarC.e(), dVarC.c(), jVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
        List listA = dVarC.a();
        if (listA != null) {
            iVar.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = dVarC.b();
        if (strB != null) {
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        return iVar;
    }
}
