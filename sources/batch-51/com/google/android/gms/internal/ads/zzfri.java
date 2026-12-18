package com.google.android.gms.internal.ads;

import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfri extends zzfqw {
    private zzfvw<Integer> zza;
    private zzfvw<Integer> zzb;

    @Nullable
    private zzfrh zzc;

    @Nullable
    private HttpURLConnection zzd;

    public zzfri(zzfvw<Integer> zzfvwVar, zzfvw<Integer> zzfvwVar2, @Nullable zzfrh zzfrhVar) {
        this.zza = zzfvwVar;
        this.zzb = zzfvwVar2;
        this.zzc = zzfrhVar;
    }

    public static /* synthetic */ Integer zzf() {
        return -1;
    }

    public static /* synthetic */ Integer zzg() {
        return -1;
    }

    public zzfri() {
        this(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfqy
            public final Object zza() {
                return zzfri.zzf();
            }
        }, new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfqz
            public final Object zza() {
                return zzfri.zzg();
            }
        }, null);
    }

    public static /* synthetic */ URLConnection zzp(URL url) throws IOException {
        int i = zzfqr.zzb;
        return url.openConnection();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        zzs(this.zzd);
    }

    public HttpURLConnection zzm() throws IOException {
        zzfqx.zzb(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzfrh zzfrhVar = this.zzc;
        zzfrhVar.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzfrhVar.zza();
        this.zzd = httpURLConnection;
        return httpURLConnection;
    }

    public HttpURLConnection zzn(zzfrh zzfrhVar, final int i, final int i2) throws IOException {
        this.zza = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfra
            public final Object zza() {
                return Integer.valueOf(i);
            }
        };
        this.zzb = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfrb
            public final Object zza() {
                return Integer.valueOf(i2);
            }
        };
        this.zzc = zzfrhVar;
        return zzm();
    }

    @RequiresApi(21)
    public HttpURLConnection zzo(@NonNull final Network network, @NonNull final URL url, final int i, final int i2) throws IOException {
        this.zza = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfrc
            public final Object zza() {
                return Integer.valueOf(i);
            }
        };
        this.zzb = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfrd
            public final Object zza() {
                return Integer.valueOf(i2);
            }
        };
        this.zzc = new zzfrh() { // from class: com.google.android.gms.internal.ads.zzfre
            @Override // com.google.android.gms.internal.ads.zzfrh
            public final URLConnection zza() {
                return network.openConnection(url);
            }
        };
        return zzm();
    }

    public URLConnection zzr(@NonNull final URL url, final int i) throws IOException {
        this.zza = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfrf
            public final Object zza() {
                return Integer.valueOf(i);
            }
        };
        this.zzc = new zzfrh() { // from class: com.google.android.gms.internal.ads.zzfrg
            @Override // com.google.android.gms.internal.ads.zzfrh
            public final URLConnection zza() {
                return zzfri.zzp(url);
            }
        };
        return zzm();
    }

    public static void zzs(@Nullable HttpURLConnection httpURLConnection) {
        zzfqx.zza();
        if (httpURLConnection != null) {
            AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
        }
    }
}
