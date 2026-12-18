package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzin extends zzba {
    public final int zzc;

    @Nullable
    public final String zzd;
    public final int zze;

    @Nullable
    public final zzz zzf;
    public final int zzg;

    @Nullable
    public final zzvh zzh;
    public final boolean zzi;

    private zzin(int i, Throwable th, int i2) {
        this(i, th, null, i2, null, -1, null, 4, null, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private zzin(int i, @Nullable Throwable th, @Nullable String str, int i2, @Nullable String str2, int i3, @Nullable zzz zzzVar, int i4, @Nullable zzvh zzvhVar, boolean z) {
        String str3;
        String str4;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = "Unexpected runtime error";
        } else {
            String strValueOf = String.valueOf(zzzVar);
            String str5 = zzex.zza;
            if (i4 == 0) {
                str4 = "NO";
            } else if (i4 == 1) {
                str4 = "NO_UNSUPPORTED_TYPE";
            } else if (i4 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException();
                }
                str4 = "YES";
            }
            str3 = str2 + " error, index=" + i3 + ", format=" + strValueOf + ", format_supported=" + str4;
        }
        this(TextUtils.isEmpty(null) ? str3 : str3.concat(": null"), th, i2, i, str2, i3, zzzVar, i4, zzvhVar, SystemClock.elapsedRealtime(), z);
    }

    public static zzin zzb(Throwable th, String str, int i, @Nullable zzz zzzVar, int i2, @Nullable zzvh zzvhVar, boolean z, int i3) {
        return new zzin(1, th, null, i3, str, i, zzzVar, zzzVar == null ? 4 : i2, zzvhVar, z);
    }

    public static zzin zzc(IOException iOException, int i) {
        return new zzin(0, iOException, i);
    }

    public static zzin zzd(RuntimeException runtimeException, int i) {
        return new zzin(2, runtimeException, i);
    }

    @CheckResult
    public final zzin zza(@Nullable zzvh zzvhVar) {
        String message = getMessage();
        String str = zzex.zza;
        return new zzin(message, getCause(), ((zzba) this).zza, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, zzvhVar, ((zzba) this).zzb, this.zzi);
    }

    private zzin(String str, @Nullable Throwable th, int i, int i2, @Nullable String str2, int i3, @Nullable zzz zzzVar, int i4, @Nullable zzvh zzvhVar, long j, boolean z) {
        int i5;
        boolean z2;
        super(str, th, i, Bundle.EMPTY, j);
        if (z) {
            i5 = i2;
            if (i5 == 1) {
                i5 = 1;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            i5 = i2;
            z2 = true;
        }
        zzdd.zzd(z2);
        zzdd.zzd(th != null);
        this.zzc = i5;
        this.zzd = str2;
        this.zze = i3;
        this.zzf = zzzVar;
        this.zzg = i4;
        this.zzh = zzvhVar;
        this.zzi = z;
    }
}
