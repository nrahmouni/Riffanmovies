package uk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: AggregateLifeCycle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends uk.a implements d, e {
    public static final vk.c l = vk.b.a(b.class);
    public final List<a> j = new CopyOnWriteArrayList();
    public boolean k = false;

    /* JADX INFO: compiled from: AggregateLifeCycle.java */
    public class a {
        public final Object a;
        public volatile boolean b = true;

        public a(Object obj) {
            this.a = obj;
        }

        public String toString() {
            return "{" + this.a + "," + this.b + "}";
        }
    }

    public static void p0(Appendable appendable, String str, Collection<?>... collectionArr) throws IOException {
        if (collectionArr.length == 0) {
            return;
        }
        int size = 0;
        for (Collection<?> collection : collectionArr) {
            size += collection.size();
        }
        if (size == 0) {
            return;
        }
        int i = 0;
        for (Collection<?> collection2 : collectionArr) {
            for (Object obj : collection2) {
                i++;
                appendable.append(str).append(" +- ");
                if (obj instanceof e) {
                    e eVar = (e) obj;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i == size ? "    " : " |  ");
                    eVar.z(appendable, sb.toString());
                } else {
                    q0(appendable, obj);
                }
            }
            if (i != size) {
                appendable.append(str).append(" |\n");
            }
        }
    }

    public void e0() throws Exception {
        this.k = false;
        super.e0();
        ArrayList<a> arrayList = new ArrayList(this.j);
        Collections.reverse(arrayList);
        for (a aVar : arrayList) {
            if (aVar.b) {
                Object obj = aVar.a;
                if (obj instanceof f) {
                    f fVar = (f) obj;
                    if (fVar.isRunning()) {
                        fVar.stop();
                    }
                }
            }
        }
    }

    public static void q0(Appendable appendable, Object obj) throws IOException {
        try {
            if (obj instanceof f) {
                appendable.append(String.valueOf(obj)).append(" - ").append(uk.a.g0((f) obj)).append("\n");
            } else {
                appendable.append(String.valueOf(obj)).append("\n");
            }
        } catch (Throwable th) {
            appendable.append(" => ").append(th.toString()).append('\n');
        }
    }

    public void d0() throws Exception {
        for (a aVar : this.j) {
            if (aVar.b) {
                Object obj = aVar.a;
                if (obj instanceof f) {
                    f fVar = (f) obj;
                    if (!fVar.isRunning()) {
                        fVar.start();
                    }
                }
            }
        }
        this.k = true;
        super.d0();
    }

    @Override // uk.d
    public void destroy() {
        ArrayList<a> arrayList = new ArrayList(this.j);
        Collections.reverse(arrayList);
        for (a aVar : arrayList) {
            if ((aVar.a instanceof d) && aVar.b) {
                ((d) aVar.a).destroy();
            }
        }
        this.j.clear();
    }

    public boolean m0(Object obj) {
        return n0(obj, ((obj instanceof f) && ((f) obj).isStarted()) ? false : true);
    }

    public boolean o0(Object obj) {
        Iterator<a> it = this.j.iterator();
        while (it.hasNext()) {
            if (it.next().a == obj) {
                return true;
            }
        }
        return false;
    }

    public void r0() {
        try {
            z(System.err, "");
        } catch (IOException e) {
            l.e(e);
        }
    }

    public <T> T t0(Class<T> cls) {
        for (a aVar : this.j) {
            if (cls.isInstance(aVar.a)) {
                return (T) aVar.a;
            }
        }
        return null;
    }

    public Collection<Object> u0() {
        return v0(Object.class);
    }

    public <T> List<T> v0(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : this.j) {
            if (cls.isInstance(aVar.a)) {
                arrayList.add(aVar.a);
            }
        }
        return arrayList;
    }

    public boolean w0(Object obj) {
        for (a aVar : this.j) {
            if (aVar.a == obj) {
                this.j.remove(aVar);
                return true;
            }
        }
        return false;
    }

    public boolean n0(Object obj, boolean z) {
        if (o0(obj)) {
            return false;
        }
        a aVar = new a(obj);
        aVar.b = z;
        this.j.add(aVar);
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (z && this.k) {
                try {
                    fVar.start();
                    return true;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            return true;
        }
        return true;
    }

    public void s0(Appendable appendable) throws IOException {
        appendable.append(String.valueOf(this)).append(" - ").append(f0()).append("\n");
    }

    public void z(Appendable appendable, String str) throws IOException {
        String str2;
        s0(appendable);
        int size = this.j.size();
        if (size == 0) {
            return;
        }
        int i = 0;
        for (a aVar : this.j) {
            i++;
            appendable.append(str).append(" +- ");
            if (aVar.b) {
                Object obj = aVar.a;
                if (obj instanceof e) {
                    e eVar = (e) obj;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    if (i == size) {
                        str2 = "    ";
                    } else {
                        str2 = " |  ";
                    }
                    sb.append(str2);
                    eVar.z(appendable, sb.toString());
                } else {
                    q0(appendable, obj);
                }
            } else {
                q0(appendable, aVar.a);
            }
        }
        if (i != size) {
            appendable.append(str).append(" |\n");
        }
    }
}
