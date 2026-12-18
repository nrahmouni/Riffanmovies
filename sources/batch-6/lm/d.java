package lm;

import java.net.DatagramPacket;
import java.net.InetAddress;
import org.fourthline.cling.model.UnsupportedDataException;

/* JADX INFO: compiled from: DatagramProcessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface d {
    DatagramPacket a(org.fourthline.cling.model.message.a aVar) throws UnsupportedDataException;

    ll.b b(InetAddress inetAddress, DatagramPacket datagramPacket) throws UnsupportedDataException;
}
