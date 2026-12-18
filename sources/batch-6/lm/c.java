package lm;

import java.net.InetAddress;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: compiled from: DatagramIO.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface c<C> extends Runnable {
    void b(org.fourthline.cling.model.message.a aVar);

    void j(InetAddress inetAddress, im.a aVar, d dVar) throws InitializationException;

    void stop();
}
