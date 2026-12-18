package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzro implements zzqo {
    private static final Object zza = new Object();

    @Nullable
    @GuardedBy("releaseExecutorLock")
    private static ScheduledExecutorService zzb;

    @GuardedBy("releaseExecutorLock")
    private static int zzc;
    private zzrf zzA;
    private zzbb zzB;
    private boolean zzC;
    private long zzD;
    private long zzE;
    private long zzF;
    private long zzG;
    private int zzH;
    private boolean zzI;
    private boolean zzJ;
    private long zzK;
    private float zzL;

    @Nullable
    private ByteBuffer zzM;
    private int zzN;

    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private int zzT;
    private zzf zzU;

    @Nullable
    private zzpp zzV;
    private long zzW;
    private boolean zzX;
    private boolean zzY;

    @Nullable
    private Looper zzZ;
    private long zzaa;
    private long zzab;
    private Handler zzac;

    @Nullable
    private Context zzad;
    private final zzre zzae;
    private final zzqu zzaf;

    @Nullable
    private final Context zzd;
    private final zzqt zze;
    private final zzry zzf;
    private final zzcr zzg;
    private final zzrx zzh;
    private final zzfyf zzi;
    private final zzqs zzj;
    private final ArrayDeque zzk;
    private zzrm zzl;
    private final zzri zzm;
    private final zzri zzn;
    private final int zzo;

    @Nullable
    private zzph zzp;

    @Nullable
    private zzql zzq;

    @Nullable
    private zzrd zzr;
    private zzrd zzs;
    private zzck zzt;

    @Nullable
    private AudioTrack zzu;
    private zzpj zzv;
    private zzpo zzw;

    @Nullable
    private zzrh zzx;
    private zze zzy;

    @Nullable
    private zzrf zzz;

    public static /* synthetic */ void zzI(AudioTrack audioTrack, final zzql zzqlVar, Handler handler, final zzqi zzqiVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (zzqlVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqx
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((zzrs) zzqlVar).zza.zzc.zzr(zzqiVar);
                    }
                });
            }
            synchronized (zza) {
                int i = zzc - 1;
                zzc = i;
                if (i == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
            }
        } catch (Throwable th) {
            if (zzqlVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqx
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((zzrs) zzqlVar).zza.zzc.zzr(zzqiVar);
                    }
                });
            }
            synchronized (zza) {
                int i2 = zzc - 1;
                zzc = i2;
                if (i2 == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
                throw th;
            }
        }
    }

    private final void zzQ() {
        if (this.zzs.zzc == 1) {
            this.zzX = true;
        }
    }

    private final void zzU(zzbb zzbbVar) {
        zzrf zzrfVar = new zzrf(zzbbVar, -9223372036854775807L, -9223372036854775807L, null);
        if (zzZ()) {
            this.zzz = zzrfVar;
        } else {
            this.zzA = zzrfVar;
        }
    }

    private final boolean zzZ() {
        return this.zzu != null;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzbb zzc() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzg() {
        this.zzI = true;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzh() {
        this.zzS = false;
        if (zzZ()) {
            if (this.zzj.zzk() || zzaa(this.zzu)) {
                this.zzu.pause();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzi() {
        this.zzS = true;
        if (zzZ()) {
            this.zzj.zzf();
            this.zzu.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzq(zzql zzqlVar) {
        this.zzq = zzqlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzt(@Nullable zzph zzphVar) {
        this.zzp = zzphVar;
    }

    public static /* synthetic */ void zzG(zzro zzroVar) {
        if (zzroVar.zzab >= 300000) {
            ((zzrs) zzroVar.zzq).zza.zzn = true;
            zzroVar.zzab = 0L;
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzK() {
        boolean z;
        synchronized (zza) {
            z = zzc > 0;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzL() {
        zzrd zzrdVar = this.zzs;
        return zzrdVar.zzc == 0 ? this.zzD / ((long) zzrdVar.zzb) : this.zzE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzM() {
        zzrd zzrdVar = this.zzs;
        if (zzrdVar.zzc != 0) {
            return this.zzG;
        }
        long j = this.zzF;
        long j2 = zzrdVar.zzd;
        String str = zzex.zza;
        return ((j + j2) - 1) / j2;
    }

    private final AudioTrack zzN(zzrd zzrdVar) throws zzqk {
        Context context;
        try {
            int i = this.zzT;
            int i2 = this.zzo;
            Context context2 = null;
            if (i2 != -1 && (context = this.zzd) != null && Build.VERSION.SDK_INT >= 34) {
                if (this.zzad == null) {
                    this.zzad = context.createDeviceContext(i2);
                }
                context2 = this.zzad;
                i = 0;
            }
            return zzac(zzrdVar.zza(), this.zzy, i, zzrdVar.zza, context2);
        } catch (zzqk e) {
            zzql zzqlVar = this.zzq;
            if (zzqlVar != null) {
                zzqlVar.zzb(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030 */
    private final void zzP(long j) throws Exception {
        zzql zzqlVar;
        if (this.zzO == null) {
            return;
        }
        zzri zzriVar = this.zzn;
        if (zzriVar.zzc()) {
            return;
        }
        int iRemaining = this.zzO.remaining();
        boolean z = true;
        int iWrite = this.zzu.write(this.zzO, iRemaining, 1);
        this.zzW = SystemClock.elapsedRealtime();
        if (iWrite < 0) {
            if (iWrite != -6 && iWrite != -32) {
                z = false;
            } else if (zzM() <= 0) {
                if (zzaa(this.zzu)) {
                    zzQ();
                } else {
                    z = false;
                }
            }
            zzqn zzqnVar = new zzqn(iWrite, this.zzs.zza, z);
            zzql zzqlVar2 = this.zzq;
            if (zzqlVar2 != null) {
                zzqlVar2.zzb(zzqnVar);
            }
            if (!zzqnVar.zzb || this.zzd == null) {
                zzriVar.zzb(zzqnVar);
                return;
            } else {
                this.zzv = zzpj.zza;
                throw zzqnVar;
            }
        }
        zzriVar.zza();
        if (zzaa(this.zzu)) {
            if (this.zzG > 0) {
                this.zzY = false;
            }
            if (this.zzS && (zzqlVar = this.zzq) != null && iWrite < iRemaining) {
            }
        }
        int i = this.zzs.zzc;
        if (i == 0) {
            this.zzF += (long) iWrite;
        }
        if (iWrite == iRemaining) {
            if (i != 0) {
                zzdd.zzf(this.zzO == this.zzM);
                this.zzG += ((long) this.zzH) * ((long) this.zzN);
            }
            this.zzO = null;
        }
    }

    private final void zzR() {
        Context context;
        if (this.zzw == null && (context = this.zzd) != null) {
            this.zzZ = Looper.myLooper();
            zzpo zzpoVar = new zzpo(context, new zzqy(this), this.zzy, this.zzV);
            this.zzw = zzpoVar;
            this.zzv = zzpoVar.zzc();
        }
        this.zzv.getClass();
    }

    private final void zzS() {
        if (this.zzQ) {
            return;
        }
        this.zzQ = true;
        this.zzj.zzb(zzM());
        if (zzaa(this.zzu)) {
            this.zzR = false;
        }
        this.zzu.stop();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x013c */
    /* JADX WARN: Code duplicated, block: B:46:0x013e */
    /* JADX WARN: Code duplicated, block: B:47:0x0140 */
    /* JADX WARN: Code duplicated, block: B:49:0x0144 */
    /* JADX WARN: Code duplicated, block: B:51:0x0148 */
    /* JADX WARN: Code duplicated, block: B:53:0x014c */
    /* JADX WARN: Code duplicated, block: B:55:0x0150 */
    /* JADX WARN: Code duplicated, block: B:57:0x0154 */
    /* JADX WARN: Code duplicated, block: B:60:0x0172 */
    /* JADX WARN: Code duplicated, block: B:61:0x0185 */
    /* JADX WARN: Code duplicated, block: B:62:0x0192 */
    /* JADX WARN: Code duplicated, block: B:63:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc */
    /* JADX WARN: Code duplicated, block: B:65:0x01be */
    /* JADX WARN: Code duplicated, block: B:66:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:67:0x01cf */
    /* JADX WARN: Code duplicated, block: B:68:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:73:0x01fc */
    /* JADX WARN: Code duplicated, block: B:79:0x016c */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea */
    /* JADX WARN: Code duplicated, block: B:82:0x004b */
    private final void zzV(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zzdd.zzf(this.zzO == null);
        if (byteBuffer.hasRemaining()) {
            if (this.zzs.zzc == 0) {
                int iZzp = (int) zzex.zzp(zzex.zzs(20L), this.zzs.zze);
                long jZzM = zzM();
                long j = iZzp;
                if (jZzM < j) {
                    zzrd zzrdVar = this.zzs;
                    int i12 = zzrdVar.zzg;
                    int i13 = zzrdVar.zzd;
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    int i14 = (int) jZzM;
                    while (byteBuffer.hasRemaining() && i14 < iZzp) {
                        if (i12 != 2) {
                            if (i12 == 3) {
                                i3 = (byteBuffer.get() & 255) << 24;
                            } else if (i12 != 4) {
                                if (i12 != 21) {
                                    if (i12 == 22) {
                                        i8 = byteBuffer.get() & 255;
                                        i9 = (byteBuffer.get() & 255) << 8;
                                        i10 = (byteBuffer.get() & 255) << 16;
                                        i11 = (byteBuffer.get() & 255) << 24;
                                    } else if (i12 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i12 == 1342177280) {
                                        i5 = (byteBuffer.get() & 255) << 24;
                                        i6 = (byteBuffer.get() & 255) << 16;
                                        i7 = (byteBuffer.get() & 255) << 8;
                                    } else {
                                        if (i12 != 1610612736) {
                                            throw new IllegalStateException();
                                        }
                                        i8 = (byteBuffer.get() & 255) << 24;
                                        i9 = (byteBuffer.get() & 255) << 16;
                                        i10 = (byteBuffer.get() & 255) << 8;
                                        i11 = byteBuffer.get() & 255;
                                    }
                                    i3 = i8 | i9 | i10 | i11;
                                } else {
                                    i5 = (byteBuffer.get() & 255) << 8;
                                    i6 = (byteBuffer.get() & 255) << 16;
                                    i7 = (byteBuffer.get() & 255) << 24;
                                }
                                i3 = i5 | i6 | i7;
                            } else {
                                float fMax = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                if (fMax < 0.0f) {
                                    fMax = -fMax;
                                    f = -2.1474836E9f;
                                } else {
                                    f = 2.1474836E9f;
                                }
                                i3 = (int) (fMax * f);
                            }
                            i4 = (int) ((((long) i3) * ((long) i14)) / j);
                            if (i12 != 2) {
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 3) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 4) {
                                if (i12 != 21) {
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i12 != 22) {
                                    byteBufferOrder.put((byte) i4);
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i12 != 268435456) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                } else if (i12 != 1342177280) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                } else {
                                    if (i12 == 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) i4);
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i13) {
                                i14++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            i2 = (byteBuffer.get() & 255) << 24;
                        }
                        i3 = i | i2;
                        i4 = (int) ((((long) i3) * ((long) i14)) / j);
                        if (i12 != 2) {
                            byteBufferOrder.put((byte) (i4 >> 16));
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i12 != 3) {
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i12 != 4) {
                            if (i12 != 21) {
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 22) {
                                byteBufferOrder.put((byte) i4);
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 268435456) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                            } else if (i12 != 1342177280) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                            } else {
                                if (i12 == 1610612736) {
                                    throw new IllegalStateException();
                                }
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) i4);
                            }
                        } else if (i4 < 0) {
                            byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i13) {
                            i14++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                    byteBuffer2 = byteBufferOrder;
                } else {
                    byteBuffer2 = byteBuffer;
                }
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.zzO = byteBuffer2;
        }
    }

    private final void zzX() {
        zzck zzckVar = this.zzs.zzi;
        this.zzt = zzckVar;
        zzckVar.zzc();
    }

    private final boolean zzY() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.zzt.zzh()) {
            zzP(Long.MIN_VALUE);
            return this.zzO == null;
        }
        this.zzt.zzd();
        zzT(Long.MIN_VALUE);
        return this.zzt.zzg() && ((byteBuffer = this.zzO) == null || !byteBuffer.hasRemaining());
    }

    private static boolean zzaa(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && p.a(audioTrack);
    }

    private final boolean zzab() {
        zzrd zzrdVar = this.zzs;
        if (zzrdVar.zzc != 0) {
            return false;
        }
        int i = zzrdVar.zza.zzI;
        return true;
    }

    private static final AudioTrack zzac(zzqi zzqiVar, zze zzeVar, int i, zzz zzzVar, @Nullable Context context) throws zzqk {
        try {
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zzeVar.zza().zza).setAudioFormat(zzex.zzx(zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza)).setTransferMode(1).setBufferSizeInBytes(zzqiVar.zze).setSessionId(i);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                q.a(sessionId, zzqiVar.zzd);
            }
            if (i2 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            int state = audioTrackBuild.getState();
            if (state == 1) {
                return audioTrackBuild;
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new zzqk(state, zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza, zzqiVar.zze, zzzVar, zzqiVar.zzd, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new zzqk(0, zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza, zzqiVar.zze, zzzVar, zzqiVar.zzd, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzps zzd(zzz zzzVar) {
        return this.zzX ? zzps.zza : this.zzaf.zza(zzzVar, this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zze(zzz zzzVar, int i, @Nullable int[] iArr) throws zzqj {
        zzck zzckVar;
        int iZzk;
        int i2;
        int iIntValue;
        int i3;
        int i4;
        int iZzk2;
        zzR();
        if ("audio/raw".equals(zzzVar.zzo)) {
            int i5 = zzzVar.zzI;
            zzdd.zzd(zzex.zzK(i5));
            int i6 = zzzVar.zzG;
            iZzk2 = zzex.zzk(i5) * i6;
            zzfyc zzfycVar = new zzfyc();
            zzfycVar.zzh(this.zzi);
            zzfycVar.zzf(this.zzg);
            zzfycVar.zzg(this.zzae.zze());
            zzck zzckVar2 = new zzck(zzfycVar.zzi());
            if (zzckVar2.equals(this.zzt)) {
                zzckVar2 = this.zzt;
            }
            this.zzf.zzq(zzzVar.zzJ, zzzVar.zzK);
            this.zze.zzo(iArr);
            try {
                zzcl zzclVarZza = zzckVar2.zza(new zzcl(zzzVar.zzH, i6, i5));
                int i7 = zzclVarZza.zzd;
                int i8 = zzclVarZza.zzb;
                int i9 = zzclVarZza.zzc;
                i3 = i7;
                i2 = i8;
                zzckVar = zzckVar2;
                iIntValue = zzex.zzi(i9);
                iZzk = zzex.zzk(i7) * i9;
                i4 = 0;
            } catch (zzcm e) {
                throw new zzqj(e, zzzVar);
            }
        } else {
            zzck zzckVar3 = new zzck(zzfyf.zzn());
            int i10 = zzzVar.zzH;
            zzps zzpsVar = zzps.zza;
            Pair pairZzb = this.zzv.zzb(zzzVar, this.zzy);
            if (pairZzb == null) {
                throw new zzqj("Unable to configure passthrough for: ".concat(String.valueOf(zzzVar)), zzzVar);
            }
            int iIntValue2 = ((Integer) pairZzb.first).intValue();
            zzckVar = zzckVar3;
            iZzk = -1;
            i2 = i10;
            iIntValue = ((Integer) pairZzb.second).intValue();
            i3 = iIntValue2;
            i4 = 2;
            iZzk2 = -1;
        }
        if (i3 == 0) {
            throw new zzqj("Invalid output encoding (mode=" + i4 + ") for: " + String.valueOf(zzzVar), zzzVar);
        }
        if (iIntValue == 0) {
            throw new zzqj("Invalid output channel config (mode=" + i4 + ") for: " + String.valueOf(zzzVar), zzzVar);
        }
        int i11 = zzzVar.zzj;
        if ("audio/vnd.dts.hd;profile=lbr".equals(zzzVar.zzo) && i11 == -1) {
            i11 = 768000;
        }
        int i12 = i11;
        int minBufferSize = AudioTrack.getMinBufferSize(i2, iIntValue, i3);
        zzdd.zzf(minBufferSize != -2);
        int i13 = iZzk != -1 ? iZzk : 1;
        int iMax = (((Math.max(minBufferSize, zzrq.zzb(minBufferSize, i3, i4, i13, i2, i12)) + i13) - 1) / i13) * i13;
        this.zzX = false;
        zzrd zzrdVar = new zzrd(zzzVar, iZzk2, i4, iZzk, i2, iIntValue, i3, iMax, zzckVar, false, false, false);
        if (zzZ()) {
            this.zzr = zzrdVar;
        } else {
            this.zzs = zzrdVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzj() throws zzqn {
        if (!this.zzP && zzZ() && zzY()) {
            zzS();
            this.zzP = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzk() {
        zzpo zzpoVar = this.zzw;
        if (zzpoVar != null) {
            zzpoVar.zzi();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzm(zze zzeVar) {
        if (this.zzy.equals(zzeVar)) {
            return;
        }
        this.zzy = zzeVar;
        zzpo zzpoVar = this.zzw;
        if (zzpoVar != null) {
            zzpoVar.zzg(zzeVar);
        }
        zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzn(int i) {
        if (this.zzT != i) {
            this.zzT = i;
            zzf();
            zzql zzqlVar = this.zzq;
            if (zzqlVar != null) {
                zzqlVar.zza(i);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzo(zzf zzfVar) {
        if (this.zzU.equals(zzfVar)) {
            return;
        }
        if (this.zzu != null) {
            int i = this.zzU.zza;
        }
        this.zzU = zzfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzp(zzdj zzdjVar) {
        this.zzj.zze(zzdjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    @RequiresApi(29)
    public final void zzr(int i, int i2) {
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzaa(audioTrack);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzs(zzbb zzbbVar) {
        float f = zzbbVar.zzb;
        String str = zzex.zza;
        this.zzB = new zzbb(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(zzbbVar.zzc, 8.0f)));
        zzU(zzbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    @RequiresApi(23)
    public final void zzu(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzV = audioDeviceInfo == null ? null : new zzpp(audioDeviceInfo);
        zzpo zzpoVar = this.zzw;
        if (zzpoVar != null) {
            zzpoVar.zzh(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzqz.zza(audioTrack, this.zzV);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzv(boolean z) {
        this.zzC = z;
        zzU(this.zzB);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzw(float f) {
        if (this.zzL != f) {
            this.zzL = f;
            zzW();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:130:0x0265 */
    /* JADX WARN: Code duplicated, block: B:132:0x026c */
    /* JADX WARN: Code duplicated, block: B:134:0x0278 */
    /* JADX WARN: Code duplicated, block: B:137:0x0282 */
    /* JADX WARN: Code duplicated, block: B:139:0x028b */
    /* JADX WARN: Code duplicated, block: B:140:0x028e */
    /* JADX WARN: Code duplicated, block: B:142:0x0298 */
    /* JADX WARN: Code duplicated, block: B:143:0x029a */
    /* JADX WARN: Code duplicated, block: B:144:0x029c */
    /* JADX WARN: Code duplicated, block: B:145:0x02b0 */
    /* JADX WARN: Code duplicated, block: B:146:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:149:0x02d9 */
    /* JADX WARN: Code duplicated, block: B:151:0x02f2 */
    /* JADX WARN: Code duplicated, block: B:215:? */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzx(ByteBuffer byteBuffer, long j, int i) throws Exception {
        AudioTrack audioTrackZzN;
        zzph zzphVar;
        boolean z;
        int iZzb;
        int iPosition;
        byte b;
        int i2;
        int i3;
        int i4;
        byte b2;
        int i5;
        int i6;
        ByteBuffer byteBuffer2 = this.zzM;
        zzdd.zzd(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.zzr != null) {
            if (!zzY()) {
                return false;
            }
            zzrd zzrdVar = this.zzr;
            zzrd zzrdVar2 = this.zzs;
            if (zzrdVar2.zzc == zzrdVar.zzc && zzrdVar2.zzg == zzrdVar.zzg && zzrdVar2.zze == zzrdVar.zze && zzrdVar2.zzf == zzrdVar.zzf && zzrdVar2.zzd == zzrdVar.zzd) {
                this.zzs = zzrdVar;
                this.zzr = null;
                AudioTrack audioTrack = this.zzu;
                if (audioTrack != null && zzaa(audioTrack)) {
                    boolean z2 = this.zzs.zzk;
                }
            } else {
                zzS();
                if (zzy()) {
                    return false;
                }
                zzf();
            }
            zzO(j);
        }
        if (!zzZ()) {
            try {
                if (this.zzm.zzc()) {
                    return false;
                }
                try {
                    zzrd zzrdVar3 = this.zzs;
                    zzrdVar3.getClass();
                    audioTrackZzN = zzN(zzrdVar3);
                } catch (zzqk e) {
                    zzrd zzrdVar4 = this.zzs;
                    if (zzrdVar4.zzh > 1000000) {
                        zzrd zzrdVar5 = new zzrd(zzrdVar4.zza, zzrdVar4.zzb, zzrdVar4.zzc, zzrdVar4.zzd, zzrdVar4.zze, zzrdVar4.zzf, zzrdVar4.zzg, 1000000, zzrdVar4.zzi, false, false, false);
                        try {
                            audioTrackZzN = zzN(zzrdVar5);
                            this.zzs = zzrdVar5;
                        } catch (zzqk e2) {
                            e.addSuppressed(e2);
                            zzQ();
                            throw e;
                        }
                    }
                    zzQ();
                    throw e;
                }
                this.zzu = audioTrackZzN;
                if (zzaa(audioTrackZzN)) {
                    AudioTrack audioTrack2 = this.zzu;
                    if (this.zzl == null) {
                        this.zzl = new zzrm(this);
                    }
                    this.zzl.zza(audioTrack2);
                    boolean z3 = this.zzs.zzk;
                }
                if (Build.VERSION.SDK_INT >= 31 && (zzphVar = this.zzp) != null) {
                    AudioTrack audioTrack3 = this.zzu;
                    LogSessionId logSessionIdZza = zzphVar.zza();
                    if (!logSessionIdZza.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                        o.a(audioTrack3, logSessionIdZza);
                    }
                }
                int audioSessionId = this.zzu.getAudioSessionId();
                int i7 = this.zzT;
                this.zzT = audioSessionId;
                zzqs zzqsVar = this.zzj;
                AudioTrack audioTrack4 = this.zzu;
                zzrd zzrdVar6 = this.zzs;
                zzqsVar.zzd(audioTrack4, zzrdVar6.zzc == 2, zzrdVar6.zzg, zzrdVar6.zzd, zzrdVar6.zzh);
                zzW();
                int i8 = this.zzU.zza;
                zzpp zzppVar = this.zzV;
                if (zzppVar != null) {
                    zzqz.zza(this.zzu, zzppVar);
                    zzpo zzpoVar = this.zzw;
                    if (zzpoVar != null) {
                        zzpoVar.zzh(this.zzV.zza);
                    }
                }
                zzpo zzpoVar2 = this.zzw;
                if (zzpoVar2 != null) {
                    this.zzx = new zzrh(this.zzu, zzpoVar2);
                }
                this.zzJ = true;
                zzql zzqlVar = this.zzq;
                if (zzqlVar != null) {
                    ((zzrs) zzqlVar).zza.zzc.zzq(this.zzs.zza());
                    if (audioSessionId != i7) {
                        this.zzq.zza(this.zzT);
                    }
                }
            } catch (zzqk e3) {
                if (e3.zzb) {
                    throw e3;
                }
                this.zzm.zzb(e3);
                return false;
            }
        }
        this.zzm.zza();
        if (this.zzJ) {
            this.zzK = Math.max(0L, j);
            this.zzI = false;
            this.zzJ = false;
            zzO(j);
            if (this.zzS) {
                zzi();
            }
        }
        zzqs zzqsVar2 = this.zzj;
        zzqsVar2.zzj(zzM());
        if (this.zzM == null) {
            zzdd.zzd(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            zzrd zzrdVar7 = this.zzs;
            if (zzrdVar7.zzc != 0 && this.zzH == 0) {
                int i9 = zzrdVar7.zzg;
                if (i9 == 20) {
                    z = true;
                    iZzb = zzaeo.zzb(byteBuffer);
                } else if (i9 != 30) {
                    switch (i9) {
                        case 5:
                        case 6:
                            iZzb = zzact.zza(byteBuffer);
                            z = true;
                            break;
                        case 7:
                        case 8:
                            int i10 = zzads.zza;
                            if (byteBuffer.getInt(0) != -233094848) {
                                z = true;
                                iZzb = 1024;
                            } else if (byteBuffer.getInt(0) == -398277519) {
                                iZzb = 1024;
                                z = true;
                            } else if (byteBuffer.getInt(0) != 622876772) {
                                iPosition = byteBuffer.position();
                                b = byteBuffer.get(iPosition);
                                if (b != -2) {
                                    if (b != -1) {
                                        i3 = 2;
                                        i4 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                        b2 = byteBuffer.get(iPosition + 7);
                                        i5 = b2 & 60;
                                    } else if (b != 31) {
                                        i4 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                        i5 = byteBuffer.get(iPosition + 5) & 252;
                                        i3 = 2;
                                    } else {
                                        i3 = 2;
                                        i4 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                        b2 = byteBuffer.get(iPosition + 6);
                                        i5 = b2 & 60;
                                    }
                                    i2 = (i5 >> i3) | i4;
                                    z = true;
                                } else {
                                    z = true;
                                    i2 = ((byteBuffer.get(iPosition + 5) & 1) << 6) | ((byteBuffer.get(iPosition + 4) & 252) >> 2);
                                }
                                iZzb = (i2 + (z ? 1 : 0)) * 32;
                            } else {
                                iZzb = 4096;
                                z = true;
                            }
                            break;
                        case 9:
                            iZzb = zzaem.zzc(zzex.zzj(byteBuffer, byteBuffer.position()));
                            if (iZzb == -1) {
                                throw new IllegalArgumentException();
                            }
                            z = true;
                            break;
                        case com.google.protobuf.a.DEFAULT_CAPACITY /* 10 */:
                            iZzb = 1024;
                            z = true;
                            break;
                        case 11:
                        case 12:
                            iZzb = 2048;
                            z = true;
                            break;
                        default:
                            switch (i9) {
                                case 14:
                                    int i11 = zzact.zza;
                                    int iPosition2 = byteBuffer.position();
                                    int iLimit = byteBuffer.limit() - 10;
                                    int i12 = iPosition2;
                                    while (true) {
                                        if (i12 > iLimit) {
                                            i6 = -1;
                                        } else if ((zzex.zzj(byteBuffer, i12 + 4) & (-2)) == -126718022) {
                                            i6 = i12 - iPosition2;
                                        } else {
                                            i12++;
                                        }
                                    }
                                    if (i6 != -1) {
                                        iZzb = (40 << ((byteBuffer.get((byteBuffer.position() + i6) + (((byteBuffer.get((byteBuffer.position() + i6) + 7) & 255) ? 1 : 0) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                                    } else {
                                        iZzb = 0;
                                    }
                                    break;
                                case 15:
                                    iZzb = 512;
                                    break;
                                case 16:
                                    iZzb = 1024;
                                    break;
                                case 17:
                                    int i13 = zzacx.zza;
                                    byte[] bArr = new byte[16];
                                    int iPosition3 = byteBuffer.position();
                                    byteBuffer.get(bArr);
                                    byteBuffer.position(iPosition3);
                                    iZzb = zzacx.zzb(new zzem(bArr, 16)).zzc;
                                    break;
                                case 18:
                                    iZzb = zzact.zza(byteBuffer);
                                    break;
                                default:
                                    throw new IllegalStateException("Unexpected audio encoding: " + i9);
                            }
                            z = true;
                            break;
                    }
                } else {
                    int i14 = zzads.zza;
                    if (byteBuffer.getInt(0) != -233094848) {
                        z = true;
                        iZzb = 1024;
                    } else if (byteBuffer.getInt(0) == -398277519) {
                        iZzb = 1024;
                        z = true;
                    } else if (byteBuffer.getInt(0) != 622876772) {
                        iZzb = 4096;
                        z = true;
                    } else {
                        iPosition = byteBuffer.position();
                        b = byteBuffer.get(iPosition);
                        if (b != -2) {
                            if (b != -1) {
                                i3 = 2;
                                i4 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                b2 = byteBuffer.get(iPosition + 7);
                                i5 = b2 & 60;
                            } else if (b != 31) {
                                i4 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                i5 = byteBuffer.get(iPosition + 5) & 252;
                                i3 = 2;
                            } else {
                                i3 = 2;
                                i4 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                b2 = byteBuffer.get(iPosition + 6);
                                i5 = b2 & 60;
                            }
                            i2 = (i5 >> i3) | i4;
                            z = true;
                        } else {
                            z = true;
                            i2 = ((byteBuffer.get(iPosition + 5) & 1) << 6) | ((byteBuffer.get(iPosition + 4) & 252) >> 2);
                        }
                        iZzb = (i2 + (z ? 1 : 0)) * 32;
                    }
                }
                this.zzH = iZzb;
                if (iZzb == 0) {
                    return z;
                }
            }
            if (this.zzz != null) {
                if (!zzY()) {
                    return false;
                }
                zzO(j);
                this.zzz = null;
            }
            long jZzt = this.zzK + zzex.zzt(zzL() - this.zzf.zzo(), this.zzs.zza.zzH);
            if (!this.zzI && Math.abs(jZzt - j) > 200000) {
                zzql zzqlVar2 = this.zzq;
                if (zzqlVar2 != null) {
                    zzqlVar2.zzb(new zzqm(j, jZzt));
                }
                this.zzI = true;
            }
            if (this.zzI) {
                if (!zzY()) {
                    return false;
                }
                long j2 = j - jZzt;
                this.zzK += j2;
                this.zzI = false;
                zzO(j);
                zzql zzqlVar3 = this.zzq;
                if (zzqlVar3 != null && j2 != 0) {
                    ((zzrs) zzqlVar3).zza.zzap();
                }
            }
            if (this.zzs.zzc == 0) {
                this.zzD += (long) byteBuffer.remaining();
            } else {
                this.zzE += ((long) this.zzH) * ((long) i);
            }
            this.zzM = byteBuffer;
            this.zzN = i;
        }
        zzT(j);
        if (!this.zzM.hasRemaining()) {
            this.zzM = null;
            this.zzN = 0;
            return true;
        }
        if (!zzqsVar2.zzi(zzM())) {
            return false;
        }
        zzea.zzf("DefaultAudioSink", "Resetting stalled audio track");
        zzf();
        return true;
    }

    public /* synthetic */ zzro(zzrc zzrcVar, zzrn zzrnVar) {
        Context applicationContext;
        zzpj zzpjVar;
        int deviceId;
        zzrn zzrnVar2 = null;
        if (zzrcVar.zza == null) {
            applicationContext = null;
        } else {
            applicationContext = zzrcVar.zza.getApplicationContext();
        }
        this.zzd = applicationContext;
        this.zzy = zze.zza;
        if (applicationContext != null) {
            zzpjVar = null;
        } else {
            zzpjVar = zzrcVar.zzb;
        }
        this.zzv = zzpjVar;
        this.zzae = zzrcVar.zzf;
        zzqu zzquVar = zzrcVar.zzg;
        zzquVar.getClass();
        this.zzaf = zzquVar;
        this.zzj = new zzqs(new zzrj(this, zzrnVar2));
        zzqt zzqtVar = new zzqt();
        this.zze = zzqtVar;
        zzry zzryVar = new zzry();
        this.zzf = zzryVar;
        this.zzg = new zzcr();
        this.zzh = new zzrx();
        this.zzi = zzfyf.zzp(zzryVar, zzqtVar);
        this.zzL = 1.0f;
        this.zzT = 0;
        this.zzU = new zzf(0, 0.0f);
        zzbb zzbbVar = zzbb.zza;
        this.zzA = new zzrf(zzbbVar, 0L, 0L, null);
        this.zzB = zzbbVar;
        this.zzC = false;
        this.zzk = new ArrayDeque();
        this.zzm = new zzri();
        this.zzn = new zzri();
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && zzrcVar.zza != null && (deviceId = zzrcVar.zza.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.zzo = i;
    }

    private final void zzO(long j) {
        zzbb zzbbVar;
        boolean z;
        if (zzab()) {
            zzre zzreVar = this.zzae;
            zzbbVar = this.zzB;
            zzreVar.zzc(zzbbVar);
        } else {
            zzbbVar = zzbb.zza;
        }
        zzbb zzbbVar2 = zzbbVar;
        this.zzB = zzbbVar2;
        if (zzab()) {
            zzre zzreVar2 = this.zzae;
            z = this.zzC;
            zzreVar2.zzd(z);
        } else {
            z = false;
        }
        this.zzC = z;
        this.zzk.add(new zzrf(zzbbVar2, Math.max(0L, j), zzex.zzt(zzM(), this.zzs.zze), null));
        zzX();
        zzql zzqlVar = this.zzq;
        if (zzqlVar != null) {
            ((zzrs) zzqlVar).zza.zzc.zzy(this.zzC);
        }
    }

    private final void zzT(long j) throws Exception {
        zzP(j);
        if (this.zzO == null) {
            if (this.zzt.zzh()) {
                while (!this.zzt.zzg()) {
                    do {
                        ByteBuffer byteBufferZzb = this.zzt.zzb();
                        if (byteBufferZzb.hasRemaining()) {
                            zzV(byteBufferZzb);
                            zzP(j);
                        } else {
                            ByteBuffer byteBuffer = this.zzM;
                            if (byteBuffer != null && byteBuffer.hasRemaining()) {
                                this.zzt.zze(this.zzM);
                            } else {
                                return;
                            }
                        }
                    } while (this.zzO == null);
                    return;
                }
                return;
            }
            ByteBuffer byteBuffer2 = this.zzM;
            if (byteBuffer2 != null) {
                zzV(byteBuffer2);
                zzP(j);
            }
        }
    }

    private final void zzW() {
        if (zzZ()) {
            this.zzu.setVolume(this.zzL);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzA(zzz zzzVar) {
        if (zza(zzzVar) != 0) {
            return true;
        }
        return false;
    }

    public final void zzJ(zzpj zzpjVar) {
        String name;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zzZ;
        if (looper != looperMyLooper) {
            String name2 = "null";
            if (looper == null) {
                name = "null";
            } else {
                name = looper.getThread().getName();
            }
            if (looperMyLooper != null) {
                name2 = looperMyLooper.getThread().getName();
            }
            throw new IllegalStateException("Current looper (" + name2 + ") is not the playback looper (" + name + ")");
        }
        zzpj zzpjVar2 = this.zzv;
        if (zzpjVar2 != null && !zzpjVar.equals(zzpjVar2)) {
            this.zzv = zzpjVar;
            zzql zzqlVar = this.zzq;
            if (zzqlVar != null) {
                ((zzrs) zzqlVar).zza.zzB();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final int zza(zzz zzzVar) {
        zzR();
        if ("audio/raw".equals(zzzVar.zzo)) {
            int i = zzzVar.zzI;
            if (!zzex.zzK(i)) {
                zzea.zzf("DefaultAudioSink", "Invalid PCM encoding: " + i);
                return 0;
            }
            if (i == 2) {
                return 2;
            }
            return 1;
        }
        if (this.zzv.zzb(zzzVar, this.zzy) == null) {
            return 0;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final long zzb(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (zzZ() && !this.zzJ) {
            long jMin = Math.min(this.zzj.zza(), zzex.zzt(zzM(), this.zzs.zze));
            while (true) {
                arrayDeque = this.zzk;
                if (arrayDeque.isEmpty() || jMin < ((zzrf) arrayDeque.getFirst()).zzc) {
                    break;
                }
                this.zzA = (zzrf) arrayDeque.remove();
            }
            zzrf zzrfVar = this.zzA;
            long j2 = jMin - zzrfVar.zzc;
            long jZzq = zzex.zzq(j2, zzrfVar.zza.zzb);
            if (arrayDeque.isEmpty()) {
                long jZza = this.zzae.zza(j2);
                zzrf zzrfVar2 = this.zzA;
                j = zzrfVar2.zzb + jZza;
                zzrfVar2.zzd = jZza - jZzq;
            } else {
                zzrf zzrfVar3 = this.zzA;
                j = zzrfVar3.zzb + jZzq + zzrfVar3.zzd;
            }
            long jZzb = this.zzae.zzb();
            long jZzt = j + zzex.zzt(jZzb, this.zzs.zze);
            long j3 = this.zzaa;
            if (jZzb > j3) {
                long jZzt2 = zzex.zzt(jZzb - j3, this.zzs.zze);
                this.zzaa = jZzb;
                this.zzab += jZzt2;
                if (this.zzac == null) {
                    this.zzac = new Handler(Looper.myLooper());
                }
                this.zzac.removeCallbacksAndMessages(null);
                this.zzac.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqw
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzro.zzG(this.zza);
                    }
                }, 100L);
            }
            return jZzt;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzf() {
        if (zzZ()) {
            this.zzD = 0L;
            this.zzE = 0L;
            this.zzF = 0L;
            this.zzG = 0L;
            this.zzY = false;
            this.zzH = 0;
            this.zzA = new zzrf(this.zzB, 0L, 0L, null);
            this.zzK = 0L;
            this.zzz = null;
            this.zzk.clear();
            this.zzM = null;
            this.zzN = 0;
            this.zzO = null;
            this.zzQ = false;
            this.zzP = false;
            this.zzR = false;
            this.zzf.zzp();
            zzX();
            zzqs zzqsVar = this.zzj;
            if (zzqsVar.zzh()) {
                this.zzu.pause();
            }
            if (zzaa(this.zzu)) {
                zzrm zzrmVar = this.zzl;
                zzrmVar.getClass();
                zzrmVar.zzb(this.zzu);
            }
            final zzqi zzqiVarZza = this.zzs.zza();
            zzrd zzrdVar = this.zzr;
            if (zzrdVar != null) {
                this.zzs = zzrdVar;
                this.zzr = null;
            }
            zzqsVar.zzc();
            zzrh zzrhVar = this.zzx;
            if (zzrhVar != null) {
                zzrhVar.zzb();
                this.zzx = null;
            }
            final AudioTrack audioTrack = this.zzu;
            final zzql zzqlVar = this.zzq;
            final Handler handler = new Handler(Looper.myLooper());
            synchronized (zza) {
                if (zzb == null) {
                    String str = zzex.zza;
                    zzb = Executors.newSingleThreadScheduledExecutor(new zzew("ExoPlayer:AudioTrackReleaseThread"));
                }
                zzc++;
                zzb.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqv
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzro.zzI(audioTrack, zzqlVar, handler, zzqiVarZza);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            }
            this.zzu = null;
        }
        this.zzn.zza();
        this.zzm.zza();
        this.zzaa = 0L;
        this.zzab = 0L;
        Handler handler2 = this.zzac;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzl() {
        zzf();
        zzfyf zzfyfVar = this.zzi;
        int size = zzfyfVar.size();
        for (int i = 0; i < size; i++) {
            ((zzcn) zzfyfVar.get(i)).zzf();
        }
        this.zzg.zzf();
        this.zzh.zzf();
        zzck zzckVar = this.zzt;
        if (zzckVar != null) {
            zzckVar.zzf();
        }
        this.zzS = false;
        this.zzX = false;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzy() {
        if (zzZ()) {
            if ((Build.VERSION.SDK_INT < 29 || !p.a(this.zzu) || !this.zzR) && this.zzj.zzg(zzM())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzz() {
        if (zzZ() && (!this.zzP || zzy())) {
            return false;
        }
        return true;
    }
}
