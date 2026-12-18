package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
abstract class zzgby extends zzgcr implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    public o5.i zza;
    public Object zzb;

    public abstract Object zze(Object obj, Object obj2) throws Exception;

    public abstract void zzf(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        o5.i iVar = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (iVar == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (iVar.isCancelled()) {
            zzn(iVar);
            return;
        }
        try {
            try {
                Object objZze = zze(obj, zzgdb.zzp(iVar));
                this.zzb = null;
                zzf(objZze);
            } catch (Throwable th) {
                try {
                    zzgdu.zza(th);
                    zzd(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e) {
            zzd(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            zzd(e2.getCause());
        } catch (Exception e3) {
            zzd(e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final String zza() {
        String str;
        o5.i iVar = this.zza;
        Object obj = this.zzb;
        String strZza = super.zza();
        if (iVar != null) {
            str = "inputFuture=[" + iVar.toString() + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strZza != null) {
                return str.concat(strZza);
            }
            return null;
        }
        return str + "function=[" + obj.toString() + "]";
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final void zzb() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    public zzgby(o5.i iVar, Object obj) {
        iVar.getClass();
        this.zza = iVar;
        this.zzb = obj;
    }
}
