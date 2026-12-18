package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: InterfaceMacHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j extends UpnpHeader<byte[]> {
    public j() {
    }

    public j(byte[] bArr) {
        e(bArr);
    }

    public void d(String str) throws InvalidHeaderException {
        byte[] bArrG = pm.b.g(str, ":");
        e(bArrG);
        if (bArrG.length == 6) {
            return;
        }
        throw new InvalidHeaderException("Invalid MAC address: " + str);
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") '" + a() + "'";
    }

    public String a() {
        return pm.b.b((byte[]) b(), ":");
    }
}
