package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzaln {
    private static final Pattern zzd = Pattern.compile("\\s+");
    private static final zzfyk zze = zzfyk.zzp("auto", "none");
    private static final zzfyk zzf = zzfyk.zzq("dot", "sesame", "circle");
    private static final zzfyk zzg = zzfyk.zzp("filled", "open");
    private static final zzfyk zzh = zzfyk.zzq("after", "before", "outside");
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzaln(int i, int i2, int i3) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e */
    @Nullable
    public static zzaln zza(@Nullable String str) {
        byte b;
        int i;
        if (str == null) {
            return null;
        }
        String strZza = zzfuk.zza(str.trim());
        if (strZza.isEmpty()) {
            return null;
        }
        zzfyk zzfykVarZzm = zzfyk.zzm(TextUtils.split(strZza, zzd));
        String str2 = (String) zzfyl.zza(zzgah.zzb(zzh, zzfykVarZzm), "outside");
        int iHashCode = str2.hashCode();
        int i2 = -1;
        int i3 = 0;
        if (iHashCode != -1106037339) {
            if (iHashCode == 92734940 && str2.equals("after")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str2.equals("outside")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 0) {
            i = b != 1 ? 1 : -2;
        } else {
            i = 2;
        }
        zzgaf zzgafVarZzb = zzgah.zzb(zze, zzfykVarZzm);
        if (zzgafVarZzb.isEmpty()) {
            zzgaf zzgafVarZzb2 = zzgah.zzb(zzg, zzfykVarZzm);
            zzgaf zzgafVarZzb3 = zzgah.zzb(zzf, zzfykVarZzm);
            if (!zzgafVarZzb2.isEmpty() || !zzgafVarZzb3.isEmpty()) {
                String str3 = (String) zzfyl.zza(zzgafVarZzb2, "filled");
                int i4 = ((str3.hashCode() == 3417674 && str3.equals("open")) ? (byte) 0 : (byte) -1) != 0 ? 1 : 2;
                String str4 = (String) zzfyl.zza(zzgafVarZzb3, "circle");
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i2 = 0;
                    }
                } else if (str4.equals("sesame")) {
                    i2 = 1;
                }
                if (i2 == 0) {
                    i2 = 2;
                } else if (i2 != 1) {
                    i3 = i4;
                    i2 = 1;
                } else {
                    i2 = 3;
                }
                i3 = i4;
            }
        } else {
            String str5 = (String) zzgafVarZzb.iterator().next();
            if (((str5.hashCode() == 3387192 && str5.equals("none")) ? (byte) 0 : (byte) -1) == 0) {
                i2 = 0;
            }
        }
        return new zzaln(i2, i3, i);
    }
}
