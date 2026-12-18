package fl;

import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.fourthline.cling.model.ValidationException;
import ql.l;
import ql.m;
import ul.r;
import ul.s;

/* JADX INFO: compiled from: MutableService.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f {
    public s a;
    public r b;
    public URI c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public URI f116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public URI f117e;
    public List<a> f = new ArrayList();
    public List<g> g = new ArrayList();

    public l a(ql.a aVar) throws ValidationException {
        return aVar.C(this.a, this.b, this.c, this.f116d, this.f117e, b(), c());
    }

    public org.fourthline.cling.model.meta.a[] b() {
        org.fourthline.cling.model.meta.a[] aVarArr = new org.fourthline.cling.model.meta.a[this.f.size()];
        Iterator<a> it = this.f.iterator();
        int i = 0;
        while (it.hasNext()) {
            aVarArr[i] = it.next().a();
            i++;
        }
        return aVarArr;
    }

    public m[] c() {
        m[] mVarArr = new m[this.g.size()];
        Iterator<g> it = this.g.iterator();
        int i = 0;
        while (it.hasNext()) {
            mVarArr[i] = it.next().a();
            i++;
        }
        return mVarArr;
    }
}
