package fl;

import java.util.List;
import org.fourthline.cling.model.types.Datatype;
import ql.m;
import ql.n;
import ql.o;
import ql.p;

/* JADX INFO: compiled from: MutableStateVariable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g {
    public String a;
    public Datatype b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<String> f118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f119e;
    public o f;

    public m a() {
        String[] strArr;
        String str = this.a;
        Datatype datatype = this.b;
        String str2 = this.c;
        List<String> list = this.f118d;
        if (list == null || list.size() == 0) {
            strArr = null;
        } else {
            List<String> list2 = this.f118d;
            strArr = (String[]) list2.toArray(new String[list2.size()]);
        }
        return new m(str, new p(datatype, str2, strArr, this.f119e != null ? new n(this.f119e.a.longValue(), this.f119e.b.longValue(), this.f119e.c.longValue()) : null), this.f);
    }
}
