package rk;

import hh.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;

/* JADX INFO: compiled from: AbstractSession.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a implements c.c {
    public static final vk.c o = g.t;
    public final c a;
    public final String b;
    public final String c;
    public final Map<String, Object> d;
    public boolean e;
    public final long f;
    public long g;
    public long h;
    public long i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f28l;
    public boolean m;
    public int n;

    public a(c cVar, hh.a aVar) {
        this.d = new HashMap();
        this.a = cVar;
        this.m = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f = jCurrentTimeMillis;
        String strF = cVar.o.F(aVar, jCurrentTimeMillis);
        this.b = strF;
        String strM = cVar.o.m(strF, aVar);
        this.c = strM;
        this.h = jCurrentTimeMillis;
        this.i = jCurrentTimeMillis;
        this.n = 1;
        int i = cVar.l;
        this.f28l = i > 0 ? ((long) i) * 1000 : -1L;
        vk.c cVar2 = o;
        if (cVar2.f()) {
            cVar2.i("new session & id " + strM + " " + strF, new Object[0]);
        }
    }

    public void B() {
        synchronized (this) {
            HttpSessionEvent httpSessionEvent = new HttpSessionEvent(this);
            for (Object obj : this.d.values()) {
                if (obj instanceof hh.f) {
                    ((hh.f) obj).sessionWillPassivate(httpSessionEvent);
                }
            }
        }
    }

    public void a(String str, Object obj) {
        Object objL;
        synchronized (this) {
            e();
            objL = l(str, obj);
        }
        if (obj == null || !obj.equals(objL)) {
            if (objL != null) {
                A(str, objL);
            }
            if (obj != null) {
                d(str, obj);
            }
            this.a.o0(this, str, objL, obj);
        }
    }

    public Enumeration<String> b() {
        Enumeration<String> enumeration;
        synchronized (this) {
            e();
            enumeration = Collections.enumeration(this.d == null ? Collections.EMPTY_LIST : new ArrayList(this.d.keySet()));
        }
        return enumeration;
    }

    public boolean c(long j2) {
        synchronized (this) {
            if (this.f27j) {
                return false;
            }
            this.m = false;
            long j5 = this.h;
            this.i = j5;
            this.h = j2;
            long j6 = this.f28l;
            if (j6 <= 0 || j5 <= 0 || j5 + j6 >= j2) {
                this.n++;
                return true;
            }
            invalidate();
            return false;
        }
    }

    public void g() {
        synchronized (this) {
            int i = this.n - 1;
            this.n = i;
            if (this.k && i <= 0) {
                k();
            }
        }
    }

    public Object getAttribute(String str) {
        Object obj;
        synchronized (this) {
            e();
            obj = this.d.get(str);
        }
        return obj;
    }

    public a getSession() {
        return this;
    }

    public void h() {
        synchronized (this) {
            this.g = this.h;
        }
    }

    public void i() {
        synchronized (this) {
            HttpSessionEvent httpSessionEvent = new HttpSessionEvent(this);
            for (Object obj : this.d.values()) {
                if (obj instanceof hh.f) {
                    ((hh.f) obj).sessionDidActivate(httpSessionEvent);
                }
            }
        }
    }

    public void k() throws IllegalStateException {
        try {
            o.i("invalidate {}", new Object[]{this.b});
            if (v()) {
                f();
            }
            synchronized (this) {
                this.f27j = true;
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f27j = true;
                throw th;
            }
        }
    }

    public long m() {
        long j2;
        synchronized (this) {
            j2 = this.h;
        }
        return j2;
    }

    public int n() {
        int size;
        synchronized (this) {
            e();
            size = this.d.size();
        }
        return size;
    }

    public void removeAttribute(String str) {
        a(str, null);
    }

    public int t() {
        int i;
        synchronized (this) {
            i = this.n;
        }
        return i;
    }

    public void x(int i) {
        this.f28l = ((long) i) * 1000;
    }

    public void y(int i) {
        synchronized (this) {
            this.n = i;
        }
    }

    public void A(String str, Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return;
        }
        ((h) obj).valueUnbound(new HttpSessionBindingEvent(this, str));
    }

    public void d(String str, Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return;
        }
        ((h) obj).valueBound(new HttpSessionBindingEvent(this, str));
    }

    public void e() throws IllegalStateException {
        if (this.f27j) {
            throw new IllegalStateException();
        }
    }

    public void f() {
        ArrayList<String> arrayList;
        Object objL;
        while (true) {
            Map<String, Object> map = this.d;
            if (map == null || map.size() <= 0) {
                break;
            }
            synchronized (this) {
                arrayList = new ArrayList(this.d.keySet());
            }
            for (String str : arrayList) {
                synchronized (this) {
                    objL = l(str, null);
                }
                A(str, objL);
                this.a.o0(this, str, objL, null);
            }
        }
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            map2.clear();
        }
    }

    public String getId() throws IllegalStateException {
        return this.a.C ? this.c : this.b;
    }

    public void invalidate() throws IllegalStateException {
        this.a.w0(this, true);
        k();
    }

    public Object j(String str) {
        return this.d.get(str);
    }

    public Object l(String str, Object obj) {
        return obj == null ? this.d.remove(str) : this.d.put(str, obj);
    }

    public String o() {
        return this.b;
    }

    public long p() {
        return this.g;
    }

    public long q() throws IllegalStateException {
        return this.f;
    }

    public int r() {
        return (int) (this.f28l / 1000);
    }

    public String s() {
        return this.c;
    }

    public String toString() {
        return getClass().getName() + ":" + getId() + "@" + hashCode();
    }

    public boolean u() {
        return this.e;
    }

    public boolean v() {
        return !this.f27j;
    }

    public void w(boolean z) {
        this.e = z;
    }

    public void z() throws IllegalStateException {
        boolean z = true;
        this.a.w0(this, true);
        synchronized (this) {
            if (this.f27j) {
                z = false;
            } else if (this.n > 0) {
                this.k = true;
                z = false;
            }
        }
        if (z) {
            k();
        }
    }

    public a(c cVar, long j2, long j5, String str) {
        this.d = new HashMap();
        this.a = cVar;
        this.f = j2;
        this.b = str;
        String strM = cVar.o.m(str, null);
        this.c = strM;
        this.h = j5;
        this.i = j5;
        this.n = 1;
        int i = cVar.l;
        this.f28l = i > 0 ? ((long) i) * 1000 : -1L;
        vk.c cVar2 = o;
        if (cVar2.f()) {
            cVar2.i("new session " + strM + " " + str, new Object[0]);
        }
    }
}
