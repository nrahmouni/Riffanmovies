package ma;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ObjectLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e<D> extends a<Object> {
    @Override // ma.a, ma.d
    public <D> List<D> a(String str, Class<D> cls) {
        la.d.e(str, "key can't be null");
        try {
            la.a.e eVarQ = this.c.q(d(str));
            if (eVarQ != null) {
                return la.b.a(eVarQ.a(0), cls);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // ma.a, ma.d
    public boolean b(String str, Object obj) {
        la.d.e(str, "key can't be null");
        try {
            la.a.c cVarO = this.c.o(d(str));
            if (la.b.b(cVarO.f(0), obj)) {
                cVarO.e();
            } else {
                cVarO.a();
            }
            this.c.flush();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public e(String str, Context context) {
        super(str, context);
    }
}
