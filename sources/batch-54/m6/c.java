package m6;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: AI01392xDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c extends h {
    public c(a6.a aVar) {
        super(aVar);
    }

    @Override // m6.j
    public String d() throws NotFoundException, FormatException {
        if (c().l() >= 48) {
            StringBuilder sb = new StringBuilder();
            f(sb, 8);
            int iF = b().f(48, 2);
            sb.append("(392");
            sb.append(iF);
            sb.append(')');
            sb.append(b().c(50, null).b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
