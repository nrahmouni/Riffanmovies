package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a4 {
    private final Activity a;
    private final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f76c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f77d;
    private final boolean e;

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        int i;
        if (!bVar.L0() || (i = this.b) == -1) {
            a(bVar.g0());
        } else {
            a(i);
        }
    }

    public a4(Activity activity) {
        boolean z;
        this.a = activity;
        int iC = a7.c(activity);
        this.f76c = iC;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(activity);
        this.f77d = zIsTablet;
        this.b = a(iC, zIsTablet);
        if (zIsTablet && 2 == a(activity)) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    private int a(int i, boolean z) {
        if (z && this.e) {
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 9;
            }
            if (i == 2) {
                return 8;
            }
            return i == 3 ? 1 : -1;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 9;
        }
        return i == 3 ? 8 : -1;
    }

    private void a(com.applovin.impl.sdk.ad.b.c cVar) {
        if (cVar == com.applovin.impl.sdk.ad.b.c.b) {
            if (this.f77d && this.e) {
                int i = this.f76c;
                if (i != 1 && i != 3) {
                    a(1);
                    return;
                } else if (i == 1) {
                    a(9);
                    return;
                } else {
                    a(1);
                    return;
                }
            }
            int i2 = this.f76c;
            if (i2 != 0 && i2 != 2) {
                a(1);
                return;
            } else {
                a(i2 != 0 ? 9 : 1);
                return;
            }
        }
        if (cVar == com.applovin.impl.sdk.ad.b.c.c) {
            if (this.f77d && this.e) {
                int i3 = this.f76c;
                if (i3 != 0 && i3 != 2) {
                    a(0);
                    return;
                } else {
                    a(i3 != 2 ? 0 : 8);
                    return;
                }
            }
            int i4 = this.f76c;
            if (i4 != 1 && i4 != 3) {
                a(0);
            } else {
                a(i4 == 1 ? 0 : 8);
            }
        }
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    private void a(int i) {
        try {
            this.a.setRequestedOrientation(i);
        } catch (Throwable unused) {
        }
    }
}
