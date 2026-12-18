package ql;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.types.Datatype;
import ql.l;

/* JADX INFO: compiled from: StateVariable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class m<S extends l> {
    public static final Logger e = Logger.getLogger(m.class.getName());
    public final String a;
    public final p b;
    public final o c;
    public S d;

    public m(String str, p pVar) {
        this(str, pVar, new o());
    }

    public m(String str, p pVar, o oVar) {
        this.a = str;
        this.b = pVar;
        this.c = oVar;
    }

    public o a() {
        return this.c;
    }

    public String b() {
        return this.a;
    }

    public S c() {
        return this.d;
    }

    public p d() {
        return this.b;
    }

    public void f(S s) {
        if (this.d != null) {
            throw new IllegalStateException("Final value has been set already, model is immutable");
        }
        this.d = s;
    }

    public List<il.k> g() {
        ArrayList arrayList = new ArrayList();
        if (b() == null || b().length() == 0) {
            arrayList.add(new il.k(getClass(), "name", "StateVariable without name of: " + c()));
        } else if (!il.f.f(b())) {
            Logger logger = e;
            logger.warning("UPnP specification violation of: " + c().d());
            logger.warning("Invalid state variable name: " + this);
        }
        arrayList.addAll(d().f());
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(getClass().getSimpleName());
        sb.append(", Name: ");
        sb.append(b());
        sb.append(", Type: ");
        sb.append(d().d().a());
        sb.append(")");
        if (!a().c()) {
            sb.append(" (No Events)");
        }
        if (d().e() != null) {
            sb.append(" Default Value: ");
            sb.append("'");
            sb.append(d().e());
            sb.append("'");
        }
        if (d().c() != null) {
            sb.append(" Allowed Values: ");
            for (String str : d().c()) {
                sb.append(str);
                sb.append("|");
            }
        }
        return sb.toString();
    }

    public boolean e() {
        if (Datatype.Builtin.isNumeric(d().d().b()) && a().b() > 0) {
            return true;
        }
        return false;
    }
}
