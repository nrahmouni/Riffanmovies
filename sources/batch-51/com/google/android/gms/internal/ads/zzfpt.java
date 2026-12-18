package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfpt {
    private static final Object zza = new Object();
    private final Context zzb;
    private final SharedPreferences zzc;
    private final String zzd;
    private final zzfpa zze;
    private boolean zzf;

    private final String zzg() {
        return "FBAMTD".concat(String.valueOf(this.zzd));
    }

    private final String zzh() {
        return "LATMTD".concat(String.valueOf(this.zzd));
    }

    @Nullable
    private final zzayq zzk(int i) {
        String string = i == 1 ? this.zzc.getString(zzh(), null) : this.zzc.getString(zzg(), null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzgxn zzgxnVar = zzgxn.zzb;
            return zzayq.zzi(zzgxn.zzv(bArrStringToBytes, 0, bArrStringToBytes.length), this.zzf ? zzgyf.zza() : zzgyf.zzb());
        } catch (zzgzk unused) {
            return null;
        } catch (NullPointerException unused2) {
            zzi(2029, jCurrentTimeMillis);
            return null;
        } catch (RuntimeException unused3) {
            zzi(2032, jCurrentTimeMillis);
            return null;
        }
    }

    private final File zze(@NonNull String str) {
        return new File(new File(this.zzb.getDir("pccache", 0), this.zzd), str);
    }

    private final void zzi(int i, long j) {
        this.zze.zza(i, j);
    }

    private final void zzj(int i, long j, String str) {
        this.zze.zzb(i, j, str);
    }

    public final boolean zzb(@NonNull zzayn zzaynVar, @Nullable zzfps zzfpsVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzayq zzayqVarZzk = zzk(1);
            String strZzk = zzaynVar.zzc().zzk();
            if (zzayqVarZzk != null && zzayqVarZzk.zzk().equals(strZzk)) {
                zzi(4014, jCurrentTimeMillis);
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            File fileZze = zze(strZzk);
            if (fileZze.exists()) {
                zzj(4023, jCurrentTimeMillis2, "d:" + (true != fileZze.isDirectory() ? "0" : "1") + ",f:" + (true != fileZze.isFile() ? "0" : "1"));
                zzi(4015, jCurrentTimeMillis2);
            } else if (!fileZze.mkdirs()) {
                zzj(4024, jCurrentTimeMillis2, "cw:".concat(true != fileZze.canWrite() ? "0" : "1"));
                zzi(4015, jCurrentTimeMillis2);
                return false;
            }
            File fileZze2 = zze(strZzk);
            File file = new File(fileZze2, "pcam.jar");
            File file2 = new File(fileZze2, "pcbc");
            if (!zzfpn.zze(file, zzaynVar.zzf().zzA())) {
                zzi(4016, jCurrentTimeMillis);
                return false;
            }
            if (!zzfpn.zze(file2, zzaynVar.zzd().zzA())) {
                zzi(4017, jCurrentTimeMillis);
                return false;
            }
            if (zzfpsVar != null && !zzfpsVar.zza(file)) {
                zzi(4018, jCurrentTimeMillis);
                zzfpn.zzd(fileZze2);
                return false;
            }
            String strZzf = zzf(zzaynVar);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            SharedPreferences sharedPreferences = this.zzc;
            String string = sharedPreferences.getString(zzh(), null);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(zzh(), strZzf);
            if (string != null) {
                editorEdit.putString(zzg(), string);
            }
            if (!editorEdit.commit()) {
                zzi(4019, jCurrentTimeMillis3);
                return false;
            }
            HashSet hashSet = new HashSet();
            zzayq zzayqVarZzk2 = zzk(1);
            if (zzayqVarZzk2 != null) {
                hashSet.add(zzayqVarZzk2.zzk());
            }
            zzayq zzayqVarZzk3 = zzk(2);
            if (zzayqVarZzk3 != null) {
                hashSet.add(zzayqVarZzk3.zzk());
            }
            for (File file3 : new File(this.zzb.getDir("pccache", 0), this.zzd).listFiles()) {
                if (!hashSet.contains(file3.getName())) {
                    zzfpn.zzd(file3);
                }
            }
            zzi(5014, jCurrentTimeMillis);
            return true;
        }
    }

    public zzfpt(@NonNull Context context, @NonNull int i, @NonNull zzfpa zzfpaVar, boolean z) {
        this.zzf = false;
        this.zzb = context;
        this.zzd = Integer.toString(i - 1);
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        this.zze = zzfpaVar;
        this.zzf = z;
    }

    private static String zzf(@NonNull zzayn zzaynVar) {
        zzayo zzayoVarZzd = zzayq.zzd();
        zzayoVarZzd.zze(zzaynVar.zzc().zzk());
        zzayoVarZzd.zza(zzaynVar.zzc().zzj());
        zzayoVarZzd.zzb(zzaynVar.zzc().zza());
        zzayoVarZzd.zzd(zzaynVar.zzc().zzc());
        zzayoVarZzd.zzc(zzaynVar.zzc().zzb());
        return Hex.bytesToStringLowercase(((zzayq) zzayoVarZzd.zzbn()).zzaV());
    }

    public final boolean zza(@NonNull zzayn zzaynVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            if (!zzfpn.zze(new File(zze(zzaynVar.zzc().zzk()), "pcbc"), zzaynVar.zzd().zzA())) {
                zzi(4020, jCurrentTimeMillis);
                return false;
            }
            String strZzf = zzf(zzaynVar);
            SharedPreferences.Editor editorEdit = this.zzc.edit();
            editorEdit.putString(zzh(), strZzf);
            boolean zCommit = editorEdit.commit();
            if (zCommit) {
                zzi(5015, jCurrentTimeMillis);
            } else {
                zzi(4021, jCurrentTimeMillis);
            }
            return zCommit;
        }
    }

    @Nullable
    public final zzfpl zzc(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzayq zzayqVarZzk = zzk(1);
            if (zzayqVarZzk == null) {
                zzi(4022, jCurrentTimeMillis);
                return null;
            }
            File fileZze = zze(zzayqVarZzk.zzk());
            File file = new File(fileZze, "pcam.jar");
            if (!file.exists()) {
                file = new File(fileZze, "pcam");
            }
            File file2 = new File(fileZze, "pcbc");
            File file3 = new File(fileZze, "pcopt");
            zzi(5016, jCurrentTimeMillis);
            return new zzfpl(zzayqVarZzk, file, file2, file3);
        }
    }

    public final boolean zzd(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzayq zzayqVarZzk = zzk(1);
            if (zzayqVarZzk == null) {
                zzi(4025, jCurrentTimeMillis);
                return false;
            }
            File fileZze = zze(zzayqVarZzk.zzk());
            if (!new File(fileZze, "pcam.jar").exists()) {
                zzi(4026, jCurrentTimeMillis);
                return false;
            }
            if (!new File(fileZze, "pcbc").exists()) {
                zzi(4027, jCurrentTimeMillis);
                return false;
            }
            zzi(5019, jCurrentTimeMillis);
            return true;
        }
    }
}
