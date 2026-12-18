package m6;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: AI01393xDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends h {
    public d(a6.a aVar) {
        super(aVar);
    }

    @Override // m6.j
    public String d() throws NotFoundException, FormatException {
        if (c().l() >= 48) {
            StringBuilder sb = new StringBuilder();
            f(sb, 8);
            int iF = b().f(48, 2);
            sb.append("(393");
            sb.append(iF);
            sb.append(')');
            int iF2 = b().f(50, 10);
            if (iF2 / 100 == 0) {
                sb.append('0');
            }
            if (iF2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(iF2);
            sb.append(b().c(60, null).b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
