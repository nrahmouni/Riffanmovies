package com.safedk.android.analytics.brandsafety;

import android.text.TextUtils;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d {
    private static final String j = "AdInfoKey";
    String a;
    String b;
    String c;
    String d;
    String e;
    BrandSafetyUtils.AdType f;
    String g = null;
    String h = null;
    boolean i = false;

    public d(String str, String str2, String str3, String str4, String str5, BrandSafetyUtils.AdType adType) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = adType;
    }

    private boolean a(BrandSafetyUtils.AdType adType) {
        return (adType == BrandSafetyUtils.AdType.c || adType == BrandSafetyUtils.AdType.b) ? false : true;
    }

    public boolean equals(Object o) {
        Logger.d(j, "equals started with this: " + this + " and that: " + o);
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        d dVar = (d) o;
        boolean zEquals = this.a.equals(dVar.a);
        boolean z = this.b != null && this.b.equals(dVar.b);
        boolean zEquals2 = zEquals && this.d.equals(dVar.d) && ((this.e != null && this.e.equals(dVar.e)) || (this.e == null && dVar.e == null));
        if (this.c != null) {
            zEquals2 &= this.c.equals(dVar.c);
            String strA = CreativeInfoManager.a(this.d, AdNetworkConfiguration.ak, ShapeEntity.ShapeArgs.DEFAULT_D);
            if (this.e != null && this.e.equals(strA) && !a(this.f)) {
                Logger.d(j, "not using placement id - equals result is: " + zEquals2);
                return zEquals2;
            }
        }
        return zEquals2 && z;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * this.d.hashCode();
        String strA = CreativeInfoManager.a(this.d, AdNetworkConfiguration.ak, ShapeEntity.ShapeArgs.DEFAULT_D);
        if (a(this.f) || this.e == null || !this.e.equals(strA)) {
            iHashCode *= this.b.hashCode();
        }
        if (this.c != null) {
            return iHashCode * this.c.hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        return "AdInfoKey{adUnitId=" + this.a + ", placementId=" + this.b + ", eventId=" + com.safedk.android.utils.k.b(this.c) + ", sdk=" + this.d + ", maxNetwork=" + com.safedk.android.utils.k.b(this.e) + "}";
    }

    public String a() {
        return (this.a != null ? this.a : ShapeEntity.ShapeArgs.DEFAULT_D) + "_" + (this.b != null ? this.b : ShapeEntity.ShapeArgs.DEFAULT_D) + "_" + (this.c != null ? this.c : ShapeEntity.ShapeArgs.DEFAULT_D) + "_" + (this.d != null ? this.d : ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    public boolean a(d dVar, CreativeInfo creativeInfo) {
        if (!dVar.equals(this)) {
            return false;
        }
        if (TextUtils.isEmpty(this.b)) {
            creativeInfo.h(dVar.b);
            this.b = dVar.b;
        }
        return true;
    }
}
