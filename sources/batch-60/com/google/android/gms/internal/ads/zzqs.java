package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Build;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzqs {
    private long zzA;
    private long zzB;
    private boolean zzC;
    private long zzD;
    private zzdj zzE;
    private final zzqr zza;
    private final long[] zzb;

    @Nullable
    private AudioTrack zzc;
    private int zzd;

    @Nullable
    private zzqq zze;
    private int zzf;
    private long zzg;
    private float zzh;
    private long zzi;
    private int zzj;
    private long zzk;
    private long zzl;

    @Nullable
    private Method zzm;
    private long zzn;
    private boolean zzo;
    private boolean zzp;
    private long zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private int zzu;
    private int zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    private final void zzp() {
        this.zzk = 0L;
        this.zzv = 0;
        this.zzu = 0;
        this.zzl = 0L;
        this.zzA = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
    }

    public final void zze(zzdj zzdjVar) {
        this.zzE = zzdjVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065 */
    private final long zzl() {
        if (this.zzw != -9223372036854775807L) {
            return Math.min(this.zzz, zzo());
        }
        long jZzb = this.zzE.zzb();
        if (jZzb - this.zzr >= 5) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    if (this.zzs > playbackHeadPosition) {
                        this.zzt++;
                    }
                    this.zzs = playbackHeadPosition;
                } else {
                    if (playbackHeadPosition == 0) {
                        if (this.zzs <= 0 || playState != 3) {
                            playbackHeadPosition = 0;
                        } else if (this.zzx == -9223372036854775807L) {
                            this.zzx = jZzb;
                        }
                    }
                    this.zzx = -9223372036854775807L;
                    if (this.zzs > playbackHeadPosition) {
                        this.zzt++;
                    }
                    this.zzs = playbackHeadPosition;
                }
            }
            this.zzr = jZzb;
        }
        return this.zzs + this.zzD + (this.zzt << 32);
    }

    private final long zzm(long j) {
        long jZzq;
        if (this.zzv == 0) {
            jZzq = this.zzw != -9223372036854775807L ? zzex.zzt(zzo(), this.zzf) : zzn();
        } else {
            jZzq = zzex.zzq(j + this.zzk, this.zzh);
        }
        long jMax = Math.max(0L, jZzq - this.zzn);
        return this.zzw != -9223372036854775807L ? Math.min(zzex.zzt(this.zzz, this.zzf), jMax) : jMax;
    }

    private final long zzo() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.zzy;
        }
        return this.zzy + zzex.zzp(zzex.zzq(zzex.zzs(this.zzE.zzb()) - this.zzw, this.zzh), this.zzf);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0 */
    public final long zza() {
        Method method;
        long jMax;
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long jZzc = this.zzE.zzc() / 1000;
            if (jZzc - this.zzl >= 30000) {
                long jZzn = zzn();
                if (jZzn != 0) {
                    long[] jArr = this.zzb;
                    jArr[this.zzu] = zzex.zzr(jZzn, this.zzh) - jZzc;
                    this.zzu = (this.zzu + 1) % 10;
                    int i = this.zzv;
                    if (i < 10) {
                        this.zzv = i + 1;
                    }
                    this.zzl = jZzc;
                    this.zzk = 0L;
                    int i2 = 0;
                    while (true) {
                        int i3 = this.zzv;
                        if (i2 >= i3) {
                            break;
                        }
                        this.zzk += jArr[i2] / ((long) i3);
                        i2++;
                    }
                    if (this.zzp && (method = this.zzm) != null && jZzc - this.zzq >= 500000) {
                        try {
                            AudioTrack audioTrack2 = this.zzc;
                            audioTrack2.getClass();
                            Integer num = (Integer) method.invoke(audioTrack2, new Object[0]);
                            String str = zzex.zza;
                            long jIntValue = (((long) num.intValue()) * 1000) - this.zzg;
                            this.zzn = jIntValue;
                            jMax = Math.max(jIntValue, 0L);
                            this.zzn = jMax;
                            if (jMax > 5000000) {
                                this.zza.zza(jMax);
                                this.zzn = 0L;
                            }
                        } catch (Exception unused) {
                            this.zzm = null;
                        }
                        this.zzq = jZzc;
                    }
                    zzqq zzqqVar = this.zze;
                    zzqqVar.getClass();
                    zzqqVar.zzb(jZzc, this.zzh, zzm(jZzc));
                }
            } else {
                if (this.zzp) {
                    try {
                        AudioTrack audioTrack3 = this.zzc;
                        audioTrack3.getClass();
                        Integer num2 = (Integer) method.invoke(audioTrack3, new Object[0]);
                        String str2 = zzex.zza;
                        long jIntValue2 = (((long) num2.intValue()) * 1000) - this.zzg;
                        this.zzn = jIntValue2;
                        jMax = Math.max(jIntValue2, 0L);
                        this.zzn = jMax;
                        if (jMax > 5000000) {
                            this.zza.zza(jMax);
                            this.zzn = 0L;
                        }
                    } catch (Exception unused2) {
                        this.zzm = null;
                    }
                    this.zzq = jZzc;
                }
                zzqq zzqqVar2 = this.zze;
                zzqqVar2.getClass();
                zzqqVar2.zzb(jZzc, this.zzh, zzm(jZzc));
            }
        }
        long jZzc2 = this.zzE.zzc() / 1000;
        zzqq zzqqVar3 = this.zze;
        zzqqVar3.getClass();
        boolean zZzd = zzqqVar3.zzd();
        long jZza = zZzd ? zzqqVar3.zza(jZzc2, this.zzh) : zzm(jZzc2);
        if (audioTrack.getPlayState() == 3) {
            long j = this.zzi;
            if (j != -9223372036854775807L && jZza >= j && (zZzd || !zzqqVar3.zze())) {
                long jZza2 = this.zzE.zza() - zzex.zzv(zzex.zzr(jZza - j, this.zzh));
                this.zzi = -9223372036854775807L;
                this.zza.zzb(jZza2);
            }
            long j2 = this.zzB;
            if (j2 != -9223372036854775807L) {
                long j3 = jZza - this.zzA;
                long jZzq = zzex.zzq(jZzc2 - j2, this.zzh);
                long j4 = this.zzA + jZzq;
                long jAbs = Math.abs(j4 - jZza);
                if (j3 != 0 && jAbs < 1000000) {
                    long j5 = (jZzq * 10) / 100;
                    jZza = Math.max(j4 - j5, Math.min(jZza, j4 + j5));
                }
            }
            this.zzB = jZzc2;
            this.zzA = jZza;
        }
        return jZza;
    }

    public final void zzd(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.zzc = audioTrack;
        this.zzd = i3;
        this.zze = new zzqq(audioTrack, this.zza);
        this.zzf = audioTrack.getSampleRate();
        boolean zZzK = zzex.zzK(i);
        this.zzp = zZzK;
        this.zzg = zZzK ? zzex.zzt(i3 / i2, this.zzf) : -9223372036854775807L;
        this.zzs = 0L;
        this.zzt = 0L;
        this.zzC = false;
        this.zzD = 0L;
        this.zzo = false;
        this.zzw = -9223372036854775807L;
        this.zzx = -9223372036854775807L;
        this.zzq = 0L;
        this.zzn = 0L;
        this.zzh = 1.0f;
        this.zzj = 0;
        this.zzi = -9223372036854775807L;
    }

    public final void zzf() {
        if (this.zzw != -9223372036854775807L) {
            this.zzw = zzex.zzs(this.zzE.zzb());
        }
        this.zzi = zzn();
        zzqq zzqqVar = this.zze;
        zzqqVar.getClass();
        zzqqVar.zzc();
    }

    public final boolean zzh() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzi(long j) {
        return this.zzx != -9223372036854775807L && j > 0 && this.zzE.zzb() - this.zzx >= 200;
    }

    public final boolean zzj(long j) {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        audioTrack.getPlayState();
        AudioTrack audioTrack2 = this.zzc;
        audioTrack2.getClass();
        int underrunCount = audioTrack2.getUnderrunCount();
        boolean z = underrunCount > this.zzj;
        this.zzj = underrunCount;
        if (z) {
            this.zza.zze(this.zzd, zzex.zzv(this.zzg));
        }
        return true;
    }

    public zzqs(zzqr zzqrVar) {
        this.zza = zzqrVar;
        try {
            this.zzm = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzb = new long[10];
        this.zzB = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzE = zzdj.zza;
    }

    private final long zzn() {
        return zzex.zzt(zzl(), this.zzf);
    }

    public final void zzb(long j) {
        this.zzy = zzl();
        this.zzw = zzex.zzs(this.zzE.zzb());
        this.zzz = j;
    }

    public final void zzc() {
        zzp();
        this.zzc = null;
        this.zze = null;
    }

    public final boolean zzg(long j) {
        if (j <= zzex.zzp(zza(), this.zzf)) {
            return false;
        }
        return true;
    }

    public final boolean zzk() {
        zzp();
        if (this.zzw == -9223372036854775807L) {
            zzqq zzqqVar = this.zze;
            zzqqVar.getClass();
            zzqqVar.zzc();
            return true;
        }
        this.zzy = zzl();
        return false;
    }
}
