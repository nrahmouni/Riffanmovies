package org.fourthline.cling.model.message;

import java.net.URI;
import java.net.URL;

/* JADX INFO: compiled from: StreamRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends UpnpMessage<UpnpRequest> {
    public ll.a g;

    public b(b bVar) {
        super(bVar);
        this.g = bVar.u();
    }

    public ll.a u() {
        return this.g;
    }

    public void w(ll.a aVar) {
        this.g = aVar;
    }

    public b(UpnpRequest upnpRequest) {
        super(upnpRequest);
    }

    public URI v() {
        return ((UpnpRequest) k()).e();
    }

    public void x(URI uri) {
        ((UpnpRequest) k()).f(uri);
    }

    public b(UpnpRequest.Method method, URI uri) {
        super(new UpnpRequest(method, uri));
    }

    public b(UpnpRequest.Method method, URL url) {
        super(new UpnpRequest(method, url));
    }
}
