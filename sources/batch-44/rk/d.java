package rk;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: HashSessionIdManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d extends b {
    public final Map<String, Set<WeakReference<hh.e>>> o = new HashMap();

    public void D(String str) {
        Set<WeakReference<hh.e>> setRemove;
        synchronized (this) {
            setRemove = this.o.remove(str);
        }
        if (setRemove != null) {
            Iterator<WeakReference<hh.e>> it = setRemove.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next().get();
                if (aVar != null && aVar.v()) {
                    aVar.invalidate();
                }
            }
            setRemove.clear();
        }
    }

    public boolean M(String str) {
        boolean zContainsKey;
        synchronized (this) {
            zContainsKey = this.o.containsKey(str);
        }
        return zContainsKey;
    }

    public String c0(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf > 0 ? str.substring(0, iLastIndexOf) : str;
    }

    @Override // rk.b, uk.a
    public void e0() throws Exception {
        this.o.clear();
        super.e0();
    }

    public String m(String str, hh.a aVar) {
        String str2 = aVar == null ? null : (String) aVar.getAttribute("org.eclipse.jetty.ajp.JVMRoute");
        if (str2 != null) {
            return str + '.' + str2;
        }
        if (this.f30l == null) {
            return str;
        }
        return str + '.' + this.f30l;
    }

    @Override // rk.b, uk.a
    public void d0() throws Exception {
        super.d0();
    }

    public void g(hh.e eVar) {
        String strC0 = c0(eVar.getId());
        synchronized (this) {
            Set<WeakReference<hh.e>> set = this.o.get(strC0);
            if (set != null) {
                Iterator<WeakReference<hh.e>> it = set.iterator();
                while (it.hasNext()) {
                    hh.e eVar2 = it.next().get();
                    if (eVar2 == null) {
                        it.remove();
                    } else if (eVar2 == eVar) {
                        it.remove();
                        break;
                    }
                }
                if (set.isEmpty()) {
                    this.o.remove(strC0);
                }
            }
        }
    }

    public void u(hh.e eVar) {
        String strC0 = c0(eVar.getId());
        WeakReference<hh.e> weakReference = new WeakReference<>(eVar);
        synchronized (this) {
            Set<WeakReference<hh.e>> hashSet = this.o.get(strC0);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.o.put(strC0, hashSet);
            }
            hashSet.add(weakReference);
        }
    }
}
