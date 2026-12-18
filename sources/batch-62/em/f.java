package em;

import org.fourthline.cling.support.model.TransportState;
import org.fourthline.cling.support.model.TransportStatus;

/* JADX INFO: compiled from: TransportInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f {
    public TransportState a;
    public TransportStatus b;
    public String c;

    public f() {
        this.a = TransportState.NO_MEDIA_PRESENT;
        this.b = TransportStatus.OK;
        this.c = "1";
    }

    public String a() {
        return this.c;
    }

    public TransportState b() {
        return this.a;
    }

    public TransportStatus c() {
        return this.b;
    }

    public f(TransportState transportState, TransportStatus transportStatus, String str) {
        this.a = TransportState.NO_MEDIA_PRESENT;
        TransportStatus transportStatus2 = TransportStatus.OK;
        this.a = transportState;
        this.b = transportStatus;
        this.c = str;
    }
}
