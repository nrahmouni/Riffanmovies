package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.kd;
import com.ironsource.adqualitysdk.sdk.i.n;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ISAdQualitySegment {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private final long f4;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final Map<String, String> f5;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private double f6;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final AtomicBoolean f7;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final String f8;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final int f9;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final String f10;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final int f11;

    public static class Builder {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f17;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f20;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private double f18 = 999999.99d;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private int f19 = -1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private int f16 = -1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private AtomicBoolean f14 = null;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private long f12 = 0L;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private double f13 = -1.0d;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private Map<String, String> f15 = new HashMap();

        public ISAdQualitySegment build() {
            return new ISAdQualitySegment(this.f20, this.f19, this.f17, this.f16, this.f14, this.f13, this.f12, new HashMap(this.f15), (byte) 0);
        }

        public Builder setAge(int i) {
            if (i == 0) {
                return this;
            }
            if (i <= 0 || i > 199) {
                StringBuilder sb = new StringBuilder("setAge( ");
                sb.append(i);
                sb.append(" ) age must be between 1-199");
                n.m27("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f19 = i;
            }
            return this;
        }

        public Builder setInAppPurchasesTotal(double d) {
            if (d < 0.0d || d >= this.f18) {
                StringBuilder sb = new StringBuilder("setIAPTotal( ");
                sb.append(d);
                sb.append(" ) iapt must be between 0-");
                sb.append(this.f18);
                n.m27("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f13 = Math.floor(d * 100.0d) / 100.0d;
            }
            return this;
        }

        public Builder setIsPaying(boolean z) {
            if (this.f14 == null) {
                this.f14 = new AtomicBoolean();
            }
            this.f14.set(z);
            return this;
        }

        public Builder setLevel(int i) {
            if (i == 0) {
                return this;
            }
            if (i <= 0 || i >= 999999) {
                StringBuilder sb = new StringBuilder("setLevel( ");
                sb.append(i);
                sb.append(" ) level must be between 1-999999");
                n.m27("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f16 = i;
            }
            return this;
        }

        public Builder setUserCreationDate(long j) {
            if (j == 0) {
                return this;
            }
            if (j > 0) {
                this.f12 = j;
            } else {
                StringBuilder sb = new StringBuilder("setUserCreationDate( ");
                sb.append(j);
                sb.append(" ) is an invalid timestamp");
                n.m27("ISAdQualitySegment Builder", sb.toString());
            }
            return this;
        }

        public Builder setCustomData(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            try {
                if (this.f15.size() < 5) {
                    if (kd.ﾒ(str) && kd.ﾒ(str2) && kd.ﻛ(str, 32) && kd.ﻛ(str2, 32)) {
                        this.f15.put("sgct_".concat(String.valueOf(str)), str2);
                    } else {
                        StringBuilder sb = new StringBuilder("setCustomData( ");
                        sb.append(str);
                        sb.append(" , ");
                        sb.append(str2);
                        sb.append(" ) key and value must be alphanumeric and 1-32 in length");
                        n.m27("ISAdQualitySegment Builder", sb.toString());
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder("setCustomData( ");
                    sb2.append(str);
                    sb2.append(" , ");
                    sb2.append(str2);
                    sb2.append(" ) limited to 5 custom values. Ignoring custom value.");
                    n.m27("ISAdQualitySegment Builder", sb2.toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return this;
        }

        public Builder setGender(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            Locale locale = Locale.ENGLISH;
            if (!str.toLowerCase(locale).equals("male") && !str.toLowerCase(locale).equals("female")) {
                StringBuilder sb = new StringBuilder("setGender( ");
                sb.append(str);
                sb.append(" ) is invalid");
                n.m27("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f17 = str.toLowerCase(locale);
            }
            return this;
        }

        public Builder setSegmentName(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (kd.ﾒ(str) && kd.ﻛ(str, 32)) {
                this.f20 = str;
            } else {
                StringBuilder sb = new StringBuilder("setSegmentName( ");
                sb.append(str);
                sb.append(" ) segment name must be alphanumeric and 1-32 in length");
                n.m27("ISAdQualitySegment Builder", sb.toString());
            }
            return this;
        }
    }

    public /* synthetic */ ISAdQualitySegment(String str, int i, String str2, int i2, AtomicBoolean atomicBoolean, double d, long j, Map map, byte b) {
        this(str, i, str2, i2, atomicBoolean, d, j, map);
    }

    private ISAdQualitySegment(String str, int i, String str2, int i2, AtomicBoolean atomicBoolean, double d, long j, Map<String, String> map) {
        this.f10 = str;
        this.f9 = i;
        this.f8 = str2;
        this.f11 = i2;
        this.f7 = atomicBoolean;
        this.f6 = d;
        this.f4 = j;
        this.f5 = map;
    }

    public int getAge() {
        return this.f9;
    }

    public Map<String, String> getCustomData() {
        return this.f5;
    }

    public String getGender() {
        return this.f8;
    }

    public double getInAppPurchasesTotal() {
        return this.f6;
    }

    public AtomicBoolean getIsPaying() {
        return this.f7;
    }

    public int getLevel() {
        return this.f11;
    }

    public String getName() {
        return this.f10;
    }

    public long getUserCreationDate() {
        return this.f4;
    }
}
