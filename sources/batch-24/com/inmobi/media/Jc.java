package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Jc {
    public static final Jc a = new Jc();
    public static T0 b;

    @WorkerThread
    public final void a() {
        try {
            e();
            d();
        } catch (Exception unused) {
            wh.p.f("Jc", "TAG");
        }
    }

    public static void e() {
        boolean zBooleanValue;
        T0 t0;
        try {
            Context contextD = Kb.d();
            if (contextD != null) {
                T0 t1 = new T0();
                try {
                    wh.s.b(AdvertisingIdClient.class).f();
                    try {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(contextD);
                        wh.p.f(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                        t1.a(advertisingIdInfo.getId());
                        t1.a(advertisingIdInfo.isLimitAdTrackingEnabled());
                        b = t1;
                        Boolean bool = ca.b;
                        boolean z = false;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                            z = zBooleanValue;
                        } else {
                            Context contextD2 = Kb.d();
                            if (contextD2 != null) {
                                ConcurrentHashMap concurrentHashMap = e6.b;
                                e6 e6VarA = d6.a(contextD2, "user_info_store");
                                wh.p.g("user_age_restricted", "key");
                                ca.b = Boolean.valueOf(e6VarA.a.getBoolean("user_age_restricted", false));
                            }
                            Boolean bool2 = ca.b;
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                                z = zBooleanValue;
                            }
                        }
                        if (z && (t0 = b) != null) {
                            t0.a(null);
                        }
                    } catch (Exception unused) {
                        wh.p.f("Jc", "TAG");
                    }
                } catch (NoClassDefFoundError unused2) {
                }
            }
        } catch (Exception unused3) {
            wh.p.f("Jc", "TAG");
        }
    }

    public final T0 b() {
        return b;
    }

    public final Boolean c() {
        T0 t0 = b;
        if (t0 != null) {
            return t0.c();
        }
        return null;
    }

    public final void d() {
        String strA;
        try {
            T0 t0 = b;
            if (t0 == null || (strA = t0.a()) == null) {
                return;
            }
            wh.p.f("Jc", "TAG");
            I6.a((byte) 2, "Jc", "Publisher device Id is ".concat(strA));
        } catch (Exception unused) {
            wh.p.f("Jc", "TAG");
        }
    }

    public static final void f() {
        e();
    }

    public final void a(boolean z) {
        T0 t0 = b;
        if (t0 == null) {
            return;
        }
        if (z) {
            t0.a(null);
        } else if (t0.a() == null) {
            Kb.a(new z6.j0());
        }
    }
}
