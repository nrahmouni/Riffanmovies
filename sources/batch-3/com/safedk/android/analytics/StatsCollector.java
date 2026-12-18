package com.safedk.android.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.t;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class StatsCollector implements com.safedk.android.internal.a {
    public static volatile int a = 0;
    private static final String c = "StatsCollector";
    private static final String d = "SafeDKEvents.";
    private static StatsCollector e;
    private static boolean m;
    private static boolean o = false;
    private static boolean p = false;
    private static final Object q = new Object();
    private SharedPreferences h;
    private volatile AtomicBoolean i;
    private StatsReporter k;
    private String n;
    private PersistentConcurrentHashMap<String, StatsEvent> f = new PersistentConcurrentHashMap<>();
    private Map<String, t> g = new HashMap();
    public AtomicLong b = new AtomicLong(0L);
    private AtomicBoolean j = new AtomicBoolean(false);
    private ExecutorService l = Executors.newSingleThreadExecutor();

    public enum EventType {
        Network,
        Launch,
        Thread,
        Location,
        CaughtException,
        UserDataAccess,
        ActiveUser,
        BrandSafety,
        AdIntelligenceFill,
        ANR,
        UserSession,
        crash,
        redirect
    }

    public static boolean a() {
        return o;
    }

    public static void a(boolean z) {
        o = z;
    }

    public static boolean b() {
        return p;
    }

    public static void b(boolean z) {
        synchronized (q) {
            Logger.d(c, "setActiveMode to " + z);
            m = z;
            e = null;
        }
    }

    public static StatsCollector c() {
        StatsCollector statsCollector = null;
        if (!o && !SafeDK.b()) {
            Logger.d(c, "Reporter thread has not been initialized yet");
        } else {
            synchronized (q) {
                if (e == null) {
                    e = new StatsCollector(300, com.safedk.android.internal.b.getInstance().isInBackground(), 5000, null, k.a(SafeDK.getInstance().l()));
                }
                statsCollector = e;
            }
        }
        return statsCollector;
    }

    private StatsCollector(int interval, boolean isBackground, int maximumEventsSize, StatsReporter statsReporter, String processName) {
        this.n = null;
        if (m) {
            Logger.d(c, "Initializing Stats collector");
            a(interval, isBackground, statsReporter);
            this.n = d + processName;
            com.safedk.android.internal.b.getInstance().registerBackgroundForegroundListener(this);
        }
    }

    public void d() {
        this.l.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.1
            @Override // java.lang.Runnable
            public void run() {
                PersistentConcurrentHashMap persistentConcurrentHashMap;
                try {
                    Logger.d(StatsCollector.c, "Attempting to load Stats events from storage.");
                    try {
                        persistentConcurrentHashMap = new PersistentConcurrentHashMap(StatsCollector.this.n);
                    } catch (Throwable th) {
                        Logger.d(StatsCollector.c, "Error loading events from storage file " + StatsCollector.this.n + " : " + th.getMessage(), th);
                        persistentConcurrentHashMap = new PersistentConcurrentHashMap();
                    }
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    if (StatsCollector.this.f != null && StatsCollector.this.f.size() > 0) {
                        concurrentHashMap.putAll(StatsCollector.this.f);
                        Logger.d(StatsCollector.c, "Stats repository contains " + concurrentHashMap.size() + " items. they will be added to the stored ones.");
                    } else {
                        Logger.d(StatsCollector.c, "Stats repository does not contain previously accumulated events.");
                    }
                    synchronized (StatsCollector.q) {
                        StatsCollector.this.f = persistentConcurrentHashMap;
                    }
                    Logger.d(StatsCollector.c, StatsCollector.this.f.size() + " events loaded from storage");
                    for (StatsEvent statsEvent : StatsCollector.this.f.values()) {
                        String strC = null;
                        if (statsEvent.c() != null) {
                            strC = statsEvent.c();
                        }
                        Logger.d(StatsCollector.c, "Setting event maturity, next_session, first_session (" + SafeDK.getInstance().e() + ") for stored event. key " + strC);
                        statsEvent.b(true);
                        statsEvent.c(true);
                        statsEvent.a(SafeDK.getInstance().e());
                        if (!TextUtils.isEmpty(StatsCollector.this.f.a())) {
                            Logger.d(StatsCollector.c, "sdk_null_check sc added value" + StatsCollector.this.f.a());
                        }
                    }
                    if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                        StatsCollector.this.f.a(false);
                        for (StatsEvent statsEvent2 : concurrentHashMap.values()) {
                            Logger.d(StatsCollector.c, "adding previously accumulated event to the stats repository : " + statsEvent2.toString());
                            StatsCollector.this.b(statsEvent2);
                        }
                        StatsCollector.this.f.a(true);
                    }
                    Logger.d(StatsCollector.c, "Completed Loading events from storage. " + StatsCollector.this.f.size() + " items loaded");
                    boolean unused = StatsCollector.p = true;
                    if (StatsCollector.this.f.size() > 0) {
                        Logger.d(StatsCollector.c, StatsCollector.this.f.size() + " event(s) will be reported");
                        StatsCollector.this.d(true);
                    }
                    SafeDK.getInstance().j();
                } catch (Throwable th2) {
                    Logger.d(StatsCollector.c, "Error loading events from storage : " + th2.getMessage(), th2);
                }
            }
        });
    }

    public PersistentConcurrentHashMap<String, StatsEvent> e() {
        return this.f;
    }

    public ConcurrentHashMap<String, StatsEvent> a(EventType eventType) {
        ConcurrentHashMap<String, StatsEvent> concurrentHashMap = new ConcurrentHashMap<>();
        for (String str : this.f.keySet()) {
            StatsEvent statsEvent = (StatsEvent) this.f.get(str);
            if (statsEvent != null && statsEvent.b().equals(eventType)) {
                Logger.d(c, "Get events by type adding event with key " + str);
                concurrentHashMap.put(statsEvent.c(), statsEvent);
            }
        }
        return concurrentHashMap;
    }

    public Map<String, t> f() {
        return this.g;
    }

    public boolean a(String str, String str2) {
        return this.g != null && this.g.containsKey(str) && this.g.get(str).c().equals(str2);
    }

    private void a(Context context, String str) {
        this.h = context.getSharedPreferences(str, 0);
        this.h.edit().clear().commit();
        Logger.d(c, "Old StatsRepository data cleared");
    }

    public void a(int i, boolean z, int i2, StatsReporter statsReporter) {
        a(i, z, statsReporter);
        this.j.set(true);
    }

    private void a(int i, boolean z, StatsReporter statsReporter) {
        a = i;
        this.b.set(k.b(System.currentTimeMillis()));
        this.i = new AtomicBoolean(z);
        this.k = statsReporter;
    }

    public void a(StatsEvent statsEvent) {
        b(Collections.singletonList(statsEvent));
    }

    public void a(List<StatsEvent> list) {
        b(list);
    }

    private void b(final List<StatsEvent> list) {
        if (m) {
            this.l.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        k.b(StatsCollector.c, "received stats safety event " + list + ", isOnUiThread = " + k.c());
                        if (!StatsCollector.this.i.get()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                StatsCollector.this.b((StatsEvent) it.next());
                            }
                            StatsCollector.this.d(false);
                            return;
                        }
                        for (StatsEvent statsEvent : list) {
                            if (statsEvent.a_() && !statsEvent.i().equals("com.safedk")) {
                                StatsCollector.this.b(statsEvent);
                                StatsCollector.this.d(true);
                            } else {
                                Logger.d(StatsCollector.c, "Saving bundle to disk : " + statsEvent.toString());
                                StatsCollector.this.b(statsEvent);
                            }
                        }
                    } catch (Throwable th) {
                        Logger.e(StatsCollector.c, th.getMessage(), th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        }
    }

    synchronized void b(StatsEvent statsEvent) {
        String strC = statsEvent.c();
        k();
        if (strC != null) {
            if (this.f.containsKey(strC)) {
                StatsEvent statsEvent2 = (StatsEvent) this.f.get(strC);
                statsEvent2.b(statsEvent);
                this.f.put(strC, statsEvent2);
                Logger.d(c, "Event " + strC + " found. Aggregating. event = " + statsEvent2.e().toString() + ", isOnUiThread = " + k.c());
            } else {
                this.f.put(strC, statsEvent);
                Logger.d(c, "Event " + strC + " found. Adding. event = " + statsEvent.e().toString() + ", isOnUiThread = " + k.c());
            }
        } else {
            Logger.d(c, "Event key is null, cannot add to events repository.");
        }
    }

    public synchronized void a(String str) {
        k();
        if (str != null) {
            if (((StatsEvent) this.f.remove(str)) != null) {
                Logger.d(c, "Event successfully removed from events repository, key=" + str);
            } else {
                Logger.d(c, "Event to remove wasn't found in events repository, key=" + str);
            }
        } else {
            Logger.d(c, "Event key is null, cannot remove from events repository.");
        }
    }

    public synchronized void g() {
        if (m) {
            Logger.d(c, "onBackground started");
            this.i.set(true);
            this.l.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.3
                @Override // java.lang.Runnable
                public void run() {
                    StatsCollector.this.d(true);
                }
            });
        }
    }

    public synchronized void h() {
        if (m) {
            Logger.d(c, "onForeground started");
            this.i.set(false);
            this.l.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.4
                @Override // java.lang.Runnable
                public void run() {
                    StatsCollector.this.d(true);
                }
            });
        }
    }

    public boolean i() {
        return com.safedk.android.internal.b.getInstance().getForegroundActivity() == null || this.i.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z) {
        try {
            Logger.d(c, "sendEvents started, persistImmatureEvents=" + z + ", isOnUiThread = " + k.c());
            synchronized (q) {
                if (this.f == null || this.f.size() == 0) {
                    Logger.d(c, "sendEvents no events to report, skipping");
                } else {
                    HashSet<StatsEvent> hashSet = new HashSet(this.f.values());
                    HashSet hashSet2 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        StatsEvent statsEvent = (StatsEvent) it.next();
                        k.b(c, "event " + statsEvent.c() + ", mature=" + statsEvent.a_() + ", event details " + statsEvent.toString());
                        if (!statsEvent.a_()) {
                            hashSet2.add(statsEvent);
                            it.remove();
                        }
                    }
                    Logger.d(c, "sendEvents " + (hashSet != null ? hashSet.toString() : ""));
                    k();
                    boolean zIsInBackground = com.safedk.android.internal.b.getInstance().isInBackground();
                    boolean zI = i();
                    Logger.d(c, "foregroundActivity is null? " + zIsInBackground + ", is background? " + this.i.get());
                    ArrayList<Bundle> arrayListA = this.k.a(hashSet);
                    if (arrayListA.size() > 0 && !zI) {
                        Logger.d(c, "sendEvents sending the following events (" + arrayListA.size() + ") : " + arrayListA.toString());
                        synchronized (arrayListA) {
                            this.k.a(arrayListA);
                            for (Bundle bundle : arrayListA) {
                                if (SafeDK.getInstance().z() != null && SafeDK.getInstance().z().e() != null) {
                                    Logger.d(c, "eventIds removed " + bundle.getString("event_id") + " found = " + SafeDK.getInstance().z().e().remove(bundle.getString("event_id")));
                                }
                                if (bundle.containsKey("event_type") && bundle.getString("event_type").equals("impression")) {
                                    Logger.d(c, "sendEvents removing brand safety event  " + bundle.getString("impression_id"));
                                    this.f.remove(bundle.getString("impression_id"));
                                } else if (bundle.containsKey("event_type") && bundle.getString("event_type").equals("redirect")) {
                                    Logger.d(c, "sendEvents removing redirect event for key  " + RedirectEvent.a(bundle) + ", exists ? " + this.f.containsKey(RedirectEvent.a(bundle)));
                                    this.f.remove(RedirectEvent.a(bundle));
                                } else {
                                    Logger.d(c, "sendEvents Cannot remove event from stats repository " + bundle.toString());
                                }
                            }
                            if (SafeDK.getInstance().z() != null) {
                                Logger.d(c, "eventIds remaining : " + SafeDK.getInstance().z().e());
                            }
                        }
                        CreativeInfoManager.h();
                    } else if (zI) {
                        Logger.d(c, "sendEvents will not report because the app is in the background");
                    }
                    if (z) {
                        Logger.d(c, "sendEvents persisting immature events");
                        if (hashSet2.size() > 0) {
                            Logger.d(c, hashSet2.size() + " sendEvents events to save");
                            Iterator it2 = hashSet2.iterator();
                            while (it2.hasNext()) {
                                b((StatsEvent) it2.next());
                            }
                        }
                    } else if (this.f != null && hashSet != null && this.f.size() > 0 && hashSet.size() > 0) {
                        Logger.d(c, "Before removing stats. repository size = " + this.f.size() + " repository keys = " + this.f.keySet().toString() + ", events (" + hashSet.size() + ") :" + hashSet.toString());
                        for (StatsEvent statsEvent2 : hashSet) {
                            Logger.d(c, "event key is " + statsEvent2.c());
                            this.f.remove(statsEvent2.c(), statsEvent2);
                        }
                        Logger.d(c, "After removing stats events (" + this.f.size() + ") :" + this.f);
                    } else {
                        Logger.d(c, "No events to remove from events repository");
                    }
                }
            }
        } catch (Exception e2) {
            Logger.d(c, e2.getMessage(), e2);
            new CrashReporter().caughtException(e2);
        }
    }

    private void k() {
        if (this.k == null) {
            Logger.d(c, "statsReporter is null, initializing");
            StatsReporter.a();
            this.k = StatsReporter.b();
        }
    }
}
