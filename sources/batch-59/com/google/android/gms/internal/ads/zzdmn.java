package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdmn {
    private final zzfco zza;
    private final Executor zzb;
    private final zzdpc zzc;
    private final zzdnx zzd;
    private final Context zze;
    private final zzdsc zzf;
    private final zzfjq zzg;
    private final zzebs zzh;
    private final zzdrw zzi;

    public zzdmn(zzfco zzfcoVar, Executor executor, zzdpc zzdpcVar, Context context, zzdsc zzdscVar, zzfjq zzfjqVar, zzebs zzebsVar, zzdnx zzdnxVar, zzdrw zzdrwVar) {
        this.zza = zzfcoVar;
        this.zzb = executor;
        this.zzc = zzdpcVar;
        this.zze = context;
        this.zzf = zzdscVar;
        this.zzg = zzfjqVar;
        this.zzh = zzebsVar;
        this.zzd = zzdnxVar;
        this.zzi = zzdrwVar;
    }

    public final o5.i zze(final String str, final String str2, final zzfbt zzfbtVar, final zzfbw zzfbwVar, final com.google.android.gms.ads.internal.client.zzr zzrVar, final com.google.android.gms.ads.internal.zzb zzbVar, final zzbxy zzbxyVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcv)).booleanValue()) {
            this.zzi.zza().putLong(zzdrk.NATIVE_ASSETS_LOADING_VIDEO_COMPOSITION_START.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        return zzgdb.zzn(zzgdb.zzh(null), new zzgci() { // from class: com.google.android.gms.internal.ads.zzdmd
            public final o5.i zza(Object obj) {
                return zzdmn.zzc(this.zza, zzrVar, zzfbtVar, zzfbwVar, zzbVar, zzbxyVar, str, str2, obj);
            }
        }, this.zzb);
    }

    public static /* synthetic */ o5.i zza(zzdmn zzdmnVar, com.google.android.gms.ads.internal.zzb zzbVar, zzbxy zzbxyVar, Object obj) throws zzcfq {
        zzcfe zzcfeVarZza = zzdmnVar.zzc.zza(com.google.android.gms.ads.internal.client.zzr.zzc(), null, null);
        final zzcah zzcahVarZza = zzcah.zza(zzcfeVarZza);
        zzdmnVar.zzh(zzcfeVarZza, zzbVar, zzbxyVar);
        zzcfeVarZza.zzN().zzK(new zzcgv() { // from class: com.google.android.gms.internal.ads.zzdmf
            @Override // com.google.android.gms.internal.ads.zzcgv
            public final void zza() {
                zzcahVarZza.zzb();
            }
        });
        zzcfeVarZza.loadUrl((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdZ));
        return zzcahVarZza;
    }

    public static /* synthetic */ o5.i zzb(final zzdmn zzdmnVar, JSONObject jSONObject, final zzcfe zzcfeVar) {
        zzbmn zzbmnVar = zzdmnVar.zza.zzb;
        final zzcah zzcahVarZza = zzcah.zza(zzcfeVar);
        if (zzbmnVar != null) {
            zzcfeVar.zzaj(zzcgy.zzd());
        } else {
            zzcfeVar.zzaj(zzcgy.zze());
        }
        zzcfeVar.zzN().zzC(new zzcgu() { // from class: com.google.android.gms.internal.ads.zzdme
            @Override // com.google.android.gms.internal.ads.zzcgu
            public final void zza(boolean z, int i, String str, String str2) {
                zzdmn.zzg(this.zza, zzcfeVar, zzcahVarZza, z, i, str, str2);
            }
        });
        zzcfeVar.zzp("google.afma.nativeAds.renderVideo", jSONObject);
        return zzcahVarZza;
    }

    public static /* synthetic */ o5.i zzc(zzdmn zzdmnVar, com.google.android.gms.ads.internal.client.zzr zzrVar, zzfbt zzfbtVar, zzfbw zzfbwVar, com.google.android.gms.ads.internal.zzb zzbVar, zzbxy zzbxyVar, String str, String str2, Object obj) throws zzcfq {
        zzcfe zzcfeVarZza = zzdmnVar.zzc.zza(zzrVar, zzfbtVar, zzfbwVar);
        zzcah zzcahVarZza = zzcah.zza(zzcfeVarZza);
        if (zzdmnVar.zza.zzb != null) {
            zzdmnVar.zzh(zzcfeVarZza, zzbVar, zzbxyVar);
            zzcfeVarZza.zzaj(zzcgy.zzd());
        } else {
            zzdnu zzdnuVarZzb = zzdmnVar.zzd.zzb();
            zzcgw zzcgwVarZzN = zzcfeVarZza.zzN();
            zzbct zzbctVar = zzbdc.zznE;
            zzcgwVarZzN.zzX(zzdnuVarZzb, zzdnuVarZzb, zzdnuVarZzb, zzdnuVarZzb, zzdnuVarZzb, false, null, !((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue() ? new com.google.android.gms.ads.internal.zzb(zzdmnVar.zze, null, null) : zzbVar, null, true != ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue() ? null : zzbxyVar, zzdmnVar.zzh, zzdmnVar.zzg, zzdmnVar.zzf, null, zzdnuVarZzb, null, null, null, null);
            zzj(zzcfeVarZza);
        }
        zzcfeVarZza.zzN().zzC(new zzdmc(zzdmnVar, zzcfeVarZza, zzcahVarZza));
        zzcfeVarZza.zzae(str, str2, null);
        return zzcahVarZza;
    }

    public static /* synthetic */ void zzf(zzdmn zzdmnVar, zzcfe zzcfeVar, zzcah zzcahVar, boolean z, int i, String str, String str2) {
        if (z) {
            com.google.android.gms.ads.internal.client.zzgc zzgcVar = zzdmnVar.zza.zza;
            if (zzgcVar != null && zzcfeVar.zzq() != null) {
                zzcfeVar.zzq().zzs(zzgcVar);
            }
            zzcahVar.zzb();
            return;
        }
        zzcahVar.zzd(new zzegx(1, "Html video Web View failed to load. Error code: " + i + ", Description: " + str + ", Failing URL: " + str2));
    }

    public static /* synthetic */ void zzg(zzdmn zzdmnVar, zzcfe zzcfeVar, zzcah zzcahVar, boolean z, int i, String str, String str2) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeh)).booleanValue()) {
            zzdmnVar.zzi(zzcfeVar, zzcahVar);
            return;
        }
        if (z) {
            zzdmnVar.zzi(zzcfeVar, zzcahVar);
            return;
        }
        zzcahVar.zzd(new zzegx(1, "Native Video WebView failed to load. Error code: " + i + ", Description: " + str + ", Failing URL: " + str2));
    }

    private final void zzi(zzcfe zzcfeVar, zzcah zzcahVar) {
        com.google.android.gms.ads.internal.client.zzgc zzgcVar = this.zza.zza;
        if (zzgcVar != null && zzcfeVar.zzq() != null) {
            zzcfeVar.zzq().zzs(zzgcVar);
        }
        zzcahVar.zzb();
    }

    private static final void zzj(zzcfe zzcfeVar) {
        zzcfeVar.zzag("/videoClicked", zzbkc.zzh);
        zzcfeVar.zzN().zzJ(true);
        zzcfeVar.zzag("/getNativeAdViewSignals", zzbkc.zzs);
        zzcfeVar.zzag("/getNativeClickMeta", zzbkc.zzt);
    }

    public final o5.i zzd(final JSONObject jSONObject, @Nullable final com.google.android.gms.ads.internal.zzb zzbVar, @Nullable final zzbxy zzbxyVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcv)).booleanValue()) {
            this.zzi.zza().putLong(zzdrk.NATIVE_ASSETS_LOADING_VIDEO_START.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        o5.i iVarZzh = zzgdb.zzh(null);
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzdmh
            public final o5.i zza(Object obj) {
                return zzdmn.zza(this.zza, zzbVar, zzbxyVar, obj);
            }
        };
        Executor executor = this.zzb;
        return zzgdb.zzn(zzgdb.zzn(iVarZzh, zzgciVar, executor), new zzgci() { // from class: com.google.android.gms.internal.ads.zzdmg
            public final o5.i zza(Object obj) {
                return zzdmn.zzb(this.zza, jSONObject, (zzcfe) obj);
            }
        }, executor);
    }

    private final void zzh(zzcfe zzcfeVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbxy zzbxyVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2;
        zzj(zzcfeVar);
        zzcfeVar.zzag("/video", zzbkc.zzl);
        zzcfeVar.zzag("/videoMeta", zzbkc.zzm);
        zzcfeVar.zzag("/precache", new zzcdm());
        zzcfeVar.zzag("/delayPageLoaded", zzbkc.zzp);
        zzcfeVar.zzag("/instrument", zzbkc.zzn);
        zzcfeVar.zzag("/log", zzbkc.zzg);
        zzcfeVar.zzag("/click", new zzbjb(null, null));
        if (this.zza.zzb != null) {
            zzcfeVar.zzN().zzH(true);
            if (true != ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznE)).booleanValue()) {
                zzbVar2 = null;
            } else {
                zzbVar2 = zzbVar;
            }
            zzcfeVar.zzag("/open", new zzbkp(zzbVar2, null, null, null, null));
        } else {
            zzcfeVar.zzN().zzH(false);
        }
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcfeVar.getContext())) {
            Map map = new HashMap();
            if (zzcfeVar.zzD() != null) {
                map = zzcfeVar.zzD().zzaw;
            }
            zzcfeVar.zzag("/logScionEvent", new zzbkj(zzcfeVar.getContext(), map));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznE)).booleanValue()) {
            zzcfeVar.zzN().zzD(zzbVar);
            zzcfeVar.zzN().zzL(zzbxyVar);
        }
    }
}
