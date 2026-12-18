package ql;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.types.Datatype;

/* JADX INFO: compiled from: StateVariableTypeDetails.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class p {
    public static final Logger e = Logger.getLogger(p.class.getName());
    public final Datatype a;
    public final String b;
    public final String[] c;
    public final n d;

    public p(Datatype datatype) {
        this(datatype, null, null, null);
    }

    public boolean a(String str, String[] strArr) {
        if (str == null || strArr == null) {
            return true;
        }
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public p(Datatype datatype, String str, String[] strArr, n nVar) {
        this.a = datatype;
        this.b = str;
        this.c = strArr;
        this.d = nVar;
    }

    public n b() {
        return this.d;
    }

    public String[] c() {
        if (a(this.b, this.c)) {
            return this.c;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(this.c));
        arrayList.add(e());
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public Datatype d() {
        return this.a;
    }

    public String e() {
        return this.b;
    }

    public List<il.k> f() {
        ArrayList arrayList = new ArrayList();
        if (d() == null) {
            arrayList.add(new il.k(getClass(), "datatype", "Service state variable has no datatype"));
        }
        if (c() != null) {
            if (b() != null) {
                arrayList.add(new il.k(getClass(), "allowedValues", "Allowed value list of state variable can not also be restricted with allowed value range"));
            }
            if (!Datatype.Builtin.STRING.equals(d().b())) {
                arrayList.add(new il.k(getClass(), "allowedValues", "Allowed value list of state variable only available for string datatype, not: " + d()));
            }
            for (String str : c()) {
                if (str.length() > 31) {
                    e.warning("UPnP specification violation, allowed value string must be less than 32 chars: " + str);
                }
            }
            if (!a(this.b, this.c)) {
                e.warning("UPnP specification violation, allowed string values don't contain default value: " + this.b);
            }
        }
        if (b() != null) {
            arrayList.addAll(b().e());
        }
        return arrayList;
    }
}
