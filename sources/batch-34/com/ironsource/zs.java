package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.FeaturesManager;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zs implements fi, fi.a {
    private Map<String, w> a = new LinkedHashMap();
    private final tn b = new tn();
    private final ReadWriteLock c = new ReentrantReadWriteLock();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ys.values().length];
            try {
                iArr[ys.CurrentlyLoadedAdsAndFullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ys.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ys.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final void b() {
        xs sessionHistoryConfig = FeaturesManager.getInstance().getSessionHistoryConfig();
        tn tnVar = this.b;
        wh.p.f(sessionHistoryConfig, "configuration");
        tnVar.a(a(sessionHistoryConfig));
        this.b.a(a());
    }

    public int a(IronSource.AD_UNIT ad_unit) {
        wh.p.g(ad_unit, "adFormat");
        this.c.readLock().lock();
        try {
            w wVar = this.a.get(ad_unit.toString());
            return wVar != null ? wVar.a() : 0;
        } finally {
            this.c.readLock().unlock();
        }
    }

    public List<String> a() {
        this.c.readLock().lock();
        try {
            Map<String, w> map = this.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, w> entry : map.entrySet()) {
                if (entry.getValue().b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return jh.b0.B0(linkedHashMap.keySet());
        } finally {
            this.c.readLock().unlock();
        }
    }

    public Map<String, JSONObject> a(xs xsVar) {
        Map<String, JSONObject> mapM;
        wh.p.g(xsVar, "configuration");
        this.c.readLock().lock();
        try {
            int i = a.a[xsVar.a().ordinal()];
            if (i == 1) {
                mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("shf", a(kt.a)), ih.i.a("shcl", a(kt.b))});
            } else if (i == 2) {
                mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("shcl", a(kt.b))});
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mapM = kotlin.collections.a.h();
            }
            this.c.readLock().unlock();
            return mapM;
        } catch (Throwable th) {
            this.c.readLock().unlock();
            throw th;
        }
    }

    public JSONObject a(kt ktVar) {
        wh.p.g(ktVar, a9.a.t);
        this.c.readLock().lock();
        try {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            for (Map.Entry<String, w> entry : this.a.entrySet()) {
                String key = entry.getKey();
                JSONObject jSONObjectB = entry.getValue().b(ktVar);
                if (jSONObjectB.length() > 0) {
                    jSONObjectJsonObjectInit.put(key, jSONObjectB);
                }
            }
            this.c.readLock().unlock();
            return jSONObjectJsonObjectInit;
        } catch (Throwable th) {
            this.c.readLock().unlock();
            throw th;
        }
    }

    public void a(at atVar) {
        wh.p.g(atVar, "historyRecord");
        this.c.writeLock().lock();
        try {
            n0 n0VarA = atVar.a();
            String strValueOf = String.valueOf(n0VarA != null ? n0VarA.b() : null);
            Map<String, w> map = this.a;
            w wVar = map.get(strValueOf);
            if (wVar == null) {
                wVar = new w();
                map.put(strValueOf, wVar);
            }
            wVar.a(atVar.a(new gt()));
            this.c.writeLock().unlock();
            b();
        } catch (Throwable th) {
            this.c.writeLock().unlock();
            throw th;
        }
    }
}
