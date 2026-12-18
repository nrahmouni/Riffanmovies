package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdpp {
    private final Map zza = new HashMap();

    public final synchronized zzdpo zza(String str) {
        return (zzdpo) this.zza.get(str);
    }

    public final synchronized void zzc(String str, zzfdm zzfdmVar) {
        zzbsc zzbscVarZze;
        if (this.zza.containsKey(str)) {
            return;
        }
        zzbsc zzbscVarZzf = null;
        if (zzfdmVar == null) {
            zzbscVarZze = null;
        } else {
            try {
                zzbscVarZze = zzfdmVar.zze();
            } catch (zzfcv unused) {
                zzbscVarZze = null;
            }
        }
        if (zzfdmVar != null) {
            try {
                zzbscVarZzf = zzfdmVar.zzf();
            } catch (zzfcv unused2) {
            }
        }
        boolean z = false;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjD)).booleanValue()) {
            z = true;
        } else if (zzfdmVar != null) {
            try {
                zzfdmVar.zzC();
                z = true;
            } catch (zzfcv unused3) {
            }
        }
        this.zza.put(str, new zzdpo(str, zzbscVarZze, zzbscVarZzf, z));
    }

    public final synchronized void zzd(String str, zzbrn zzbrnVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdpo(str, zzbrnVar.zzf(), zzbrnVar.zzg(), true));
        } catch (Throwable unused) {
        }
    }

    public final String zzb(String str) {
        zzbsc zzbscVar;
        zzdpo zzdpoVarZza = zza(str);
        if (zzdpoVarZza != null && (zzbscVar = zzdpoVarZza.zzb) != null) {
            return zzbscVar.toString();
        }
        return "";
    }
}
