package com.applovin.impl.sdk;

import com.applovin.impl.q2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class p {
    private final o a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f233b = new HashMap(5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f234c = new Object();
    private final Map d = Collections.synchronizedMap(new HashMap(5));
    private final Map e = Collections.synchronizedMap(new HashMap(5));

    public static class a {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f236c;

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.a(this)) {
                return false;
            }
            String strB = b();
            String strB2 = aVar.b();
            if (strB != null ? !strB.equals(strB2) : strB2 != null) {
                return false;
            }
            String strA = a();
            String strA2 = aVar.a();
            if (strA != null ? !strA.equals(strA2) : strA2 != null) {
                return false;
            }
            String strC = c();
            String strC2 = aVar.c();
            return strC != null ? strC.equals(strC2) : strC2 == null;
        }

        public String a() {
            return this.f235b;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.f236c;
        }

        public String toString() {
            return "MediationWaterfallWinnerTracker.WinningAd(bCode=" + b() + ", adapterName=" + a() + ", networkName=" + c() + ")";
        }

        public a(String str, String str2, String str3) {
            this.a = str;
            this.f235b = str2;
            this.f236c = str3;
        }

        public int hashCode() {
            int iHashCode;
            int iHashCode2;
            String strB = b();
            int iHashCode3 = 43;
            if (strB == null) {
                iHashCode = 43;
            } else {
                iHashCode = strB.hashCode();
            }
            String strA = a();
            int i = (iHashCode + 59) * 59;
            if (strA == null) {
                iHashCode2 = 43;
            } else {
                iHashCode2 = strA.hashCode();
            }
            int i2 = i + iHashCode2;
            String strC = c();
            int i3 = i2 * 59;
            if (strC != null) {
                iHashCode3 = strC.hashCode();
            }
            return i3 + iHashCode3;
        }
    }

    public String a(String str) {
        return (String) this.e.get(str);
    }

    public void b(q2 q2Var) {
        this.d.put(q2Var.getAdUnitId(), q2Var.O());
    }

    public void c(q2 q2Var) {
        synchronized (this.f234c) {
            if (o.a()) {
                this.a.a("MediationWaterfallWinnerTracker", "Tracking winning ad: " + q2Var);
            }
            this.f233b.put(q2Var.getAdUnitId(), new a(q2Var.C(), q2Var.c(), q2Var.getNetworkName()));
        }
        this.e.put(q2Var.getAdUnitId(), q2Var.O());
    }

    public void a(q2 q2Var) {
        synchronized (this.f234c) {
            String adUnitId = q2Var.getAdUnitId();
            a aVar = (a) this.f233b.get(adUnitId);
            if (aVar == null) {
                if (o.a()) {
                    this.a.a("MediationWaterfallWinnerTracker", "No previous winner to clear.");
                }
                return;
            }
            if (q2Var.C().equals(aVar.b())) {
                if (o.a()) {
                    this.a.a("MediationWaterfallWinnerTracker", "Clearing previous winning ad: " + aVar);
                }
                this.f233b.remove(adUnitId);
            } else if (o.a()) {
                this.a.a("MediationWaterfallWinnerTracker", "Previous winner not cleared for ad: " + q2Var + " , since it could have already been updated with a new ad: " + aVar);
            }
        }
    }

    public String b(String str) {
        return (String) this.d.get(str);
    }

    public p(k kVar) {
        this.a = kVar.O();
    }

    public a c(String str) {
        a aVar;
        synchronized (this.f234c) {
            aVar = (a) this.f233b.get(str);
        }
        return aVar;
    }
}
