package lm;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: NetworkAddressFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface g {
    Iterator<InetAddress> a();

    InetAddress b(NetworkInterface networkInterface, boolean z, InetAddress inetAddress) throws IllegalStateException;

    boolean c();

    InetAddress d();

    int e();

    Iterator<NetworkInterface> f();

    int g();

    byte[] h(InetAddress inetAddress);
}
