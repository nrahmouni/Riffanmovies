package em;

import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.support.model.WriteStatus;

/* JADX INFO: compiled from: DIDLObject.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a {
    public String a;
    public String b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48e;
    public WriteStatus f;
    public C0001a g;
    public List<e> h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Object> f49i;
    public List<Object> j;

    /* JADX INFO: renamed from: em.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DIDLObject.java */
    public static class C0001a {
        public String a;

        public String a() {
            return this.a;
        }

        public C0001a(String str) {
            this.a = str;
        }
    }

    public a() {
        this.f48e = true;
        this.h = new ArrayList();
        this.f49i = new ArrayList();
        this.j = new ArrayList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((a) obj).a);
    }

    public C0001a a() {
        return this.g;
    }

    public List<e> getResources() {
        return this.h;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public a(String str, String str2, String str3, String str4, boolean z, WriteStatus writeStatus, C0001a c0001a, List<e> list, List<Object> list2, List<Object> list3) {
        this.f48e = true;
        this.h = new ArrayList();
        this.f49i = new ArrayList();
        new ArrayList();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.f48e = z;
        this.f = writeStatus;
        this.g = c0001a;
        this.h = list;
        this.f49i = list2;
        this.j = list3;
    }
}
