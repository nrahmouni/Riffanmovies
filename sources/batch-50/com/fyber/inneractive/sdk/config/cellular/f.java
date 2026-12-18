package com.fyber.inneractive.sdk.config.cellular;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.Z;
import com.fyber.inneractive.sdk.util.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f extends ConnectivityManager.NetworkCallback {
    public h a;
    public final ConnectivityManager b;

    public final void a() {
        this.a = null;
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this);
            } catch (Throwable th) {
                IAlog.a("failed to unregister network callback", th, new Object[0]);
            }
        }
    }

    public final void b() {
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(this);
            } catch (Throwable th) {
                IAlog.a("failed to register network callback", th, new Object[0]);
            }
        }
    }

    public final void c() {
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this);
            } catch (Throwable th) {
                IAlog.a("failed to unregister network callback", th, new Object[0]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003b */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Z z = Z.UNKNOWN;
        if (networkCapabilities.hasTransport(3)) {
            z = Z.ETHERNET;
        } else if (networkCapabilities.hasTransport(0)) {
            int iL = k.l();
            if (iL != 0) {
                if (iL == 3) {
                    z = Z.MOBILE_3G;
                } else if (iL == 18) {
                    z = Z.WIFI;
                } else if (iL == 20) {
                    z = Z.MOBILE_5G;
                } else if (iL != 5 && iL != 6) {
                    switch (iL) {
                        default:
                            switch (iL) {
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
            }
        } else if (networkCapabilities.hasTransport(1)) {
            z = Z.WIFI;
        }
        h hVar = this.a;
        if (hVar != null) {
            hVar.a(z);
        }
    }

    public f(ConnectivityManager connectivityManager, h hVar) {
        this.a = hVar;
        this.b = connectivityManager;
    }
}
