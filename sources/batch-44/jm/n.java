package jm;

import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.model.UnsupportedDataException;

/* JADX INFO: compiled from: RecoveringSOAPActionProcessorImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Alternative
public class n extends l {
    public static Logger c = Logger.getLogger(lm.h.class.getName());

    @Override // jm.l, jm.o
    public void a(ml.c cVar, jl.d dVar) throws UnsupportedDataException {
        try {
            super.a(cVar, dVar);
        } catch (UnsupportedDataException e) {
            if (cVar.c()) {
                c.warning("Trying to recover from invalid SOAP XML response: " + e);
                String strC = qm.c.c(i(cVar));
                if (strC.endsWith("</s:Envelop")) {
                    strC = strC + "e>";
                }
                try {
                    cVar.b(strC);
                    super.a(cVar, dVar);
                    return;
                } catch (UnsupportedDataException e2) {
                    N(dVar, e, e2);
                    return;
                }
            }
            throw e;
        }
    }

    @Override // jm.l, jm.o
    public void d(ml.b bVar, jl.d dVar) throws UnsupportedDataException {
        try {
            super.d(bVar, dVar);
        } catch (UnsupportedDataException e) {
            if (bVar.c()) {
                c.warning("Trying to recover from invalid SOAP XML request: " + e);
                try {
                    bVar.b(qm.c.c(i(bVar)));
                    super.d(bVar, dVar);
                    return;
                } catch (UnsupportedDataException e2) {
                    N(dVar, e, e2);
                    return;
                }
            }
            throw e;
        }
    }

    public void N(jl.d dVar, UnsupportedDataException unsupportedDataException, UnsupportedDataException unsupportedDataException2) throws UnsupportedDataException {
        throw unsupportedDataException;
    }
}
