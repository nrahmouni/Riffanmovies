package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbca {
    private final zzbcg zza;
    private final zzbch.zzt.zza zzb;
    private final boolean zzc;

    private zzbca() {
        this.zzb = zzbch.zzt.zzj();
        this.zzc = false;
        this.zza = new zzbcg();
    }

    private final synchronized String zzd(int i) {
        zzbch.zzt.zza zzaVar;
        zzaVar = this.zzb;
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", zzaVar.zzah(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime()), Integer.valueOf(i - 1), Base64.encodeToString(((zzbch.zzt) zzaVar.zzbr()).zzaV(), 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.FileOutputStream] */
    private final synchronized void zze(int i) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        ?? Zza = zzfqk.zza(zzfqj.zza(), externalStorageDirectory, "clearcut_events.txt");
        try {
            try {
                Zza = new FileOutputStream(new File((String) Zza), true);
                try {
                    Zza.write(zzd(i).getBytes());
                    try {
                        Zza.close();
                    } catch (IOException unused) {
                        com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");
                    }
                } catch (IOException unused2) {
                    com.google.android.gms.ads.internal.util.zze.zza("Could not write Clearcut to file.");
                    try {
                        Zza.close();
                    } catch (IOException unused3) {
                        com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");
                    }
                }
            } catch (Throwable th) {
                try {
                    Zza.close();
                } catch (IOException unused4) {
                    com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            com.google.android.gms.ads.internal.util.zze.zza("Could not find file for Clearcut");
        }
    }

    private final synchronized void zzf(int i) {
        zzbch.zzt.zza zzaVar = this.zzb;
        zzaVar.zzq();
        zzaVar.zzj(com.google.android.gms.ads.internal.util.zzs.zzd());
        zzbce zzbceVar = new zzbce(this.zza, ((zzbch.zzt) zzaVar.zzbr()).zzaV(), null);
        int i2 = i - 1;
        zzbceVar.zza(i2);
        zzbceVar.zzc();
        com.google.android.gms.ads.internal.util.zze.zza("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i2, 10))));
    }

    public final synchronized void zzb(zzbbz zzbbzVar) {
        if (this.zzc) {
            try {
                zzbbzVar.zza(this.zzb);
            } catch (NullPointerException e) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdMobClearcutLogger.modify");
            }
        }
    }

    public final synchronized void zzc(int i) {
        if (this.zzc) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfp)).booleanValue()) {
                zze(i);
            } else {
                zzf(i);
            }
        }
    }

    public static zzbca zza() {
        return new zzbca();
    }

    public zzbca(zzbcg zzbcgVar) {
        this.zzb = zzbch.zzt.zzj();
        this.zza = zzbcgVar;
        this.zzc = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfo)).booleanValue();
    }
}
