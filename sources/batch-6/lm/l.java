package lm;

import java.net.InetAddress;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: compiled from: StreamServer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface l<C> extends Runnable {
    void C(InetAddress inetAddress, im.a aVar) throws InitializationException;

    void stop();

    int t();
}
