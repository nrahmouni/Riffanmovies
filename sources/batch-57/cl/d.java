package cl;

import android.os.Build;
import gl.f;
import il.g;
import il.i;
import java.util.concurrent.ExecutorService;
import jm.m;
import jm.n;
import lm.h;
import lm.j;
import lm.l;
import org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl;

/* JADX INFO: compiled from: AndroidUpnpServiceConfiguration.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d extends bl.a {

    /* JADX INFO: compiled from: AndroidUpnpServiceConfiguration.java */
    public class a extends km.b {
        public a(ExecutorService executorService) {
            super(executorService);
        }

        public String d(int i, int i2) {
            i iVar = new i(i, i2);
            iVar.i("Android");
            iVar.j(Build.VERSION.RELEASE);
            return iVar.toString();
        }
    }

    public d() {
        this(0);
    }

    @Override // bl.c
    public int a() {
        return 3000;
    }

    public d(int i) {
        super(i, false);
        System.setProperty("org.xml.sax.driver", "org.xmlpull.v1.sax2.Driver");
    }

    public gl.a B() {
        return new gl.b();
    }

    public lm.e C() {
        return new m();
    }

    public g D() {
        return new g("/upnp");
    }

    public lm.g E(int i) {
        return new cl.a(i);
    }

    public h F() {
        return new n();
    }

    public gl.c G() {
        return new f();
    }

    @Override // bl.c
    public l b(lm.g gVar) {
        return new AsyncServletStreamServerImpl(new jm.a(km.a.c, gVar.e()));
    }

    @Override // bl.c
    public j c() {
        return new km.c(new a(j()));
    }
}
