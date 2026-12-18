package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.material.transition.platform.MaterialSharedAxis;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RequiresApi(31)
public final class zzpd implements zzmr, zzpe {
    private boolean zzA;
    private final Context zza;
    private final zzpf zzc;
    private final PlaybackSession zzd;

    @Nullable
    private String zzj;

    @Nullable
    private PlaybackMetrics.Builder zzk;
    private int zzl;

    @Nullable
    private zzba zzo;

    @Nullable
    private zzpc zzp;

    @Nullable
    private zzpc zzq;

    @Nullable
    private zzpc zzr;

    @Nullable
    private zzz zzs;

    @Nullable
    private zzz zzt;

    @Nullable
    private zzz zzu;
    private boolean zzv;
    private boolean zzw;
    private int zzx;
    private int zzy;
    private int zzz;
    private final Executor zzb = zzde.zza();
    private final zzbk zzf = new zzbk();
    private final zzbj zzg = new zzbj();
    private final HashMap zzi = new HashMap();
    private final HashMap zzh = new HashMap();
    private final long zze = SystemClock.elapsedRealtime();
    private int zzm = 0;
    private int zzn = 0;

    public final /* synthetic */ void zze(zzmp zzmpVar, zzz zzzVar, zzie zzieVar) {
    }

    public final /* synthetic */ void zzh(zzmp zzmpVar, int i, long j) {
    }

    public final void zzj(zzmp zzmpVar, zzuy zzuyVar, zzvd zzvdVar, IOException iOException, boolean z) {
    }

    public final /* synthetic */ void zzk(zzmp zzmpVar, int i) {
    }

    public final void zzl(zzmp zzmpVar, zzba zzbaVar) {
        this.zzo = zzbaVar;
    }

    public final void zzm(zzmp zzmpVar, zzbf zzbfVar, zzbf zzbfVar2, int i) {
        if (i == 1) {
            this.zzv = true;
            i = 1;
        }
        this.zzl = i;
    }

    public final /* synthetic */ void zzn(zzmp zzmpVar, Object obj, long j) {
    }

    public final /* synthetic */ void zzp(zzmp zzmpVar, zzz zzzVar, zzie zzieVar) {
    }

    private final void zzA(zzbl zzblVar, @Nullable zzvh zzvhVar) {
        int iZza;
        PlaybackMetrics.Builder builder = this.zzk;
        if (zzvhVar == null || (iZza = zzblVar.zza(zzvhVar.zza)) == -1) {
            return;
        }
        zzbj zzbjVar = this.zzg;
        int i = 0;
        zzblVar.zzd(iZza, zzbjVar, false);
        zzbk zzbkVar = this.zzf;
        zzblVar.zze(zzbjVar.zzc, zzbkVar, 0L);
        zzak zzakVar = zzbkVar.zzd.zzb;
        if (zzakVar != null) {
            int iZzo = zzex.zzo(zzakVar.zza);
            if (iZzo == 0) {
                i = 3;
            } else if (iZzo != 1) {
                i = iZzo != 2 ? 1 : 4;
            } else {
                i = 5;
            }
        }
        builder.setStreamType(i);
        long j = zzbkVar.zzm;
        if (j != -9223372036854775807L && !zzbkVar.zzk && !zzbkVar.zzi && !zzbkVar.zzb()) {
            builder.setMediaDurationMillis(zzex.zzv(j));
        }
        builder.setPlaybackType(true != zzbkVar.zzb() ? 1 : 2);
        this.zzA = true;
    }

    private final void zzB(long j, @Nullable zzz zzzVar, int i) {
        if (Objects.equals(this.zzs, zzzVar)) {
            return;
        }
        int i2 = this.zzs == null ? 1 : 0;
        this.zzs = zzzVar;
        zzC(1, j, zzzVar, i2);
    }

    private final void zzC(int i, long j, @Nullable zzz zzzVar, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.zze);
        if (zzzVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? 1 : 2);
            String str = zzzVar.zzn;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = zzzVar.zzo;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = zzzVar.zzk;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = zzzVar.zzj;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = zzzVar.zzv;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = zzzVar.zzw;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = zzzVar.zzG;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = zzzVar.zzH;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = zzzVar.zzd;
            if (str4 != null) {
                String str5 = zzex.zza;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = zzzVar.zzz;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.zzA = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzox
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    private final boolean zzD(@Nullable zzpc zzpcVar) {
        if (zzpcVar != null) {
            return zzpcVar.zzc.equals(this.zzc.zze());
        }
        return false;
    }

    @Nullable
    public static zzpd zzb(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new zzpd(context, mediaMetricsManager.createPlaybackSession());
    }

    private final void zzx() {
        PlaybackMetrics.Builder builder = this.zzk;
        if (builder != null && this.zzA) {
            builder.setAudioUnderrunCount(this.zzz);
            this.zzk.setVideoFramesDropped(this.zzx);
            this.zzk.setVideoFramesPlayed(this.zzy);
            Long l = (Long) this.zzh.get(this.zzj);
            this.zzk.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.zzi.get(this.zzj);
            this.zzk.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.zzk.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.zzk.build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpa
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd.reportPlaybackMetrics(playbackMetricsBuild);
                }
            });
        }
        this.zzk = null;
        this.zzj = null;
        this.zzz = 0;
        this.zzx = 0;
        this.zzy = 0;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzA = false;
    }

    private final void zzy(long j, @Nullable zzz zzzVar, int i) {
        if (Objects.equals(this.zzt, zzzVar)) {
            return;
        }
        int i2 = this.zzt == null ? 1 : 0;
        this.zzt = zzzVar;
        zzC(0, j, zzzVar, i2);
    }

    private final void zzz(long j, @Nullable zzz zzzVar, int i) {
        if (Objects.equals(this.zzu, zzzVar)) {
            return;
        }
        int i2 = this.zzu == null ? 1 : 0;
        this.zzu = zzzVar;
        zzC(2, j, zzzVar, i2);
    }

    public final LogSessionId zza() {
        return this.zzd.getSessionId();
    }

    public final void zzf(zzmp zzmpVar, int i, long j, long j2) {
        zzvh zzvhVar = zzmpVar.zzd;
        if (zzvhVar != null) {
            String strZzf = this.zzc.zzf(zzmpVar.zzb, zzvhVar);
            HashMap map = this.zzi;
            Long l = (Long) map.get(strZzf);
            HashMap map2 = this.zzh;
            Long l2 = (Long) map2.get(strZzf);
            map.put(strZzf, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strZzf, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    public final void zzg(zzmp zzmpVar, zzvd zzvdVar) {
        zzvh zzvhVar = zzmpVar.zzd;
        if (zzvhVar == null) {
            return;
        }
        zzz zzzVar = zzvdVar.zzb;
        zzzVar.getClass();
        zzpc zzpcVar = new zzpc(zzzVar, 0, this.zzc.zzf(zzmpVar.zzb, zzvhVar));
        int i = zzvdVar.zza;
        if (i != 0) {
            if (i == 1) {
                this.zzq = zzpcVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.zzr = zzpcVar;
                return;
            }
        }
        this.zzp = zzpcVar;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:171:0x028b */
    /* JADX WARN: Code duplicated, block: B:173:0x0290 */
    /* JADX WARN: Code duplicated, block: B:175:0x0295 */
    public final void zzi(zzbh zzbhVar, zzmq zzmqVar) {
        int i;
        int i2;
        int errorCode;
        int i3;
        zzs zzsVar;
        int i4;
        int i5;
        if (zzmqVar.zzb() == 0) {
            return;
        }
        for (int i6 = 0; i6 < zzmqVar.zzb(); i6++) {
            int iZza = zzmqVar.zza(i6);
            zzmp zzmpVarZzc = zzmqVar.zzc(iZza);
            if (iZza == 0) {
                this.zzc.zzk(zzmpVarZzc);
            } else if (iZza == 11) {
                this.zzc.zzj(zzmpVarZzc, this.zzl);
            } else {
                this.zzc.zzi(zzmpVarZzc);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zzmqVar.zzd(0)) {
            zzmp zzmpVarZzc2 = zzmqVar.zzc(0);
            if (this.zzk != null) {
                zzA(zzmpVarZzc2.zzb, zzmpVarZzc2.zzd);
            }
        }
        if (zzmqVar.zzd(2) && this.zzk != null) {
            zzfyf zzfyfVarZza = zzbhVar.zzp().zza();
            int size = zzfyfVarZza.size();
            int i7 = 0;
            loop1: while (true) {
                if (i7 >= size) {
                    zzsVar = null;
                    break;
                }
                zzbs zzbsVar = (zzbs) zzfyfVarZza.get(i7);
                int i8 = 0;
                while (true) {
                    i5 = i7 + 1;
                    if (i8 < zzbsVar.zza) {
                        if (zzbsVar.zzd(i8) && (zzsVar = zzbsVar.zzb(i8).zzs) != null) {
                            break loop1;
                        } else {
                            i8++;
                        }
                    }
                }
                i7 = i5;
            }
            if (zzsVar != null) {
                PlaybackMetrics.Builder builder = this.zzk;
                String str = zzex.zza;
                int i9 = 0;
                while (true) {
                    if (i9 >= zzsVar.zzb) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = zzsVar.zza(i9).zza;
                    if (uuid.equals(zzh.zzd)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(zzh.zze)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(zzh.zzc)) {
                            i4 = 6;
                            break;
                        }
                        i9++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (zzmqVar.zzd(1011)) {
            this.zzz++;
        }
        zzba zzbaVar = this.zzo;
        if (zzbaVar != null) {
            Context context = this.zza;
            int i10 = zzbaVar.zza;
            int iZzw = 31;
            if (i10 == 1001) {
                iZzw = 20;
            } else {
                zzin zzinVar = (zzin) zzbaVar;
                boolean z = zzinVar.zzc == 1;
                int i11 = zzinVar.zzg;
                Throwable cause = zzbaVar.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof zzhc) {
                        errorCode = ((zzhc) cause).zzc;
                        i3 = 5;
                    } else if ((cause instanceof zzhb) || (cause instanceof zzaz)) {
                        errorCode = 0;
                        i3 = 11;
                    } else {
                        boolean z2 = cause instanceof zzha;
                        if (z2 || (cause instanceof zzhk)) {
                            if (zzel.zzb(context).zza() == 1) {
                                errorCode = 0;
                                i3 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    errorCode = 0;
                                    i3 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    errorCode = 0;
                                    i3 = 7;
                                } else if (z2 && ((zzha) cause).zzb == 1) {
                                    errorCode = 0;
                                    i3 = 4;
                                } else {
                                    errorCode = 0;
                                    i3 = 8;
                                }
                            }
                        } else if (i10 == 1002) {
                            iZzw = 21;
                        } else if (cause instanceof zzsa) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = zzex.zzm(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iZzw = zzw(errorCode);
                            } else if (cause3 instanceof MediaDrmResetException) {
                                iZzw = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                iZzw = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                iZzw = 29;
                            } else if (cause3 instanceof zzsk) {
                                errorCode = 0;
                                i3 = 23;
                            } else {
                                iZzw = cause3 instanceof zzrz ? 28 : 30;
                            }
                            i3 = iZzw;
                        } else if ((cause instanceof zzgx) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                iZzw = 32;
                            }
                        } else {
                            errorCode = 0;
                            i3 = 9;
                        }
                    }
                } else if (z && (i11 == 0 || i11 == 1)) {
                    errorCode = 0;
                    i3 = 35;
                } else if (z && i11 == 3) {
                    iZzw = 15;
                } else if (z && i11 == 2) {
                    errorCode = 0;
                    i3 = 23;
                } else if (cause instanceof zztl) {
                    errorCode = zzex.zzm(((zztl) cause).zzd);
                    i3 = 13;
                } else {
                    if (cause instanceof zzth) {
                        errorCode = ((zzth) cause).zza;
                    } else if (cause instanceof OutOfMemoryError) {
                        errorCode = 0;
                    } else {
                        if (cause instanceof zzqk) {
                            errorCode = ((zzqk) cause).zza;
                            iZzw = 17;
                        } else if (cause instanceof zzqn) {
                            errorCode = ((zzqn) cause).zza;
                            iZzw = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iZzw = zzw(errorCode);
                        } else {
                            iZzw = 22;
                        }
                        i3 = iZzw;
                    }
                    i3 = 14;
                }
                final PlaybackErrorEvent playbackErrorEventBuild = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).setErrorCode(i3).setSubErrorCode(errorCode).setException(zzbaVar).build();
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzoz
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzd.reportPlaybackErrorEvent(playbackErrorEventBuild);
                    }
                });
                this.zzA = true;
                this.zzo = null;
            }
            errorCode = 0;
            i3 = iZzw;
            final PlaybackErrorEvent playbackErrorEventBuild2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).setErrorCode(i3).setSubErrorCode(errorCode).setException(zzbaVar).build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzoz
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd.reportPlaybackErrorEvent(playbackErrorEventBuild2);
                }
            });
            this.zzA = true;
            this.zzo = null;
        }
        if (zzmqVar.zzd(2)) {
            zzbt zzbtVarZzp = zzbhVar.zzp();
            boolean zZzb = zzbtVarZzp.zzb(2);
            boolean zZzb2 = zzbtVarZzp.zzb(1);
            boolean zZzb3 = zzbtVarZzp.zzb(3);
            if (zZzb || zZzb2) {
                if (!zZzb) {
                    zzB(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzy(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzz(jElapsedRealtime, null, 0);
                }
            } else if (zZzb3) {
                zZzb3 = true;
                if (!zZzb) {
                    zzB(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzy(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzz(jElapsedRealtime, null, 0);
                }
            }
        }
        if (zzD(this.zzp)) {
            zzz zzzVar = this.zzp.zza;
            if (zzzVar.zzw != -1) {
                zzB(jElapsedRealtime, zzzVar, 0);
                this.zzp = null;
            }
        }
        if (zzD(this.zzq)) {
            zzy(jElapsedRealtime, this.zzq.zza, 0);
            this.zzq = null;
        }
        if (zzD(this.zzr)) {
            zzz(jElapsedRealtime, this.zzr.zza, 0);
            this.zzr = null;
        }
        switch (zzel.zzb(this.zza).zza()) {
            case MaterialSharedAxis.X /* 0 */:
                i = 0;
                break;
            case 1:
                i = 9;
                break;
            case MaterialSharedAxis.Z /* 2 */:
                i = 2;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
            case 8:
            default:
                i = 1;
                break;
            case 7:
                i = 3;
                break;
            case 9:
                i = 8;
                break;
            case com.google.protobuf.a.DEFAULT_CAPACITY /* 10 */:
                i = 7;
                break;
        }
        if (i != this.zzn) {
            this.zzn = i;
            final NetworkEvent networkEventBuild = new NetworkEvent.Builder().setNetworkType(i).setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzoy
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd.reportNetworkEvent(networkEventBuild);
                }
            });
        }
        if (zzbhVar.zzg() != 2) {
            this.zzv = false;
        }
        if (((zzmk) zzbhVar).zzD() == null) {
            this.zzw = false;
        } else if (zzmqVar.zzd(10)) {
            this.zzw = true;
        }
        int iZzg = zzbhVar.zzg();
        if (this.zzv) {
            i2 = 5;
        } else if (this.zzw) {
            i2 = 13;
        } else {
            i2 = 4;
            if (iZzg == 4) {
                i2 = 11;
            } else if (iZzg == 2) {
                int i12 = this.zzm;
                if (i12 == 0 || i12 == 2 || i12 == 12) {
                    i2 = 2;
                } else if (zzbhVar.zzv()) {
                    i2 = zzbhVar.zzh() != 0 ? 10 : 6;
                } else {
                    i2 = 7;
                }
            } else if (iZzg != 3) {
                i2 = (iZzg != 1 || this.zzm == 0) ? this.zzm : 12;
            } else if (zzbhVar.zzv()) {
                i2 = zzbhVar.zzh() != 0 ? 9 : 3;
            }
        }
        if (this.zzm != i2) {
            this.zzm = i2;
            this.zzA = true;
            final PlaybackStateEvent playbackStateEventBuild = new PlaybackStateEvent.Builder().setState(this.zzm).setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpb
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
        if (zzmqVar.zzd(1028)) {
            this.zzc.zzg(zzmqVar.zzc(1028));
        }
    }

    public final void zzo(zzmp zzmpVar, zzid zzidVar) {
        this.zzx += zzidVar.zzg;
        this.zzy += zzidVar.zze;
    }

    public final void zzq(zzmp zzmpVar, zzcd zzcdVar) {
        zzpc zzpcVar = this.zzp;
        if (zzpcVar != null) {
            zzz zzzVar = zzpcVar.zza;
            if (zzzVar.zzw == -1) {
                zzx zzxVarZzb = zzzVar.zzb();
                zzxVarZzb.zzam(zzcdVar.zzb);
                zzxVarZzb.zzQ(zzcdVar.zzc);
                this.zzp = new zzpc(zzxVarZzb.zzan(), 0, zzpcVar.zzc);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpe
    public final void zzu(zzmp zzmpVar, String str) {
        zzvh zzvhVar = zzmpVar.zzd;
        if (zzvhVar == null || !zzvhVar.zzb()) {
            zzx();
            this.zzj = str;
            this.zzk = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.8.0-alpha01");
            zzA(zzmpVar.zzb, zzvhVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpe
    public final void zzv(zzmp zzmpVar, String str, boolean z) {
        zzvh zzvhVar = zzmpVar.zzd;
        if ((zzvhVar == null || !zzvhVar.zzb()) && str.equals(this.zzj)) {
            zzx();
        }
        this.zzh.remove(str);
        this.zzi.remove(str);
    }

    private zzpd(Context context, PlaybackSession playbackSession) {
        this.zza = context.getApplicationContext();
        this.zzd = playbackSession;
        zzow zzowVar = new zzow(zzow.zza);
        this.zzc = zzowVar;
        zzowVar.zzh(this);
    }

    @SuppressLint({"SwitchIntDef"})
    private static int zzw(int i) {
        switch (zzex.zzl(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }
}
