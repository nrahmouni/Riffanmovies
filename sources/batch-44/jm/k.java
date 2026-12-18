package jm;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.model.UnsupportedDataException;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: PullGENAEventProcessorImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Alternative
public class k extends g {
    public static Logger b = Logger.getLogger(lm.e.class.getName());

    @Override // jm.g
    public void b(ol.a aVar) throws UnsupportedDataException {
        b.fine("Reading body of: " + aVar);
        if (b.isLoggable(Level.FINER)) {
            b.finer("===================================== GENA BODY BEGIN ============================================");
            b.finer(aVar.e() != null ? aVar.e().toString() : null);
            b.finer("-===================================== GENA BODY END ============================================");
        }
        String strD = d(aVar);
        try {
            k(qm.c.b(strD), aVar);
        } catch (Exception e) {
            throw new UnsupportedDataException("Can't transform message payload: " + e.getMessage(), e, strD);
        }
    }

    public void k(XmlPullParser xmlPullParser, ol.a aVar) throws Exception {
        ql.m[] mVarArrI = aVar.z().i();
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                if (next == 2 && xmlPullParser.getName().equals("property")) {
                    l(xmlPullParser, aVar, mVarArrI);
                }
            } else {
                return;
            }
        }
    }

    public void l(XmlPullParser xmlPullParser, ol.a aVar, ql.m[] mVarArr) throws Exception {
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                for (ql.m mVar : mVarArr) {
                    if (mVar.b().equals(name)) {
                        b.fine("Reading state variable value: " + name);
                        aVar.A().add(new tl.d(mVar, xmlPullParser.nextText()));
                        break;
                    }
                }
            }
            if (next != 1) {
                if (next == 3 && xmlPullParser.getName().equals("property")) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
