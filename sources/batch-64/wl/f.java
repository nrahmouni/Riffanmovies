package wl;

import java.util.logging.Logger;
import org.fourthline.cling.model.types.NotificationSubtype;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: SendingNotificationByebye.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f extends d {
    public static final Logger e = Logger.getLogger(d.class.getName());

    @Override // wl.d
    public void a() throws RouterException {
        e.fine("Sending byebye messages (" + g() + " times) for: " + h());
        super.a();
    }

    @Override // wl.d
    public NotificationSubtype i() {
        return NotificationSubtype.BYEBYE;
    }

    public f(bl.b bVar, ql.e eVar) {
        super(bVar, eVar);
    }
}
