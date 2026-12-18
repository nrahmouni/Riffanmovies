package com.safedk.android.analytics.brandsafety;

import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.analytics.events.MaxEvent;
import com.safedk.android.analytics.events.MaxEvents;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class p {
    public static final int a = 50;
    public static final int b = 10;
    public static final int c = 30000;
    private static final String d = "MaxEventsManager";
    private static final Object e = new Object();
    private static p f;
    private MaxEvents g = new MaxEvents(50);
    private MaxEvents h = new MaxEvents(5);

    private p() {
    }

    public static p a() {
        p pVar;
        synchronized (e) {
            if (f == null) {
                f = new p();
            }
            pVar = f;
        }
        return pVar;
    }

    public synchronized void a(MaxEvent maxEvent) {
        this.g.a(maxEvent);
    }

    public void b(MaxEvent maxEvent) {
        Logger.d(d, "Adding MAX Will display event. #event is " + this.h.size() + ",  maxEvent=" + maxEvent.toString());
        this.h.a(maxEvent);
    }

    public MaxEvents b() {
        MaxEvents maxEventsD = d();
        return maxEventsD.size() >= 10 ? maxEventsD : a(10);
    }

    private synchronized MaxEvents d() {
        MaxEvents maxEvents;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Logger.d(d, ShapeEntity.ShapeArgs.DEFAULT_D);
        maxEvents = new MaxEvents(50);
        for (MaxEvent maxEvent : this.g) {
            if (jCurrentTimeMillis - (maxEvent.c() * 1000) < 30000) {
                Logger.d(d, "getEventFromLastInterval Adding max event ts = " + jCurrentTimeMillis + ", " + maxEvent.toString());
                maxEvents.a(maxEvent);
            }
        }
        return maxEvents;
    }

    public synchronized MaxEvents a(int i) {
        MaxEvents maxEvents;
        maxEvents = new MaxEvents(i);
        for (int size = this.g.size() < 10 ? 0 : this.g.size() - 10; size < this.g.size(); size++) {
            Logger.d(d, "getLastXEvents adding max event index " + size + " " + ((MaxEvent) this.g.get(size)).toString());
            maxEvents.a(new MaxEvent(((MaxEvent) this.g.get(size)).b(), ((MaxEvent) this.g.get(size)).c(), ((MaxEvent) this.g.get(size)).d(), ((MaxEvent) this.g.get(size)).e(), ((MaxEvent) this.g.get(size)).a(), ((MaxEvent) this.g.get(size)).f()));
        }
        return maxEvents;
    }

    public MaxEvents c() {
        return this.h;
    }
}
