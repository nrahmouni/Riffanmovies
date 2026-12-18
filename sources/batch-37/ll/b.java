package ll;

import java.net.InetAddress;
import ll.d;
import org.fourthline.cling.model.message.UpnpMessage;

/* JADX INFO: compiled from: IncomingDatagramMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b<O extends d> extends UpnpMessage<O> {
    public InetAddress g;
    public int h;
    public InetAddress i;

    public b(O o, InetAddress inetAddress, int i, InetAddress inetAddress2) {
        super(o);
        this.g = inetAddress;
        this.h = i;
        this.i = inetAddress2;
    }

    public InetAddress u() {
        return this.i;
    }

    public InetAddress v() {
        return this.g;
    }

    public int w() {
        return this.h;
    }

    public b(b<O> bVar) {
        super(bVar);
        this.g = bVar.v();
        this.h = bVar.w();
        this.i = bVar.u();
    }
}
