package com.fyber.inneractive.sdk.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebook.applinks.R$styleable;
import com.fyber.inneractive.sdk.config.IAConfigManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public enum Z {
    UNKNOWN(""),
    ETHERNET("3g"),
    WIFI("wifi"),
    MOBILE_3G("3g"),
    MOBILE_4G("4g"),
    MOBILE_5G("5g"),
    CELLULAR("Cellular");

    public final String key;

    /* JADX WARN: Code duplicated, block: B:46:0x006e */
    public static Z a() {
        int type;
        Z z;
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC0022o.f237a.getSystemService("connectivity");
            if (!AbstractC0022o.a("android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                type = 8;
            } else {
                type = activeNetworkInfo.getType();
            }
        } catch (Exception unused) {
        }
        if (type == 9) {
            return ETHERNET;
        }
        if (type != 0) {
            if (type == 1) {
                return WIFI;
            }
            if (type != 2 && type != 3 && type != 4 && type != 5) {
                return UNKNOWN;
            }
        }
        com.fyber.inneractive.sdk.config.cellular.a aVar = IAConfigManager.O.N;
        if (aVar == null || aVar.a == null) {
            int iL = AbstractC0018k.l();
            if (iL == 0) {
                z = UNKNOWN;
            } else if (iL == 3) {
                z = MOBILE_3G;
            } else if (iL == 18) {
                z = WIFI;
            } else if (iL == 20) {
                z = MOBILE_5G;
            } else if (iL != 5 && iL != 6) {
                switch (iL) {
                    default:
                        switch (iL) {
                            case 12:
                            case 14:
                            case 15:
                                break;
                            case 13:
                                z = MOBILE_4G;
                                break;
                            default:
                                z = CELLULAR;
                                break;
                        }
                    case 8:
                    case 9:
                    case R$styleable.GradientColor_android_endX /* 10 */:
                        z = MOBILE_3G;
                        break;
                }
            } else {
                z = MOBILE_3G;
            }
        } else {
            z = aVar.b;
        }
        if (z == UNKNOWN) {
            return AbstractC0018k.l() == 13 ? MOBILE_4G : MOBILE_3G;
        }
        return z;
    }

    public final String b() {
        return this.key;
    }

    Z(String str) {
        this.key = str;
    }
}
