package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdnr {
    private final com.google.android.gms.ads.internal.zza zzb;
    private final Context zzc;
    private final zzdsc zzd;
    private final Executor zze;
    private final zzavs zzf;
    private final VersionInfoParcel zzg;
    private final zzebs zzi;
    private final zzfjq zzj;
    private final zzecd zzk;
    private final zzfcs zzl;
    private o5.i zzm;
    private final zzdne zza = new zzdne();
    private final zzbkt zzh = new zzbkt();

    public final synchronized o5.i zzg(final String str, final JSONObject jSONObject) {
        o5.i iVar = this.zzm;
        if (iVar == null) {
            return zzgdb.zzh(null);
        }
        return zzgdb.zzn(iVar, new zzgci() { // from class: com.google.android.gms.internal.ads.zzdnf
            public final o5.i zza(Object obj) {
                return this.zza.zzh.zzb((zzcfe) obj, str, jSONObject);
            }
        }, this.zze);
    }

    public final synchronized void zzh(zzfbt zzfbtVar, zzfbw zzfbwVar, zzcml zzcmlVar) {
        o5.i iVar = this.zzm;
        if (iVar == null) {
            return;
        }
        zzgdb.zzr(iVar, new zzdnl(this, zzfbtVar, zzfbwVar, zzcmlVar), this.zze);
    }

    public final synchronized void zzi() {
        o5.i iVar = this.zzm;
        if (iVar == null) {
            return;
        }
        zzgdb.zzr(iVar, new zzdnh(this), this.zze);
        this.zzm = null;
    }

    public final synchronized void zzj(String str, Map map) {
        o5.i iVar = this.zzm;
        if (iVar == null) {
            return;
        }
        zzgdb.zzr(iVar, new zzdnk(this, "sendMessageToNativeJs", map), this.zze);
    }

    public final synchronized void zzk() {
        final String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdY);
        final Context context = this.zzc;
        final zzavs zzavsVar = this.zzf;
        final VersionInfoParcel versionInfoParcel = this.zzg;
        final com.google.android.gms.ads.internal.zza zzaVar = this.zzb;
        final zzecd zzecdVar = this.zzk;
        final zzfcs zzfcsVar = this.zzl;
        final zzdsc zzdscVar = this.zzd;
        o5.i iVarZzm = zzgdb.zzm(zzgdb.zzk(new zzgch() { // from class: com.google.android.gms.internal.ads.zzcfn
            public final o5.i zza() throws zzcfq {
                com.google.android.gms.ads.internal.zzv.zzB();
                Context context2 = context;
                zzecd zzecdVar2 = zzecdVar;
                zzcgy zzcgyVarZza = zzcgy.zza();
                zzavs zzavsVar2 = zzavsVar;
                zzfcs zzfcsVar2 = zzfcsVar;
                com.google.android.gms.ads.internal.zza zzaVar2 = zzaVar;
                zzcfe zzcfeVarZza = zzcfr.zza(context2, zzcgyVarZza, "", false, false, zzavsVar2, null, versionInfoParcel, null, null, zzaVar2, zzbca.zza(), null, null, zzecdVar2, zzfcsVar2, zzdscVar);
                final zzcah zzcahVarZza = zzcah.zza(zzcfeVarZza);
                zzcfeVarZza.zzN().zzC(new zzcgu() { // from class: com.google.android.gms.internal.ads.zzcfo
                    @Override // com.google.android.gms.internal.ads.zzcgu
                    public final void zza(boolean z, int i, String str2, String str3) {
                        zzcahVarZza.zzb();
                    }
                });
                zzcfeVarZza.loadUrl(str);
                return zzcahVarZza;
            }
        }, zzcad.zzf), new zzfut() { // from class: com.google.android.gms.internal.ads.zzdng
            public final Object apply(Object obj) {
                zzcfe zzcfeVar = (zzcfe) obj;
                zzdnr.zza(this.zza, zzcfeVar);
                return zzcfeVar;
            }
        }, this.zze);
        this.zzm = iVarZzm;
        zzcag.zza(iVarZzm, "NativeJavascriptExecutor.initializeEngine");
    }

    public final synchronized void zzl(String str, zzbkd zzbkdVar) {
        o5.i iVar = this.zzm;
        if (iVar == null) {
            return;
        }
        zzgdb.zzr(iVar, new zzdni(this, str, zzbkdVar), this.zze);
    }

    public final synchronized void zzn(String str, zzbkd zzbkdVar) {
        o5.i iVar = this.zzm;
        if (iVar == null) {
            return;
        }
        zzgdb.zzr(iVar, new zzdnj(this, str, zzbkdVar), this.zze);
    }

    public static /* synthetic */ zzcfe zza(zzdnr zzdnrVar, zzcfe zzcfeVar) {
        zzcfeVar.zzag("/result", zzdnrVar.zzh);
        zzcgw zzcgwVarZzN = zzcfeVar.zzN();
        com.google.android.gms.ads.internal.zzb zzbVar = new com.google.android.gms.ads.internal.zzb(zzdnrVar.zzc, null, null);
        zzebs zzebsVar = zzdnrVar.zzi;
        zzfjq zzfjqVar = zzdnrVar.zzj;
        zzdsc zzdscVar = zzdnrVar.zzd;
        zzdne zzdneVar = zzdnrVar.zza;
        zzcgwVarZzN.zzX(null, zzdneVar, zzdneVar, zzdneVar, zzdneVar, false, null, zzbVar, null, null, zzebsVar, zzfjqVar, zzdscVar, null, null, null, null, null, null);
        return zzcfeVar;
    }

    public final void zzm(WeakReference weakReference, String str, zzbkd zzbkdVar) {
        zzl(str, new zzdnp(this, weakReference, str, zzbkdVar, null));
    }

    public zzdnr(zzdno zzdnoVar) {
        this.zzc = zzdnoVar.zzb;
        this.zze = zzdnoVar.zze;
        this.zzf = zzdnoVar.zzf;
        this.zzg = zzdnoVar.zzg;
        this.zzb = zzdnoVar.zza;
        this.zzi = zzdnoVar.zzd;
        this.zzj = zzdnoVar.zzh;
        this.zzd = zzdnoVar.zzc;
        this.zzk = zzdnoVar.zzi;
        this.zzl = zzdnoVar.zzj;
    }
}
