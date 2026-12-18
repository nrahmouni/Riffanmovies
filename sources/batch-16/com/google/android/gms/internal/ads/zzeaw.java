package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeaw extends zzeax {
    private static final SparseArray zzb;
    private final Context zzc;
    private final zzcuu zzd;
    private final TelephonyManager zze;
    private final zzeao zzf;
    private zzbch$zzq zzg;

    static {
        SparseArray sparseArray = new SparseArray();
        zzb = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzbch.zzaf.zzd.zzc);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzbch.zzaf.zzd zzdVar = zzbch.zzaf.zzd.zzb;
        sparseArray.put(iOrdinal, zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzbch.zzaf.zzd.zzd);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzbch.zzaf.zzd zzdVar2 = zzbch.zzaf.zzd.zze;
        sparseArray.put(iOrdinal2, zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzbch.zzaf.zzd.zzf);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzdVar);
    }

    public static /* bridge */ /* synthetic */ zzbch.zzaf.zzd zzb(zzeaw zzeawVar, Bundle bundle) {
        return (zzbch.zzaf.zzd) zzb.get(zzfdc.zza(zzfdc.zza(bundle, "device"), "network").getInt("active_network_state", -1), zzbch.zzaf.zzd.zza);
    }

    private static final zzbch$zzq zzg(boolean z) {
        return z ? zzbch$zzq.ENUM_TRUE : zzbch$zzq.ENUM_FALSE;
    }

    public final void zzd(boolean z) {
        zzgdb.zzr(this.zzd.zzb(new Bundle()), new zzeav(this, z), zzcad.zzg);
    }

    public zzeaw(Context context, zzcuu zzcuuVar, zzeao zzeaoVar, zzeak zzeakVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        super(zzeakVar, zzgVar);
        this.zzc = context;
        this.zzd = zzcuuVar;
        this.zzf = zzeaoVar;
        this.zze = (TelephonyManager) context.getSystemService("phone");
    }

    public static /* bridge */ /* synthetic */ zzbch.zzab zza(zzeaw zzeawVar, Bundle bundle) {
        zzbch.zzab.zzb zzbVar;
        zzbch.zzab.zza zzaVarZza = zzbch.zzab.zza();
        int i = bundle.getInt("cnt", -2);
        int i2 = bundle.getInt("gnt", 0);
        if (i == -1) {
            zzeawVar.zzg = zzbch$zzq.ENUM_TRUE;
        } else {
            zzeawVar.zzg = zzbch$zzq.ENUM_FALSE;
            if (i != 0) {
                if (i != 1) {
                    zzaVarZza.zzd(zzbch.zzab.zzc.zza);
                } else {
                    zzaVarZza.zzd(zzbch.zzab.zzc.zzc);
                }
            } else {
                zzaVarZza.zzd(zzbch.zzab.zzc.zzb);
            }
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    zzbVar = zzbch.zzab.zzb.zzb;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    zzbVar = zzbch.zzab.zzb.zzc;
                    break;
                case 13:
                    zzbVar = zzbch.zzab.zzb.zzd;
                    break;
                default:
                    zzbVar = zzbch.zzab.zzb.zza;
                    break;
            }
            zzaVarZza.zzc(zzbVar);
        }
        return (zzbch.zzab) zzaVarZza.zzbn();
    }

    public static /* bridge */ /* synthetic */ byte[] zze(zzeaw zzeawVar, boolean z, ArrayList arrayList, zzbch.zzab zzabVar, zzbch.zzaf.zzd zzdVar) {
        boolean z2;
        zzbch.zzaf.zza.zza zzaVarZzn = zzbch.zzaf.zza.zzn();
        zzaVarZzn.zzn(arrayList);
        Context context = zzeawVar.zzc;
        boolean z3 = false;
        if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        zzaVarZzn.zzD(zzg(z2));
        zzaVarZzn.zzE(com.google.android.gms.ads.internal.zzv.zzs().zzg(context, zzeawVar.zze));
        zzeao zzeaoVar = zzeawVar.zzf;
        zzaVarZzn.zzM(zzeaoVar.zze());
        zzaVarZzn.zzL(zzeaoVar.zzb());
        zzaVarZzn.zzG(zzeaoVar.zza());
        zzaVarZzn.zzH(zzdVar);
        zzaVarZzn.zzJ(zzabVar);
        zzaVarZzn.zzK(zzeawVar.zzg);
        zzaVarZzn.zzN(zzg(z));
        zzaVarZzn.zzP(zzeaoVar.zzd());
        zzaVarZzn.zzO(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        if (Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0) {
            z3 = true;
        }
        zzaVarZzn.zzQ(zzg(z3));
        return ((zzbch.zzaf.zza) zzaVarZzn.zzbn()).zzaV();
    }
}
