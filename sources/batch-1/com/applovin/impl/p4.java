package com.applovin.impl;

import android.os.SystemClock;
import com.applovin.mediation.MaxAdFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p4 {
    private final com.applovin.impl.sdk.k a;
    private final Map b = new HashMap();
    private final Object c = new Object();

    public enum b {
        AD_FORMAT,
        AD_UNIT_ID,
        ALL
    }

    public static class c {
        private final q4 a;
        private final long b;
        private final long c;

        public /* synthetic */ c(q4 q4Var, long j, a aVar) {
            this(q4Var, j);
        }

        public boolean a(Object obj) {
            return obj instanceof c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.a((Object) this) || b() != cVar.b() || a() != cVar.a()) {
                return false;
            }
            q4 q4VarC = c();
            q4 q4VarC2 = cVar.c();
            return q4VarC != null ? q4VarC.equals(q4VarC2) : q4VarC2 == null;
        }

        private c(q4 q4Var, long j) {
            this.a = q4Var;
            this.b = j;
            this.c = SystemClock.elapsedRealtime();
        }

        public long b() {
            return this.b;
        }

        public q4 c() {
            return this.a;
        }

        public String toString() {
            return "SignalCacheManager.SignalWrapper(signal=" + c() + ", expirationTimeMillis=" + b() + ", cacheTimestampMillis=" + a() + ")";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            if (SystemClock.elapsedRealtime() - this.c > this.b) {
                return true;
            }
            return false;
        }

        public long a() {
            return this.c;
        }

        public int hashCode() {
            int iHashCode;
            long jB = b();
            long jA = a();
            q4 q4VarC = c();
            int i = (((((int) (jB ^ (jB >>> 32))) + 59) * 59) + ((int) ((jA >>> 32) ^ jA))) * 59;
            if (q4VarC == null) {
                iHashCode = 43;
            } else {
                iHashCode = q4VarC.hashCode();
            }
            return i + iHashCode;
        }
    }

    public void a(q4 q4Var, r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        if (q4Var == null) {
            return;
        }
        long jU = r4Var.u();
        if (jU <= 0) {
            return;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("SignalCacheManager", "Caching signal for: " + r4Var);
        }
        String strA = a(r4Var, str, maxAdFormat);
        c cVar = new c(q4Var, jU, null);
        synchronized (this.c) {
            this.b.put(strA, cVar);
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.AD_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.AD_UNIT_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public p4(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
    }

    public q4 b(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        String strA = a(r4Var, str, maxAdFormat);
        synchronized (this.c) {
            c cVar = (c) this.b.get(strA);
            if (cVar == null) {
                return null;
            }
            if (cVar.d()) {
                this.b.remove(strA);
                return null;
            }
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("SignalCacheManager", "Returning cached signal for: " + r4Var);
            }
            return cVar.a;
        }
    }

    private String a(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        String strC = r4Var.c();
        int i = a.a[r4Var.t().ordinal()];
        if (i == 1) {
            return strC + "_" + maxAdFormat.getLabel();
        }
        if (i != 2) {
            return strC;
        }
        return strC + "_" + str;
    }
}
