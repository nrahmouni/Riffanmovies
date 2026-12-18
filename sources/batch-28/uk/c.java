package uk;

import java.lang.ref.WeakReference;
import java.util.EventListener;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.LazyList;

/* JADX INFO: compiled from: Container.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c {
    public static final vk.c b = vk.b.a(c.class);
    public final CopyOnWriteArrayList<b> a = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: Container.java */
    public interface b extends EventListener {
        void D(Object obj);

        void c(C0029c c0029c);

        void m(C0029c c0029c);

        void u(Object obj);
    }

    /* JADX INFO: renamed from: uk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Container.java */
    public static class C0029c {
        public final WeakReference<Object> a;
        public final WeakReference<Object> b;
        public String c;
        public c d;

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C0029c)) {
                return false;
            }
            C0029c c0029c = (C0029c) obj;
            return c0029c.a.get() == this.a.get() && c0029c.b.get() == this.b.get() && c0029c.c.equals(this.c);
        }

        public C0029c(c cVar, Object obj, Object obj2, String str) {
            this.d = cVar;
            this.a = new WeakReference<>(obj);
            this.b = new WeakReference<>(obj2);
            this.c = str;
        }

        public int hashCode() {
            return this.a.hashCode() + this.b.hashCode() + this.c.hashCode();
        }

        public String toString() {
            return this.a + "---" + this.c + "-->" + this.b;
        }
    }

    public void update(Object obj, Object obj2, Object obj3, String str) {
        if (obj2 != null && !obj2.equals(obj3)) {
            c(obj, obj2, str);
        }
        if (obj3 == null || obj3.equals(obj2)) {
            return;
        }
        a(obj, obj3, str);
    }

    public final void a(Object obj, Object obj2, String str) {
        vk.c cVar = b;
        if (cVar.f()) {
            cVar.i("Container " + obj + " + " + obj2 + " as " + str, new Object[0]);
        }
        if (this.a != null) {
            C0029c c0029c = new C0029c(obj, obj2, str);
            for (int i = 0; i < LazyList.size(this.a); i++) {
                ((b) LazyList.get(this.a, i)).m(c0029c);
            }
        }
    }

    public void b(Object obj) {
        if (this.a != null) {
            for (int i = 0; i < LazyList.size(this.a); i++) {
                ((b) LazyList.get(this.a, i)).u(obj);
            }
        }
    }

    public final void c(Object obj, Object obj2, String str) {
        vk.c cVar = b;
        if (cVar.f()) {
            cVar.i("Container " + obj + " - " + obj2 + " as " + str, new Object[0]);
        }
        if (this.a != null) {
            C0029c c0029c = new C0029c(obj, obj2, str);
            for (int i = 0; i < LazyList.size(this.a); i++) {
                ((b) LazyList.get(this.a, i)).c(c0029c);
            }
        }
    }

    public void d(Object obj) {
        if (this.a != null) {
            for (int i = 0; i < LazyList.size(this.a); i++) {
                ((b) LazyList.get(this.a, i)).D(obj);
            }
        }
    }

    public void update(Object obj, Object obj2, Object obj3, String str, boolean z) {
        if (obj2 != null && !obj2.equals(obj3)) {
            c(obj, obj2, str);
            if (z) {
                d(obj2);
            }
        }
        if (obj3 == null || obj3.equals(obj2)) {
            return;
        }
        if (z) {
            b(obj3);
        }
        a(obj, obj3, str);
    }

    public void update(Object obj, Object[] objArr, Object[] objArr2, String str) {
        update(obj, objArr, objArr2, str, false);
    }

    public void update(Object obj, Object[] objArr, Object[] objArr2, String str, boolean z) {
        Object[] objArr3 = null;
        if (objArr2 != null) {
            Object[] objArr4 = new Object[objArr2.length];
            int length = objArr2.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                }
                boolean z2 = true;
                if (objArr != null) {
                    int length2 = objArr.length;
                    while (true) {
                        int i2 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        Object obj2 = objArr2[i];
                        if (obj2 != null && obj2.equals(objArr[i2])) {
                            objArr[i2] = null;
                            z2 = false;
                        }
                        length2 = i2;
                    }
                }
                if (z2) {
                    objArr4[i] = objArr2[i];
                }
                length = i;
            }
            objArr3 = objArr4;
        }
        if (objArr != null) {
            int length3 = objArr.length;
            while (true) {
                int i3 = length3 - 1;
                if (length3 <= 0) {
                    break;
                }
                Object obj3 = objArr[i3];
                if (obj3 != null) {
                    c(obj, obj3, str);
                    if (z) {
                        d(objArr[i3]);
                    }
                }
                length3 = i3;
            }
        }
        if (objArr3 != null) {
            for (int i4 = 0; i4 < objArr3.length; i4++) {
                Object obj4 = objArr3[i4];
                if (obj4 != null) {
                    if (z) {
                        b(obj4);
                    }
                    a(obj, objArr3[i4], str);
                }
            }
        }
    }
}
