package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: ContentTypeHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d extends UpnpHeader<om.c> {
    public static final om.c c = om.c.f("text/xml");
    public static final om.c d = om.c.f("text/xml;charset=\"utf-8\"");

    public d() {
        e(c);
    }

    public d(om.c cVar) {
        e(cVar);
    }

    public String a() {
        return ((om.c) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        e(om.c.f(str));
    }

    public boolean f() {
        if (b() != null && ((om.c) b()).getType().equals(c.getType())) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (f() && ((om.c) b()).c().equals(c.c())) {
            return true;
        }
        return false;
    }
}
