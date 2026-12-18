package ql;

import java.util.ArrayList;
import java.util.List;
import ul.z;

/* JADX INFO: compiled from: DeviceIdentity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    public final z a;
    public final Integer b;

    public c(z zVar) {
        this.a = zVar;
        this.b = 1800;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((c) obj).a);
    }

    public Integer a() {
        return this.b;
    }

    public z b() {
        return this.a;
    }

    public List<il.k> c() {
        ArrayList arrayList = new ArrayList();
        if (b() == null) {
            arrayList.add(new il.k(getClass(), "major", "Device has no UDN"));
        }
        return arrayList;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") UDN: " + b();
    }

    public c(z zVar, Integer num) {
        this.a = zVar;
        this.b = num;
    }
}
