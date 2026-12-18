package rl;

import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    public final ll.c a;

    public ll.c a() {
        return this.a;
    }

    public a(ll.c cVar) {
        this.a = cVar;
    }

    public String b() {
        return a().s(UpnpHeader.Type.USER_AGENT);
    }
}
