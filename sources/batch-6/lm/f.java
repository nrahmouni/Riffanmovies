package lm;

import java.net.NetworkInterface;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: compiled from: MulticastReceiver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface f<C> extends Runnable {
    void k(NetworkInterface networkInterface, im.a aVar, g gVar, d dVar) throws InitializationException;

    void stop();
}
