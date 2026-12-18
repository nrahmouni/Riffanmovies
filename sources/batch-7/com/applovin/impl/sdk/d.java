package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d implements AppLovinBroadcastManager.Receiver {
    private final k a;
    private final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f67c = Collections.synchronizedList(new ArrayList());

    public interface a {
        void a(com.applovin.impl.sdk.ad.b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(c.a aVar) {
        if (aVar == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdPersistenceManager", "Ad failed to persist");
                return;
            }
            return;
        }
        this.f67c.add(aVar);
        if (((Boolean) this.a.a(l4.U0)).booleanValue()) {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.a.p0().b(n4.C);
        this.b.a();
    }

    public void a(com.applovin.impl.t tVar, a aVar) {
        if (aVar == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().b("AdPersistenceManager", "Persisted ad could not be retrieved: listener is null");
            }
            com.applovin.impl.g1.a("Persisted ad could not be retrieved: listener is null", new Object[0]);
            return;
        }
        if (tVar == null) {
            a(aVar, null, null, "Persisted ad could not be retrieved: adZone is null");
            return;
        }
        this.a.g().a(y1.H, tVar, null);
        c.a aVarA = a(tVar.g());
        this.b.a(aVarA, new g0(this, aVar, aVarA, tVar));
    }

    public void b() {
        f();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
    }

    private void e() {
        String str = (String) this.a.p0().a(n4.C);
        if (str == null) {
            return;
        }
        JSONArray jsonArray = JsonUtils.toJsonArray(str, new JSONArray());
        for (int length = jsonArray.length() - 1; length >= 0; length--) {
            c.a aVarA = c.a.a(JsonUtils.getJSONObject(jsonArray, length, new JSONObject()), this.a);
            if (aVarA != null) {
                if (a(aVarA)) {
                    long jC = aVarA.c() - SystemClock.elapsedRealtime();
                    this.a.g().d(y1.K, CollectionUtils.map("details", "ttl = " + jC + "ms"));
                } else {
                    this.f67c.add(0, aVarA);
                }
            }
        }
    }

    private void f() {
        this.a.q0().a(new f6(this.a, "loadPersistedAdFilesQueueAndCleanupAsync", new d0(this)), r5.b.e);
    }

    private void h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f67c) {
            Iterator it = this.f67c.iterator();
            while (it.hasNext()) {
                arrayList.add(((c.a) it.next()).a());
            }
        }
        this.a.p0().b(n4.C, new JSONArray((Collection) arrayList).toString());
    }

    public void g() {
        this.a.q0().a(new f6(this.a, "resetManagerState", new f0(this)), r5.b.e);
    }

    public d(k kVar) {
        this.a = kVar;
        this.b = new c(kVar);
    }

    private void d(c.a aVar) {
        if (aVar != null && this.f67c.remove(aVar)) {
            this.b.b(aVar);
        }
    }

    public void b(com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null) {
            return;
        }
        this.a.g().a(y1.E, bVar);
        this.b.b(bVar, new e0(this));
    }

    public void onReceive(Intent intent, Map map) {
        h();
    }

    private boolean b(c.a aVar) {
        long jB = aVar.b();
        return (jB == 0 || jB == k.n()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        e();
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, c.a aVar2, com.applovin.impl.t tVar, com.applovin.impl.sdk.ad.b bVar, String str) {
        if (bVar != null && !StringUtils.isValidString(str)) {
            a(aVar, bVar, aVar2);
        } else {
            a(aVar, aVar2, tVar, str);
        }
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null) {
            return;
        }
        d(c.a.a(bVar));
    }

    private c.a a(AppLovinAdType appLovinAdType) {
        c.a aVar;
        synchronized (this.f67c) {
            Iterator it = this.f67c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = (c.a) it.next();
                if (aVar.f().equals(appLovinAdType) && !a(aVar) && b(aVar)) {
                    break;
                }
            }
            this.f67c.remove(aVar);
        }
        return aVar;
    }

    private void a(a aVar, c.a aVar2, com.applovin.impl.t tVar, String str) {
        if (aVar == null) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("AdPersistenceManager", str);
        }
        aVar.a(null);
        this.b.b(aVar2);
        this.a.g().a(y1.J, tVar, new AppLovinError(-1, str));
    }

    private void a(a aVar, com.applovin.impl.sdk.ad.b bVar, c.a aVar2) {
        if (aVar == null) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("AdPersistenceManager", "Loading persisted ad");
        }
        aVar.a(bVar);
        this.b.b(aVar2);
        this.a.g().a(y1.I, bVar);
    }

    private boolean a(c.a aVar) {
        return SystemClock.elapsedRealtime() + ((Long) this.a.a(l4.W0)).longValue() >= aVar.c();
    }

    private void a() {
        synchronized (this.f67c) {
            this.b.a(new ArrayList(this.f67c));
        }
    }
}
