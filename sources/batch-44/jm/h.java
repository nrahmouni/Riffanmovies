package jm;

import java.net.InetAddress;

/* JADX INFO: compiled from: MulticastReceiverConfigurationImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h {
    public InetAddress a;
    public int b;
    public int c;

    public h(InetAddress inetAddress, int i, int i2) {
        this.a = inetAddress;
        this.b = i;
        this.c = i2;
    }

    public InetAddress a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public h(InetAddress inetAddress, int i) {
        this(inetAddress, i, 640);
    }
}
