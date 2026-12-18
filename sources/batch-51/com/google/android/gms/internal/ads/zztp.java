package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zztp extends zzic {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    @Nullable
    private zzti zzA;
    private int zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private int zzJ;
    private int zzK;

    @Nullable
    private ByteBuffer zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private int zzS;
    private int zzT;
    private int zzU;
    private boolean zzV;
    private boolean zzW;
    private boolean zzX;
    private long zzY;
    private long zzZ;
    public zzid zza;
    private boolean zzaa;
    private boolean zzab;
    private boolean zzac;
    private zztn zzad;
    private long zzae;
    private boolean zzaf;
    private boolean zzag;
    private boolean zzah;
    private long zzai;
    private long zzaj;

    @Nullable
    private zzsi zzak;

    @Nullable
    private zzsi zzal;
    private final zztd zzc;
    private final zztr zzd;
    private final float zze;
    private final zzhs zzf;
    private final zzhs zzg;
    private final zzhs zzh;
    private final zzsw zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzrv zzl;

    @Nullable
    private zzz zzm;
    private zzz zzn;
    private zzlz zzo;

    @Nullable
    private MediaCrypto zzp;
    private long zzq;
    private float zzr;
    private float zzs;

    @Nullable
    private zztf zzt;

    @Nullable
    private zzz zzu;

    @Nullable
    private MediaFormat zzv;
    private boolean zzw;
    private float zzx;

    @Nullable
    private ArrayDeque zzy;

    @Nullable
    private zztl zzz;

    private final void zzaW(zztn zztnVar) {
        this.zzad = zztnVar;
        if (zztnVar.zzd != -9223372036854775807L) {
            this.zzaf = true;
        }
    }

    private final void zzad() {
        this.zzQ = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzP = false;
        this.zzO = false;
        this.zzl.zzb();
    }

    private final void zzaj() {
        this.zzJ = -1;
        this.zzg.zzc = null;
    }

    private final void zzap() {
        this.zzK = -1;
        this.zzL = null;
    }

    private final boolean zzba() {
        return this.zzK >= 0;
    }

    public void zzC() {
        try {
            zzad();
            zzaI();
        } finally {
            this.zzal = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r7 >= r5) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzF(com.google.android.gms.internal.ads.zzz[] r13, long r14, long r16, com.google.android.gms.internal.ads.zzvh r18) throws com.google.android.gms.internal.ads.zzin {
        /*
            r12 = this;
            r0 = r12
            com.google.android.gms.internal.ads.zztn r1 = r0.zzad
            long r1 = r1.zzd
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            com.google.android.gms.internal.ads.zztn r1 = new com.google.android.gms.internal.ads.zztn
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzaW(r1)
            boolean r1 = r0.zzag
            if (r1 == 0) goto L5b
            r12.zzaq()
            return
        L27:
            java.util.ArrayDeque r1 = r0.zzk
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L5c
            long r5 = r0.zzY
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L3f
            long r7 = r0.zzae
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L5c
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L5c
        L3f:
            com.google.android.gms.internal.ads.zztn r1 = new com.google.android.gms.internal.ads.zztn
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzaW(r1)
            com.google.android.gms.internal.ads.zztn r1 = r0.zzad
            long r1 = r1.zzd
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L5b
            r12.zzaq()
        L5b:
            return
        L5c:
            com.google.android.gms.internal.ads.zztn r9 = new com.google.android.gms.internal.ads.zztn
            long r3 = r0.zzY
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zzF(com.google.android.gms.internal.ads.zzz[], long, long, com.google.android.gms.internal.ads.zzvh):void");
    }

    /*  JADX ERROR: Type inference failed
        ny4cht.kjvsq2: Type inference error: updates count limit reached with updateSeq = 16171. Try increasing type updates limit count.
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:26)
        */
    public void zzV(long r29, long r31) throws com.google.android.gms.internal.ads.zzin {
        /*
            Method dump skipped, instruction units count: 1617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zzV(long, long):void");
    }

    public boolean zzW() {
        return this.zzab;
    }

    public float zzZ(float f, zzz zzzVar, zzz[] zzzVarArr) {
        throw null;
    }

    @Nullable
    public final zzlz zzaA() {
        return this.zzo;
    }

    @Nullable
    public final zztf zzaB() {
        return this.zzt;
    }

    @Nullable
    public final zzti zzaD() {
        return this.zzA;
    }

    public final void zzaE() {
        this.zzag = true;
    }

    public void zzaH(zzhs zzhsVar) throws zzin {
    }

    public final void zzaI() {
        try {
            zztf zztfVar = this.zzt;
            if (zztfVar != null) {
                zztfVar.zzm();
                this.zza.zzb++;
                zzti zztiVar = this.zzA;
                zztiVar.getClass();
                zzan(zztiVar.zza);
            }
        } finally {
            this.zzt = null;
            this.zzp = null;
            this.zzak = null;
            zzaK();
        }
    }

    public final boolean zzaM() {
        return this.zzah;
    }

    public final boolean zzaN() {
        return this.zzO;
    }

    public boolean zzaP(zzz zzzVar) throws zzin {
        return true;
    }

    public boolean zzaQ(zzhs zzhsVar) {
        return false;
    }

    public boolean zzaR() {
        return true;
    }

    public boolean zzaS(zzti zztiVar) {
        return true;
    }

    public abstract int zzaa(zztr zztrVar, zzz zzzVar) throws zztw;

    public zzie zzab(zzti zztiVar, zzz zzzVar, zzz zzzVar2) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc */
    @Nullable
    @CallSuper
    public zzie zzac(zzkv zzkvVar) throws zzin {
        int i;
        boolean z = true;
        this.zzac = true;
        zzz zzzVarZzan = zzkvVar.zza;
        zzzVarZzan.getClass();
        String str = zzzVarZzan.zzo;
        if (str == null) {
            throw zzcX(new IllegalArgumentException("Sample MIME type is null."), zzzVarZzan, false, 4005);
        }
        if ((str.equals("video/av01") || str.equals("video/x-vnd.on2.vp9")) && !zzzVarZzan.zzr.isEmpty()) {
            zzx zzxVarZzb = zzzVarZzan.zzb();
            zzxVarZzb.zzT(null);
            zzzVarZzan = zzxVarZzb.zzan();
        }
        zzz zzzVar = zzzVarZzan;
        zzsi zzsiVar = zzkvVar.zzb;
        this.zzal = zzsiVar;
        this.zzm = zzzVar;
        if (this.zzO) {
            this.zzQ = true;
            return null;
        }
        zztf zztfVar = this.zzt;
        if (zztfVar == null) {
            this.zzy = null;
            zzaF();
            return null;
        }
        zzti zztiVar = this.zzA;
        zztiVar.getClass();
        zzz zzzVar2 = this.zzu;
        zzzVar2.getClass();
        zzsi zzsiVar2 = this.zzak;
        if (zzsiVar2 != zzsiVar) {
            zzae();
            return new zzie(zztiVar.zza, zzzVar2, zzzVar, 0, 128);
        }
        boolean z2 = zzsiVar != zzsiVar2;
        zzie zzieVarZzab = zzab(zztiVar, zzzVar2, zzzVar);
        int i2 = zzieVarZzab.zzd;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (zzbe(zzzVar)) {
                        this.zzu = zzzVar;
                        if (z2 && !zzaY()) {
                            i = 2;
                        }
                    } else {
                        i = 16;
                    }
                } else if (zzbe(zzzVar)) {
                    this.zzR = true;
                    this.zzS = 1;
                    int i3 = this.zzB;
                    if (i3 != 2 && (i3 != 1 || zzzVar.zzv != zzzVar2.zzv || zzzVar.zzw != zzzVar2.zzw)) {
                        z = false;
                    }
                    this.zzE = z;
                    this.zzu = zzzVar;
                    if (z2 && !zzaY()) {
                        i = 2;
                    }
                } else {
                    i = 16;
                }
            } else if (zzbe(zzzVar)) {
                this.zzu = zzzVar;
                if (z2) {
                    if (!zzaY()) {
                        i = 2;
                    }
                } else if (this.zzV) {
                    this.zzT = 1;
                    if (this.zzD) {
                        this.zzU = 3;
                        i = 2;
                    } else {
                        this.zzU = 1;
                    }
                }
            } else {
                i = 16;
            }
            return (i2 != 0 || (this.zzt == zztfVar && this.zzU != 3)) ? zzieVarZzab : new zzie(zztiVar.zza, zzzVar2, zzzVar, 0, i);
        }
        zzae();
        i = 0;
        if (i2 != 0) {
        }
    }

    public abstract zztc zzag(zzti zztiVar, zzz zzzVar, @Nullable MediaCrypto mediaCrypto, float f);

    public abstract List zzah(zztr zztrVar, zzz zzzVar, boolean z) throws zztw;

    public void zzak(zzhs zzhsVar) throws zzin {
        throw null;
    }

    public void zzal(Exception exc) {
        throw null;
    }

    public void zzam(String str, zztc zztcVar, long j, long j2) {
        throw null;
    }

    public void zzan(String str) {
        throw null;
    }

    public void zzao(zzz zzzVar, @Nullable MediaFormat mediaFormat) throws zzin {
        throw null;
    }

    public void zzaq() {
    }

    public void zzar() throws zzin {
        throw null;
    }

    public abstract boolean zzas(long j, long j2, @Nullable zztf zztfVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzz zzzVar) throws zzin;

    public boolean zzat(zzz zzzVar) {
        return false;
    }

    public final float zzau() {
        return this.zzr;
    }

    public final long zzav() {
        return this.zzZ;
    }

    @Nullable
    public final MediaFormat zzay() {
        return this.zzv;
    }

    public final int zze() {
        return 8;
    }

    public void zzx() {
        this.zzm = null;
        zzaW(zztn.zza);
        this.zzk.clear();
        zzaZ();
    }

    public void zzy(boolean z, boolean z2) throws zzin {
        this.zza = new zzid();
    }

    public void zzz(long j, boolean z) throws zzin {
        this.zzaa = false;
        this.zzab = false;
        if (this.zzO) {
            this.zzi.zzb();
            this.zzh.zzb();
            this.zzP = false;
            this.zzl.zzb();
        } else {
            zzaL();
        }
        zzet zzetVar = this.zzad.zze;
        if (zzetVar.zza() > 0) {
            this.zzac = true;
        }
        zzetVar.zze();
        this.zzk.clear();
    }

    public static boolean zzaU(zzz zzzVar) {
        return zzzVar.zzN == 0;
    }

    @RequiresApi(23)
    private final void zzaX() throws zzin {
        zzsi zzsiVar = this.zzal;
        zzsiVar.getClass();
        this.zzak = zzsiVar;
        this.zzT = 0;
        this.zzU = 0;
    }

    @TargetApi(23)
    private final boolean zzaY() throws zzin {
        if (this.zzV) {
            this.zzT = 1;
            if (this.zzD) {
                this.zzU = 3;
                return false;
            }
            this.zzU = 2;
        } else {
            zzaX();
        }
        return true;
    }

    private final boolean zzaZ() {
        if (this.zzt == null) {
            return false;
        }
        if (zzaT()) {
            zzaI();
            return true;
        }
        if (zzaR()) {
            zzaf();
            return false;
        }
        long j = this.zzaj;
        if (j == -9223372036854775807L || zzf() > j || this.zzae >= j) {
            return false;
        }
        this.zzah = true;
        this.zzaj = -9223372036854775807L;
        return false;
    }

    private final void zzae() throws zzin {
        if (this.zzV) {
            this.zzT = 1;
            this.zzU = 3;
        } else {
            zzaI();
            zzaF();
        }
    }

    private final void zzaf() {
        try {
            zztf zztfVar = this.zzt;
            zzdd.zzb(zztfVar);
            zztfVar.zzj();
        } finally {
            zzaJ();
        }
    }

    @TargetApi(23)
    private final void zzai() throws zzin {
        int i = this.zzU;
        if (i == 1) {
            zzaf();
            return;
        }
        if (i == 2) {
            zzaf();
            zzaX();
        } else if (i != 3) {
            this.zzab = true;
            zzar();
        } else {
            zzaI();
            zzaF();
        }
    }

    private final boolean zzbb(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzz zzzVar = this.zzn;
        if (zzzVar == null || !Objects.equals(zzzVar.zzo, "audio/opus")) {
            return true;
        }
        return !zzaeo.zzf(j, j2);
    }

    private final boolean zzbd(long j) {
        return this.zzq == -9223372036854775807L || zzi().zzb() - j < this.zzq;
    }

    private final boolean zzbe(@Nullable zzz zzzVar) throws zzin {
        if (this.zzt != null && this.zzU != 3 && zzcU() != 0) {
            float f = this.zzs;
            zzzVar.getClass();
            float fZzZ = zzZ(f, zzzVar, zzT());
            float f2 = this.zzx;
            if (f2 != fZzZ) {
                if (fZzZ == -1.0f) {
                    zzae();
                    return false;
                }
                if (f2 != -1.0f || fZzZ > this.zze) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fZzZ);
                    zztf zztfVar = this.zzt;
                    zztfVar.getClass();
                    zztfVar.zzq(bundle);
                    this.zzx = fZzZ;
                }
            }
        }
        return true;
    }

    public void zzM(float f, float f2) throws zzin {
        this.zzr = f;
        this.zzs = f2;
        zzbe(this.zzu);
    }

    public boolean zzX() {
        if (this.zzm != null) {
            if (zzS() || zzba()) {
                return true;
            }
            if (this.zzI != -9223372036854775807L && zzi().zzb() < this.zzI) {
                return true;
            }
        }
        return false;
    }

    public final int zzY(zzz zzzVar) throws zzin {
        try {
            return zzaa(this.zzd, zzzVar);
        } catch (zztw e) {
            throw zzcX(e, zzzVar, false, 4002);
        }
    }

    public zzth zzaC(Throwable th, @Nullable zzti zztiVar) {
        return new zzth(th, zztiVar);
    }

    /* JADX WARN: Code duplicated, block: B:285:0x04b6 */
    /* JADX WARN: Code duplicated, block: B:297:0x04da */
    /* JADX WARN: Code duplicated, block: B:345:0x059c */
    /* JADX WARN: Code duplicated, block: B:346:0x059f */
    /* JADX WARN: Code duplicated, block: B:349:0x05ab */
    /* JADX WARN: Code duplicated, block: B:404:0x05b6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.google.android.gms.internal.ads.zzti] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.media.MediaCrypto, com.google.android.gms.internal.ads.zzto] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r18v29 */
    /* JADX WARN: Type inference failed for: r18v30 */
    /* JADX WARN: Type inference failed for: r18v31 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.google.android.gms.internal.ads.zztp] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [com.google.android.gms.internal.ads.zztp] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.google.android.gms.internal.ads.zztp] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void zzaF() throws zzin {
        zzz zzzVar;
        zztl e;
        Exception e2;
        ?? r8;
        ?? r18;
        zztl zztlVar;
        zzz zzzVar2;
        zztl zztlVar2;
        ?? r11;
        ?? r9;
        ?? r10;
        ?? r19;
        ?? r110;
        ?? r12;
        long j;
        zzti zztiVar;
        String str;
        int i;
        int i2;
        ?? r13;
        int i3;
        boolean z;
        zztp zztpVar = this;
        String str2 = "MediaCodecRenderer";
        if (zztpVar.zzt != null || zztpVar.zzO || (zzzVar = zztpVar.zzm) == null) {
            return;
        }
        ?? r14 = 1;
        if (zztpVar.zzaO(zzzVar)) {
            zzad();
            String str3 = zzzVar.zzo;
            if ("audio/mp4a-latm".equals(str3) || "audio/mpeg".equals(str3) || "audio/opus".equals(str3)) {
                zztpVar.zzi.zzo(32);
            } else {
                zztpVar.zzi.zzo(1);
            }
            zztpVar.zzO = true;
            return;
        }
        zzsi zzsiVar = zztpVar.zzal;
        zztpVar.zzak = zzsiVar;
        if (zzsiVar != null) {
            zzdd.zzf(true);
            zzsi zzsiVar2 = zztpVar.zzak;
            boolean z2 = zzsj.zza;
            zzsiVar2.zza();
        }
        try {
            zzz zzzVar3 = zztpVar.zzm;
            zzzVar3.getClass();
            ?? r15 = 0;
            if (zztpVar.zzy == null) {
                try {
                    List listZzah = zztpVar.zzah(zztpVar.zzd, zzzVar3, false);
                    listZzah.isEmpty();
                    zztpVar.zzy = new ArrayDeque();
                    if (!listZzah.isEmpty()) {
                        zztpVar.zzy.add((zzti) listZzah.get(0));
                    }
                    zztpVar.zzz = null;
                } catch (zztw e3) {
                    throw new zztl(zzzVar3, (Throwable) e3, false, -49998);
                }
            }
            try {
                if (zztpVar.zzy.isEmpty()) {
                    throw new zztl(zzzVar3, (Throwable) null, false, -49999);
                }
                ArrayDeque arrayDeque = zztpVar.zzy;
                arrayDeque.getClass();
                ?? r16 = zztpVar;
                ?? r17 = str2;
                ?? r111 = zzzVar;
                while (r16.zzt == null) {
                    zzti zztiVar2 = (zzti) arrayDeque.peekFirst();
                    zztiVar2.getClass();
                    r16.zzaP(zzzVar3);
                    if (!r16.zzaS(zztiVar2)) {
                        return;
                    }
                    try {
                        r16.zzA = zztiVar2;
                        zzz zzzVar4 = r16.zzm;
                        zzzVar4.getClass();
                        String str4 = zztiVar2.zza;
                        float fZzZ = r16.zzZ(r16.zzs, zzzVar4, zzT());
                        if (fZzZ <= r16.zze) {
                            fZzZ = -1.0f;
                        }
                        long jZzb = zzi().zzb();
                        zztc zztcVarZzag = r16.zzag(zztiVar2, zzzVar4, r15, fZzZ);
                        try {
                            if (Build.VERSION.SDK_INT >= 31) {
                                LogSessionId logSessionIdZza = zzo().zza();
                                if (!logSessionIdZza.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                                    zztcVarZzag.zzb.setString("log-session-id", logSessionIdZza.getStringId());
                                }
                            }
                            try {
                                Trace.beginSection("createCodec:" + str4);
                                zztf zztfVarZzd = r16.zzc.zzd(zztcVarZzag);
                                r16.zzt = zztfVarZzd;
                                zztfVarZzd.zzs(new zztm(r16, r15));
                                Trace.endSection();
                                long jZzb2 = zzi().zzb();
                                try {
                                    try {
                                        if (zztiVar2.zzf(zzzVar4)) {
                                            zztcVarZzag = zztcVarZzag;
                                            j = jZzb2;
                                            r18 = r111;
                                            zzzVar3 = zzzVar3;
                                            arrayDeque = arrayDeque;
                                            zztiVar = zztiVar2;
                                            r13 = r17;
                                        } else {
                                            try {
                                                Object[] objArr = new Object[2];
                                                try {
                                                    StringBuilder sb = new StringBuilder();
                                                    r19 = r111;
                                                    try {
                                                        sb.append("id=");
                                                        sb.append(zzzVar4.zza);
                                                        sb.append(", mimeType=");
                                                        sb.append(zzzVar4.zzo);
                                                        String str5 = zzzVar4.zzn;
                                                        try {
                                                            if (str5 != null) {
                                                                zzzVar3 = zzzVar3;
                                                                sb.append(", container=");
                                                                sb.append(str5);
                                                            } else {
                                                                zzzVar3 = zzzVar3;
                                                            }
                                                            try {
                                                                int i4 = zzzVar4.zzj;
                                                                if (i4 != -1) {
                                                                    sb.append(", bitrate=");
                                                                    sb.append(i4);
                                                                }
                                                                String str6 = zzzVar4.zzk;
                                                                if (str6 != null) {
                                                                    sb.append(", codecs=");
                                                                    sb.append(str6);
                                                                }
                                                                zzs zzsVar = zzzVar4.zzs;
                                                                try {
                                                                    if (zzsVar != null) {
                                                                        try {
                                                                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                            arrayDeque = arrayDeque;
                                                                            int i5 = 0;
                                                                            while (i5 < zzsVar.zzb) {
                                                                                UUID uuid = zzsVar.zza(i5).zza;
                                                                                zzs zzsVar2 = zzsVar;
                                                                                if (uuid.equals(zzh.zzb)) {
                                                                                    linkedHashSet.add("cenc");
                                                                                } else if (uuid.equals(zzh.zzc)) {
                                                                                    linkedHashSet.add("clearkey");
                                                                                } else if (uuid.equals(zzh.zze)) {
                                                                                    linkedHashSet.add("playready");
                                                                                } else if (uuid.equals(zzh.zzd)) {
                                                                                    linkedHashSet.add("widevine");
                                                                                } else if (uuid.equals(zzh.zza)) {
                                                                                    linkedHashSet.add("universal");
                                                                                } else {
                                                                                    linkedHashSet.add("unknown (" + uuid.toString() + ")");
                                                                                }
                                                                                i5++;
                                                                                zzsVar = zzsVar2;
                                                                                jZzb2 = jZzb2;
                                                                            }
                                                                            j = jZzb2;
                                                                            sb.append(", drm=[");
                                                                            zzfuw.zzb(sb, linkedHashSet, ",");
                                                                            sb.append(']');
                                                                        } catch (Exception e4) {
                                                                            e2 = e4;
                                                                            arrayDeque = arrayDeque;
                                                                            r14 = zztiVar2;
                                                                            r111 = r17;
                                                                            r16 = r16;
                                                                            r18 = r19;
                                                                            r17 = 1;
                                                                            zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                                                            arrayDeque.removeFirst();
                                                                            zzzVar2 = zzzVar3;
                                                                            zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                                                            r16.zzal(zztlVar);
                                                                            zztlVar2 = r16.zzz;
                                                                            if (zztlVar2 == null) {
                                                                                r16.zzz = zztlVar;
                                                                            } else {
                                                                                r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                                                            }
                                                                            if (arrayDeque.isEmpty()) {
                                                                                throw r16.zzz;
                                                                            }
                                                                            zzzVar3 = zzzVar2;
                                                                            r11 = r17;
                                                                            r9 = r111;
                                                                            r10 = r18;
                                                                            arrayDeque = arrayDeque;
                                                                            r15 = 0;
                                                                            r16 = r16;
                                                                            r17 = r9;
                                                                            r111 = r10;
                                                                            r14 = r11;
                                                                        }
                                                                    } else {
                                                                        j = jZzb2;
                                                                        arrayDeque = arrayDeque;
                                                                    }
                                                                    try {
                                                                        int i6 = zzzVar4.zzv;
                                                                        if (i6 != -1 && (i2 = zzzVar4.zzw) != -1) {
                                                                            sb.append(", res=");
                                                                            sb.append(i6);
                                                                            sb.append("x");
                                                                            sb.append(i2);
                                                                        }
                                                                        int i7 = zzzVar4.zzx;
                                                                        if (i7 != -1 && (i = zzzVar4.zzy) != -1) {
                                                                            sb.append(", decRes=");
                                                                            sb.append(i7);
                                                                            sb.append("x");
                                                                            sb.append(i);
                                                                        }
                                                                        float f = zzzVar4.zzB;
                                                                        double d = f;
                                                                        int i8 = zzgay.zza;
                                                                        ?? r112 = r17;
                                                                        zztiVar = zztiVar2;
                                                                        try {
                                                                            if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
                                                                                sb.append(", par=");
                                                                                try {
                                                                                    Object[] objArr2 = new Object[1];
                                                                                    objArr2[0] = Float.valueOf(f);
                                                                                    String str7 = zzex.zza;
                                                                                    sb.append(String.format(Locale.US, "%.3f", objArr2));
                                                                                } catch (Exception e5) {
                                                                                    e2 = e5;
                                                                                    r16 = this;
                                                                                    r17 = 1;
                                                                                    r111 = r112;
                                                                                    r18 = r19;
                                                                                }
                                                                            }
                                                                            zzk zzkVar = zzzVar4.zzE;
                                                                            if (zzkVar != null && (zzkVar.zze() || zzkVar.zzf())) {
                                                                                sb.append(", color=");
                                                                                sb.append(zzkVar.zzd());
                                                                            }
                                                                            float f2 = zzzVar4.zzz;
                                                                            if (f2 != -1.0f) {
                                                                                sb.append(", fps=");
                                                                                sb.append(f2);
                                                                            }
                                                                            int i9 = zzzVar4.zzF;
                                                                            if (i9 != -1) {
                                                                                sb.append(", maxSubLayers=");
                                                                                sb.append(i9);
                                                                            }
                                                                            int i10 = zzzVar4.zzG;
                                                                            if (i10 != -1) {
                                                                                sb.append(", channels=");
                                                                                sb.append(i10);
                                                                            }
                                                                            int i11 = zzzVar4.zzH;
                                                                            if (i11 != -1) {
                                                                                sb.append(", sample_rate=");
                                                                                sb.append(i11);
                                                                            }
                                                                            String str8 = zzzVar4.zzd;
                                                                            if (str8 != null) {
                                                                                sb.append(", language=");
                                                                                sb.append(str8);
                                                                            }
                                                                            List list = zzzVar4.zzc;
                                                                            if (!list.isEmpty()) {
                                                                                sb.append(", labels=[");
                                                                                zzfuw.zzb(sb, zzfyv.zzc(list, new zzw()), ",");
                                                                                sb.append("]");
                                                                            }
                                                                            int i12 = zzzVar4.zze;
                                                                            if (i12 != 0) {
                                                                                sb.append(", selectionFlags=[");
                                                                                String str9 = zzex.zza;
                                                                                ArrayList arrayList = new ArrayList();
                                                                                if ((i12 & 1) != 0) {
                                                                                    arrayList.add("default");
                                                                                }
                                                                                if ((i12 & 2) != 0) {
                                                                                    arrayList.add("forced");
                                                                                }
                                                                                zzfuw.zzb(sb, arrayList, ",");
                                                                                sb.append("]");
                                                                            }
                                                                            int i13 = zzzVar4.zzf;
                                                                            if (i13 != 0) {
                                                                                sb.append(", roleFlags=[");
                                                                                String str10 = zzex.zza;
                                                                                ArrayList arrayList2 = new ArrayList();
                                                                                if ((i13 & 1) != 0) {
                                                                                    arrayList2.add("main");
                                                                                }
                                                                                if ((i13 & 2) != 0) {
                                                                                    arrayList2.add("alt");
                                                                                }
                                                                                if ((i13 & 4) != 0) {
                                                                                    arrayList2.add("supplementary");
                                                                                }
                                                                                if ((i13 & 8) != 0) {
                                                                                    arrayList2.add("commentary");
                                                                                }
                                                                                if ((i13 & 16) != 0) {
                                                                                    arrayList2.add("dub");
                                                                                }
                                                                                if ((i13 & 32) != 0) {
                                                                                    arrayList2.add("emergency");
                                                                                }
                                                                                if ((i13 & 64) != 0) {
                                                                                    arrayList2.add("caption");
                                                                                }
                                                                                if ((i13 & 128) != 0) {
                                                                                    arrayList2.add("subtitle");
                                                                                }
                                                                                if ((i13 & 256) != 0) {
                                                                                    arrayList2.add("sign");
                                                                                }
                                                                                if ((i13 & 512) != 0) {
                                                                                    arrayList2.add("describes-video");
                                                                                }
                                                                                if ((i13 & 1024) != 0) {
                                                                                    arrayList2.add("describes-music");
                                                                                }
                                                                                if ((i13 & 2048) != 0) {
                                                                                    arrayList2.add("enhanced-intelligibility");
                                                                                }
                                                                                if ((i13 & 4096) != 0) {
                                                                                    arrayList2.add("transcribes-dialog");
                                                                                }
                                                                                if ((i13 & 8192) != 0) {
                                                                                    arrayList2.add("easy-read");
                                                                                }
                                                                                if ((i13 & 16384) != 0) {
                                                                                    arrayList2.add("trick-play");
                                                                                }
                                                                                if ((i13 & 32768) != 0) {
                                                                                    arrayList2.add("auxiliary");
                                                                                }
                                                                                zzfuw.zzb(sb, arrayList2, ",");
                                                                                sb.append("]");
                                                                            }
                                                                            try {
                                                                                if ((i13 & 32768) != 0) {
                                                                                    sb.append(", auxiliaryTrackType=");
                                                                                    int i14 = zzzVar4.zzg;
                                                                                    String str11 = zzex.zza;
                                                                                    if (i14 == 0) {
                                                                                        str = "undefined";
                                                                                    } else if (i14 == 1) {
                                                                                        str = "original";
                                                                                    } else if (i14 == 2) {
                                                                                        str = "depth-linear";
                                                                                    } else if (i14 != 3) {
                                                                                        if (i14 != 4) {
                                                                                            throw new IllegalStateException("Unsupported auxiliary track type");
                                                                                        }
                                                                                        str = "depth metadata";
                                                                                        r14 = zztiVar;
                                                                                        zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                                                                        arrayDeque.removeFirst();
                                                                                        zzzVar2 = zzzVar3;
                                                                                        zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                                                                        r16.zzal(zztlVar);
                                                                                        zztlVar2 = r16.zzz;
                                                                                        if (zztlVar2 == null) {
                                                                                            r16.zzz = zztlVar;
                                                                                        } else {
                                                                                            r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                                                                        }
                                                                                        if (arrayDeque.isEmpty()) {
                                                                                            throw r16.zzz;
                                                                                        }
                                                                                        zzzVar3 = zzzVar2;
                                                                                        r11 = r17;
                                                                                        r9 = r111;
                                                                                        r10 = r18;
                                                                                        arrayDeque = arrayDeque;
                                                                                        r15 = 0;
                                                                                        r16 = r16;
                                                                                        r17 = r9;
                                                                                        r111 = r10;
                                                                                        r14 = r11;
                                                                                    } else {
                                                                                        str = "depth-inverse";
                                                                                    }
                                                                                    sb.append(str);
                                                                                }
                                                                                objArr[1] = str4;
                                                                                String str12 = zzex.zza;
                                                                                zzea.zzf(r112, String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", objArr));
                                                                                r13 = r112;
                                                                                r18 = r19;
                                                                            } catch (Exception e6) {
                                                                                e2 = e6;
                                                                                r16 = this;
                                                                                r17 = 1;
                                                                                r111 = r112;
                                                                                r18 = r19;
                                                                            }
                                                                            objArr[0] = sb.toString();
                                                                        } catch (Exception e7) {
                                                                            e2 = e7;
                                                                            r17 = 1;
                                                                            r16 = this;
                                                                            r111 = r112;
                                                                            r18 = r19;
                                                                        }
                                                                    } catch (Exception e8) {
                                                                        e2 = e8;
                                                                        r12 = r17;
                                                                        r110 = r19;
                                                                        r17 = 1;
                                                                        r16 = this;
                                                                        r111 = r12;
                                                                        r18 = r110;
                                                                        r14 = zztiVar2;
                                                                        zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                                                        arrayDeque.removeFirst();
                                                                        zzzVar2 = zzzVar3;
                                                                        zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                                                        r16.zzal(zztlVar);
                                                                        zztlVar2 = r16.zzz;
                                                                        if (zztlVar2 == null) {
                                                                            r16.zzz = zztlVar;
                                                                        } else {
                                                                            r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                                                        }
                                                                        if (arrayDeque.isEmpty()) {
                                                                            throw r16.zzz;
                                                                        }
                                                                        zzzVar3 = zzzVar2;
                                                                        r11 = r17;
                                                                        r9 = r111;
                                                                        r10 = r18;
                                                                    }
                                                                } catch (Exception e9) {
                                                                    e2 = e9;
                                                                }
                                                            } catch (Exception e10) {
                                                                e2 = e10;
                                                                arrayDeque = arrayDeque;
                                                                r12 = r17;
                                                                r110 = r19;
                                                                r17 = 1;
                                                                r16 = this;
                                                                r111 = r12;
                                                                r18 = r110;
                                                                r14 = zztiVar2;
                                                                zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                                                arrayDeque.removeFirst();
                                                                zzzVar2 = zzzVar3;
                                                                zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                                                r16.zzal(zztlVar);
                                                                zztlVar2 = r16.zzz;
                                                                if (zztlVar2 == null) {
                                                                    r16.zzz = zztlVar;
                                                                } else {
                                                                    r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                                                }
                                                                if (arrayDeque.isEmpty()) {
                                                                    throw r16.zzz;
                                                                }
                                                                zzzVar3 = zzzVar2;
                                                                r11 = r17;
                                                                r9 = r111;
                                                                r10 = r18;
                                                            }
                                                        } catch (Exception e11) {
                                                            e2 = e11;
                                                            r14 = zztiVar2;
                                                            r111 = r17;
                                                            arrayDeque = arrayDeque;
                                                            r16 = r16;
                                                            r18 = r19;
                                                        }
                                                    } catch (Exception e12) {
                                                        e2 = e12;
                                                        zzzVar3 = zzzVar3;
                                                    }
                                                } catch (Exception e13) {
                                                    e2 = e13;
                                                    r19 = r111;
                                                    zzzVar3 = zzzVar3;
                                                    arrayDeque = arrayDeque;
                                                }
                                            } catch (Exception e14) {
                                                e2 = e14;
                                                r8 = this;
                                                r17 = r14;
                                                r16 = r8;
                                                r111 = r17;
                                                r18 = r111;
                                                r14 = zztiVar2;
                                                zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                                arrayDeque.removeFirst();
                                                zzzVar2 = zzzVar3;
                                                zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                                r16.zzal(zztlVar);
                                                zztlVar2 = r16.zzz;
                                                if (zztlVar2 == null) {
                                                    r16.zzz = zztlVar;
                                                } else {
                                                    r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                                }
                                                if (arrayDeque.isEmpty()) {
                                                    throw r16.zzz;
                                                }
                                                zzzVar3 = zzzVar2;
                                                r11 = r17;
                                                r9 = r111;
                                                r10 = r18;
                                                arrayDeque = arrayDeque;
                                                r15 = 0;
                                                r16 = r16;
                                                r17 = r9;
                                                r111 = r10;
                                                r14 = r11;
                                            }
                                        }
                                        r16.zza.zza++;
                                        zzam(str4, zztcVarZzag, j, j - jZzb);
                                        r11 = 1;
                                        r9 = r13;
                                        r10 = r18;
                                        zzzVar3 = zzzVar3;
                                    } catch (Exception e15) {
                                        e2 = e15;
                                        r16 = r16;
                                        r111 = r13;
                                        r18 = r18;
                                        r14 = zztiVar;
                                        zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                        arrayDeque.removeFirst();
                                        zzzVar2 = zzzVar3;
                                        zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                        r16.zzal(zztlVar);
                                        zztlVar2 = r16.zzz;
                                        if (zztlVar2 == null) {
                                            r16.zzz = zztlVar;
                                        } else {
                                            r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                        }
                                        if (arrayDeque.isEmpty()) {
                                            throw r16.zzz;
                                        }
                                        zzzVar3 = zzzVar2;
                                        r11 = r17;
                                        r9 = r111;
                                        r10 = r18;
                                    }
                                    r16.zzx = fZzZ;
                                    r16.zzu = zzzVar4;
                                    int i15 = Build.VERSION.SDK_INT;
                                    if (i15 > 25 || !"OMX.Exynos.avc.dec.secure".equals(str4)) {
                                        i3 = 0;
                                    } else {
                                        String str13 = Build.MODEL;
                                        if (str13.startsWith("SM-T585") || str13.startsWith("SM-A510") || str13.startsWith("SM-A520") || str13.startsWith("SM-J700")) {
                                            i3 = 2;
                                        } else {
                                            i3 = 0;
                                        }
                                    }
                                    r16.zzB = i3;
                                    r16.zzC = i15 == 29 && "c2.android.aac.decoder".equals(str4);
                                    r16.zzD = false;
                                    String str14 = zztiVar.zza;
                                    if (i15 <= 25 && "OMX.rk.video_decoder.avc".equals(str14)) {
                                        z = true;
                                    } else if ((i15 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str14) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str14) || "OMX.bcm.vdec.avc.tunnel".equals(str14) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str14) || "OMX.bcm.vdec.hevc.tunnel".equals(str14) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str14))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && zztiVar.zzf)) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    r16.zzG = z;
                                    r16.zzt.getClass();
                                    if (zzcU() == 2) {
                                        r16.zzI = zzi().zzb() + 1000;
                                    }
                                    r17 = 1;
                                } catch (Exception e16) {
                                    e2 = e16;
                                    r14 = zztiVar;
                                    r16 = r16;
                                    r111 = r13;
                                    r18 = r18;
                                    r17 = 1;
                                    zzea.zzg(r111, "Failed to initialize decoder: ".concat(((zzti) r14).zza), e2);
                                    arrayDeque.removeFirst();
                                    zzzVar2 = zzzVar3;
                                    zztlVar = new zztl(zzzVar2, (Throwable) e2, false, (zzti) r14);
                                    r16.zzal(zztlVar);
                                    zztlVar2 = r16.zzz;
                                    if (zztlVar2 == null) {
                                        r16.zzz = zztlVar;
                                    } else {
                                        r16.zzz = zztl.zza(zztlVar2, zztlVar);
                                    }
                                    if (arrayDeque.isEmpty()) {
                                        throw r16.zzz;
                                    }
                                    zzzVar3 = zzzVar2;
                                    r11 = r17;
                                    r9 = r111;
                                    r10 = r18;
                                }
                                r16 = this;
                            } catch (Throwable th) {
                                r18 = r111;
                                zzzVar3 = zzzVar3;
                                arrayDeque = arrayDeque;
                                r111 = r17;
                                r17 = r14;
                                r14 = zztiVar2;
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Exception e17) {
                            e2 = e17;
                        }
                    } catch (Exception e18) {
                        e2 = e18;
                        r8 = r16;
                    }
                    arrayDeque = arrayDeque;
                    r15 = 0;
                    r16 = r16;
                    r17 = r9;
                    r111 = r10;
                    r14 = r11;
                }
                r16.zzy = r15;
            } catch (zztl e19) {
                e = e19;
                throw zztpVar.zzcX(e, zzzVar, false, 4001);
            }
        } catch (zztl e20) {
            e = e20;
            throw zztpVar.zzcX(e, zzzVar, false, 4001);
        }
    }

    @CallSuper
    public void zzaG(long j) {
        this.zzae = j;
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || j < ((zztn) arrayDeque.peek()).zzb) {
                return;
            }
            zztn zztnVar = (zztn) arrayDeque.poll();
            zztnVar.getClass();
            zzaW(zztnVar);
            zzaq();
        }
    }

    public final boolean zzaO(zzz zzzVar) {
        return this.zzal == null && zzat(zzzVar);
    }

    public boolean zzaT() {
        int i = this.zzU;
        if (i == 3 || ((this.zzC && !this.zzX) || (this.zzD && this.zzW))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            zzaX();
            return false;
        } catch (zzin e) {
            zzea.zzg("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public final boolean zzaV() throws zzin {
        return zzbe(this.zzu);
    }

    public final long zzaw() {
        return this.zzad.zzd;
    }

    public final long zzax() {
        return this.zzad.zzc;
    }

    public void zzu(int i, @Nullable Object obj) throws zzin {
        if (i == 11) {
            zzlz zzlzVar = (zzlz) obj;
            zzlzVar.getClass();
            this.zzo = zzlzVar;
        }
    }

    public zztp(int i, zztd zztdVar, zztr zztrVar, boolean z, float f) {
        super(i);
        this.zzc = zztdVar;
        zztrVar.getClass();
        this.zzd = zztrVar;
        this.zze = f;
        this.zzf = new zzhs(0, 0);
        this.zzg = new zzhs(0, 0);
        this.zzh = new zzhs(2, 0);
        zzsw zzswVar = new zzsw();
        this.zzi = zzswVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzr = 1.0f;
        this.zzs = 1.0f;
        this.zzq = -9223372036854775807L;
        this.zzk = new ArrayDeque();
        this.zzad = zztn.zza;
        zzswVar.zzj(0);
        ((zzhs) zzswVar).zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzrv();
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzS = 0;
        this.zzJ = -1;
        this.zzK = -1;
        this.zzI = -9223372036854775807L;
        this.zzY = -9223372036854775807L;
        this.zzZ = -9223372036854775807L;
        this.zzae = -9223372036854775807L;
        this.zzH = -9223372036854775807L;
        this.zzT = 0;
        this.zzU = 0;
        this.zza = new zzid();
        this.zzai = -9223372036854775807L;
        this.zzaj = -9223372036854775807L;
    }

    private final boolean zzbc(int i) throws zzin {
        zzkv zzkvVarZzk = zzk();
        zzhs zzhsVar = this.zzf;
        zzhsVar.zzb();
        int iZzcV = zzcV(zzkvVarZzk, zzhsVar, i | 4);
        if (iZzcV == -5) {
            zzac(zzkvVarZzk);
            return true;
        }
        if (iZzcV == -4 && zzhsVar.zzf()) {
            this.zzaa = true;
            zzai();
            return false;
        }
        return false;
    }

    @CallSuper
    public void zzaJ() {
        zzaj();
        zzap();
        this.zzI = -9223372036854775807L;
        this.zzW = false;
        this.zzH = -9223372036854775807L;
        this.zzV = false;
        this.zzE = false;
        this.zzF = false;
        this.zzM = false;
        this.zzN = false;
        this.zzY = -9223372036854775807L;
        this.zzZ = -9223372036854775807L;
        this.zzae = -9223372036854775807L;
        this.zzT = 0;
        this.zzU = 0;
        this.zzS = this.zzR ? 1 : 0;
        this.zzah = false;
        this.zzai = -9223372036854775807L;
        this.zzaj = -9223372036854775807L;
    }

    @CallSuper
    public final void zzaK() {
        zzaJ();
        this.zzy = null;
        this.zzA = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzX = false;
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzC = false;
        this.zzD = false;
        this.zzG = false;
        this.zzR = false;
        this.zzS = 0;
    }

    public final boolean zzaL() throws zzin {
        boolean zZzaZ = zzaZ();
        if (zZzaZ) {
            zzaF();
        }
        return zZzaZ;
    }
}
