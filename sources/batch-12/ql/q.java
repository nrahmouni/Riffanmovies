package ql;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: UDAVersion.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class q {
    public int a;
    public int b;

    public q() {
        this.a = 1;
        this.b = 0;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public List<il.k> c() {
        ArrayList arrayList = new ArrayList();
        if (a() != 1) {
            arrayList.add(new il.k(getClass(), "major", "UDA major spec version must be 1"));
        }
        if (a() < 0) {
            arrayList.add(new il.k(getClass(), "minor", "UDA minor spec version must be equal or greater 0"));
        }
        return arrayList;
    }

    public q(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
