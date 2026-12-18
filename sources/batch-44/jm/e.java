package jm;

import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;

/* JADX INFO: compiled from: DatagramProcessorImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e implements lm.d {
    public static Logger a = Logger.getLogger(lm.d.class.getName());

    public DatagramPacket a(org.fourthline.cling.model.message.a aVar) throws UnsupportedDataException {
        StringBuilder sb2 = new StringBuilder();
        ll.d dVarK = aVar.k();
        if (dVarK instanceof UpnpRequest) {
            sb2.append(((UpnpRequest) dVarK).c());
            sb2.append(" * ");
            sb2.append("HTTP/1.");
            sb2.append(dVarK.a());
            sb2.append("\r\n");
        } else {
            if (!(dVarK instanceof UpnpResponse)) {
                throw new UnsupportedDataException("Message operation is not request or response, don't know how to process: " + aVar);
            }
            UpnpResponse upnpResponse = (UpnpResponse) dVarK;
            sb2.append("HTTP/1.");
            sb2.append(dVarK.a());
            sb2.append(" ");
            sb2.append(upnpResponse.d());
            sb2.append(" ");
            sb2.append(upnpResponse.e());
            sb2.append("\r\n");
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) sb2);
        sb3.append(aVar.j().toString());
        sb3.append("\r\n");
        if (a.isLoggable(Level.FINER)) {
            a.finer("Writing message data for: " + aVar);
            a.finer("---------------------------------------------------------------------------------");
            a.finer(sb3.toString().substring(0, sb3.length() + (-2)));
            a.finer("---------------------------------------------------------------------------------");
        }
        try {
            byte[] bytes = sb3.toString().getBytes("US-ASCII");
            a.fine("Writing new datagram packet with " + bytes.length + " bytes for: " + aVar);
            return new DatagramPacket(bytes, bytes.length, aVar.u(), aVar.v());
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedDataException("Can't convert message content to US-ASCII: " + e.getMessage(), e, sb3);
        }
    }

    public ll.b b(InetAddress inetAddress, DatagramPacket datagramPacket) throws UnsupportedDataException {
        try {
            if (a.isLoggable(Level.FINER)) {
                a.finer("===================================== DATAGRAM BEGIN ============================================");
                a.finer(new String(datagramPacket.getData(), "UTF-8"));
                a.finer("-===================================== DATAGRAM END =============================================");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(datagramPacket.getData());
            String[] strArrSplit = nm.a.i(byteArrayInputStream).split(" ");
            return strArrSplit[0].startsWith("HTTP/1.") ? d(inetAddress, datagramPacket, byteArrayInputStream, Integer.valueOf(strArrSplit[1]).intValue(), strArrSplit[2], strArrSplit[0]) : c(inetAddress, datagramPacket, byteArrayInputStream, strArrSplit[0], strArrSplit[2]);
        } catch (Exception e) {
            throw new UnsupportedDataException("Could not parse headers: " + e, e, datagramPacket.getData());
        }
    }

    public ll.b c(InetAddress inetAddress, DatagramPacket datagramPacket, ByteArrayInputStream byteArrayInputStream, String str, String str2) throws Exception {
        ll.c cVar = new ll.c(byteArrayInputStream);
        UpnpRequest upnpRequest = new UpnpRequest(UpnpRequest.Method.getByHttpName(str));
        upnpRequest.b(str2.toUpperCase(Locale.ROOT).equals("HTTP/1.1") ? 1 : 0);
        ll.b bVar = new ll.b(upnpRequest, datagramPacket.getAddress(), datagramPacket.getPort(), inetAddress);
        bVar.t(cVar);
        return bVar;
    }

    public ll.b d(InetAddress inetAddress, DatagramPacket datagramPacket, ByteArrayInputStream byteArrayInputStream, int i, String str, String str2) throws Exception {
        ll.c cVar = new ll.c(byteArrayInputStream);
        UpnpResponse upnpResponse = new UpnpResponse(i, str);
        upnpResponse.b(str2.toUpperCase(Locale.ROOT).equals("HTTP/1.1") ? 1 : 0);
        ll.b bVar = new ll.b(upnpResponse, datagramPacket.getAddress(), datagramPacket.getPort(), inetAddress);
        bVar.t(cVar);
        return bVar;
    }
}
