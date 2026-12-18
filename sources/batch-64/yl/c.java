package yl;

import java.net.URI;
import java.util.Collection;
import org.fourthline.cling.registry.RegistrationException;
import ql.j;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: Registry.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface c {
    ql.a A(z zVar, boolean z);

    void B(kl.b bVar);

    <T extends sl.c> T C(Class<T> cls, URI uri) throws IllegalArgumentException;

    void D(ql.i iVar) throws RegistrationException;

    kl.b a(String str);

    boolean b(ql.i iVar);

    Collection<ql.a> c();

    sl.c d(URI uri) throws IllegalArgumentException;

    void e(kl.c cVar);

    boolean f(kl.b bVar);

    void g(kl.c cVar);

    Collection<g> getListeners();

    Collection<sl.c> getResources();

    <T extends sl.c> Collection<T> getResources(Class<T> cls);

    ql.i h(z zVar, boolean z);

    void i(kl.c cVar);

    boolean j(ql.i iVar);

    void k(g gVar);

    kl.c l(String str);

    boolean m(z zVar);

    il.c n(z zVar);

    Collection<ql.a> o(s sVar);

    kl.c p(String str);

    boolean q(ql.e eVar);

    boolean r(kl.b bVar);

    void s(ql.i iVar, Exception exc);

    void shutdown();

    void t(kl.c cVar);

    void u(ql.e eVar) throws RegistrationException;

    boolean update(j jVar);

    Collection<ql.a> v(ul.j jVar);

    Collection<ql.e> w();

    void x(g gVar);

    void y(kl.c cVar);

    ql.e z(z zVar, boolean z);
}
