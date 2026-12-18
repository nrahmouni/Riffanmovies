package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfpm {

    @VisibleForTesting
    public final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final int zzd;

    @Nullable
    @VisibleForTesting
    public final zzayq zzb(int i) {
        String string = i == 1 ? this.zzc.getString(zzf(), null) : this.zzc.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzgxn zzgxnVar = zzgxn.zzb;
            zzayq zzayqVarZzh = zzayq.zzh(zzgxn.zzv(bArrStringToBytes, 0, bArrStringToBytes.length));
            String strZzk = zzayqVarZzh.zzk();
            File fileZzb = zzfpn.zzb(strZzk, "pcam.jar", zzd());
            if (!fileZzb.exists()) {
                fileZzb = zzfpn.zzb(strZzk, "pcam", zzd());
            }
            File fileZzb2 = zzfpn.zzb(strZzk, "pcbc", zzd());
            if (fileZzb.exists() && fileZzb2.exists()) {
                return zzayqVarZzh;
            }
            return null;
        } catch (zzgzk unused) {
        }
    }

    @Nullable
    public final zzfpl zzc(int i) {
        zzayq zzayqVarZzb = zzb(1);
        if (zzayqVarZzb == null) {
            return null;
        }
        String strZzk = zzayqVarZzb.zzk();
        File fileZzb = zzfpn.zzb(strZzk, "pcam.jar", zzd());
        if (!fileZzb.exists()) {
            fileZzb = zzfpn.zzb(strZzk, "pcam", zzd());
        }
        return new zzfpl(zzayqVarZzb, fileZzb, zzfpn.zzb(strZzk, "pcbc", zzd()), zzfpn.zzb(strZzk, "pcopt", zzd()));
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(this.zzd - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        StringBuilder sb = new StringBuilder();
        sb.append("FBAMTD");
        sb.append(this.zzd - 1);
        return sb.toString();
    }

    private final String zzf() {
        StringBuilder sb = new StringBuilder();
        sb.append("LATMTD");
        sb.append(this.zzd - 1);
        return sb.toString();
    }

    public zzfpm(@NonNull Context context, int i) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzfpn.zza(dir, false);
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzfpn.zza(dir2, true);
        this.zza = dir2;
        this.zzd = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d */
    public final boolean zza(@NonNull zzayn zzaynVar, @Nullable zzfps zzfpsVar) {
        boolean z;
        String strZzk = zzaynVar.zzc().zzk();
        byte[] bArrZzA = zzaynVar.zzf().zzA();
        byte[] bArrZzA2 = zzaynVar.zzd().zzA();
        if (!TextUtils.isEmpty(strZzk) && bArrZzA2 != null && bArrZzA2.length != 0) {
            File file = this.zza;
            zzfpn.zzd(file);
            file.mkdirs();
            zzfpn.zzc(strZzk, file).mkdirs();
            File fileZzb = zzfpn.zzb(strZzk, "pcam.jar", file);
            if ((bArrZzA == null || bArrZzA.length <= 0 || zzfpn.zze(fileZzb, bArrZzA)) && zzfpn.zze(zzfpn.zzb(strZzk, "pcbc", file), bArrZzA2)) {
                File fileZzb2 = zzfpn.zzb(zzaynVar.zzc().zzk(), "pcam.jar", file);
                if (fileZzb2.exists() && zzfpsVar != null && !zzfpsVar.zza(fileZzb2)) {
                    return false;
                }
                String strZzk2 = zzaynVar.zzc().zzk();
                if (TextUtils.isEmpty(strZzk2)) {
                    z = false;
                } else {
                    File fileZzb3 = zzfpn.zzb(strZzk2, "pcam.jar", file);
                    File fileZzb4 = zzfpn.zzb(strZzk2, "pcbc", file);
                    File fileZzb5 = zzfpn.zzb(strZzk2, "pcam.jar", zzd());
                    File fileZzb6 = zzfpn.zzb(strZzk2, "pcbc", zzd());
                    if ((fileZzb3.exists() && !fileZzb3.renameTo(fileZzb5)) || !fileZzb4.exists() || !fileZzb4.renameTo(fileZzb6)) {
                        z = false;
                    } else {
                        zzayo zzayoVarZzd = zzayq.zzd();
                        zzayoVarZzd.zze(zzaynVar.zzc().zzk());
                        zzayoVarZzd.zza(zzaynVar.zzc().zzj());
                        zzayoVarZzd.zzb(zzaynVar.zzc().zza());
                        zzayoVarZzd.zzd(zzaynVar.zzc().zzc());
                        zzayoVarZzd.zzc(zzaynVar.zzc().zzb());
                        zzayq zzayqVar = (zzayq) zzayoVarZzd.zzbn();
                        zzayq zzayqVarZzb = zzb(1);
                        SharedPreferences.Editor editorEdit = this.zzc.edit();
                        if (zzayqVarZzb != null && !zzayqVar.zzk().equals(zzayqVarZzb.zzk())) {
                            editorEdit.putString(zze(), Hex.bytesToStringLowercase(zzayqVarZzb.zzaV()));
                        }
                        editorEdit.putString(zzf(), Hex.bytesToStringLowercase(zzayqVar.zzaV()));
                        if (!editorEdit.commit()) {
                            z = false;
                        } else {
                            z = true;
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                zzayq zzayqVarZzb2 = zzb(1);
                if (zzayqVarZzb2 != null) {
                    hashSet.add(zzayqVarZzb2.zzk());
                }
                zzayq zzayqVarZzb3 = zzb(2);
                if (zzayqVarZzb3 != null) {
                    hashSet.add(zzayqVarZzb3.zzk());
                }
                for (File file2 : zzd().listFiles()) {
                    String name = file2.getName();
                    if (!hashSet.contains(name)) {
                        zzfpn.zzd(zzfpn.zzc(name, zzd()));
                    }
                }
                return z;
            }
        }
        return false;
    }
}
