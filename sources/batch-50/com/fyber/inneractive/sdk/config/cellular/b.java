package com.fyber.inneractive.sdk.config.cellular;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.fyber.inneractive.sdk.util.Z;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final ExecutorService a = Executors.newSingleThreadExecutor();
    public h b;
    public final TelephonyManager c;

    public final void a() {
        this.b = null;
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            n2.b.a(telephonyManager, this);
        }
        this.a.shutdownNow();
    }

    public final void b() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            n2.a.a(telephonyManager, this.a, this);
        }
    }

    public final void c() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            n2.b.a(telephonyManager, this);
        }
    }

    public b(TelephonyManager telephonyManager, h hVar) {
        this.c = telephonyManager;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0034 */
    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        Z z;
        int networkType = telephonyDisplayInfo.getNetworkType();
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        if (overrideNetworkType != 2 && overrideNetworkType != 3 && overrideNetworkType != 5) {
            if (networkType != 0) {
                if (networkType != 3) {
                    if (networkType != 18) {
                        if (networkType != 20) {
                            if (networkType != 5 && networkType != 6) {
                                switch (networkType) {
                                    default:
                                        switch (networkType) {
                                            case 12:
                                            case 14:
                                            case 15:
                                                break;
                                            case 13:
                                                z = Z.MOBILE_4G;
                                                break;
                                            default:
                                                z = Z.CELLULAR;
                                                break;
                                        }
                                    case 8:
                                    case 9:
                                    case 10:
                                        z = Z.MOBILE_3G;
                                        break;
                                }
                            } else {
                                z = Z.MOBILE_3G;
                            }
                        } else {
                            z = Z.MOBILE_5G;
                        }
                    } else {
                        z = Z.WIFI;
                    }
                } else {
                    z = Z.MOBILE_3G;
                }
            } else {
                z = Z.UNKNOWN;
            }
        } else {
            z = Z.MOBILE_5G;
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(z);
        }
    }
}
