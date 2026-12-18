package com.safedk.android.analytics;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class StatsReporter implements AppLovinCommunicatorPublisher {
    private static final String a = "StatsReporter";
    private static StatsReporter b;
    private static final ExecutorService c = Executors.newSingleThreadExecutor();

    public String getCommunicatorId() {
        return "SafeDK";
    }

    public static synchronized void a() {
        b = new StatsReporter();
    }

    public static synchronized StatsReporter b() {
        return b;
    }

    public void a(final ArrayList<Bundle> arrayList) {
        try {
            c.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsReporter.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (arrayList.size() > 0) {
                            Logger.d(StatsReporter.a, "Starting report stats events!, isOnUiThread = " + k.c());
                            AppLovinBridge.a(arrayList, StatsReporter.this);
                        }
                    } catch (Throwable th) {
                        Logger.e(StatsReporter.a, "Caught exception while creating json data", th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.e(a, "failed during report events: " + arrayList, th);
            new CrashReporter().caughtException(th);
        }
    }

    public ArrayList<Bundle> a(Set<StatsEvent> set) {
        Logger.d(a, "filters reports and bundle started, events to send : " + (set == null ? "null" : Integer.valueOf(set.size())) + ", isOnUiThread = " + k.c());
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            for (StatsEvent statsEvent : set) {
                boolean z = false;
                if (SafeDK.b() && (statsEvent.b().equals(StatsCollector.EventType.h) || statsEvent.b().equals(StatsCollector.EventType.m))) {
                    z = true;
                }
                Logger.d(a, "filters reports and bundle Event type = " + statsEvent.b() + "; should report = " + z);
                Bundle bundleE = statsEvent.e();
                k.b(a, "filters reports and bundle " + statsEvent.b() + " event:" + k.a(bundleE));
                if (z) {
                    Set<String> setF = statsEvent.f();
                    if (setF != null) {
                        HashSet hashSet = new HashSet();
                        for (String str : setF) {
                            if (!bundleE.containsKey(str)) {
                                hashSet.add(str);
                            }
                        }
                        if (hashSet.size() > 0) {
                            Logger.d(a, "filters reports and bundle *** missing fields: " + hashSet);
                        }
                    }
                    arrayList.add(bundleE);
                    k.b(a, "filters reports and bundle event to be reported : " + bundleE.toString());
                }
            }
        } catch (Exception e) {
            Logger.e(a, "Exception filtering events for report", e);
        }
        return arrayList;
    }

    public synchronized boolean a(CreativeInfo creativeInfo, c cVar) {
        boolean z;
        Bundle bundle = cVar.A;
        Logger.d(a, "notify Max started , CI = " + creativeInfo + ", applovin data = " + bundle + ", isOnUiThread = " + k.c());
        if (creativeInfo != null && creativeInfo.aa() != null && bundle != null) {
            String strZ = com.safedk.android.analytics.brandsafety.b.a(cVar, creativeInfo) ? cVar.z() : creativeInfo.aa();
            Logger.d(a, "Will notify Max about match, creative id = " + strZ);
            AppLovinBridge.reportMaxCreativeId(bundle, strZ, b());
            z = true;
        } else {
            Logger.d(a, "Cannot notify Max about match");
            z = false;
        }
        return z;
    }
}
