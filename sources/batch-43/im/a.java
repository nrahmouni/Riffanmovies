package im;

import il.h;
import java.net.InetAddress;
import java.util.List;
import lm.m;
import org.fourthline.cling.model.message.c;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: Router.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface a {
    vl.a a();

    void b(org.fourthline.cling.model.message.a aVar) throws RouterException;

    c c(org.fourthline.cling.model.message.b bVar) throws RouterException;

    List<h> d(InetAddress inetAddress) throws RouterException;

    void e(m mVar);

    boolean enable() throws RouterException;

    void f(ll.b bVar);

    bl.c getConfiguration();

    void shutdown() throws RouterException;
}
