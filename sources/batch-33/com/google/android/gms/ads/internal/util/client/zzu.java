package com.google.android.gms.ads.internal.util.client;

import android.net.TrafficStats;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzbdc;
import com.google.android.gms.internal.ads.zzfqr;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzu implements zze {

    @Nullable
    private final String zza;

    @Nullable
    private String zzb;

    public zzu() {
        throw null;
    }

    public zzu(@Nullable String str) {
        this.zza = str;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x010c */
    @Override // com.google.android.gms.ads.internal.util.client.zze
    @WorkerThread
    public final zzt zza(String str) {
        Throwable e;
        Throwable e2;
        zzt zztVar = zzt.PERMANENT_FAILURE;
        try {
            try {
                if (ClientLibraryUtils.isPackageSide()) {
                    TrafficStats.setThreadStatsTag(263);
                }
                zzo.zze("Pinging URL: " + str);
                URL url = new URI(str).toURL();
                int i = zzfqr.zzb;
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    zzbb.zzb();
                    String str2 = this.zza;
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setReadTimeout(60000);
                    if (str2 != null) {
                        httpURLConnection.setRequestProperty("User-Agent", str2);
                    }
                    httpURLConnection.setUseCaches(false);
                    zzl zzlVar = new zzl(null);
                    zzlVar.zzc(httpURLConnection, null);
                    int iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    zzlVar.zze(httpURLConnection, iHttpUrlConnectionGetResponseCode);
                    if (iHttpUrlConnectionGetResponseCode < 200 || iHttpUrlConnectionGetResponseCode >= 300) {
                        zzo.zzj("Received non-success response code " + iHttpUrlConnectionGetResponseCode + " from pinging URL: " + str);
                        if (iHttpUrlConnectionGetResponseCode == 502) {
                            zztVar = zzt.RETRIABLE_FAILURE;
                        }
                    } else {
                        if (((Boolean) zzbd.zzc().zzb(zzbdc.zzib)).booleanValue()) {
                            this.zzb = httpURLConnection.getHeaderField("X-Afma-Ad-Event-Value");
                        }
                        zztVar = zzt.SUCCESS;
                    }
                    AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    if (ClientLibraryUtils.isPackageSide()) {
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable th) {
                    AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    throw th;
                }
            } catch (Throwable th2) {
                if (ClientLibraryUtils.isPackageSide()) {
                    TrafficStats.clearThreadStatsTag();
                }
                throw th2;
            }
        } catch (IOException e3) {
            e2 = e3;
            zzo.zzj("Error while pinging URL: " + str + ". " + e2.getMessage());
            zztVar = zzt.RETRIABLE_FAILURE;
            if (ClientLibraryUtils.isPackageSide()) {
                TrafficStats.clearThreadStatsTag();
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
            zzo.zzj("Error while parsing ping URL: " + str + ". " + e.getMessage());
            if (ClientLibraryUtils.isPackageSide()) {
                TrafficStats.clearThreadStatsTag();
            }
        } catch (RuntimeException e5) {
            e2 = e5;
            zzo.zzj("Error while pinging URL: " + str + ". " + e2.getMessage());
            zztVar = zzt.RETRIABLE_FAILURE;
            if (ClientLibraryUtils.isPackageSide()) {
                TrafficStats.clearThreadStatsTag();
            }
        } catch (URISyntaxException e6) {
            e = e6;
            zzo.zzj("Error while parsing ping URL: " + str + ". " + e.getMessage());
            if (ClientLibraryUtils.isPackageSide()) {
                TrafficStats.clearThreadStatsTag();
            }
        }
        return zztVar;
    }
}
