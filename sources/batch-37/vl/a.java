package vl;

import java.net.URL;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.protocol.ProtocolCreationException;
import xl.h;
import xl.i;
import xl.j;

/* JADX INFO: compiled from: ProtocolFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface a {
    wl.f a(ql.e eVar);

    j b(kl.c cVar);

    xl.g c(kl.b bVar);

    wl.e d(ql.e eVar);

    wl.g e(UpnpHeader upnpHeader, int i);

    i f(kl.c cVar) throws ProtocolCreationException;

    h g(kl.c cVar);

    xl.f h(jl.d dVar, URL url);

    c i(ll.b bVar) throws ProtocolCreationException;

    d j(org.fourthline.cling.model.message.b bVar) throws ProtocolCreationException;
}
