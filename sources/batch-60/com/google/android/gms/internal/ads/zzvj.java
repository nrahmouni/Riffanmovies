package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface zzvj {
    void zzG(zzvf zzvfVar);

    zzvf zzI(zzvh zzvhVar, zzzm zzzmVar, long j);

    zzap zzJ();

    @Nullable
    zzbl zzM();

    void zzg(Handler handler, zzsd zzsdVar);

    void zzh(Handler handler, zzvs zzvsVar);

    void zzi(zzvi zzviVar);

    void zzk(zzvi zzviVar);

    void zzm(zzvi zzviVar, @Nullable zzhj zzhjVar, zzph zzphVar);

    void zzp(zzvi zzviVar);

    void zzr(zzsd zzsdVar);

    void zzs(zzvs zzvsVar);

    void zzt(zzap zzapVar);

    boolean zzv();

    void zzz() throws IOException;
}
