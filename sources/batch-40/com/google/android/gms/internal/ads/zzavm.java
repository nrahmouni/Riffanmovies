package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import androidx.annotation.VisibleForTesting;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzavm {

    @VisibleForTesting
    public volatile Boolean zzb;
    private final zzawv zze;
    private static final ConditionVariable zzc = new ConditionVariable();

    @VisibleForTesting
    public static volatile zzfpz zza = null;
    private static volatile Random zzd = null;

    public final void zzc(int i, int i2, long j, String str, Exception exc) {
        try {
            zzc.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzarx zzarxVarZza = zzasb.zza();
            zzarxVarZza.zza(this.zze.zza.getPackageName());
            zzarxVarZza.zze(j);
            if (str != null) {
                zzarxVarZza.zzb(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zzarxVarZza.zzf(stringWriter.toString());
                zzarxVarZza.zzd(exc.getClass().getName());
            }
            zzfpx zzfpxVarZza = zza.zza(((zzasb) zzarxVarZza.zzbn()).zzaV());
            zzfpxVarZza.zza(i);
            if (i2 != -1) {
                zzfpxVarZza.zzb(i2);
            }
            zzfpxVarZza.zzc();
        } catch (Exception unused) {
        }
    }

    public zzavm(zzawv zzawvVar) {
        this.zze = zzawvVar;
        zzawvVar.zzj().execute(new zzavl(this));
    }

    public static final int zzd() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (zzd == null) {
                synchronized (zzavm.class) {
                    if (zzd == null) {
                        zzd = new Random();
                    }
                }
            }
            return zzd.nextInt();
        }
    }
}
