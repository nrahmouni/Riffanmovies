package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.MobileAds;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdrg implements zzdaq, com.google.android.gms.ads.internal.client.zza, zzcwl, zzcvv, zzcyh {
    private final Context zzc;
    private final zzfdg zzd;
    private final zzdsc zze;
    private final zzfcf zzf;
    private final zzfbt zzg;
    private final zzebs zzh;
    private final String zzi;

    @Nullable
    private Boolean zzk;
    private long zzj = -1L;

    @VisibleForTesting
    public final AtomicBoolean zza = new AtomicBoolean(false);

    @VisibleForTesting
    public final AtomicBoolean zzb = new AtomicBoolean(false);
    private final boolean zzl = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgU)).booleanValue();

    private final boolean zzh() {
        int i = this.zzg.zzb;
        return i == 2 || i == 5 || i == 6 || i == 7;
    }

    private final zzdsb zzf(String str) {
        zzfcf zzfcfVar = this.zzf;
        zzfce zzfceVar = zzfcfVar.zzb;
        zzdsb zzdsbVarZza = this.zze.zza();
        zzdsbVarZza.zzd(zzfceVar.zzb);
        zzfbt zzfbtVar = this.zzg;
        zzdsbVarZza.zzc(zzfbtVar);
        zzdsbVarZza.zzb("action", str);
        zzdsbVarZza.zzb("ad_format", this.zzi.toUpperCase(Locale.ROOT));
        List list = zzfbtVar.zzt;
        if (!list.isEmpty()) {
            zzdsbVarZza.zzb("ancn", (String) list.get(0));
        }
        if (zzfbtVar.zzb()) {
            zzdsbVarZza.zzb("device_connectivity", true != com.google.android.gms.ads.internal.zzv.zzp().zzA(this.zzc) ? "offline" : "online");
            zzdsbVarZza.zzb("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()));
            zzdsbVarZza.zzb("offline_ad", "1");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhb)).booleanValue()) {
            boolean zZzf = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzf(zzfcfVar);
            zzdsbVarZza.zzb("scar", String.valueOf(zZzf));
            if (zZzf) {
                com.google.android.gms.ads.internal.client.zzm zzmVar = zzfcfVar.zza.zza.zzd;
                zzdsbVarZza.zzb("ragent", zzmVar.zzp);
                zzdsbVarZza.zzb("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzmVar)));
            }
        }
        return zzdsbVarZza;
    }

    private final void zzg(zzdsb zzdsbVar) {
        if (!this.zzg.zzb()) {
            zzdsbVar.zzj();
            return;
        }
        this.zzh.zzd(new zzebu(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis(), this.zzf.zzb.zzb.zzb, zzdsbVar.zze(), 2));
    }

    private final boolean zzi() {
        String strZzq;
        if (this.zzk == null) {
            synchronized (this) {
                if (this.zzk == null) {
                    String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbD);
                    com.google.android.gms.ads.internal.zzv.zzr();
                    try {
                        strZzq = com.google.android.gms.ads.internal.util.zzs.zzq(this.zzc);
                    } catch (RemoteException unused) {
                        strZzq = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strZzq != null) {
                        try {
                            zMatches = Pattern.matches(str, strZzq);
                        } catch (RuntimeException e) {
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.zzk = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.zzk.booleanValue();
    }

    public final void onAdClicked() {
        if (this.zzg.zzb()) {
            zzg(zzf("click"));
        }
    }

    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zze zzeVar2;
        if (this.zzl) {
            zzdsb zzdsbVarZzf = zzf("ifts");
            zzdsbVarZzf.zzb("reason", "adapter");
            int i = zzeVar.zza;
            String str = zzeVar.zzb;
            if (zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN) && (zzeVar2 = zzeVar.zzd) != null && !zzeVar2.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                com.google.android.gms.ads.internal.client.zze zzeVar3 = zzeVar.zzd;
                i = zzeVar3.zza;
                str = zzeVar3.zzb;
            }
            if (i >= 0) {
                zzdsbVarZzf.zzb("arec", String.valueOf(i));
            }
            String strZza = this.zzd.zza(str);
            if (strZza != null) {
                zzdsbVarZzf.zzb("areec", strZza);
            }
            zzdsbVarZzf.zzj();
        }
    }

    public final void zzd() {
        if (this.zzl) {
            zzdsb zzdsbVarZzf = zzf("ifts");
            zzdsbVarZzf.zzb("reason", "blocked");
            zzdsbVarZzf.zzj();
        }
    }

    public final void zze(zzdgf zzdgfVar) {
        if (this.zzl) {
            zzdsb zzdsbVarZzf = zzf("ifts");
            zzdsbVarZzf.zzb("reason", "exception");
            if (!TextUtils.isEmpty(zzdgfVar.getMessage())) {
                zzdsbVarZzf.zzb("msg", zzdgfVar.getMessage());
            }
            zzdsbVarZzf.zzj();
        }
    }

    public zzdrg(Context context, zzfdg zzfdgVar, zzdsc zzdscVar, zzfcf zzfcfVar, zzfbt zzfbtVar, zzebs zzebsVar, String str) {
        this.zzc = context;
        this.zzd = zzfdgVar;
        this.zze = zzdscVar;
        this.zzf = zzfcfVar;
        this.zzg = zzfbtVar;
        this.zzh = zzebsVar;
        this.zzi = str;
    }

    public final void zzdp() {
        if (!zzi()) {
            return;
        }
        zzf("adapter_shown").zzj();
    }

    public final void zzdq() {
        String str;
        if (!zzi()) {
            return;
        }
        zzdsb zzdsbVarZzf = zzf("adapter_impression");
        zzdsbVarZzf.zzb("imp_type", String.valueOf(this.zzg.zze));
        String str2 = "1";
        if (this.zzb.get()) {
            zzdsbVarZzf.zzb("po", "1");
            zzdsbVarZzf.zzb("pil", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - this.zzj));
        } else {
            zzdsbVarZzf.zzb("po", "0");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznA)).booleanValue() && zzh()) {
            com.google.android.gms.ads.internal.zzv.zzr();
            if (true != com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc)) {
                str = "1";
            } else {
                str = "0";
            }
            zzdsbVarZzf.zzb("foreground", str);
            if (true != this.zza.get()) {
                str2 = "0";
            }
            zzdsbVarZzf.zzb("fg_show", str2);
        }
        zzdsbVarZzf.zzj();
    }

    public final void zzs() {
        String str;
        if (!zzi() && !this.zzg.zzb()) {
            return;
        }
        zzdsb zzdsbVarZzf = zzf("impression");
        zzdsbVarZzf.zzb("imp_type", String.valueOf(this.zzg.zze));
        if (this.zzj > 0) {
            zzdsbVarZzf.zzb("p_imp_l", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - this.zzj));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznA)).booleanValue() && zzh()) {
            com.google.android.gms.ads.internal.zzv.zzr();
            String str2 = "1";
            if (true != com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc)) {
                str = "1";
            } else {
                str = "0";
            }
            zzdsbVarZzf.zzb("foreground", str);
            if (true != this.zza.get()) {
                str2 = "0";
            }
            zzdsbVarZzf.zzb("fg_show", str2);
        }
        zzg(zzdsbVarZzf);
    }

    public final void zzu() {
        String str;
        if (!zzi()) {
            return;
        }
        this.zzb.set(true);
        this.zzj = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        zzdsb zzdsbVarZzf = zzf("presentation");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznA)).booleanValue() && zzh()) {
            AtomicBoolean atomicBoolean = this.zza;
            com.google.android.gms.ads.internal.zzv.zzr();
            atomicBoolean.set(!com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc));
            if (true != atomicBoolean.get()) {
                str = "0";
            } else {
                str = "1";
            }
            zzdsbVarZzf.zzb("foreground", str);
        }
        zzdsbVarZzf.zzj();
    }
}
