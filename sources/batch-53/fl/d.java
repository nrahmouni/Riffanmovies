package fl;

import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.fourthline.cling.model.ValidationException;
import ql.l;
import ql.q;
import ul.j;
import ul.z;

/* JADX INFO: compiled from: MutableDevice.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {
    public z a;
    public URL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f112e;
    public String f;
    public URI g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f113h;
    public String i;
    public String j;
    public URI k;
    public String l;
    public String m;
    public URI n;
    public ul.g p;
    public d t;
    public h b = new h();
    public List<ul.h> o = new ArrayList();
    public List<e> q = new ArrayList();
    public List<f> r = new ArrayList();
    public List<d> s = new ArrayList();

    public ql.a b(ql.a aVar, q qVar, URL url) throws ValidationException {
        ArrayList arrayList = new ArrayList();
        Iterator<d> it = this.s.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b(aVar, qVar, url));
        }
        return aVar.B(this.a, qVar, d(), c(url), f(), g(aVar), arrayList);
    }

    public ql.b c(URL url) {
        String str = this.f112e;
        ql.g gVar = new ql.g(this.f, this.g);
        ql.h hVar = new ql.h(this.f113h, this.i, this.j, this.k);
        String str2 = this.l;
        String str3 = this.m;
        URI uri = this.n;
        List<ul.h> list = this.o;
        return new ql.b(url, str, gVar, hVar, str2, str3, uri, (ul.h[]) list.toArray(new ul.h[list.size()]), this.p);
    }

    public j d() {
        return j.d(this.f111d);
    }

    public q e() {
        h hVar = this.b;
        return new q(hVar.a, hVar.b);
    }

    public ql.d[] f() {
        ql.d[] dVarArr = new ql.d[this.q.size()];
        Iterator<e> it = this.q.iterator();
        int i = 0;
        while (it.hasNext()) {
            dVarArr[i] = it.next().a();
            i++;
        }
        return dVarArr;
    }

    public l[] g(ql.a aVar) throws ValidationException {
        l[] lVarArrD = aVar.D(this.r.size());
        Iterator<f> it = this.r.iterator();
        int i = 0;
        while (it.hasNext()) {
            lVarArrD[i] = it.next().a(aVar);
            i++;
        }
        return lVarArrD;
    }

    public ql.a a(ql.a aVar) throws ValidationException {
        return b(aVar, e(), this.c);
    }
}
