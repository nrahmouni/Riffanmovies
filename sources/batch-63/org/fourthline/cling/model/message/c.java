package org.fourthline.cling.model.message;

import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.d;

/* JADX INFO: compiled from: StreamResponseMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c extends UpnpMessage<UpnpResponse> {
    public c(c cVar) {
        super(cVar);
    }

    public c(UpnpResponse.Status status) {
        super(new UpnpResponse(status));
    }

    public c(UpnpResponse upnpResponse) {
        super(upnpResponse);
    }

    public c(String str) {
        super(new UpnpResponse(UpnpResponse.Status.OK), UpnpMessage.BodyType.STRING, str);
    }

    public c(byte[] bArr) {
        super(new UpnpResponse(UpnpResponse.Status.OK), UpnpMessage.BodyType.BYTES, bArr);
    }

    public c(String str, d dVar) {
        this(str);
        j().m(UpnpHeader.Type.CONTENT_TYPE, dVar);
    }

    public c(byte[] bArr, d dVar) {
        this(bArr);
        j().m(UpnpHeader.Type.CONTENT_TYPE, dVar);
    }

    public c(byte[] bArr, om.c cVar) {
        this(bArr, new d(cVar));
    }
}
