package com.fyber.inneractive.sdk.network.timeouts.request;

import com.fyber.inneractive.sdk.config.global.features.k;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c extends a {
    public double m;

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(k kVar, String str) {
        return kVar.b(str, this.l);
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int b(k kVar, String str) {
        String str2 = this.l;
        kVar.getClass();
        String strA = k.a(new String[]{str, "min", "rat", "bidding", k.e(str2)});
        String strA2 = k.a(new String[]{str, "min", "rat", "bidding", "all_mediators"});
        "read".equalsIgnoreCase(str);
        Integer numA = kVar.a(strA2);
        int iIntValue = numA != null ? numA.intValue() : 5000;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int c(k kVar, String str) {
        String str2 = this.l;
        kVar.getClass();
        String strA = k.a(new String[]{str, "rat", "bidding", "perc", k.e(str2)});
        String strA2 = k.a(new String[]{str, "rat", "bidding", "perc", "all_mediators"});
        "read".equalsIgnoreCase(str);
        Integer numA = kVar.a(strA2);
        int iIntValue = numA != null ? numA.intValue() : 15;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(k kVar) {
        String str = this.l;
        kVar.getClass();
        String strA = k.a(new String[]{"timeout", "threshold", "rat", "bidding", k.e(str)});
        Integer numA = kVar.a(k.a(new String[]{"timeout", "threshold", "rat", "bidding", "all_mediators"}));
        int iIntValue = numA != null ? numA.intValue() : 300;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    public c(String str, k kVar, String str2) {
        super(str, kVar, str2);
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final void d(k kVar, String str) {
        boolean zBooleanValue;
        super.d(kVar, str);
        Boolean boolC = kVar.c("reverse_retries");
        if (boolC != null) {
            zBooleanValue = boolC.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.g = zBooleanValue;
        String strA = k.a(new String[]{"retry_interval", "rat", "bidding"});
        int iIntValue = 100;
        Integer numA = kVar.a(k.a(new String[]{"retry_interval", "all_mediators"}));
        if (numA != null) {
            iIntValue = numA.intValue();
        }
        Integer numA2 = kVar.a(strA);
        if (numA2 != null) {
            iIntValue = numA2.intValue();
        }
        this.e = iIntValue;
        this.c = (this.i + this.h) - (iIntValue + this.f);
        String strA2 = k.a(new String[]{"bidding", "irat", k.e(this.l)});
        int iIntValue2 = 10000;
        Integer numA3 = kVar.a(k.a(new String[]{"bidding", "irat", "all_mediators"}));
        if (numA3 != null) {
            iIntValue2 = numA3.intValue();
        }
        Integer numA4 = kVar.a(strA2);
        if (numA4 != null) {
            iIntValue2 = numA4.intValue();
        }
        this.d = iIntValue2;
        this.m = ((double) Math.min(this.k, this.j)) / ((double) Math.max(this.k, this.j));
        b(this.d);
        this.a = Math.max(0, a());
        if (this.g) {
            IAlog.a("%s : RequestBiddingAdTimeout shouldReverseRetries - reversing timeouts", new Object[]{IAlog.a(this)});
            a(0);
        }
        IAlog.a("%s : RequestBiddingAdTimeout init timeouts, total retries: %d", new Object[]{IAlog.a(this), Integer.valueOf(this.a)});
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int c() {
        return this.e;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(int i) {
        if (this.g) {
            i = this.a - i;
        }
        int i2 = (this.b * i) + this.d;
        IAlog.a("%s : RequestBiddingAdTimeout resolveTimeoutForRetry, timeout: %d ms for retry: %d", new Object[]{IAlog.a(this), Integer.valueOf(i2), Integer.valueOf(i)});
        b(i2);
        return i2;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int b() {
        return this.a;
    }

    public final void b(int i) {
        double d = this.m;
        if (d == 1.0d || d == 0.0d) {
            IAlog.a("%s : RequestBiddingAdTimeout Ratio: %f, connection and read timeouts should be divided in equal proportions", new Object[]{IAlog.a(this), Double.valueOf(this.m)});
            this.m = 0.5d;
        }
        int i2 = (int) (((double) i) * this.m);
        this.h = i2;
        this.i = i - i2;
        IAlog.a("%s : RequestBiddingAdTimeout Update timeouts connection: %d read: %d", new Object[]{IAlog.a(this), Integer.valueOf(this.i), Integer.valueOf(this.h)});
    }
}
