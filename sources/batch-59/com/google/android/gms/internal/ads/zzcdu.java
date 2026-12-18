package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcdu extends zzcdl implements zzcbp {
    public static final /* synthetic */ int zzd = 0;
    private zzcbq zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcdd zzi;
    private long zzj;
    private long zzk;

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzD(int i, int i2) {
    }

    public final zzcbq zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzL(null);
        zzcbq zzcbqVar = this.zze;
        this.zze = null;
        return zzcbqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzf() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzg(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzm(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final boolean zzt(String str) {
        return zzu(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.zzcdl, com.google.android.gms.internal.ads.zzcdu] */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.google.android.gms.internal.ads.zzcdu] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.zzcdu] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.google.android.gms.internal.ads.zzcdl, com.google.android.gms.internal.ads.zzcdu] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static /* synthetic */ void zzb(zzcdu zzcduVar) throws Throwable {
        Exception e;
        ?? r5;
        ?? BooleanValue;
        ?? r2;
        Throwable th;
        ?? r3;
        String str;
        long j;
        String strZzc = zzc(zzcduVar.zzf);
        Object obj = "error";
        try {
            zzbct zzbctVar = zzbdc.zzN;
            zzbda zzbdaVarZzc = com.google.android.gms.ads.internal.client.zzbd.zzc();
            long jLongValue = ((Long) zzbdaVarZzc.zzb(zzbctVar)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzt)).intValue();
            BooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue();
            try {
                synchronized (zzcduVar) {
                    try {
                        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
                        long j2 = zzcduVar.zzj;
                        if (jCurrentTimeMillis - j2 <= jLongValue) {
                            try {
                                if (zzcduVar.zzg) {
                                    throw new IOException("Abort requested before buffering finished. ");
                                }
                                if (!zzcduVar.zzh) {
                                    if (!zzcduVar.zze.zzV()) {
                                        throw new IOException("ExoPlayer was released during preloading.");
                                    }
                                    long jZzz = zzcduVar.zze.zzz();
                                    if (jZzz > 0) {
                                        long jZzv = zzcduVar.zze.zzv();
                                        try {
                                            if (jZzv != zzcduVar.zzk) {
                                                try {
                                                    str = strZzc;
                                                    try {
                                                        zzcduVar.zzo(zzcduVar.zzf, strZzc, jZzv, jZzz, jZzv > 0, BooleanValue != 0 ? zzcduVar.zze.zzA() : -1L, BooleanValue != 0 ? zzcduVar.zze.zzx() : -1L, BooleanValue != 0 ? zzcduVar.zze.zzB() : -1L, zzcbq.zzs(), zzcbq.zzu());
                                                        zzcdu zzcduVar2 = zzcduVar;
                                                        j = jZzv;
                                                        zzcduVar2.zzk = j;
                                                        BooleanValue = zzcduVar2;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        BooleanValue = zzcduVar;
                                                        r5 = str;
                                                        try {
                                                            throw th;
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            ?? r1 = obj;
                                                            String str2 = "Failed to preload url " + ((zzcdu) BooleanValue).zzf + " Exception: " + e.getMessage();
                                                            int i = com.google.android.gms.ads.internal.util.zze.zza;
                                                            com.google.android.gms.ads.internal.util.client.zzo.zzj(str2);
                                                            com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                                            zzcduVar.release();
                                                            BooleanValue.zzg(((zzcdu) BooleanValue).zzf, r5, r1, zzd(r1, e));
                                                            r2 = BooleanValue;
                                                            com.google.android.gms.ads.internal.zzv.zzA().zzc(((zzcdu) r2).zzi);
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    BooleanValue = zzcduVar;
                                                    r5 = strZzc;
                                                    try {
                                                        throw th;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        ?? r4 = obj;
                                                        String str3 = "Failed to preload url " + ((zzcdu) BooleanValue).zzf + " Exception: " + e.getMessage();
                                                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                                                        com.google.android.gms.ads.internal.util.client.zzo.zzj(str3);
                                                        com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                                        zzcduVar.release();
                                                        BooleanValue.zzg(((zzcdu) BooleanValue).zzf, r5, r4, zzd(r4, e));
                                                        r2 = BooleanValue;
                                                        com.google.android.gms.ads.internal.zzv.zzA().zzc(((zzcdu) r2).zzi);
                                                    }
                                                }
                                            } else {
                                                j = jZzv;
                                                str = strZzc;
                                                BooleanValue = zzcduVar;
                                            }
                                            if (j >= jZzz) {
                                                BooleanValue.zzj(((zzcdu) BooleanValue).zzf, str, jZzz);
                                                r2 = BooleanValue;
                                            } else {
                                                long jZzw = ((zzcdu) BooleanValue).zze.zzw();
                                                r3 = BooleanValue;
                                                if (jZzw >= jIntValue) {
                                                    r3 = BooleanValue;
                                                    if (j > 0) {
                                                        r2 = BooleanValue;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } else {
                                        r3 = zzcduVar;
                                    }
                                    r3.zzx(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzO)).longValue());
                                    return;
                                }
                                r2 = zzcduVar;
                                com.google.android.gms.ads.internal.zzv.zzA().zzc(((zzcdu) r2).zzi);
                            } catch (Throwable th5) {
                                th = th5;
                                obj = zzbdaVarZzc;
                                r5 = j2;
                            }
                        } else {
                            r5 = strZzc;
                            BooleanValue = zzcduVar;
                            try {
                                throw new IOException("Timeout reached. Limit: " + jLongValue + " ms");
                            } catch (Throwable th6) {
                                th = th6;
                                obj = "downloadTimeout";
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        r5 = strZzc;
                        BooleanValue = zzcduVar;
                    }
                    try {
                        throw th;
                    } catch (Exception e4) {
                        e = e4;
                        ?? r6 = obj;
                        String str4 = "Failed to preload url " + ((zzcdu) BooleanValue).zzf + " Exception: " + e.getMessage();
                        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj(str4);
                        com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                        zzcduVar.release();
                        BooleanValue.zzg(((zzcdu) BooleanValue).zzf, r5, r6, zzd(r6, e));
                        r2 = BooleanValue;
                        com.google.android.gms.ads.internal.zzv.zzA().zzc(((zzcdu) r2).zzi);
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Exception e5) {
            e = e5;
            r5 = strZzc;
            BooleanValue = zzcduVar;
        }
    }

    private final void zzx(long j) {
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdt
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                zzcdu.zzb(this.zza);
            }
        }, j);
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void release() {
        zzcbq zzcbqVar = this.zze;
        if (zzcbqVar != null) {
            zzcbqVar.zzL(null);
            this.zze.zzH();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzi(final boolean z, final long j) {
        final zzcbz zzcbzVar = (zzcbz) this.zzc.get();
        if (zzcbzVar != null) {
            zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcds
                @Override // java.lang.Runnable
                public final void run() {
                    zzcbzVar.zzv(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzk(String str, Exception exc) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk("Precache error", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzl(String str, Exception exc) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk("Precache exception", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzp(int i) {
        this.zze.zzJ(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzq(int i) {
        this.zze.zzK(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzr(int i) {
        this.zze.zzM(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzs(int i) {
        this.zze.zzN(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.zzcbz] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzcdl, com.google.android.gms.internal.ads.zzcdu] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.gms.internal.ads.zzcdu] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [long] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcdl] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.google.android.gms.internal.ads.zzcdl
    public final boolean zzu(String str, String[] strArr) throws Throwable {
        Exception e;
        ?? r6;
        String str2;
        ?? r5;
        Throwable th;
        ?? r38;
        String str3;
        ?? r1;
        ?? r15 = this;
        ?? r13 = str;
        r15.zzf = r13;
        ?? r17 = "error";
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            r15.zze.zzF(uriArr, r15.zzb);
            ?? r0 = (zzcbz) r15.zzc.get();
            if (r0 != 0) {
                r0.zzt(strZzc, r15);
            }
            Clock clockZzD = com.google.android.gms.ads.internal.zzv.zzD();
            long jCurrentTimeMillis = clockZzD.currentTimeMillis();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzO)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzN)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzt)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue();
            ?? r2 = -1;
            r6 = jIntValue;
            r13 = r13;
            r15 = r15;
            while (true) {
                try {
                    synchronized (this) {
                        try {
                            try {
                                if (clockZzD.currentTimeMillis() - jCurrentTimeMillis > jLongValue2) {
                                    throw new IOException("Timeout reached. Limit: " + jLongValue2 + " ms");
                                }
                                if (r15.zzg) {
                                    throw new IOException("Abort requested before buffering finished. ");
                                }
                                if (!r15.zzh) {
                                    if (!r15.zze.zzV()) {
                                        throw new IOException("ExoPlayer was released during preloading.");
                                    }
                                    long jZzz = r15.zze.zzz();
                                    if (jZzz > 0) {
                                        long jZzv = r15.zze.zzv();
                                        if (jZzv != r2) {
                                            try {
                                                str3 = strZzc;
                                                try {
                                                    zzo(str, strZzc, jZzv, jZzz, jZzv > 0, zBooleanValue ? r15.zze.zzA() : -1L, zBooleanValue ? r15.zze.zzx() : -1L, zBooleanValue ? r15.zze.zzB() : -1L, zzcbq.zzs(), zzcbq.zzu());
                                                    r1 = jZzv;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r5 = this;
                                                    r6 = str;
                                                    str2 = str3;
                                                    try {
                                                        throw th;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        ?? r3 = r17;
                                                        String str4 = "Failed to preload url " + r6 + " Exception: " + e.getMessage();
                                                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                                                        com.google.android.gms.ads.internal.util.client.zzo.zzj(str4);
                                                        com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                                        release();
                                                        r5.zzg(r6, str2, r3, zzd(r3, e));
                                                        return false;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r5 = this;
                                                r6 = str;
                                                str2 = strZzc;
                                            }
                                        } else {
                                            str3 = strZzc;
                                            r1 = r2;
                                        }
                                        if (jZzv >= jZzz) {
                                            zzj(str, str3, jZzz);
                                        } else {
                                            zzcdu zzcduVar = this;
                                            r6 = str;
                                            str2 = str3;
                                            if (zzcduVar.zze.zzw() < r6 || jZzv <= 0) {
                                                r2 = r1;
                                                r5 = zzcduVar;
                                                r38 = r6;
                                            }
                                        }
                                    } else {
                                        r38 = r6;
                                        jLongValue2 = jLongValue2;
                                        r6 = r13;
                                        str2 = strZzc;
                                        r5 = r15;
                                        r2 = r2;
                                    }
                                    try {
                                        r5.wait(jLongValue);
                                    } catch (InterruptedException unused) {
                                        throw new IOException("Wait interrupted.");
                                    }
                                }
                                return true;
                            } catch (Throwable th4) {
                                th = th4;
                                r17 = r2;
                                try {
                                    throw th;
                                } catch (Exception e3) {
                                    e = e3;
                                    ?? r4 = r17;
                                    String str5 = "Failed to preload url " + r6 + " Exception: " + e.getMessage();
                                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                                    com.google.android.gms.ads.internal.util.client.zzo.zzj(str5);
                                    com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                    release();
                                    r5.zzg(r6, str2, r4, zzd(r4, e));
                                    return false;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r6 = r13;
                            str2 = strZzc;
                            r5 = r15;
                        }
                    }
                    return true;
                    jLongValue = jLongValue;
                    r15 = r5;
                    r13 = r6;
                    strZzc = str2;
                    r6 = r38;
                    jLongValue2 = jLongValue2;
                    r2 = r2;
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        } catch (Exception e4) {
            e = e4;
            r6 = r13;
            str2 = strZzc;
            r5 = r15;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzv() {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final boolean zzw(String str, String[] strArr, zzcdd zzcddVar) {
        this.zzf = str;
        this.zzi = zzcddVar;
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.zze.zzF(uriArr, this.zzb);
            zzcbz zzcbzVar = (zzcbz) this.zzc.get();
            if (zzcbzVar != null) {
                zzcbzVar.zzt(strZzc, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            this.zzk = -1L;
            zzx(0L);
            return true;
        } catch (Exception e) {
            String str2 = "Failed to preload url " + str + " Exception: " + e.getMessage();
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(str2);
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
            release();
            zzg(str, strZzc, "error", zzd("error", e));
            return false;
        }
    }

    public zzcdu(zzcbz zzcbzVar, zzcby zzcbyVar) {
        super(zzcbzVar);
        zzcem zzcemVar = new zzcem(zzcbzVar.getContext(), zzcbyVar, (zzcbz) this.zzc.get(), null);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("ExoPlayerAdapter initialized.");
        this.zze = zzcemVar;
        zzcemVar.zzL(this);
    }

    public static final String zzc(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzk(str)));
    }

    private static String zzd(String str, Exception exc) {
        return str + "/" + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }
}
