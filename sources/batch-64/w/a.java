package w;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.android.cast.dlna.dmc.DLNACastService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pl.a0;
import pl.t;
import ul.j;
import ul.s;
import ul.w;
import ul.y;
import wh.p;
import wh.v;
import x.f;
import x.l;
import x.m;
import x.o;
import yl.g;

/* JADX INFO: compiled from: DLNACastManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements e {
    public static final a a;
    public static final w b;
    public static final w c;
    public static final s d;
    public static final s e;
    public static final s f;
    public static final s g;
    public static final v.b h;
    public static final d i;
    public static j j;
    public static cl.c k;
    public static Context l;
    public static final ServiceConnection m;
    public static final List<e> n;
    public static final Map<ql.a<?, ?, ?>, l> o;

    /* JADX INFO: renamed from: w.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DLNACastManager.kt */
    public static final class ServiceConnectionC0001a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            p.g(componentName, "componentName");
            v.b bVar = a.h;
            v vVar = v.a;
            String str = String.format("[%s] onBindingDied", Arrays.copyOf(new Object[]{componentName.getShortClassName()}, 1));
            p.f(str, "java.lang.String.format(format, *args)");
            v.b.i(bVar, str, null, 2, null);
            m();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            p.g(componentName, "componentName");
            p.g(iBinder, "iBinder");
            cl.c cVar = (cl.c) iBinder;
            if (a.k != cVar) {
                a.k = cVar;
                v.b bVar = a.h;
                v vVar = v.a;
                String str = String.format("onServiceConnected: [%s]", Arrays.copyOf(new Object[]{componentName.getShortClassName()}, 1));
                p.f(str, "java.lang.String.format(format, *args)");
                v.b.f(bVar, str, null, 2, null);
                yl.c registry = cVar.getRegistry();
                Collection<g> listeners = registry.getListeners();
                if (listeners == null || !listeners.contains(a.i)) {
                    registry.k(a.i);
                }
                a.r(a.a, null, 1, null);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            p.g(componentName, "componentName");
            v.b bVar = a.h;
            v vVar = v.a;
            String str = String.format("[%s] onServiceDisconnected", Arrays.copyOf(new Object[]{componentName.getShortClassName()}, 1));
            p.f(str, "java.lang.String.format(format, *args)");
            v.b.i(bVar, str, null, 2, null);
            m();
        }

        public final void m() {
            yl.c registry;
            cl.c cVar = a.k;
            if (cVar != null && (registry = cVar.getRegistry()) != null) {
                registry.x(a.i);
            }
            a.k = null;
        }
    }

    static {
        a aVar = new a();
        a = aVar;
        b = new w("MediaRenderer");
        c = new w("MediaServer");
        d = new y("AVTransport");
        e = new y("RenderingControl");
        f = new y("ContentDirectory");
        g = new y("ConnectionManager");
        h = v.b.b.a("CastManager");
        i = new d(aVar);
        m = new ServiceConnectionC0001a();
        n = new ArrayList();
        o = new LinkedHashMap();
    }

    public static /* synthetic */ void r(a aVar, j jVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jVar = null;
        }
        aVar.q(jVar);
    }

    @Override // w.e
    public void a(ql.a<?, ?, ?> aVar) {
        p.g(aVar, "device");
        if (h(aVar)) {
            Iterator<T> it = n.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(aVar);
            }
        }
    }

    @Override // w.e
    public void b(ql.a<?, ?, ?> aVar) {
        p.g(aVar, "device");
        if (h(aVar)) {
            Iterator<T> it = n.iterator();
            while (it.hasNext()) {
                ((e) it.next()).b(aVar);
            }
        }
    }

    public final void g(Context context) {
        p.g(context, "context");
        l = context.getApplicationContext();
        if ((context instanceof Application) || (context instanceof Activity)) {
            ((ContextWrapper) context).bindService(new Intent(context, (Class<?>) DLNACastService.class), m, 1);
        } else {
            v.b.c(h, "bindCastService only support Application or Activity implementation.", null, 2, null);
        }
    }

    public final boolean h(ql.a<?, ?, ?> aVar) {
        j jVar = j;
        return jVar == null || p.b(jVar, aVar.getType());
    }

    public final l i(ql.a<?, ?, ?> aVar, o oVar) {
        bl.b bVar;
        p.g(aVar, "device");
        p.g(oVar, "listener");
        cl.c cVar = k;
        if (cVar == null || (bVar = cVar.get()) == null) {
            return m.a;
        }
        Map<ql.a<?, ?, ?>, l> map = o;
        l lVar = map.get(aVar);
        if (lVar != null) {
            return lVar;
        }
        hl.b bVarB = bVar.b();
        p.f(bVarB, "getControlPoint(...)");
        f fVar = new f(bVarB, aVar, oVar);
        map.put(aVar, fVar);
        return fVar;
    }

    public final void j(ql.a<?, ?, ?> aVar) {
        p.g(aVar, "device");
        Map<ql.a<?, ?, ?>, l> map = o;
        l lVar = map.get(aVar);
        f fVar = lVar instanceof f ? (f) lVar : null;
        if (fVar != null) {
            fVar.e(true);
        }
        map.put(aVar, null);
    }

    public final s k() {
        return g;
    }

    public final s l() {
        return d;
    }

    public final s m() {
        return f;
    }

    public final s n() {
        return e;
    }

    public final boolean o(ql.a<?, ?, ?> aVar) {
        p.g(aVar, "device");
        return o.get(aVar) != null;
    }

    public final void p(e eVar) {
        Collection<ql.a> collectionC;
        if (eVar == null) {
            return;
        }
        cl.c cVar = k;
        if (cVar != null && (collectionC = cVar.getRegistry().c()) != null) {
            Iterator<T> it = collectionC.iterator();
            while (it.hasNext()) {
                ql.a<?, ?, ?> aVar = (ql.a) it.next();
                p.d(aVar);
                eVar.b(aVar);
            }
        }
        List<e> list = n;
        if (list.contains(eVar)) {
            return;
        }
        list.add(eVar);
    }

    public final void q(j jVar) {
        bl.b bVar;
        cl.c cVar = k;
        if (cVar == null || (bVar = cVar.get()) == null) {
            return;
        }
        j = jVar;
        Collection<ql.a> collectionC = bVar.getRegistry().c();
        if (collectionC != null) {
            ArrayList<ql.a<?, ?, ?>> arrayList = new ArrayList();
            for (Object obj : collectionC) {
                ql.a aVar = (ql.a) obj;
                j jVar2 = j;
                if (jVar2 == null || !p.b(jVar2, aVar.getType())) {
                    arrayList.add(obj);
                }
            }
            for (ql.a<?, ?, ?> aVar2 : arrayList) {
                for (e eVar : n) {
                    p.d(aVar2);
                    eVar.a(aVar2);
                }
                bVar.getRegistry().m(aVar2.r().b());
            }
        }
        bVar.b().e(jVar != null ? new a0(jVar) : new t());
    }

    public final void s(Context context) {
        p.g(context, "context");
        if ((context instanceof Application) || (context instanceof Activity)) {
            ((ContextWrapper) context).unbindService(m);
        } else {
            v.b.c(h, "bindCastService only support Application or Activity implementation.", null, 2, null);
        }
    }
}
