package com.safedk.android.analytics.brandsafety;

import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class RedirectData implements Serializable {
    private static final long serialVersionUID = -2180364199406342143L;
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f96d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f97e = null;
    public String f = null;
    public String g = null;
    public String h = null;
    public String i;
    public long j;
    public BrandSafetyEvent.AdFormatType k;

    public RedirectData(String sdkPackageName, BrandSafetyEvent.AdFormatType adFormatType) {
        this.i = sdkPackageName;
        this.k = adFormatType;
    }

    public void a(String str, String str2, String str3) {
        this.a = true;
        this.f96d = str2;
        this.f97e = str;
        this.f = str3;
        this.j = System.currentTimeMillis();
    }

    public void b(String str, String str2, String str3) {
        this.b = true;
        this.f97e = str;
        if (str2 == null) {
            str2 = str;
        }
        this.f96d = str2;
        this.g = str3;
        this.j = System.currentTimeMillis();
    }

    public synchronized void a(String str) {
        if (str != null) {
            if (this.h == null) {
                this.h = str;
            } else if (!this.h.contains(str)) {
                this.h += ImpressionLog.P + str;
            }
        }
    }
}
