package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzadx {
    public static int zza(zzadu zzaduVar, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iZzb = zzaduVar.zzb(bArr, i + i3, i2 - i3);
            if (iZzb == -1) {
                break;
            }
            i3 += iZzb;
        }
        return i3;
    }

    public static boolean zzc(zzadu zzaduVar, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return zzaduVar.zzm(bArr, 0, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    public static void zzb(boolean z, @Nullable String str) throws zzaz {
        if (!z) {
            throw zzaz.zza(str, null);
        }
    }

    public static boolean zzd(zzadu zzaduVar, byte[] bArr, int i, int i2) throws IOException {
        try {
            zzaduVar.zzi(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzadu zzaduVar, int i) throws IOException {
        try {
            zzaduVar.zzk(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
