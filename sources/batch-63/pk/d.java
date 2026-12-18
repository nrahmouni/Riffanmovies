package pk;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import nk.i;
import nk.j;
import nk.n;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.util.LazyList;

/* JADX INFO: compiled from: ContextHandlerCollection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d extends f {
    public static final vk.c t = vk.b.a(d.class);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile PathMap f38r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Class<? extends c> f39s;

    public d() {
        super(true);
        this.f39s = c.class;
    }

    @Override // pk.f
    public void C0(i[] iVarArr) {
        this.f38r = null;
        super.C0(iVarArr);
        if (isStarted()) {
            D0();
        }
    }

    public void D0() {
        i[] iVarArrV;
        Map map;
        PathMap pathMap = new PathMap();
        i[] iVarArrP = P();
        for (int i = 0; iVarArrP != null && i < iVarArrP.length; i++) {
            i iVar = iVarArrP[i];
            if (iVar instanceof c) {
                iVarArrV = new i[]{iVar};
            } else {
                if (iVar instanceof j) {
                    iVarArrV = ((j) iVar).V(c.class);
                } else {
                    continue;
                }
            }
            for (i iVar2 : iVarArrV) {
                c cVar = (c) iVar2;
                String strU0 = cVar.U0();
                if (strU0 == null || strU0.indexOf(44) >= 0 || strU0.startsWith("*")) {
                    throw new IllegalArgumentException("Illegal context spec:" + strU0);
                }
                if (!strU0.startsWith("/")) {
                    strU0 = '/' + strU0;
                }
                if (strU0.length() > 1) {
                    if (strU0.endsWith("/")) {
                        strU0 = strU0 + "*";
                    } else if (!strU0.endsWith("/*")) {
                        strU0 = strU0 + "/*";
                    }
                }
                Object obj = pathMap.get(strU0);
                String[] strArrD1 = cVar.d1();
                if (strArrD1 != null && strArrD1.length > 0) {
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        HashMap map2 = new HashMap();
                        map2.put("*", obj);
                        pathMap.put(strU0, map2);
                        map = map2;
                    }
                    for (String str : strArrD1) {
                        map.put(str, LazyList.add(map.get(str), iVarArrP[i]));
                    }
                } else if (obj instanceof Map) {
                    Map map3 = (Map) obj;
                    map3.put("*", LazyList.add(map3.get("*"), iVarArrP[i]));
                } else {
                    pathMap.put(strU0, LazyList.add(obj, iVarArrP[i]));
                }
            }
        }
        this.f38r = pathMap;
    }

    public final String E0(String str) {
        if (str == null) {
            return null;
        }
        return str.endsWith(".") ? str.substring(0, str.length() - 1) : str;
    }

    @Override // pk.f, nk.i
    public void L(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        c cVarK;
        i[] iVarArrP = P();
        if (iVarArrP != null && iVarArrP.length != 0) {
            nk.c cVarY = nVar.y();
            if (cVarY.o() && (cVarK = cVarY.k()) != null) {
                cVarK.L(str, nVar, aVar, cVar);
                return;
            }
            PathMap pathMap = this.f38r;
            if (pathMap != null && str != null && str.startsWith("/")) {
                Object lazyMatches = pathMap.getLazyMatches(str);
                for (int i = 0; i < LazyList.size(lazyMatches); i++) {
                    Object value = ((Map.Entry) LazyList.get(lazyMatches, i)).getValue();
                    if (value instanceof Map) {
                        Map map = (Map) value;
                        String strE0 = E0(aVar.s());
                        Object obj = map.get(strE0);
                        for (int i2 = 0; i2 < LazyList.size(obj); i2++) {
                            ((i) LazyList.get(obj, i2)).L(str, nVar, aVar, cVar);
                            if (nVar.X()) {
                                return;
                            }
                        }
                        Object obj2 = map.get("*." + strE0.substring(strE0.indexOf(".") + 1));
                        for (int i3 = 0; i3 < LazyList.size(obj2); i3++) {
                            ((i) LazyList.get(obj2, i3)).L(str, nVar, aVar, cVar);
                            if (nVar.X()) {
                                return;
                            }
                        }
                        Object obj3 = map.get("*");
                        for (int i4 = 0; i4 < LazyList.size(obj3); i4++) {
                            ((i) LazyList.get(obj3, i4)).L(str, nVar, aVar, cVar);
                            if (nVar.X()) {
                                return;
                            }
                        }
                    } else {
                        for (int i5 = 0; i5 < LazyList.size(value); i5++) {
                            ((i) LazyList.get(value, i5)).L(str, nVar, aVar, cVar);
                            if (nVar.X()) {
                                return;
                            }
                        }
                    }
                }
                return;
            }
            for (i iVar : iVarArrP) {
                iVar.L(str, nVar, aVar, cVar);
                if (nVar.X()) {
                    return;
                }
            }
        }
    }

    @Override // pk.f, pk.a
    public void d0() throws Exception {
        D0();
        super.d0();
    }
}
