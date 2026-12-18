package ql;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.ValidationException;
import ul.r;
import ul.s;

/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k extends l<i, k> {
    public final URI g;
    public final URI h;
    public final URI i;

    public URI n() {
        return this.h;
    }

    public URI o() {
        return this.g;
    }

    public URI p() {
        return this.i;
    }

    public List<il.k> q() {
        ArrayList arrayList = new ArrayList();
        if (o() == null) {
            arrayList.add(new il.k(getClass(), "descriptorURI", "Descriptor location (SCPDURL) is required"));
        }
        if (n() == null) {
            arrayList.add(new il.k(getClass(), "controlURI", "Control URL is required"));
        }
        if (p() == null) {
            arrayList.add(new il.k(getClass(), "eventSubscriptionURI", "Event subscription URL is required"));
        }
        return arrayList;
    }

    @Override // ql.l
    public String toString() {
        return "(" + getClass().getSimpleName() + ") Descriptor: " + o();
    }

    public k(s sVar, r rVar, URI uri, URI uri2, URI uri3, org.fourthline.cling.model.meta.a<k>[] aVarArr, m<k>[] mVarArr) throws ValidationException {
        super(sVar, rVar, aVarArr, mVarArr);
        this.g = uri;
        this.h = uri2;
        this.i = uri3;
        List<il.k> listQ = q();
        if (listQ.size() <= 0) {
        } else {
            throw new ValidationException("Validation of device graph failed, call getErrors() on exception", listQ);
        }
    }
}
