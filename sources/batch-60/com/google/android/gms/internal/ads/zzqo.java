package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface zzqo {
    boolean zzA(zzz zzzVar);

    int zza(zzz zzzVar);

    long zzb(boolean z);

    zzbb zzc();

    zzps zzd(zzz zzzVar);

    void zze(zzz zzzVar, int i, @Nullable int[] iArr) throws zzqj;

    void zzf();

    void zzg();

    void zzh();

    void zzi();

    void zzj() throws zzqn;

    void zzk();

    void zzl();

    void zzm(zze zzeVar);

    void zzn(int i);

    void zzo(zzf zzfVar);

    void zzp(zzdj zzdjVar);

    void zzq(zzql zzqlVar);

    @RequiresApi(29)
    void zzr(int i, int i2);

    void zzs(zzbb zzbbVar);

    void zzt(@Nullable zzph zzphVar);

    @RequiresApi(23)
    void zzu(@Nullable AudioDeviceInfo audioDeviceInfo);

    void zzv(boolean z);

    void zzw(float f);

    boolean zzx(ByteBuffer byteBuffer, long j, int i) throws zzqn, zzqk;

    boolean zzy();

    boolean zzz();
}
