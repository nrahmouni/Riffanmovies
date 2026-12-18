package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzazv {
    private final Object zza = new Object();
    private zzazt zzb = null;
    private boolean zzc = false;

    @Nullable
    public final Activity zza() {
        synchronized (this.zza) {
            zzazt zzaztVar = this.zzb;
            if (zzaztVar == null) {
                return null;
            }
            return zzaztVar.zza();
        }
    }

    @Nullable
    public final Context zzb() {
        synchronized (this.zza) {
            zzazt zzaztVar = this.zzb;
            if (zzaztVar == null) {
                return null;
            }
            return zzaztVar.zzb();
        }
    }

    public final void zzc(zzazu zzazuVar) {
        synchronized (this.zza) {
            if (this.zzb == null) {
                this.zzb = new zzazt();
            }
            this.zzb.zzf(zzazuVar);
        }
    }

    public final void zzd(Context context) {
        synchronized (this.zza) {
            if (!this.zzc) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Can not cast Context to Application");
                } else {
                    if (this.zzb == null) {
                        this.zzb = new zzazt();
                    }
                    this.zzb.zzg(application, context);
                    this.zzc = true;
                }
            }
        }
    }

    public final void zze(zzazu zzazuVar) {
        synchronized (this.zza) {
            zzazt zzaztVar = this.zzb;
            if (zzaztVar == null) {
                return;
            }
            zzaztVar.zzh(zzazuVar);
        }
    }
}
