package org.fourthline.cling.model.message;

import java.net.InetAddress;
import ll.d;

/* JADX INFO: compiled from: OutgoingDatagramMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<O extends d> extends UpnpMessage<O> {
    public InetAddress g;
    public int h;
    public ll.c i;

    public ll.c j() {
        return this.i;
    }

    public InetAddress u() {
        return this.g;
    }

    public int v() {
        return this.h;
    }

    public a(O o, InetAddress inetAddress, int i) {
        super(o);
        this.i = new ll.c(false);
        this.g = inetAddress;
        this.h = i;
    }
}
