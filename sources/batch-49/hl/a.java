package hl;

import ml.e;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.message.UpnpResponse;
import ql.f;
import ql.i;
import ql.k;
import ql.l;

/* JADX INFO: compiled from: ActionCallback.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a implements Runnable {
    public final jl.d a;
    public b b;

    public abstract void d(jl.d dVar, UpnpResponse upnpResponse, String str);

    public synchronized b f() {
        return this.b;
    }

    public synchronized a g(b bVar) {
        this.b = bVar;
        return this;
    }

    public abstract void h(jl.d dVar);

    public jl.d e() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVarG = this.a.a().g();
        if (lVarG instanceof f) {
            ((f) lVarG).p(this.a.a()).a(this.a);
            if (this.a.c() != null) {
                c(this.a, null);
                return;
            } else {
                h(this.a);
                return;
            }
        }
        if (lVarG instanceof k) {
            if (f() == null) {
                throw new IllegalStateException("Callback must be executed through ControlPoint");
            }
            k kVar = (k) lVarG;
            try {
                xl.f fVarH = f().a().h(this.a, ((i) kVar.d()).O(kVar.n()));
                fVarH.run();
                e eVar = (e) fVarH.f();
                if (eVar == null) {
                    c(this.a, null);
                } else if (((UpnpResponse) eVar.k()).f()) {
                    c(this.a, (UpnpResponse) eVar.k());
                } else {
                    h(this.a);
                }
            } catch (IllegalArgumentException unused) {
                d(this.a, null, "bad control URL: " + kVar.n());
            }
        }
    }

    public String toString() {
        return "(ActionCallback) " + this.a;
    }

    public a(jl.d dVar) {
        this.a = dVar;
    }

    public String a(jl.d dVar, UpnpResponse upnpResponse) {
        ActionException actionExceptionC = dVar.c();
        String str = "Error: ";
        if (actionExceptionC != null) {
            str = "Error: " + actionExceptionC.getMessage();
        }
        if (upnpResponse != null) {
            return str + " (HTTP response was: " + upnpResponse.c() + ")";
        }
        return str;
    }

    public void c(jl.d dVar, UpnpResponse upnpResponse) {
        d(dVar, upnpResponse, a(dVar, upnpResponse));
    }
}
