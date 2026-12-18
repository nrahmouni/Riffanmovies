package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzkt implements Handler.Callback, zzve, zzzc, zzlq, zzik, zzlu, zzia, zzabo {
    private static final long zza = zzex.zzv(10000L);
    private boolean zzB;
    private boolean zzC;

    @Nullable
    private zzkr zzD;
    private zzls zzE;
    private zzkq zzF;
    private boolean zzG;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzL;
    private boolean zzO;
    private int zzP;

    @Nullable
    private zzkr zzQ;
    private long zzR;
    private long zzS;
    private int zzT;
    private boolean zzU;

    @Nullable
    private zzin zzV;
    private zzix zzX;
    private boolean zzZ;
    private final zzjj zzab;
    private final zzig zzac;
    private final zzmf[] zzb;
    private final zzmd[] zzc;
    private final boolean[] zzd;
    private final zzzd zze;
    private final zzze zzf;
    private final zzkx zzg;
    private final zzzl zzh;
    private final zzdt zzi;
    private final zzlt zzj;
    private final Looper zzk;
    private final zzbk zzl;
    private final zzbj zzm;
    private final long zzn;
    private final zzil zzo;
    private final ArrayList zzp;
    private final zzdj zzq;
    private final zzlf zzr;
    private final zzlr zzs;
    private final long zzt;
    private final zzph zzu;
    private final zzmo zzv;
    private final zzdt zzw;
    private final boolean zzx;
    private final zzib zzy;
    private zzmi zzz;
    private long zzY = -9223372036854775807L;
    private int zzM = 0;
    private boolean zzN = false;
    private boolean zzH = false;
    private float zzaa = 1.0f;
    private zzmh zzA = zzmh.zza;
    private long zzW = -9223372036854775807L;
    private long zzK = -9223372036854775807L;

    public zzkt(Context context, zzma[] zzmaVarArr, zzma[] zzmaVarArr2, zzzd zzzdVar, zzze zzzeVar, zzkx zzkxVar, zzzl zzzlVar, int i, boolean z, zzmo zzmoVar, zzmi zzmiVar, zzig zzigVar, long j, boolean z2, boolean z3, Looper looper, zzdj zzdjVar, zzjj zzjjVar, zzph zzphVar, @Nullable zzlt zzltVar, zzix zzixVar, zzabo zzaboVar) {
        this.zzab = zzjjVar;
        this.zze = zzzdVar;
        this.zzf = zzzeVar;
        this.zzg = zzkxVar;
        this.zzh = zzzlVar;
        this.zzz = zzmiVar;
        this.zzac = zzigVar;
        this.zzt = j;
        this.zzq = zzdjVar;
        this.zzu = zzphVar;
        this.zzX = zzixVar;
        this.zzv = zzmoVar;
        this.zzn = zzkxVar.zzb(zzphVar);
        zzkxVar.zzg(zzphVar);
        zzbl zzblVar = zzbl.zza;
        zzls zzlsVarZzh = zzls.zzh(zzzeVar);
        this.zzE = zzlsVarZzh;
        this.zzF = new zzkq(zzlsVarZzh);
        int length = zzmaVarArr.length;
        this.zzc = new zzmd[2];
        this.zzd = new boolean[2];
        zzmc zzmcVarZze = zzzdVar.zze();
        this.zzb = new zzmf[2];
        boolean z4 = false;
        for (int i2 = 0; i2 < 2; i2++) {
            zzmaVarArr[i2].zzv(i2, zzphVar, zzdjVar);
            this.zzc[i2] = zzmaVarArr[i2].zzm();
            this.zzc[i2].zzL(zzmcVarZze);
            zzma zzmaVar = zzmaVarArr2[i2];
            if (zzmaVar != null) {
                zzmaVar.zzv(i2, zzphVar, zzdjVar);
                z4 = true;
            }
            this.zzb[i2] = new zzmf(zzmaVarArr[i2], zzmaVarArr2[i2], i2);
        }
        this.zzx = z4;
        this.zzo = new zzil(this, zzdjVar);
        this.zzp = new ArrayList();
        this.zzl = new zzbk();
        this.zzm = new zzbj();
        zzzdVar.zzr(this, zzzlVar);
        this.zzU = true;
        zzdt zzdtVarZzd = zzdjVar.zzd(looper, null);
        this.zzw = zzdtVarZzd;
        this.zzr = new zzlf(zzmoVar, zzdtVarZzd, new zzkk(this), zzixVar);
        this.zzs = new zzlr(this, zzmoVar, zzdtVarZzd, zzphVar);
        zzlt zzltVar2 = new zzlt(null);
        this.zzj = zzltVar2;
        Looper looperZza = zzltVar2.zza();
        this.zzk = looperZza;
        zzdt zzdtVarZzd2 = zzdjVar.zzd(looperZza, this);
        this.zzi = zzdtVarZzd2;
        this.zzy = new zzib(context, looperZza, this);
        zzdtVarZzd2.zzc(35, new zzkl(this, zzaboVar)).zza();
    }

    @Nullable
    private static Pair zzE(zzbl zzblVar, zzkr zzkrVar, boolean z, int i, boolean z2, zzbk zzbkVar, zzbj zzbjVar) {
        zzbl zzblVar2 = zzkrVar.zza;
        if (zzblVar.zzo()) {
            return null;
        }
        zzbl zzblVar3 = true == zzblVar2.zzo() ? zzblVar : zzblVar2;
        try {
            Pair pairZzl = zzblVar3.zzl(zzbkVar, zzbjVar, zzkrVar.zzb, zzkrVar.zzc);
            if (zzblVar.equals(zzblVar3)) {
                return pairZzl;
            }
            if (zzblVar.zza(pairZzl.first) != -1) {
                return (zzblVar3.zzn(pairZzl.first, zzbjVar).zzf && zzblVar3.zze(zzbjVar.zzc, zzbkVar, 0L).zzn == zzblVar3.zza(pairZzl.first)) ? zzblVar.zzl(zzbkVar, zzbjVar, zzblVar.zzn(pairZzl.first, zzbjVar).zzc, zzkrVar.zzc) : pairZzl;
            }
            int iZzd = zzd(zzbkVar, zzbjVar, i, z2, pairZzl.first, zzblVar3, zzblVar);
            if (iZzd != -1) {
                return zzblVar.zzl(zzbkVar, zzbjVar, iZzd, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private final void zzG() throws zzin {
        int i = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zzmfVarArr[i].zzu(this.zzB ? this.zzA : null);
            i++;
        }
    }

    private final void zzI() throws zzin {
        int i = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i >= 2) {
                this.zzY = -9223372036854775807L;
                return;
            }
            int iZza = zzmfVarArr[i].zza();
            zzmfVarArr[i].zze(this.zzo);
            zzV(i, false);
            this.zzP -= iZza;
            i++;
        }
    }

    private final void zzak(boolean z, boolean z2) {
        zzY(z || !this.zzO, false, true, false);
        this.zzF.zza(z2 ? 1 : 0);
        this.zzg.zze(this.zzu);
        this.zzy.zzb(this.zzE.zzl, 1);
        zzah(1);
    }

    private final void zzaq(boolean z, int i, int i2, int i3) throws zzin {
        boolean z2;
        if (!z) {
            z2 = false;
        } else if (i != -1) {
            z2 = true;
        } else {
            i = -1;
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = 0;
        }
        zzls zzlsVar = this.zzE;
        if (zzlsVar.zzl == z2 && zzlsVar.zzn == i2 && zzlsVar.zzm == i3) {
            return;
        }
        this.zzE = zzlsVar.zzd(z2, i3, i2);
        zzat(false, false);
        zzlf zzlfVar = this.zzr;
        for (zzlc zzlcVarZzj = zzlfVar.zzj(); zzlcVarZzj != null; zzlcVarZzj = zzlcVarZzj.zzg()) {
            for (zzyw zzywVar : zzlcVarZzj.zzi().zzc) {
            }
        }
        if (!zzax()) {
            zzal();
            zzar();
            zzlfVar.zzu(this.zzR);
            return;
        }
        int i4 = this.zzE.zze;
        if (i4 == 3) {
            this.zzo.zzh();
            zzaj();
            this.zzi.zzj(2);
        } else if (i4 == 2) {
            this.zzi.zzj(2);
        }
    }

    private static final boolean zzaz(@Nullable zzlc zzlcVar) {
        if (zzlcVar != null) {
            try {
                if (zzlcVar.zze) {
                    zzwz[] zzwzVarArr = zzlcVar.zzc;
                    for (int i = 0; i < 2; i++) {
                        zzwz zzwzVar = zzwzVarArr[i];
                        if (zzwzVar != null) {
                            zzwzVar.zzd();
                        }
                    }
                } else {
                    zzlcVar.zza.zzj();
                }
                if (zzlcVar.zzd() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static int zzd(zzbk zzbkVar, zzbj zzbjVar, int i, boolean z, Object obj, zzbl zzblVar, zzbl zzblVar2) {
        Object obj2 = zzblVar.zze(zzblVar.zzn(obj, zzbjVar).zzc, zzbkVar, 0L).zzb;
        for (int i2 = 0; i2 < zzblVar2.zzc(); i2++) {
            if (zzblVar2.zze(i2, zzbkVar, 0L).zzb.equals(obj2)) {
                return i2;
            }
        }
        int iZza = zzblVar.zza(obj);
        int iZzb = zzblVar.zzb();
        int iZzi = iZza;
        int iZza2 = -1;
        for (int i3 = 0; i3 < iZzb && iZza2 == -1; i3++) {
            iZzi = zzblVar.zzi(iZzi, zzbjVar, zzbkVar, i, z);
            if (iZzi == -1) {
                iZza2 = -1;
                break;
            }
            iZza2 = zzblVar2.zza(zzblVar.zzf(iZzi));
        }
        if (iZza2 == -1) {
            return -1;
        }
        return zzblVar2.zzd(iZza2, zzbjVar, false).zzc;
    }

    public static /* synthetic */ zzlc zzf(zzkt zzktVar, zzld zzldVar, long j) {
        zzzm zzzmVarZzk = zzktVar.zzg.zzk();
        long j2 = zzktVar.zzX.zzb;
        zzze zzzeVar = zzktVar.zzf;
        zzlr zzlrVar = zzktVar.zzs;
        return new zzlc(zzktVar.zzc, j, zzktVar.zze, zzzmVarZzk, zzlrVar, zzldVar, zzzeVar, -9223372036854775807L);
    }

    /* JADX WARN: Code duplicated, block: B:220:0x051f */
    /* JADX WARN: Code duplicated, block: B:223:0x0527 */
    /* JADX WARN: Code duplicated, block: B:320:0x06f3 */
    /* JADX WARN: Code duplicated, block: B:349:0x0758 */
    /* JADX WARN: Code duplicated, block: B:418:0x08a3 */
    /* JADX WARN: Code duplicated, block: B:420:0x08a9 */
    /* JADX WARN: Code duplicated, block: B:422:0x08ad */
    /* JADX WARN: Code duplicated, block: B:423:0x08b3 */
    /* JADX WARN: Code duplicated, block: B:424:0x08b5 */
    /* JADX WARN: Code duplicated, block: B:425:0x08b7 */
    /* JADX WARN: Code duplicated, block: B:427:0x08bb */
    /* JADX WARN: Code duplicated, block: B:429:0x08cd */
    /* JADX WARN: Code duplicated, block: B:430:0x08d6 */
    /* JADX WARN: Code duplicated, block: B:436:0x08ed */
    /* JADX WARN: Code duplicated, block: B:442:0x08fe */
    /* JADX WARN: Code duplicated, block: B:447:0x094c */
    /* JADX WARN: Code duplicated, block: B:449:0x0959 */
    /* JADX WARN: Code duplicated, block: B:450:0x0966 */
    /* JADX WARN: Code duplicated, block: B:452:0x096d */
    /* JADX WARN: Code duplicated, block: B:454:0x0971 */
    /* JADX WARN: Code duplicated, block: B:456:0x0977 */
    /* JADX WARN: Code duplicated, block: B:457:0x0978 */
    /* JADX WARN: Code duplicated, block: B:458:0x097a */
    /* JADX WARN: Code duplicated, block: B:460:0x098a */
    /* JADX WARN: Code duplicated, block: B:462:0x0990 */
    /* JADX WARN: Code duplicated, block: B:464:0x099a */
    /* JADX WARN: Code duplicated, block: B:493:0x0a0e */
    /* JADX WARN: Code duplicated, block: B:534:0x0a83 */
    /* JADX WARN: Code duplicated, block: B:584:0x0b5d */
    /* JADX WARN: Code duplicated, block: B:586:0x0b61 */
    /* JADX WARN: Code duplicated, block: B:589:0x0b6c */
    /* JADX WARN: Code duplicated, block: B:591:0x0b78 */
    /* JADX WARN: Code duplicated, block: B:593:0x0b82 */
    /* JADX WARN: Code duplicated, block: B:607:0x0bcd */
    /* JADX WARN: Instruction removed from duplicated block: B:462:0x0990, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0a69: MOVE (r13 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:524:0x0a68 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x0a6b: MOVE (r12 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:524:0x0a68 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        String str;
        String str2;
        zzin zzinVarZza;
        RuntimeException e;
        RuntimeException runtimeException;
        int i;
        zzin zzinVar;
        zzin zzinVar2;
        boolean z;
        int i2;
        zzlf zzlfVar;
        zzvh zzvhVar;
        zzlc zzlcVarZzn;
        String str3;
        String str4;
        long j;
        zzlf zzlfVar2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        zzlc zzlcVarZzj;
        zzlc zzlcVarZzg;
        byte b;
        boolean z3;
        zzlc zzlcVarZzm;
        zzld zzldVarZzo;
        zzlc zzlcVar;
        boolean z4;
        boolean z5;
        zzls zzlsVar;
        zzlc zzlcVarZzj2;
        int i6;
        zzlc zzlcVarZzj3;
        long jZzb;
        zzlc zzlcVarZzi;
        boolean z6;
        boolean z7;
        boolean zZzj;
        Throwable th;
        boolean z8 = true;
        try {
            try {
                try {
                    zze zzeVar = null;
                    try {
                        try {
                            try {
                                switch (message.what) {
                                    case 1:
                                        boolean z9 = message.arg1 != 0;
                                        int i7 = message.arg2;
                                        zzag(z9, i7 >> 4, true, i7 & 15);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 2:
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        zzdt zzdtVar = this.zzi;
                                        zzdtVar.zzg(2);
                                        if (this.zzE.zza.zzo()) {
                                            j = jUptimeMillis;
                                            i5 = 2;
                                        } else {
                                            try {
                                                if (this.zzs.zzj()) {
                                                    zzlf zzlfVar3 = this.zzr;
                                                    zzlfVar3.zzu(this.zzR);
                                                    if (zzlfVar3.zzz() && (zzldVarZzo = zzlfVar3.zzo(this.zzR, this.zzE)) != null) {
                                                        zzlc zzlcVarZzh = zzlfVar3.zzh(zzldVarZzo);
                                                        if (!zzlcVarZzh.zzd) {
                                                            zzlcVarZzh.zzm(this, zzldVarZzo.zzb);
                                                        } else if (zzlcVarZzh.zze) {
                                                            zzdtVar.zzc(8, zzlcVarZzh.zza).zza();
                                                        }
                                                        if (zzlfVar3.zzj() == zzlcVarZzh) {
                                                            zzaa(zzldVarZzo.zzb);
                                                        }
                                                        zzN(false);
                                                    }
                                                    if (this.zzL) {
                                                        this.zzL = zzaz(zzlfVar3.zzi());
                                                        zzam();
                                                    } else {
                                                        zzR();
                                                    }
                                                    if (this.zzI || !this.zzx || this.zzZ || zzau() || (zzlcVarZzm = zzlfVar3.zzm()) == null || zzlcVarZzm != zzlfVar3.zzn() || zzlcVarZzm.zzg() == null || !zzlcVarZzm.zzg().zze) {
                                                        j = jUptimeMillis;
                                                    } else {
                                                        zzlfVar3.zzf();
                                                        zzlc zzlcVarZzm2 = zzlfVar3.zzm();
                                                        if (zzlcVarZzm2 != null) {
                                                            zzze zzzeVarZzi = zzlcVarZzm2.zzi();
                                                            int i8 = 0;
                                                            while (true) {
                                                                zzmf[] zzmfVarArr = this.zzb;
                                                                if (i8 < 2) {
                                                                    if (zzzeVarZzi.zzb(i8) && zzmfVarArr[i8].zzF() && !zzmfVarArr[i8].zzH()) {
                                                                        zzmfVarArr[i8].zzA();
                                                                        zzJ(zzlcVarZzm2, i8, false, zzlcVarZzm2.zzf());
                                                                    }
                                                                    i8++;
                                                                    jUptimeMillis = jUptimeMillis;
                                                                } else {
                                                                    j = jUptimeMillis;
                                                                    if (zzau()) {
                                                                        this.zzY = zzlcVarZzm2.zza.zzd();
                                                                        if (!zzlcVarZzm2.zzs()) {
                                                                            zzlfVar3.zza(zzlcVarZzm2);
                                                                            zzN(false);
                                                                            zzR();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            j = jUptimeMillis;
                                                        }
                                                    }
                                                    zzlc zzlcVarZzn2 = zzlfVar3.zzn();
                                                    if (zzlcVarZzn2 == null) {
                                                        zzlfVar2 = zzlfVar3;
                                                    } else if (zzlcVarZzn2.zzg() == null || this.zzI) {
                                                        zzlfVar2 = zzlfVar3;
                                                        if (zzlcVarZzn2.zzg.zzj || this.zzI) {
                                                            zzmf[] zzmfVarArr2 = this.zzb;
                                                            int i9 = 0;
                                                            for (int i10 = 2; i9 < i10; i10 = 2) {
                                                                zzmf zzmfVar = zzmfVarArr2[i9];
                                                                if (zzmfVar.zzJ(zzlcVarZzn2) && zzmfVar.zzE(zzlcVarZzn2)) {
                                                                    long j2 = zzlcVarZzn2.zzg.zze;
                                                                    zzmfVar.zzs(zzlcVarZzn2, (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? -9223372036854775807L : zzlcVarZzn2.zze() + j2);
                                                                }
                                                                i9++;
                                                            }
                                                        }
                                                    } else {
                                                        zzlc zzlcVarZzn3 = zzlfVar3.zzn();
                                                        if (zzlcVarZzn3.zze) {
                                                            int i11 = 0;
                                                            while (true) {
                                                                zzmf[] zzmfVarArr3 = this.zzb;
                                                                if (i11 < 2) {
                                                                    if (zzmfVarArr3[i11].zzD(zzlcVarZzn3)) {
                                                                        i11++;
                                                                    }
                                                                } else if ((!zzau() || zzlfVar3.zzm() != zzlfVar3.zzn()) && (zzlcVarZzn2.zzg().zze || this.zzR >= zzlcVarZzn2.zzg().zzf())) {
                                                                    zzze zzzeVarZzi2 = zzlcVarZzn2.zzi();
                                                                    zzlc zzlcVarZzg2 = zzlfVar3.zzg();
                                                                    zzze zzzeVarZzi3 = zzlcVarZzg2.zzi();
                                                                    zzbl zzblVar = this.zzE.zza;
                                                                    zzlfVar2 = zzlfVar3;
                                                                    zzze zzzeVar = zzzeVarZzi2;
                                                                    zzas(zzblVar, zzlcVarZzg2.zzg.zza, zzblVar, zzlcVarZzn2.zzg.zza, -9223372036854775807L, false);
                                                                    if (!zzlcVarZzg2.zze || ((!(z2 = this.zzx) || this.zzY == -9223372036854775807L) && zzlcVarZzg2.zza.zzd() == -9223372036854775807L)) {
                                                                        i3 = 2;
                                                                    } else {
                                                                        this.zzY = -9223372036854775807L;
                                                                        if (z2 && !this.zzZ) {
                                                                            i3 = 2;
                                                                            int i12 = 0;
                                                                            while (true) {
                                                                                if (i12 < i3) {
                                                                                    if (zzzeVarZzi3.zzb(i12)) {
                                                                                        zzmfVarArr3[i12].zzb();
                                                                                        zzyw[] zzywVarArr = zzzeVarZzi3.zzc;
                                                                                        if (zzay.zzf(zzywVarArr[i12].zzb().zzo, zzywVarArr[i12].zzb().zzk) || zzmfVarArr3[i12].zzH()) {
                                                                                        }
                                                                                    }
                                                                                    i12++;
                                                                                    i3 = 2;
                                                                                }
                                                                            }
                                                                        }
                                                                        long jZzf = zzlcVarZzg2.zzf();
                                                                        int i13 = 0;
                                                                        for (int i14 = 2; i13 < i14; i14 = 2) {
                                                                            zzmfVarArr3[i13].zzr(jZzf);
                                                                            i13++;
                                                                        }
                                                                        if (!zzlcVarZzg2.zzs()) {
                                                                            zzlfVar2.zza(zzlcVarZzg2);
                                                                            zzN(false);
                                                                            zzR();
                                                                        }
                                                                    }
                                                                    int i15 = 0;
                                                                    while (i15 < i3) {
                                                                        zzze zzzeVar2 = zzzeVar;
                                                                        zzmfVarArr3[i15].zzl(zzzeVar2, zzzeVarZzi3, zzlcVarZzg2.zzf());
                                                                        i15++;
                                                                        zzzeVar = zzzeVar2;
                                                                        i3 = 2;
                                                                    }
                                                                }
                                                                zzlfVar2 = zzlfVar3;
                                                            }
                                                        } else {
                                                            zzlfVar2 = zzlfVar3;
                                                        }
                                                    }
                                                    zzlc zzlcVarZzn4 = zzlfVar2.zzn();
                                                    if (zzlcVarZzn4 == null || zzlfVar2.zzj() == zzlcVarZzn4 || zzlcVarZzn4.zzh) {
                                                        i4 = 2;
                                                    } else {
                                                        zzlc zzlcVarZzn5 = zzlfVar2.zzn();
                                                        zzze zzzeVarZzi4 = zzlcVarZzn5.zzi();
                                                        int i16 = 0;
                                                        int i17 = 1;
                                                        while (true) {
                                                            zzmf[] zzmfVarArr4 = this.zzb;
                                                            if (i16 < 2) {
                                                                int iZza = zzmfVarArr4[i16].zza();
                                                                int iZzc = zzmfVarArr4[i16].zzc(zzlcVarZzn5, zzzeVarZzi4, this.zzo);
                                                                this.zzP -= iZza - zzmfVarArr4[i16].zza();
                                                                i17 &= iZzc & 1;
                                                                i16++;
                                                            } else if (i17 != 0) {
                                                                i4 = 2;
                                                                for (int i18 = 0; i18 < 2; i18++) {
                                                                    if (zzzeVarZzi4.zzb(i18) && !zzmfVarArr4[i18].zzJ(zzlcVarZzn5)) {
                                                                        zzJ(zzlcVarZzn5, i18, false, zzlcVarZzn5.zzf());
                                                                    }
                                                                }
                                                                zzlfVar2.zzn().zzh = true;
                                                            } else {
                                                                i4 = 2;
                                                            }
                                                        }
                                                    }
                                                    boolean z10 = false;
                                                    while (zzax() && !this.zzI && (zzlcVarZzj = zzlfVar2.zzj()) != null && (zzlcVarZzg = zzlcVarZzj.zzg()) != null && this.zzR >= zzlcVarZzg.zzf() && zzlcVarZzg.zzh) {
                                                        if (z10) {
                                                            zzT();
                                                        }
                                                        this.zzZ = false;
                                                        zzlc zzlcVarZze = zzlfVar2.zze();
                                                        zzlcVarZze.getClass();
                                                        if (this.zzE.zzb.zza.equals(zzlcVarZze.zzg.zza.zza)) {
                                                            zzvh zzvhVar2 = this.zzE.zzb;
                                                            b = -1;
                                                            if (zzvhVar2.zzb == -1) {
                                                                zzvh zzvhVar3 = zzlcVarZze.zzg.zza;
                                                                if (zzvhVar3.zzb != -1 || zzvhVar2.zze == zzvhVar3.zze) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = true;
                                                                }
                                                            } else {
                                                                z3 = false;
                                                            }
                                                        } else {
                                                            b = -1;
                                                            z3 = false;
                                                        }
                                                        zzld zzldVar = zzlcVarZze.zzg;
                                                        zzvh zzvhVar4 = zzldVar.zza;
                                                        long j3 = zzldVar.zzb;
                                                        int i19 = i4;
                                                        this.zzE = zzF(zzvhVar4, j3, zzldVar.zzc, j3, !z3, 0);
                                                        zzZ();
                                                        zzar();
                                                        if (zzau() && zzlcVarZze == zzlfVar2.zzm()) {
                                                            zzmf[] zzmfVarArr5 = this.zzb;
                                                            for (int i20 = 0; i20 < i19; i20++) {
                                                                zzmfVarArr5[i20].zzk();
                                                            }
                                                        }
                                                        if (this.zzE.zze == 3) {
                                                            zzaj();
                                                        }
                                                        zzze zzzeVarZzi5 = zzlfVar2.zzj().zzi();
                                                        int i21 = 0;
                                                        while (true) {
                                                            zzmf[] zzmfVarArr6 = this.zzb;
                                                            if (i21 < i19) {
                                                                if (zzzeVarZzi5.zzb(i21)) {
                                                                    zzmfVarArr6[i21].zzh();
                                                                }
                                                                i21++;
                                                            }
                                                        }
                                                        i4 = i19;
                                                        z10 = true;
                                                    }
                                                    i5 = i4;
                                                    long j4 = this.zzX.zzb;
                                                } else {
                                                    j = jUptimeMillis;
                                                    i5 = 2;
                                                }
                                            } catch (zzin e2) {
                                                zzinVarZza = e2;
                                                str2 = "ExoPlayerImplInternal";
                                                str = "Playback error";
                                                if (zzinVarZza.zzc == 1 && (zzlcVarZzn = this.zzr.zzn()) != null && zzinVarZza.zzh == null) {
                                                    zzinVarZza = zzinVarZza.zza(zzlcVarZzn.zzg.zza);
                                                }
                                                if (zzinVarZza.zzc != 1 || (zzvhVar = zzinVarZza.zzh) == null) {
                                                    zzinVar = this.zzV;
                                                    if (zzinVar != null) {
                                                        zzinVar.addSuppressed(zzinVarZza);
                                                        zzinVarZza = this.zzV;
                                                    }
                                                    zzinVar2 = zzinVarZza;
                                                    if (zzinVar2.zzc == 1) {
                                                        zzlfVar = this.zzr;
                                                        if (zzlfVar.zzj() != zzlfVar.zzn()) {
                                                            while (zzlfVar.zzj() != zzlfVar.zzn()) {
                                                                zzlfVar.zze();
                                                            }
                                                            zzlc zzlcVarZzj4 = zzlfVar.zzj();
                                                            zzlcVarZzj4.getClass();
                                                            zzT();
                                                            zzld zzldVar2 = zzlcVarZzj4.zzg;
                                                            zzvh zzvhVar5 = zzldVar2.zza;
                                                            long j5 = zzldVar2.zzb;
                                                            this.zzE = zzF(zzvhVar5, j5, zzldVar2.zzc, j5, true, 0);
                                                        }
                                                    }
                                                    if (zzinVar2.zzi || !(this.zzV == null || (i2 = ((zzba) zzinVar2).zza) == 5004 || i2 == 5003)) {
                                                        zzea.zzd(str2, str, zzinVar2);
                                                        z = true;
                                                        zzak(true, false);
                                                        this.zzE = this.zzE.zze(zzinVar2);
                                                    } else {
                                                        zzea.zzg(str2, "Recoverable renderer error", zzinVar2);
                                                        if (this.zzV == null) {
                                                            this.zzV = zzinVar2;
                                                        }
                                                        zzdt zzdtVar2 = this.zzi;
                                                        zzdtVar2.zzl(zzdtVar2.zzc(25, zzinVar2));
                                                        z = true;
                                                    }
                                                } else {
                                                    int i22 = zzinVarZza.zze;
                                                    zzlf zzlfVar4 = this.zzr;
                                                    if (zzlfVar4.zzm() != null && zzlfVar4.zzm().zzg.zza.equals(zzvhVar) && this.zzb[i22].zzI(zzlfVar4.zzm())) {
                                                        this.zzZ = true;
                                                        zzH();
                                                        zzlc zzlcVarZzm3 = zzlfVar4.zzm();
                                                        zzlc zzlcVarZzj5 = zzlfVar4.zzj();
                                                        if (zzlfVar4.zzj() != zzlcVarZzm3) {
                                                            while (zzlcVarZzj5 != null && zzlcVarZzj5.zzg() != zzlcVarZzm3) {
                                                                zzlcVarZzj5 = zzlcVarZzj5.zzg();
                                                            }
                                                        }
                                                        zzlfVar4.zza(zzlcVarZzj5);
                                                        if (this.zzE.zze != 4) {
                                                            zzR();
                                                            this.zzi.zzj(2);
                                                        }
                                                    } else {
                                                        zzinVar = this.zzV;
                                                        if (zzinVar != null) {
                                                            zzinVar.addSuppressed(zzinVarZza);
                                                            zzinVarZza = this.zzV;
                                                        }
                                                        zzinVar2 = zzinVarZza;
                                                        if (zzinVar2.zzc == 1) {
                                                            zzlfVar = this.zzr;
                                                            if (zzlfVar.zzj() != zzlfVar.zzn()) {
                                                                while (zzlfVar.zzj() != zzlfVar.zzn()) {
                                                                    zzlfVar.zze();
                                                                }
                                                                zzlc zzlcVarZzj6 = zzlfVar.zzj();
                                                                zzlcVarZzj6.getClass();
                                                                zzT();
                                                                zzld zzldVar3 = zzlcVarZzj6.zzg;
                                                                zzvh zzvhVar6 = zzldVar3.zza;
                                                                long j6 = zzldVar3.zzb;
                                                                this.zzE = zzF(zzvhVar6, j6, zzldVar3.zzc, j6, true, 0);
                                                            }
                                                        }
                                                        if (zzinVar2.zzi) {
                                                            zzea.zzd(str2, str, zzinVar2);
                                                            z = true;
                                                            zzak(true, false);
                                                            this.zzE = this.zzE.zze(zzinVar2);
                                                        } else {
                                                            zzea.zzd(str2, str, zzinVar2);
                                                            z = true;
                                                            zzak(true, false);
                                                            this.zzE = this.zzE.zze(zzinVar2);
                                                        }
                                                    }
                                                    z = true;
                                                }
                                            }
                                        }
                                        int i23 = this.zzE.zze;
                                        if (i23 != 1) {
                                            if (i23 != 4) {
                                                zzlf zzlfVar5 = this.zzr;
                                                zzlc zzlcVarZzj7 = zzlfVar5.zzj();
                                                if (zzlcVarZzj7 == null) {
                                                    zzac(j);
                                                } else {
                                                    long j7 = j;
                                                    Trace.beginSection("doSomeWork");
                                                    zzar();
                                                    if (zzlcVarZzj7.zze) {
                                                        this.zzS = zzex.zzs(SystemClock.elapsedRealtime());
                                                        zzlcVarZzj7.zza.zzh(this.zzE.zzs - this.zzn, false);
                                                        z4 = true;
                                                        int i24 = 0;
                                                        z5 = true;
                                                        while (true) {
                                                            zzmf[] zzmfVarArr7 = this.zzb;
                                                            if (i24 < i5) {
                                                                zzmf zzmfVar2 = zzmfVarArr7[i24];
                                                                if (zzmfVar2.zza() == 0) {
                                                                    zzV(i24, false);
                                                                    zzlcVarZzj7 = zzlcVarZzj7;
                                                                } else {
                                                                    zzmfVar2.zzo(this.zzR, this.zzS);
                                                                    z5 = z5 && zzmfVar2.zzG();
                                                                    boolean zZzC = zzmfVar2.zzC(zzlcVarZzj7);
                                                                    zzV(i24, zZzC);
                                                                    z4 = z4 && zZzC;
                                                                    if (!zZzC) {
                                                                        zzU(i24);
                                                                    }
                                                                }
                                                                i24++;
                                                                zzlcVarZzj7 = zzlcVarZzj7;
                                                            } else {
                                                                zzlcVar = zzlcVarZzj7;
                                                            }
                                                        }
                                                    } else {
                                                        zzlcVar = zzlcVarZzj7;
                                                        zzlcVar.zza.zzj();
                                                        z4 = true;
                                                        z5 = true;
                                                    }
                                                    long j8 = zzlcVar.zzg.zze;
                                                    if (z5 && zzlcVar.zze && (j8 == -9223372036854775807L || j8 <= this.zzE.zzs)) {
                                                        if (this.zzI) {
                                                            this.zzI = false;
                                                            zzag(false, this.zzE.zzn, false, 5);
                                                        }
                                                        if (zzlcVar.zzg.zzj) {
                                                            zzah(4);
                                                            zzal();
                                                        } else {
                                                            zzlsVar = this.zzE;
                                                            if (zzlsVar.zze != i5) {
                                                                if (this.zzP == 0) {
                                                                    zZzj = zzav();
                                                                } else {
                                                                    if (z4) {
                                                                        if (zzlsVar.zzg) {
                                                                            zzlcVarZzj3 = zzlfVar5.zzj();
                                                                            if (zzay(this.zzE.zza, zzlcVarZzj3.zzg.zza)) {
                                                                                jZzb = this.zzac.zzb();
                                                                            } else {
                                                                                jZzb = -9223372036854775807L;
                                                                            }
                                                                            zzlcVarZzi = zzlfVar5.zzi();
                                                                            if (zzlcVarZzi.zzs()) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            if (zzlcVarZzi.zzg.zza.zzb()) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            if (z6) {
                                                                            }
                                                                        }
                                                                        zzah(3);
                                                                        this.zzV = null;
                                                                        if (zzax()) {
                                                                            zzat(false, false);
                                                                            this.zzo.zzh();
                                                                            zzaj();
                                                                        }
                                                                    }
                                                                    if (this.zzE.zze == 3) {
                                                                        if (this.zzP == 0) {
                                                                            if (!zzav()) {
                                                                                zzat(zzax(), false);
                                                                                zzah(2);
                                                                                if (this.zzJ) {
                                                                                    for (zzlcVarZzj2 = zzlfVar5.zzj(); zzlcVarZzj2 != null; zzlcVarZzj2 = zzlcVarZzj2.zzg()) {
                                                                                        for (zzyw zzywVar : zzlcVarZzj2.zzi().zzc) {
                                                                                        }
                                                                                    }
                                                                                    this.zzac.zzc();
                                                                                }
                                                                                zzal();
                                                                            }
                                                                        } else if (!z4) {
                                                                            zzat(zzax(), false);
                                                                            zzah(2);
                                                                            if (this.zzJ) {
                                                                                while (zzlcVarZzj2 != null) {
                                                                                    while (i6 < r7) {
                                                                                    }
                                                                                }
                                                                                this.zzac.zzc();
                                                                            }
                                                                            zzal();
                                                                        }
                                                                    }
                                                                }
                                                                if (zZzj) {
                                                                    zzah(3);
                                                                    this.zzV = null;
                                                                    if (zzax()) {
                                                                        zzat(false, false);
                                                                        this.zzo.zzh();
                                                                        zzaj();
                                                                    }
                                                                } else if (this.zzE.zze == 3) {
                                                                    if (this.zzP == 0) {
                                                                        if (!zzav()) {
                                                                            zzat(zzax(), false);
                                                                            zzah(2);
                                                                            if (this.zzJ) {
                                                                                while (zzlcVarZzj2 != null) {
                                                                                    while (i6 < r7) {
                                                                                    }
                                                                                }
                                                                                this.zzac.zzc();
                                                                            }
                                                                            zzal();
                                                                        }
                                                                    } else if (!z4) {
                                                                        zzat(zzax(), false);
                                                                        zzah(2);
                                                                        if (this.zzJ) {
                                                                            while (zzlcVarZzj2 != null) {
                                                                                while (i6 < r7) {
                                                                                }
                                                                            }
                                                                            this.zzac.zzc();
                                                                        }
                                                                        zzal();
                                                                    }
                                                                }
                                                            } else if (this.zzE.zze == 3) {
                                                                if (this.zzP == 0) {
                                                                    if (!zzav()) {
                                                                        zzat(zzax(), false);
                                                                        zzah(2);
                                                                        if (this.zzJ) {
                                                                            while (zzlcVarZzj2 != null) {
                                                                                while (i6 < r7) {
                                                                                }
                                                                            }
                                                                            this.zzac.zzc();
                                                                        }
                                                                        zzal();
                                                                    }
                                                                } else if (!z4) {
                                                                    zzat(zzax(), false);
                                                                    zzah(2);
                                                                    if (this.zzJ) {
                                                                        while (zzlcVarZzj2 != null) {
                                                                            while (i6 < r7) {
                                                                            }
                                                                        }
                                                                        this.zzac.zzc();
                                                                    }
                                                                    zzal();
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        zzlsVar = this.zzE;
                                                        if (zzlsVar.zze != i5) {
                                                            if (this.zzP == 0) {
                                                                zZzj = zzav();
                                                            } else {
                                                                if (z4) {
                                                                    if (zzlsVar.zzg) {
                                                                        zzlcVarZzj3 = zzlfVar5.zzj();
                                                                        if (zzay(this.zzE.zza, zzlcVarZzj3.zzg.zza)) {
                                                                            jZzb = this.zzac.zzb();
                                                                        } else {
                                                                            jZzb = -9223372036854775807L;
                                                                        }
                                                                        zzlcVarZzi = zzlfVar5.zzi();
                                                                        if (zzlcVarZzi.zzs() || !zzlcVarZzi.zzg.zzj) {
                                                                            z6 = false;
                                                                        } else {
                                                                            z6 = true;
                                                                        }
                                                                        if (zzlcVarZzi.zzg.zza.zzb() || zzlcVarZzi.zze) {
                                                                            z7 = false;
                                                                        } else {
                                                                            z7 = true;
                                                                        }
                                                                        if (z6 && !z7) {
                                                                            zZzj = this.zzg.zzj(new zzkw(this.zzu, this.zzE.zza, zzlcVarZzj3.zzg.zza, this.zzR - zzlcVarZzj3.zze(), zzA(zzlcVarZzi.zzc()), this.zzo.zzc().zzb, this.zzE.zzl, this.zzJ, jZzb, this.zzK));
                                                                        }
                                                                    }
                                                                    zzah(3);
                                                                    this.zzV = null;
                                                                    if (zzax()) {
                                                                        zzat(false, false);
                                                                        this.zzo.zzh();
                                                                        zzaj();
                                                                    }
                                                                }
                                                                if (this.zzE.zze == 3) {
                                                                    if (this.zzP == 0) {
                                                                        if (!zzav()) {
                                                                            zzat(zzax(), false);
                                                                            zzah(2);
                                                                            if (this.zzJ) {
                                                                                while (zzlcVarZzj2 != null) {
                                                                                    while (i6 < r7) {
                                                                                    }
                                                                                }
                                                                                this.zzac.zzc();
                                                                            }
                                                                            zzal();
                                                                        }
                                                                    } else if (!z4) {
                                                                        zzat(zzax(), false);
                                                                        zzah(2);
                                                                        if (this.zzJ) {
                                                                            while (zzlcVarZzj2 != null) {
                                                                                while (i6 < r7) {
                                                                                }
                                                                            }
                                                                            this.zzac.zzc();
                                                                        }
                                                                        zzal();
                                                                    }
                                                                }
                                                            }
                                                            if (zZzj) {
                                                                zzah(3);
                                                                this.zzV = null;
                                                                if (zzax()) {
                                                                    zzat(false, false);
                                                                    this.zzo.zzh();
                                                                    zzaj();
                                                                }
                                                            } else if (this.zzE.zze == 3) {
                                                                if (this.zzP == 0) {
                                                                    if (!zzav()) {
                                                                        zzat(zzax(), false);
                                                                        zzah(2);
                                                                        if (this.zzJ) {
                                                                            while (zzlcVarZzj2 != null) {
                                                                                while (i6 < r7) {
                                                                                }
                                                                            }
                                                                            this.zzac.zzc();
                                                                        }
                                                                        zzal();
                                                                    }
                                                                } else if (!z4) {
                                                                    zzat(zzax(), false);
                                                                    zzah(2);
                                                                    if (this.zzJ) {
                                                                        while (zzlcVarZzj2 != null) {
                                                                            while (i6 < r7) {
                                                                            }
                                                                        }
                                                                        this.zzac.zzc();
                                                                    }
                                                                    zzal();
                                                                }
                                                            }
                                                        } else if (this.zzE.zze == 3) {
                                                            if (this.zzP == 0) {
                                                                if (!zzav()) {
                                                                    zzat(zzax(), false);
                                                                    zzah(2);
                                                                    if (this.zzJ) {
                                                                        while (zzlcVarZzj2 != null) {
                                                                            while (i6 < r7) {
                                                                            }
                                                                        }
                                                                        this.zzac.zzc();
                                                                    }
                                                                    zzal();
                                                                }
                                                            } else if (!z4) {
                                                                zzat(zzax(), false);
                                                                zzah(2);
                                                                if (this.zzJ) {
                                                                    while (zzlcVarZzj2 != null) {
                                                                        while (i6 < r7) {
                                                                        }
                                                                    }
                                                                    this.zzac.zzc();
                                                                }
                                                                zzal();
                                                            }
                                                        }
                                                    }
                                                    int i25 = 2;
                                                    if (this.zzE.zze == 2) {
                                                        int i26 = 0;
                                                        while (true) {
                                                            zzmf[] zzmfVarArr8 = this.zzb;
                                                            if (i26 < i25) {
                                                                if (zzmfVarArr8[i26].zzJ(zzlcVar)) {
                                                                    zzU(i26);
                                                                }
                                                                i26++;
                                                                i25 = 2;
                                                            } else {
                                                                zzls zzlsVar2 = this.zzE;
                                                                if (zzlsVar2.zzg || zzlsVar2.zzr >= 500000 || !zzaz(zzlfVar5.zzi()) || !zzax()) {
                                                                    this.zzW = -9223372036854775807L;
                                                                } else if (this.zzW == -9223372036854775807L) {
                                                                    this.zzW = SystemClock.elapsedRealtime();
                                                                } else if (SystemClock.elapsedRealtime() - this.zzW >= 4000) {
                                                                    throw new IllegalStateException("Playback stuck buffering and not loading");
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        this.zzW = -9223372036854775807L;
                                                    }
                                                    boolean z11 = zzax() && this.zzE.zze == 3;
                                                    zzls zzlsVar3 = this.zzE;
                                                    boolean z12 = zzlsVar3.zzp;
                                                    int i27 = zzlsVar3.zze;
                                                    if (i27 != 4 && (z11 || i27 == 2 || (i27 == 3 && this.zzP != 0))) {
                                                        zzac(j7);
                                                    }
                                                    Trace.endSection();
                                                }
                                            }
                                            z = true;
                                        } else {
                                            z = true;
                                        }
                                        zzT();
                                        return z;
                                    case 3:
                                        z8 = true;
                                        zzae((zzkr) message.obj, true);
                                        z = z8;
                                        zzT();
                                        return z;
                                    case 4:
                                        z8 = true;
                                        zzaf((zzbb) message.obj);
                                        zzP(this.zzo.zzc(), true);
                                        z = z8;
                                        zzT();
                                        return z;
                                    case 5:
                                        z8 = true;
                                        this.zzz = (zzmi) message.obj;
                                        z = z8;
                                        zzT();
                                        return z;
                                    case 6:
                                        z8 = true;
                                        zzak(false, true);
                                        z = z8;
                                        zzT();
                                        return z;
                                    case 7:
                                        zzdm zzdmVar = (zzdm) message.obj;
                                        try {
                                            zzY(true, false, true, false);
                                            int i28 = 0;
                                            while (true) {
                                                zzmf[] zzmfVarArr9 = this.zzb;
                                                try {
                                                    if (i28 >= 2) {
                                                        this.zzg.zzd(this.zzu);
                                                        this.zzy.zzd();
                                                        this.zze.zzj();
                                                        zzah(1);
                                                        this.zzj.zzb();
                                                        zzdmVar.zzf();
                                                        return true;
                                                    }
                                                    this.zzc[i28].zzq();
                                                    zzmfVarArr9[i28].zzn();
                                                    i28++;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    Throwable th3 = th;
                                                    this.zzj.zzb();
                                                    zzdmVar.zzf();
                                                    throw th3;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                        break;
                                    case 8:
                                        zzvf zzvfVar = (zzvf) message.obj;
                                        zzlf zzlfVar6 = this.zzr;
                                        if (zzlfVar6.zzx(zzvfVar)) {
                                            zzlc zzlcVarZzi2 = zzlfVar6.zzi();
                                            zzlcVarZzi2.getClass();
                                            if (!zzlcVarZzi2.zze) {
                                                float f = this.zzo.zzc().zzb;
                                                zzls zzlsVar4 = this.zzE;
                                                zzlcVarZzi2.zzl(f, zzlsVar4.zza, zzlsVar4.zzl);
                                            }
                                            zzan(zzlcVarZzi2.zzg.zza, zzlcVarZzi2.zzh(), zzlcVarZzi2.zzi());
                                            if (zzlcVarZzi2 == zzlfVar6.zzj()) {
                                                zzaa(zzlcVarZzi2.zzg.zzb);
                                                zzK();
                                                zzlcVarZzi2.zzh = true;
                                                zzls zzlsVar5 = this.zzE;
                                                zzvh zzvhVar7 = zzlsVar5.zzb;
                                                long j9 = zzlcVarZzi2.zzg.zzb;
                                                this.zzE = zzF(zzvhVar7, j9, zzlsVar5.zzc, j9, false, 5);
                                            }
                                            zzR();
                                        } else {
                                            z8 = true;
                                            zzlc zzlcVarZzk = zzlfVar6.zzk(zzvfVar);
                                            if (zzlcVarZzk != null) {
                                                zzdd.zzf(!zzlcVarZzk.zze);
                                                float f2 = this.zzo.zzc().zzb;
                                                zzls zzlsVar6 = this.zzE;
                                                zzlcVarZzk.zzl(f2, zzlsVar6.zza, zzlsVar6.zzl);
                                                if (zzlfVar6.zzy(zzvfVar)) {
                                                    zzS();
                                                }
                                            }
                                        }
                                        z = z8;
                                        zzT();
                                        return z;
                                    case 9:
                                        zzvf zzvfVar2 = (zzvf) message.obj;
                                        zzlf zzlfVar7 = this.zzr;
                                        if (zzlfVar7.zzx(zzvfVar2)) {
                                            zzlfVar7.zzu(this.zzR);
                                            zzR();
                                        } else if (zzlfVar7.zzy(zzvfVar2)) {
                                            zzS();
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 10:
                                        zzW();
                                        z = true;
                                        zzT();
                                        return z;
                                    case 11:
                                        int i29 = message.arg1;
                                        this.zzM = i29;
                                        int iZzc2 = this.zzr.zzc(this.zzE.zza, i29);
                                        if ((iZzc2 & 1) != 0) {
                                            zzad(true);
                                        } else if ((iZzc2 & 2) != 0) {
                                            zzH();
                                        }
                                        zzN(false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 12:
                                        boolean z13 = message.arg1 != 0;
                                        this.zzN = z13;
                                        int iZzd = this.zzr.zzd(this.zzE.zza, z13);
                                        if ((iZzd & 1) != 0) {
                                            zzad(true);
                                        } else if ((iZzd & 2) != 0) {
                                            zzH();
                                        }
                                        zzN(false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 13:
                                        boolean z14 = message.arg1 != 0;
                                        zzdm zzdmVar2 = (zzdm) message.obj;
                                        if (this.zzO != z14) {
                                            this.zzO = z14;
                                            if (!z14) {
                                                zzmf[] zzmfVarArr10 = this.zzb;
                                                for (int i30 = 0; i30 < 2; i30++) {
                                                    zzmfVarArr10[i30].zzp();
                                                }
                                            }
                                        }
                                        if (zzdmVar2 != null) {
                                            zzdmVar2.zzf();
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 14:
                                        zzlw zzlwVar = (zzlw) message.obj;
                                        if (zzlwVar.zzb() == this.zzk) {
                                            zzaA(zzlwVar);
                                            int i31 = this.zzE.zze;
                                            if (i31 == 3 || i31 == 2) {
                                                this.zzi.zzj(2);
                                            }
                                        } else {
                                            this.zzi.zzc(15, zzlwVar).zza();
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 15:
                                        zzlw zzlwVar2 = (zzlw) message.obj;
                                        Looper looperZzb = zzlwVar2.zzb();
                                        if (looperZzb.getThread().isAlive()) {
                                            this.zzq.zzd(looperZzb, null).zzi(new zzkj(this, zzlwVar2));
                                        } else {
                                            zzea.zzf("TAG", "Trying to send message on a dead thread.");
                                            zzlwVar2.zzh(false);
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 16:
                                        zzP((zzbb) message.obj, false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 17:
                                        zzkn zzknVar = (zzkn) message.obj;
                                        this.zzF.zza(1);
                                        if (zzkn.zza(zzknVar) != -1) {
                                            this.zzQ = new zzkr(new zzly(zzkn.zzc(zzknVar), zzkn.zzd(zzknVar)), zzkn.zza(zzknVar), zzkn.zzb(zzknVar));
                                        }
                                        zzO(this.zzs.zzn(zzkn.zzc(zzknVar), zzkn.zzd(zzknVar)), false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 18:
                                        zzkn zzknVar2 = (zzkn) message.obj;
                                        int iZza2 = message.arg1;
                                        this.zzF.zza(1);
                                        zzlr zzlrVar = this.zzs;
                                        if (iZza2 == -1) {
                                            iZza2 = zzlrVar.zza();
                                        }
                                        zzO(zzlrVar.zzk(iZza2, zzkn.zzc(zzknVar2), zzkn.zzd(zzknVar2)), false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 19:
                                        zzko zzkoVar = (zzko) message.obj;
                                        this.zzF.zza(1);
                                        zzlr zzlrVar2 = this.zzs;
                                        int i32 = zzkoVar.zza;
                                        zzO(zzlrVar2.zzl(0, 0, 0, null), false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 20:
                                        int i33 = message.arg1;
                                        int i34 = message.arg2;
                                        zzxc zzxcVar = (zzxc) message.obj;
                                        this.zzF.zza(1);
                                        zzO(this.zzs.zzm(i33, i34, zzxcVar), false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 21:
                                        zzxc zzxcVar2 = (zzxc) message.obj;
                                        this.zzF.zza(1);
                                        zzO(this.zzs.zzo(zzxcVar2), false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 22:
                                        zzO(this.zzs.zzb(), true);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 23:
                                        this.zzH = message.arg1 != 0;
                                        zzZ();
                                        if (this.zzI) {
                                            zzlf zzlfVar8 = this.zzr;
                                            if (zzlfVar8.zzn() != zzlfVar8.zzj()) {
                                                zzad(true);
                                                zzN(false);
                                            }
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 24:
                                    default:
                                        return false;
                                    case 25:
                                        zzX();
                                        z = true;
                                        zzT();
                                        return z;
                                    case 26:
                                        zzX();
                                        z = true;
                                        zzT();
                                        return z;
                                    case 27:
                                        int i35 = message.arg1;
                                        int i36 = message.arg2;
                                        List list = (List) message.obj;
                                        this.zzF.zza(1);
                                        zzO(this.zzs.zzc(i35, i36, list), false);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 28:
                                        zzix zzixVar = (zzix) message.obj;
                                        this.zzX = zzixVar;
                                        this.zzr.zzw(this.zzE.zza, zzixVar);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 29:
                                        this.zzF.zza(1);
                                        zzY(false, false, false, true);
                                        this.zzg.zzc(this.zzu);
                                        zzah(true != this.zzE.zza.zzo() ? 2 : 4);
                                        zzao();
                                        this.zzs.zzg(this.zzh.zze());
                                        this.zzi.zzj(2);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 30:
                                        Pair pair = (Pair) message.obj;
                                        Object obj = pair.first;
                                        zzdm zzdmVar3 = (zzdm) pair.second;
                                        zzmf[] zzmfVarArr11 = this.zzb;
                                        for (int i37 = 0; i37 < 2; i37++) {
                                            zzmfVarArr11[i37].zzx(obj);
                                        }
                                        int i38 = this.zzE.zze;
                                        if (i38 == 3 || i38 == 2) {
                                            this.zzi.zzj(2);
                                        }
                                        if (zzdmVar3 != null) {
                                            zzdmVar3.zzf();
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 31:
                                        zze zzeVar2 = (zze) message.obj;
                                        int i39 = message.arg1;
                                        this.zze.zzk(zzeVar2);
                                        zzib zzibVar = this.zzy;
                                        if (i39 != 0) {
                                            zzeVar = zzeVar2;
                                        }
                                        zzibVar.zze(zzeVar);
                                        zzao();
                                        z = true;
                                        zzT();
                                        return z;
                                    case 32:
                                        zzai(((Float) message.obj).floatValue());
                                        z = true;
                                        zzT();
                                        return z;
                                    case 33:
                                        int i40 = message.arg1;
                                        zzls zzlsVar7 = this.zzE;
                                        zzaq(zzlsVar7.zzl, i40, zzlsVar7.zzn, zzlsVar7.zzm);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 34:
                                        zzai(this.zzaa);
                                        z = true;
                                        zzT();
                                        return z;
                                    case 35:
                                        zzabo zzaboVar = (zzabo) message.obj;
                                        zzmf[] zzmfVarArr12 = this.zzb;
                                        for (int i41 = 0; i41 < 2; i41++) {
                                            zzmfVarArr12[i41].zzw(zzaboVar);
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 36:
                                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                                        if (!zBooleanValue) {
                                            this.zzC = false;
                                            this.zzi.zzg(37);
                                            zzkr zzkrVar = this.zzD;
                                            if (zzkrVar != null) {
                                                zzae(zzkrVar, false);
                                                this.zzD = null;
                                            }
                                        }
                                        this.zzB = zBooleanValue;
                                        zzG();
                                        z = true;
                                        zzT();
                                        return z;
                                    case 37:
                                        this.zzC = false;
                                        zzkr zzkrVar2 = this.zzD;
                                        if (zzkrVar2 != null) {
                                            zzae(zzkrVar2, false);
                                            this.zzD = null;
                                        }
                                        z = true;
                                        zzT();
                                        return z;
                                    case 38:
                                        this.zzA = (zzmh) message.obj;
                                        zzG();
                                        z = true;
                                        zzT();
                                        return z;
                                }
                            } catch (zzin e3) {
                                zzinVarZza = e3;
                                str = "Playback error";
                                str2 = "ExoPlayerImplInternal";
                            }
                        } catch (RuntimeException e4) {
                            runtimeException = e4;
                            if (!(runtimeException instanceof IllegalStateException) || (runtimeException instanceof IllegalArgumentException)) {
                                i = 1004;
                            } else {
                                i = 1000;
                            }
                            zzin zzinVarZzd = zzin.zzd(runtimeException, i);
                            zzea.zzd("ExoPlayerImplInternal", "Playback error", zzinVarZzd);
                            zzak(true, false);
                            this.zzE = this.zzE.zze(zzinVarZzd);
                        }
                    } catch (zzin e5) {
                        zzinVarZza = e5;
                        str = str3;
                        str2 = str4;
                    } catch (RuntimeException e6) {
                        e = e6;
                        runtimeException = e;
                        if (runtimeException instanceof IllegalStateException) {
                            i = 1004;
                        } else {
                            i = 1004;
                        }
                        zzin zzinVarZzd2 = zzin.zzd(runtimeException, i);
                        zzea.zzd("ExoPlayerImplInternal", "Playback error", zzinVarZzd2);
                        zzak(true, false);
                        this.zzE = this.zzE.zze(zzinVarZzd2);
                    }
                } catch (RuntimeException e7) {
                    e = e7;
                }
            } catch (zzin e8) {
                str = "Playback error";
                str2 = "ExoPlayerImplInternal";
                zzinVarZza = e8;
            }
        } catch (zzaz e9) {
            zzM(e9, e9.zzb == 1 ? true != e9.zza ? 3003 : 3001 : 1000);
        } catch (zzgk e10) {
            zzM(e10, e10.zza);
        } catch (zzsa e11) {
            zzM(e11, e11.zza);
        } catch (zzuh e12) {
            zzM(e12, 1002);
        } catch (IOException e13) {
            zzM(e13, 2000);
        }
    }

    public final Looper zze() {
        return this.zzk;
    }

    private final long zzA(long j) {
        zzlc zzlcVarZzi = this.zzr.zzi();
        if (zzlcVarZzi == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzR - zzlcVarZzi.zze()));
    }

    private final long zzB(zzvh zzvhVar, long j, boolean z) throws zzin {
        zzlf zzlfVar = this.zzr;
        return zzC(zzvhVar, j, zzlfVar.zzj() != zzlfVar.zzn(), z);
    }

    @CheckResult
    private final zzls zzF(zzvh zzvhVar, long j, long j2, long j3, boolean z, int i) {
        List listZzn;
        zzxk zzxkVar;
        zzze zzzeVar;
        zzlc zzlcVarZzj;
        int i2 = 0;
        this.zzU = (!this.zzU && j == this.zzE.zzs && zzvhVar.equals(this.zzE.zzb)) ? false : true;
        zzZ();
        zzls zzlsVar = this.zzE;
        zzxk zzxkVar2 = zzlsVar.zzh;
        zzze zzzeVar2 = zzlsVar.zzi;
        List list = zzlsVar.zzj;
        if (this.zzs.zzj()) {
            zzlf zzlfVar = this.zzr;
            zzlc zzlcVarZzj2 = zzlfVar.zzj();
            zzxk zzxkVarZzh = zzlcVarZzj2 == null ? zzxk.zza : zzlcVarZzj2.zzh();
            zzze zzzeVarZzi = zzlcVarZzj2 == null ? this.zzf : zzlcVarZzj2.zzi();
            zzyw[] zzywVarArr = zzzeVarZzi.zzc;
            zzfyc zzfycVar = new zzfyc();
            boolean z2 = false;
            for (zzyw zzywVar : zzywVarArr) {
                if (zzywVar != null) {
                    zzav zzavVar = zzywVar.zza(0).zzl;
                    if (zzavVar == null) {
                        zzfycVar.zzf(new zzav(-9223372036854775807L, new zzau[0]));
                    } else {
                        zzfycVar.zzf(zzavVar);
                        z2 = true;
                    }
                }
            }
            zzfyf zzfyfVarZzi = z2 ? zzfycVar.zzi() : zzfyf.zzn();
            if (zzlcVarZzj2 != null) {
                zzld zzldVar = zzlcVarZzj2.zzg;
                if (zzldVar.zzc != j2) {
                    zzlcVarZzj2.zzg = zzldVar.zza(j2);
                }
            }
            if (zzlfVar.zzj() == zzlfVar.zzn() && (zzlcVarZzj = zzlfVar.zzj()) != null) {
                zzze zzzeVarZzi2 = zzlcVarZzj.zzi();
                while (true) {
                    zzmf[] zzmfVarArr = this.zzb;
                    if (i2 >= 2) {
                        break;
                    }
                    if (zzzeVarZzi2.zzb(i2)) {
                        if (zzmfVarArr[i2].zzb() != 1) {
                            break;
                        }
                        int i3 = zzzeVarZzi2.zzb[i2].zzb;
                    }
                    i2++;
                }
            }
            listZzn = zzfyfVarZzi;
            zzxkVar = zzxkVarZzh;
            zzzeVar = zzzeVarZzi;
        } else if (zzvhVar.equals(this.zzE.zzb)) {
            listZzn = list;
            zzxkVar = zzxkVar2;
            zzzeVar = zzzeVar2;
        } else {
            zzzeVar = this.zzf;
            zzxkVar = zzxk.zza;
            listZzn = zzfyf.zzn();
        }
        if (z) {
            this.zzF.zzc(i);
        }
        return this.zzE.zzc(zzvhVar, j, j2, j3, zzz(), zzxkVar, zzzeVar, listZzn);
    }

    private final void zzH() {
        if (this.zzx && zzau()) {
            zzmf[] zzmfVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                zzmf zzmfVar = zzmfVarArr[i];
                int iZza = zzmfVar.zza();
                zzmfVar.zzf(this.zzo);
                this.zzP -= iZza - zzmfVar.zza();
            }
            this.zzY = -9223372036854775807L;
        }
    }

    private final void zzJ(zzlc zzlcVar, int i, boolean z, long j) throws zzin {
        zzmf zzmfVar = this.zzb[i];
        if (zzmfVar.zzK()) {
            return;
        }
        boolean z2 = zzlcVar == this.zzr.zzj();
        zzze zzzeVarZzi = zzlcVar.zzi();
        zzme zzmeVar = zzzeVarZzi.zzb[i];
        zzyw zzywVar = zzzeVarZzi.zzc[i];
        boolean z3 = zzax() && this.zzE.zze == 3;
        boolean z4 = !z && z3;
        this.zzP++;
        zzmfVar.zzg(zzmeVar, zzywVar, zzlcVar.zzc[i], this.zzR, z4, z2, j, zzlcVar.zze(), zzlcVar.zzg.zza, this.zzo);
        zzmfVar.zzi(11, new zzkm(this), zzlcVar);
        if (z3 && z2) {
            zzmfVar.zzz();
        }
    }

    private final void zzK() throws zzin {
        zzL(new boolean[2], this.zzr.zzn().zzf());
    }

    private final void zzL(boolean[] zArr, long j) throws zzin {
        zzmf[] zzmfVarArr;
        zzlc zzlcVarZzn = this.zzr.zzn();
        zzze zzzeVarZzi = zzlcVarZzn.zzi();
        int i = 0;
        while (true) {
            zzmfVarArr = this.zzb;
            if (i >= 2) {
                break;
            }
            if (!zzzeVarZzi.zzb(i)) {
                zzmfVarArr[i].zzp();
            }
            i++;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (zzzeVarZzi.zzb(i2) && !zzmfVarArr[i2].zzJ(zzlcVarZzn)) {
                zzJ(zzlcVarZzn, i2, zArr[i2], j);
            }
        }
    }

    private final void zzM(IOException iOException, int i) {
        zzlf zzlfVar = this.zzr;
        zzin zzinVarZzc = zzin.zzc(iOException, i);
        zzlc zzlcVarZzj = zzlfVar.zzj();
        if (zzlcVarZzj != null) {
            zzinVarZzc = zzinVarZzc.zza(zzlcVarZzj.zzg.zza);
        }
        zzea.zzd("ExoPlayerImplInternal", "Playback error", zzinVarZzc);
        zzak(false, false);
        this.zzE = this.zzE.zze(zzinVarZzc);
    }

    private final void zzN(boolean z) {
        zzlc zzlcVarZzi = this.zzr.zzi();
        zzvh zzvhVar = zzlcVarZzi == null ? this.zzE.zzb : zzlcVarZzi.zzg.zza;
        boolean z2 = !this.zzE.zzk.equals(zzvhVar);
        if (z2) {
            this.zzE = this.zzE.zzb(zzvhVar);
        }
        zzls zzlsVar = this.zzE;
        zzlsVar.zzq = zzlcVarZzi == null ? zzlsVar.zzs : zzlcVarZzi.zzc();
        this.zzE.zzr = zzz();
        if ((z2 || z) && zzlcVarZzi != null && zzlcVarZzi.zze) {
            zzan(zzlcVarZzi.zzg.zza, zzlcVarZzi.zzh(), zzlcVarZzi.zzi());
        }
    }

    /* JADX WARN: Code duplicated, block: B:191:0x035f */
    /* JADX WARN: Code duplicated, block: B:192:0x0365 */
    /* JADX WARN: Code duplicated, block: B:199:0x0382 */
    /* JADX WARN: Code duplicated, block: B:201:0x038c */
    /* JADX WARN: Code duplicated, block: B:207:0x039f */
    /* JADX WARN: Code duplicated, block: B:211:0x03ad */
    /* JADX WARN: Code duplicated, block: B:215:0x03d8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67, types: [int] */
    /* JADX WARN: Type inference failed for: r1v80 */
    private final void zzO(zzbl zzblVar, boolean z) throws Throwable {
        zzvh zzvhVar;
        zzbj zzbjVar;
        int i;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int iZzg;
        int i4;
        long jLongValue;
        zzvh zzvhVar2;
        boolean z4;
        boolean z5;
        zzvh zzvhVarZzi;
        long jZzB;
        int i5;
        boolean z6;
        long j;
        int iZzg2;
        boolean z7;
        boolean z8;
        boolean z9;
        int i6;
        Throwable th;
        int i7;
        Object obj;
        long j2;
        Object obj2;
        boolean z10;
        boolean z11;
        zzls zzlsVar = this.zzE;
        zzkr zzkrVar = this.zzQ;
        int i8 = this.zzM;
        boolean z12 = this.zzN;
        boolean z13 = false;
        if (zzblVar.zzo()) {
            zzvhVarZzi = zzls.zzi();
            z6 = false;
            j = -9223372036854775807L;
            i5 = 1;
            z5 = true;
            jZzB = 0;
        } else {
            zzbj zzbjVar2 = this.zzm;
            zzvh zzvhVar3 = zzlsVar.zzb;
            Object obj3 = zzvhVar3.zza;
            boolean zZzaw = zzaw(zzlsVar, zzbjVar2);
            long jLongValue2 = (zzvhVar3.zzb() || zZzaw) ? zzlsVar.zzc : zzlsVar.zzs;
            long j3 = jLongValue2;
            zzbk zzbkVar = this.zzl;
            if (zzkrVar != null) {
                zzvhVar = zzvhVar3;
                Pair pairZzE = zzE(zzblVar, zzkrVar, true, i8, z12, zzbkVar, zzbjVar2);
                if (pairZzE == null) {
                    iZzg2 = zzblVar.zzg(z12);
                    obj3 = obj3;
                    jLongValue2 = j3;
                    zzbjVar = zzbjVar2;
                    i6 = 1;
                    z8 = false;
                    z9 = false;
                } else {
                    if (zzkrVar.zzc == -9223372036854775807L) {
                        zzbjVar = zzbjVar2;
                        iZzg2 = zzblVar.zzn(pairZzE.first, zzbjVar).zzc;
                        obj3 = obj3;
                        jLongValue2 = j3;
                        z7 = false;
                    } else {
                        zzbjVar = zzbjVar2;
                        obj3 = pairZzE.first;
                        jLongValue2 = ((Long) pairZzE.second).longValue();
                        iZzg2 = -1;
                        z7 = true;
                    }
                    z8 = zzlsVar.zze == 4;
                    z9 = z7;
                    i6 = 0;
                }
                i3 = i6;
                z3 = z9;
                i2 = iZzg2;
                z2 = z8;
                i = -1;
            } else {
                zzvhVar = zzvhVar3;
                zzbjVar = zzbjVar2;
                zzbl zzblVar2 = zzlsVar.zza;
                if (zzblVar2.zzo()) {
                    iZzg = zzblVar.zzg(z12);
                    i2 = iZzg;
                    i = -1;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                } else if (zzblVar.zza(obj3) == -1) {
                    int iZzd = zzd(zzbkVar, zzbjVar, i8, z12, obj3, zzblVar2, zzblVar);
                    if (iZzd == -1) {
                        iZzd = zzblVar.zzg(z12);
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    i3 = i4;
                    obj3 = obj3;
                    jLongValue2 = j3;
                    z2 = false;
                    z3 = false;
                    i2 = iZzd;
                    i = -1;
                } else if (j3 == -9223372036854775807L) {
                    iZzg = zzblVar.zzn(obj3, zzbjVar).zzc;
                    i2 = iZzg;
                    i = -1;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                } else if (zZzaw) {
                    zzblVar2.zzn(obj3, zzbjVar);
                    zzbkVar = zzbkVar;
                    if (zzblVar2.zze(zzbjVar.zzc, zzbkVar, 0L).zzn == zzblVar2.zza(obj3)) {
                        Pair pairZzl = zzblVar.zzl(zzbkVar, zzbjVar, zzblVar.zzn(obj3, zzbjVar).zzc, j3);
                        obj3 = pairZzl.first;
                        jLongValue2 = ((Long) pairZzl.second).longValue();
                    } else {
                        obj3 = obj3;
                        jLongValue2 = j3;
                    }
                    i = -1;
                    i2 = -1;
                    z2 = false;
                    i3 = 0;
                    z3 = true;
                } else {
                    i = -1;
                    i2 = -1;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                }
            }
            if (i2 != i) {
                Pair pairZzl2 = zzblVar.zzl(zzbkVar, zzbjVar, i2, -9223372036854775807L);
                obj3 = pairZzl2.first;
                jLongValue = ((Long) pairZzl2.second).longValue();
                jLongValue2 = -9223372036854775807L;
            } else {
                jLongValue = jLongValue2;
            }
            zzvh zzvhVarZzq = this.zzr.zzq(zzblVar, obj3, jLongValue);
            int i9 = zzvhVarZzq.zze;
            if (i9 != -1) {
                zzvhVar2 = zzvhVar;
                int i10 = zzvhVar2.zze;
                if (i10 == -1 || i9 < i10) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                zzvhVar2 = zzvhVar;
                z4 = true;
            }
            boolean z14 = obj3.equals(obj3) && !zzvhVar2.zzb() && !zzvhVarZzq.zzb() && z4;
            zzbj zzbjVarZzn = zzblVar.zzn(obj3, zzbjVar);
            if (!zZzaw && j3 == jLongValue2 && obj3.equals(zzvhVarZzq.zza)) {
                if (zzvhVar2.zzb()) {
                    zzbjVarZzn.zzk(zzvhVar2.zzb);
                }
                if (zzvhVarZzq.zzb()) {
                    zzbjVarZzn.zzk(zzvhVarZzq.zzb);
                }
            }
            z5 = true;
            if (true == z14) {
                zzvhVarZzq = zzvhVar2;
            }
            if (zzvhVarZzq.zzb()) {
                if (zzvhVarZzq.equals(zzvhVar2)) {
                    jLongValue = zzlsVar.zzs;
                } else {
                    zzblVar.zzn(zzvhVarZzq.zza, zzbjVar);
                    if (zzvhVarZzq.zzc == zzbjVar.zze(zzvhVarZzq.zzb)) {
                        zzbjVar.zzh();
                    }
                    jLongValue = 0;
                }
            }
            zzvhVarZzi = zzvhVarZzq;
            jZzB = jLongValue;
            i5 = i3;
            z6 = z3;
            long j4 = jLongValue2;
            z13 = z2;
            j = j4;
        }
        boolean z15 = (this.zzE.zzb.equals(zzvhVarZzi) && jZzB == this.zzE.zzs) ? false : z5;
        int i11 = 2;
        try {
            if (i5 != 0) {
                try {
                    if (this.zzE.zze != (z5 ? 1 : 0)) {
                        i5 = 4;
                        try {
                            zzah(4);
                        } catch (Throwable th2) {
                            th = th2;
                            i7 = 4;
                            obj = null;
                            zzls zzlsVar2 = this.zzE;
                            zzbl zzblVar3 = zzlsVar2.zza;
                            zzvh zzvhVar4 = zzlsVar2.zzb;
                            if (true != z6) {
                                j2 = -9223372036854775807L;
                            } else {
                                j2 = jZzB;
                            }
                            zzas(zzblVar, zzvhVarZzi, zzblVar3, zzvhVar4, j2, false);
                            if (z15 || j != this.zzE.zzc) {
                                zzls zzlsVar3 = this.zzE;
                                obj2 = zzlsVar3.zzb.zza;
                                zzbl zzblVar4 = zzlsVar3.zza;
                                boolean z16 = (z15 || !z || zzblVar4.zzo() || zzblVar4.zzn(obj2, this.zzm).zzf) ? false : true;
                                long j5 = this.zzE.zzd;
                                if (zzblVar.zza(obj2) != -1) {
                                    i7 = 3;
                                }
                                this.zzE = zzF(zzvhVarZzi, jZzB, j, j5, z16, i7);
                            }
                            zzZ();
                            zzab(zzblVar, this.zzE.zza);
                            this.zzE = this.zzE.zzg(zzblVar);
                            if (!zzblVar.zzo()) {
                                this.zzQ = obj;
                            }
                            zzN(false);
                            this.zzi.zzj(2);
                            throw th;
                        }
                    } else {
                        i5 = 4;
                    }
                    z10 = false;
                    zzY(false, false, false, z5);
                } catch (Throwable th3) {
                    th = th3;
                    obj = null;
                    i7 = 4;
                }
            } else {
                i5 = 4;
                z10 = false;
            }
            zzmf[] zzmfVarArr = this.zzb;
            for (?? r1 = z10; r1 < 2; r1++) {
                zzmfVarArr[r1].zzv(zzblVar);
            }
            try {
                if (z15) {
                    i7 = i5;
                    z11 = z10;
                    if (!zzblVar.zzo()) {
                        zzlf zzlfVar = this.zzr;
                        for (zzlc zzlcVarZzj = zzlfVar.zzj(); zzlcVarZzj != null; zzlcVarZzj = zzlcVarZzj.zzg()) {
                            if (zzlcVarZzj.zzg.zza.equals(zzvhVarZzi)) {
                                zzlcVarZzj.zzg = zzlfVar.zzp(zzblVar, zzlcVarZzj.zzg);
                                zzlcVarZzj.zzr();
                            }
                        }
                        jZzB = zzB(zzvhVarZzi, jZzB, z13);
                    }
                } else {
                    zzlf zzlfVar2 = this.zzr;
                    i7 = i5;
                    z11 = z10;
                    try {
                        int iZzb = zzlfVar2.zzb(zzblVar, this.zzR, zzlfVar2.zzn() == null ? 0L : zzy(zzlfVar2.zzn()), (!zzau() || zzlfVar2.zzm() == null) ? 0L : zzy(zzlfVar2.zzm()));
                        if ((iZzb & 1) != 0) {
                            zzad(z11);
                            i11 = 2;
                        } else {
                            i11 = 2;
                            if ((iZzb & 2) != 0) {
                                zzH();
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = null;
                        zzls zzlsVar4 = this.zzE;
                        zzbl zzblVar5 = zzlsVar4.zza;
                        zzvh zzvhVar5 = zzlsVar4.zzb;
                        if (true != z6) {
                            j2 = -9223372036854775807L;
                        } else {
                            j2 = jZzB;
                        }
                        zzas(zzblVar, zzvhVarZzi, zzblVar5, zzvhVar5, j2, false);
                        if (z15) {
                            zzls zzlsVar5 = this.zzE;
                            obj2 = zzlsVar5.zzb.zza;
                            zzbl zzblVar6 = zzlsVar5.zza;
                            if (z15) {
                            }
                            long j6 = this.zzE.zzd;
                            if (zzblVar.zza(obj2) != -1) {
                                i7 = 3;
                            }
                            this.zzE = zzF(zzvhVarZzi, jZzB, j, j6, z16, i7);
                        } else {
                            zzls zzlsVar6 = this.zzE;
                            obj2 = zzlsVar6.zzb.zza;
                            zzbl zzblVar7 = zzlsVar6.zza;
                            if (z15) {
                            }
                            long j7 = this.zzE.zzd;
                            if (zzblVar.zza(obj2) != -1) {
                                i7 = 3;
                            }
                            this.zzE = zzF(zzvhVarZzi, jZzB, j, j7, z16, i7);
                        }
                        zzZ();
                        zzab(zzblVar, this.zzE.zza);
                        this.zzE = this.zzE.zzg(zzblVar);
                        if (!zzblVar.zzo()) {
                            this.zzQ = obj;
                        }
                        zzN(false);
                        this.zzi.zzj(2);
                        throw th;
                    }
                }
                zzls zzlsVar7 = this.zzE;
                zzbl zzblVar8 = zzlsVar7.zza;
                zzvh zzvhVar6 = zzlsVar7.zzb;
                long j8 = true != z6 ? -9223372036854775807L : jZzB;
                int i12 = i11;
                zzas(zzblVar, zzvhVarZzi, zzblVar8, zzvhVar6, j8, false);
                if (z15 || j != this.zzE.zzc) {
                    zzls zzlsVar8 = this.zzE;
                    Object obj4 = zzlsVar8.zzb.zza;
                    zzbl zzblVar9 = zzlsVar8.zza;
                    boolean z17 = (!z15 || !z || zzblVar9.zzo() || zzblVar9.zzn(obj4, this.zzm).zzf) ? z11 : true;
                    long j9 = this.zzE.zzd;
                    if (zzblVar.zza(obj4) != -1) {
                        i7 = 3;
                    }
                    this.zzE = zzF(zzvhVarZzi, jZzB, j, j9, z17, i7);
                }
                zzZ();
                zzab(zzblVar, this.zzE.zza);
                this.zzE = this.zzE.zzg(zzblVar);
                if (!zzblVar.zzo()) {
                    this.zzQ = null;
                }
                zzN(z11);
                this.zzi.zzj(i12);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            i7 = i5;
            obj = null;
        }
    }

    private final void zzP(zzbb zzbbVar, boolean z) throws zzin {
        zzQ(zzbbVar, zzbbVar.zzb, true, z);
    }

    private final void zzQ(zzbb zzbbVar, float f, boolean z, boolean z2) throws zzin {
        int i;
        if (z) {
            if (z2) {
                this.zzF.zza(1);
            }
            zzls zzlsVar = this.zzE;
            this.zzE = new zzls(zzlsVar.zza, zzlsVar.zzb, zzlsVar.zzc, zzlsVar.zzd, zzlsVar.zze, zzlsVar.zzf, zzlsVar.zzg, zzlsVar.zzh, zzlsVar.zzi, zzlsVar.zzj, zzlsVar.zzk, zzlsVar.zzl, zzlsVar.zzm, zzlsVar.zzn, zzbbVar, zzlsVar.zzq, zzlsVar.zzr, zzlsVar.zzs, zzlsVar.zzt, false);
        }
        float f2 = zzbbVar.zzb;
        zzlc zzlcVarZzj = this.zzr.zzj();
        while (true) {
            i = 0;
            if (zzlcVarZzj == null) {
                break;
            }
            zzyw[] zzywVarArr = zzlcVarZzj.zzi().zzc;
            int length = zzywVarArr.length;
            while (i < length) {
                zzyw zzywVar = zzywVarArr[i];
                i++;
            }
            zzlcVarZzj = zzlcVarZzj.zzg();
        }
        zzmf[] zzmfVarArr = this.zzb;
        while (i < 2) {
            zzmfVarArr[i].zzt(f, f2);
            i++;
        }
    }

    private final void zzR() {
        long jZze;
        long jZze2;
        zzlf zzlfVar;
        boolean zZzh;
        zzlf zzlfVar2 = this.zzr;
        if (zzaz(zzlfVar2.zzi())) {
            zzlc zzlcVarZzi = zzlfVar2.zzi();
            long jZzA = zzA(zzlcVarZzi.zzd());
            if (zzlcVarZzi == zzlfVar2.zzj()) {
                jZze = this.zzR;
                jZze2 = zzlcVarZzi.zze();
            } else {
                jZze = this.zzR - zzlcVarZzi.zze();
                jZze2 = zzlcVarZzi.zzg.zzb;
            }
            zzlfVar = zzlfVar2;
            zzkw zzkwVar = new zzkw(this.zzu, this.zzE.zza, zzlcVarZzi.zzg.zza, jZze - jZze2, jZzA, this.zzo.zzc().zzb, this.zzE.zzl, this.zzJ, zzay(this.zzE.zza, zzlcVarZzi.zzg.zza) ? this.zzac.zzb() : -9223372036854775807L, this.zzK);
            zzkx zzkxVar = this.zzg;
            zZzh = zzkxVar.zzh(zzkwVar);
            zzlc zzlcVarZzj = zzlfVar.zzj();
            if (!zZzh && zzlcVarZzj.zze && jZzA < 500000 && this.zzn > 0) {
                zzlcVarZzj.zza.zzh(this.zzE.zzs, false);
                zZzh = zzkxVar.zzh(zzkwVar);
            }
        } else {
            zzlfVar = zzlfVar2;
            zZzh = false;
        }
        this.zzL = zZzh;
        if (zZzh) {
            zzlc zzlcVarZzi2 = zzlfVar.zzi();
            zzlcVarZzi2.getClass();
            zzky zzkyVar = new zzky();
            zzkyVar.zze(this.zzR - zzlcVarZzi2.zze());
            zzkyVar.zzf(this.zzo.zzc().zzb);
            zzkyVar.zzd(this.zzK);
            zzlcVarZzi2.zzk(new zzla(zzkyVar, null));
        }
        zzam();
    }

    private final void zzS() {
        zzlf zzlfVar = this.zzr;
        zzlfVar.zzt();
        zzlc zzlcVarZzl = zzlfVar.zzl();
        if (zzlcVarZzl != null) {
            if (!zzlcVarZzl.zzd || zzlcVarZzl.zze) {
                zzvf zzvfVar = zzlcVarZzl.zza;
                if (zzvfVar.zzp()) {
                    return;
                }
                if (this.zzg.zzi(this.zzE.zza, zzlcVarZzl.zzg.zza, zzlcVarZzl.zze ? zzvfVar.zzb() : 0L)) {
                    if (!zzlcVarZzl.zzd) {
                        zzlcVarZzl.zzm(this, zzlcVarZzl.zzg.zzb);
                        return;
                    }
                    zzky zzkyVar = new zzky();
                    zzkyVar.zze(this.zzR - zzlcVarZzl.zze());
                    zzkyVar.zzf(this.zzo.zzc().zzb);
                    zzkyVar.zzd(this.zzK);
                    zzlcVarZzl.zzk(new zzla(zzkyVar, null));
                }
            }
        }
    }

    private final void zzT() {
        this.zzF.zzb(this.zzE);
        if (zzkq.zzd(this.zzF)) {
            zzjj zzjjVar = this.zzab;
            zzkh.zzI(zzjjVar.zza, this.zzF);
            this.zzF = new zzkq(this.zzE);
        }
    }

    private final void zzU(int i) throws IOException, zzin {
        zzmf zzmfVar = this.zzb[i];
        try {
            zzlc zzlcVarZzj = this.zzr.zzj();
            zzlcVarZzj.getClass();
            zzmfVar.zzm(zzlcVarZzj);
        } catch (IOException | RuntimeException e) {
            zzmfVar.zzb();
            throw e;
        }
    }

    private final void zzV(int i, boolean z) {
        boolean[] zArr = this.zzd;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.zzw.zzi(new zzki(this, i, z));
        }
    }

    private final void zzW() throws zzin {
        boolean z;
        zzil zzilVar = this.zzo;
        float f = zzilVar.zzc().zzb;
        zzlf zzlfVar = this.zzr;
        zzlc zzlcVarZzj = zzlfVar.zzj();
        zzlc zzlcVarZzn = zzlfVar.zzn();
        zzze zzzeVar = null;
        boolean z2 = true;
        while (zzlcVarZzj != null && zzlcVarZzj.zze) {
            zzls zzlsVar = this.zzE;
            zzze zzzeVarZzj = zzlcVarZzj.zzj(f, zzlsVar.zza, zzlsVar.zzl);
            zzze zzzeVar2 = zzlcVarZzj == zzlfVar.zzj() ? zzzeVarZzj : zzzeVar;
            zzze zzzeVarZzi = zzlcVarZzj.zzi();
            boolean z3 = false;
            if (zzzeVarZzi != null) {
                zzyw[] zzywVarArr = zzzeVarZzj.zzc;
                if (zzzeVarZzi.zzc.length == zzywVarArr.length) {
                    int i = 0;
                    while (true) {
                        if (i >= zzywVarArr.length) {
                            if (zzlcVarZzj != zzlcVarZzn) {
                                z3 = true;
                            }
                            z2 &= z3;
                            zzlcVarZzj = zzlcVarZzj.zzg();
                            zzzeVar = zzzeVar2;
                        } else if (zzzeVarZzj.zza(zzzeVarZzi, i)) {
                            i++;
                        }
                    }
                }
            }
            int i2 = 2;
            if (z2) {
                zzlc zzlcVarZzj2 = zzlfVar.zzj();
                int iZza = zzlfVar.zza(zzlcVarZzj2) & 1;
                zzmf[] zzmfVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzzeVar2.getClass();
                long jZzb = zzlcVarZzj2.zzb(zzzeVar2, this.zzE.zzs, 1 == iZza, zArr);
                zzls zzlsVar2 = this.zzE;
                boolean z4 = (zzlsVar2.zze == 4 || jZzb == zzlsVar2.zzs) ? false : true;
                zzls zzlsVar3 = this.zzE;
                this.zzE = zzF(zzlsVar3.zzb, jZzb, zzlsVar3.zzc, zzlsVar3.zzd, z4, 5);
                if (z4) {
                    zzaa(jZzb);
                }
                zzH();
                i2 = 2;
                boolean[] zArr2 = new boolean[2];
                for (int i3 = 0; i3 < 2; i3++) {
                    int iZza2 = zzmfVarArr[i3].zza();
                    zArr2[i3] = zzmfVarArr[i3].zzK();
                    zzmfVarArr[i3].zzj(zzlcVarZzj2.zzc[i3], zzilVar, this.zzR, zArr[i3]);
                    if (iZza2 - zzmfVarArr[i3].zza() > 0) {
                        zzV(i3, false);
                    }
                    this.zzP -= iZza2 - zzmfVarArr[i3].zza();
                }
                zzL(zArr2, this.zzR);
                z = true;
                zzlcVarZzj2.zzh = true;
            } else {
                zzlfVar.zza(zzlcVarZzj);
                if (zzlcVarZzj.zze) {
                    long jMax = Math.max(zzlcVarZzj.zzg.zzb, this.zzR - zzlcVarZzj.zze());
                    if (this.zzx && zzau() && zzlfVar.zzm() == zzlcVarZzj) {
                        zzH();
                    }
                    zzlcVarZzj.zza(zzzeVarZzj, jMax, false);
                }
                z = true;
            }
            zzN(z);
            if (this.zzE.zze != 4) {
                zzR();
                zzar();
                this.zzi.zzj(i2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00df */
    private final void zzY(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        long j;
        long j2;
        zzvh zzvhVar;
        zzbl zzblVar;
        this.zzi.zzg(2);
        this.zzC = false;
        this.zzD = null;
        this.zzV = null;
        zzat(false, true);
        this.zzo.zzi();
        this.zzR = 1000000000000L;
        try {
            zzI();
        } catch (zzin | RuntimeException e) {
            zzea.zzd("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            zzmf[] zzmfVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                try {
                    zzmfVarArr[i].zzp();
                } catch (RuntimeException e2) {
                    zzea.zzd("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.zzP = 0;
        zzls zzlsVar = this.zzE;
        zzvh zzvhVar2 = zzlsVar.zzb;
        long j3 = zzlsVar.zzs;
        long j4 = (this.zzE.zzb.zzb() || zzaw(this.zzE, this.zzm)) ? this.zzE.zzc : this.zzE.zzs;
        if (z2) {
            this.zzQ = null;
            Pair pairZzD = zzD(this.zzE.zza);
            zzvhVar2 = (zzvh) pairZzD.first;
            long jLongValue = ((Long) pairZzD.second).longValue();
            z5 = zzvhVar2.equals(this.zzE.zzb) ? false : true;
            j = jLongValue;
            j2 = -9223372036854775807L;
        } else {
            z5 = false;
            j = j3;
            j2 = j4;
        }
        zzlf zzlfVar = this.zzr;
        zzlfVar.zzs();
        this.zzL = false;
        zzbl zzblVarZzx = this.zzE.zza;
        if (z3 && (zzblVarZzx instanceof zzly)) {
            zzblVarZzx = ((zzly) zzblVarZzx).zzx(this.zzs.zzq());
            if (zzvhVar2.zzb != -1) {
                Object obj = zzvhVar2.zza;
                zzbj zzbjVar = this.zzm;
                zzblVarZzx.zzn(obj, zzbjVar);
                zzbk zzbkVar = this.zzl;
                zzblVarZzx.zze(zzbjVar.zzc, zzbkVar, 0L);
                if (zzbkVar.zzb()) {
                    zzblVar = zzblVarZzx;
                    zzvhVar = new zzvh(obj, zzvhVar2.zzd);
                } else {
                    zzvhVar = zzvhVar2;
                    zzblVar = zzblVarZzx;
                }
            } else {
                zzvhVar = zzvhVar2;
                zzblVar = zzblVarZzx;
            }
        } else {
            zzvhVar = zzvhVar2;
            zzblVar = zzblVarZzx;
        }
        zzls zzlsVar2 = this.zzE;
        int i2 = zzlsVar2.zze;
        zzin zzinVar = z4 ? null : zzlsVar2.zzf;
        zzxk zzxkVar = z5 ? zzxk.zza : zzlsVar2.zzh;
        zzze zzzeVar = z5 ? this.zzf : zzlsVar2.zzi;
        List listZzn = z5 ? zzfyf.zzn() : zzlsVar2.zzj;
        zzls zzlsVar3 = this.zzE;
        this.zzE = new zzls(zzblVar, zzvhVar, j2, j, i2, zzinVar, false, zzxkVar, zzzeVar, listZzn, zzvhVar, zzlsVar3.zzl, zzlsVar3.zzm, zzlsVar3.zzn, zzlsVar3.zzo, j, 0L, j, 0L, false);
        if (z3) {
            zzlfVar.zzv();
            this.zzs.zzh();
        }
    }

    private final void zzZ() {
        zzlc zzlcVarZzj = this.zzr.zzj();
        boolean z = false;
        if (zzlcVarZzj != null && zzlcVarZzj.zzg.zzi && this.zzH) {
            z = true;
        }
        this.zzI = z;
    }

    private final void zzaa(long j) throws zzin {
        zzlc zzlcVarZzj = this.zzr.zzj();
        long jZze = j + (zzlcVarZzj == null ? 1000000000000L : zzlcVarZzj.zze());
        this.zzR = jZze;
        this.zzo.zzf(jZze);
        zzmf[] zzmfVarArr = this.zzb;
        for (int i = 0; i < 2; i++) {
            zzmfVarArr[i].zzq(zzlcVarZzj, this.zzR);
        }
        for (zzlc zzlcVarZzj2 = r0.zzj(); zzlcVarZzj2 != null; zzlcVarZzj2 = zzlcVarZzj2.zzg()) {
            for (zzyw zzywVar : zzlcVarZzj2.zzi().zzc) {
            }
        }
    }

    private final void zzac(long j) {
        this.zzi.zzk(2, j + ((this.zzE.zze != 3 || zzax()) ? zza : 1000L));
    }

    private final void zzad(boolean z) throws zzin {
        zzvh zzvhVar = this.zzr.zzj().zzg.zza;
        long jZzC = zzC(zzvhVar, this.zzE.zzs, true, false);
        if (jZzC != this.zzE.zzs) {
            zzls zzlsVar = this.zzE;
            this.zzE = zzF(zzvhVar, jZzC, zzlsVar.zzc, zzlsVar.zzd, z, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0113 */
    /* JADX WARN: Code duplicated, block: B:59:0x0115 */
    /* JADX WARN: Code duplicated, block: B:63:0x011e */
    /* JADX WARN: Code duplicated, block: B:64:0x0120 */
    private final void zzae(zzkr zzkrVar, boolean z) throws Throwable {
        long jLongValue;
        long j;
        boolean z2;
        zzvh zzvhVar;
        Throwable th;
        long j2;
        long jZza;
        boolean z3;
        long jZzB;
        boolean z4;
        long j3;
        zzls zzlsVar;
        int i;
        this.zzF.zza(z ? 1 : 0);
        if (this.zzC) {
            this.zzD = zzkrVar;
            return;
        }
        zzbl zzblVar = this.zzE.zza;
        int i2 = this.zzM;
        boolean z5 = this.zzN;
        zzbk zzbkVar = this.zzl;
        zzbj zzbjVar = this.zzm;
        Pair pairZzE = zzE(zzblVar, zzkrVar, true, i2, z5, zzbkVar, zzbjVar);
        if (pairZzE == null) {
            Pair pairZzD = zzD(this.zzE.zza);
            zzvhVar = (zzvh) pairZzD.first;
            jLongValue = ((Long) pairZzD.second).longValue();
            z2 = !this.zzE.zza.zzo();
            j = -9223372036854775807L;
        } else {
            Object obj = pairZzE.first;
            jLongValue = ((Long) pairZzE.second).longValue();
            long j4 = zzkrVar.zzc;
            j = j4 == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            zzvh zzvhVarZzq = this.zzr.zzq(this.zzE.zza, obj, jLongValue);
            if (zzvhVarZzq.zzb()) {
                this.zzE.zza.zzn(zzvhVarZzq.zza, zzbjVar);
                if (zzbjVar.zze(zzvhVarZzq.zzb) == zzvhVarZzq.zzc) {
                    zzbjVar.zzh();
                }
                jLongValue = 0;
                zzvhVar = zzvhVarZzq;
                z2 = true;
            } else {
                z2 = j4 == -9223372036854775807L;
                zzvhVar = zzvhVarZzq;
            }
        }
        try {
            if (this.zzE.zza.zzo()) {
                this.zzQ = zzkrVar;
                j3 = jLongValue;
            } else if (pairZzE == null) {
                if (this.zzE.zze != 1) {
                    zzah(4);
                }
                zzY(false, true, false, true);
                j3 = jLongValue;
            } else if (zzvhVar.equals(this.zzE.zzb)) {
                zzlc zzlcVarZzj = this.zzr.zzj();
                if (zzlcVarZzj == null || !zzlcVarZzj.zze || jLongValue == 0) {
                    jZza = jLongValue;
                } else {
                    zzvf zzvfVar = zzlcVarZzj.zza;
                    long j5 = zzbkVar.zzm;
                    if (this.zzB && j5 != -9223372036854775807L) {
                        Double d = this.zzA.zzc;
                    }
                    jZza = zzvfVar.zza(jLongValue, this.zzz);
                }
                if (zzex.zzv(jZza) == zzex.zzv(this.zzE.zzs) && ((i = (zzlsVar = this.zzE).zze) == 2 || i == 3)) {
                    j3 = zzlsVar.zzs;
                } else {
                    this.zzC = this.zzB;
                    if (this.zzE.zze == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jZzB = zzB(zzvhVar, jZza, z3);
                    if (jLongValue != jZzB) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z2 |= z4;
                    try {
                        zzls zzlsVar2 = this.zzE;
                        zzbl zzblVar2 = zzlsVar2.zza;
                        zzas(zzblVar2, zzvhVar, zzblVar2, zzlsVar2.zzb, j, true);
                        j3 = jZzB;
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = jZzB;
                        this.zzE = zzF(zzvhVar, j2, j, j2, z2, 2);
                        throw th;
                    }
                }
            } else {
                jZza = jLongValue;
                this.zzC = this.zzB;
                if (this.zzE.zze == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jZzB = zzB(zzvhVar, jZza, z3);
                if (jLongValue != jZzB) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z2 |= z4;
                try {
                    zzls zzlsVar3 = this.zzE;
                    zzbl zzblVar3 = zzlsVar3.zza;
                    zzas(zzblVar3, zzvhVar, zzblVar3, zzlsVar3.zzb, j, true);
                    j3 = jZzB;
                } catch (Throwable th3) {
                    th = th3;
                    j2 = jZzB;
                    this.zzE = zzF(zzvhVar, j2, j, j2, z2, 2);
                    throw th;
                }
            }
            this.zzE = zzF(zzvhVar, j3, j, j3, z2, 2);
        } catch (Throwable th4) {
            th = th4;
            j2 = jLongValue;
        }
    }

    private final void zzaf(zzbb zzbbVar) {
        this.zzi.zzg(16);
        this.zzo.zzg(zzbbVar);
    }

    private final void zzag(boolean z, int i, boolean z2, int i2) throws zzin {
        this.zzF.zza(z2 ? 1 : 0);
        zzap(z, i, i2);
    }

    private final void zzah(int i) {
        zzls zzlsVar = this.zzE;
        if (zzlsVar.zze != i) {
            if (i != 2) {
                this.zzW = -9223372036854775807L;
            }
            this.zzE = zzlsVar.zzf(i);
        }
    }

    private final void zzai(float f) throws zzin {
        this.zzaa = f;
        float fZza = f * this.zzy.zza();
        int i = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zzmfVarArr[i].zzy(fZza);
            i++;
        }
    }

    private final void zzaj() throws zzin {
        zzlc zzlcVarZzj = this.zzr.zzj();
        if (zzlcVarZzj == null) {
            return;
        }
        zzze zzzeVarZzi = zzlcVarZzj.zzi();
        int i = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            if (zzzeVarZzi.zzb(i)) {
                zzmfVarArr[i].zzz();
            }
            i++;
        }
    }

    private final void zzal() throws zzin {
        this.zzo.zzi();
        int i = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zzmfVarArr[i].zzB();
            i++;
        }
    }

    private final void zzam() {
        zzlc zzlcVarZzi = this.zzr.zzi();
        boolean z = false;
        if (this.zzL || (zzlcVarZzi != null && zzlcVarZzi.zza.zzp())) {
            z = true;
        }
        zzls zzlsVar = this.zzE;
        if (z != zzlsVar.zzg) {
            this.zzE = zzlsVar.zza(z);
        }
    }

    private final void zzan(zzvh zzvhVar, zzxk zzxkVar, zzze zzzeVar) {
        long jZze;
        long jZze2;
        zzlf zzlfVar = this.zzr;
        zzlc zzlcVarZzi = zzlfVar.zzi();
        zzlcVarZzi.getClass();
        if (zzlcVarZzi == zzlfVar.zzj()) {
            jZze = this.zzR;
            jZze2 = zzlcVarZzi.zze();
        } else {
            jZze = this.zzR - zzlcVarZzi.zze();
            jZze2 = zzlcVarZzi.zzg.zzb;
        }
        this.zzg.zzf(new zzkw(this.zzu, this.zzE.zza, zzvhVar, jZze - jZze2, zzA(zzlcVarZzi.zzc()), this.zzo.zzc().zzb, this.zzE.zzl, this.zzJ, zzay(this.zzE.zza, zzlcVarZzi.zzg.zza) ? this.zzac.zzb() : -9223372036854775807L, this.zzK), zzxkVar, zzzeVar.zzc);
    }

    private final void zzao() throws zzin {
        zzls zzlsVar = this.zzE;
        zzap(zzlsVar.zzl, zzlsVar.zzn, zzlsVar.zzm);
    }

    private final void zzap(boolean z, int i, int i2) throws zzin {
        zzaq(z, this.zzy.zzb(z, this.zzE.zze), i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a6, code lost:
    
        r12 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzar() throws com.google.android.gms.internal.ads.zzin {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzar():void");
    }

    private final void zzat(boolean z, boolean z2) {
        this.zzJ = z;
        long jElapsedRealtime = -9223372036854775807L;
        if (z && !z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.zzK = jElapsedRealtime;
    }

    private final boolean zzau() {
        if (!this.zzx) {
            return false;
        }
        zzmf[] zzmfVarArr = this.zzb;
        for (int i = 0; i < 2; i++) {
            if (zzmfVarArr[i].zzH()) {
                return true;
            }
        }
        return false;
    }

    private final boolean zzav() {
        zzlc zzlcVarZzj = this.zzr.zzj();
        long j = zzlcVarZzj.zzg.zze;
        if (!zzlcVarZzj.zze) {
            return false;
        }
        if (j == -9223372036854775807L || this.zzE.zzs < j) {
            return true;
        }
        return !zzax();
    }

    private static boolean zzaw(zzls zzlsVar, zzbj zzbjVar) {
        zzvh zzvhVar = zzlsVar.zzb;
        zzbl zzblVar = zzlsVar.zza;
        return zzblVar.zzo() || zzblVar.zzn(zzvhVar.zza, zzbjVar).zzf;
    }

    private final boolean zzax() {
        zzls zzlsVar = this.zzE;
        return zzlsVar.zzl && zzlsVar.zzn == 0;
    }

    private final long zzx(zzbl zzblVar, Object obj, long j) {
        int i = zzblVar.zzn(obj, this.zzm).zzc;
        zzbk zzbkVar = this.zzl;
        zzblVar.zze(i, zzbkVar, 0L);
        if (zzbkVar.zzf == -9223372036854775807L || !zzbkVar.zzb() || !zzbkVar.zzi) {
            return -9223372036854775807L;
        }
        long j2 = zzbkVar.zzg;
        String str = zzex.zza;
        return zzex.zzs((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - zzbkVar.zzf) - j;
    }

    private final long zzy(zzlc zzlcVar) {
        if (zzlcVar == null) {
            return 0L;
        }
        long jZze = zzlcVar.zze();
        if (zzlcVar.zze) {
            int i = 0;
            while (true) {
                zzmf[] zzmfVarArr = this.zzb;
                if (i >= 2) {
                    break;
                }
                if (zzmfVarArr[i].zzJ(zzlcVar)) {
                    long jZzd = zzmfVarArr[i].zzd(zzlcVar);
                    if (jZzd == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jZze = Math.max(jZzd, jZze);
                }
                i++;
            }
        }
        return jZze;
    }

    private final long zzz() {
        return zzA(this.zzE.zzq);
    }

    public final void zza(int i) {
        this.zzi.zzd(33, i, 0).zza();
    }

    public final void zzb(float f) {
        this.zzi.zzj(34);
    }

    public final void zzc(zzbb zzbbVar) {
        this.zzi.zzc(16, zzbbVar).zza();
    }

    public final void zzcT(long j, long j2, zzz zzzVar, @Nullable MediaFormat mediaFormat) {
        if (this.zzC) {
            this.zzi.zzb(37).zza();
        }
    }

    public final /* bridge */ /* synthetic */ void zzi(zzxb zzxbVar) {
        this.zzi.zzc(9, (zzvf) zzxbVar).zza();
    }

    public final void zzj() {
        zzdt zzdtVar = this.zzi;
        zzdtVar.zzg(2);
        zzdtVar.zzj(22);
    }

    public final void zzk(zzvf zzvfVar) {
        this.zzi.zzc(8, zzvfVar).zza();
    }

    public final void zzl() {
        this.zzi.zzj(10);
    }

    public final void zzm() {
        this.zzi.zzb(29).zza();
    }

    public final void zzn(zzbl zzblVar, int i, long j) {
        this.zzi.zzc(3, new zzkr(zzblVar, i, j)).zza();
    }

    public final void zzo(zzlw zzlwVar) {
        if (!this.zzG && this.zzk.getThread().isAlive()) {
            this.zzi.zzc(14, zzlwVar).zza();
        } else {
            zzea.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzlwVar.zzh(false);
        }
    }

    public final void zzp(zze zzeVar, boolean z) {
        this.zzi.zze(31, 0, 0, zzeVar).zza();
    }

    public final void zzq(boolean z, int i, int i2) {
        this.zzi.zzd(1, z ? 1 : 0, (i2 << 4) | 1).zza();
    }

    public final void zzr(zzmh zzmhVar) {
        this.zzi.zzc(38, zzmhVar).zza();
    }

    public final void zzt() {
        this.zzi.zzb(6).zza();
    }

    public final boolean zzu() {
        if (this.zzG || !this.zzk.getThread().isAlive()) {
            return true;
        }
        this.zzG = true;
        zzdm zzdmVar = new zzdm(this.zzq);
        this.zzi.zzc(7, zzdmVar).zza();
        return zzdmVar.zzc(this.zzt);
    }

    public final boolean zzv(@Nullable Object obj, long j) {
        if (this.zzG || !this.zzk.getThread().isAlive()) {
            return true;
        }
        zzdm zzdmVar = new zzdm(this.zzq);
        this.zzi.zzc(30, new Pair(obj, zzdmVar)).zza();
        if (j != -9223372036854775807L) {
            return zzdmVar.zzc(j);
        }
        return true;
    }

    public final void zzw(List list, int i, long j, zzxc zzxcVar) {
        this.zzi.zzc(17, new zzkn(list, zzxcVar, i, j, null)).zza();
    }

    private final long zzC(zzvh zzvhVar, long j, boolean z, boolean z2) throws zzin {
        zzal();
        zzat(false, true);
        if (z2 || this.zzE.zze == 3) {
            zzah(2);
        }
        zzlf zzlfVar = this.zzr;
        zzlc zzlcVarZzj = zzlfVar.zzj();
        zzlc zzlcVarZzg = zzlcVarZzj;
        while (zzlcVarZzg != null && !zzvhVar.equals(zzlcVarZzg.zzg.zza)) {
            zzlcVarZzg = zzlcVarZzg.zzg();
        }
        if (z || zzlcVarZzj != zzlcVarZzg || (zzlcVarZzg != null && zzlcVarZzg.zze() + j < 0)) {
            zzI();
            if (zzlcVarZzg != null) {
                while (zzlfVar.zzj() != zzlcVarZzg) {
                    zzlfVar.zze();
                }
                zzlfVar.zza(zzlcVarZzg);
                zzlcVarZzg.zzq(1000000000000L);
                zzK();
                zzlcVarZzg.zzh = true;
            }
        }
        zzH();
        if (zzlcVarZzg != null) {
            zzlfVar.zza(zzlcVarZzg);
            if (!zzlcVarZzg.zze) {
                zzlcVarZzg.zzg = zzlcVarZzg.zzg.zzb(j);
            } else if (zzlcVarZzg.zzf) {
                zzvf zzvfVar = zzlcVarZzg.zza;
                j = zzvfVar.zze(j);
                zzvfVar.zzh(j - this.zzn, false);
            }
            zzaa(j);
            zzR();
        } else {
            zzlfVar.zzs();
            zzaa(j);
        }
        zzN(false);
        this.zzi.zzj(2);
        return j;
    }

    private final Pair zzD(zzbl zzblVar) {
        long j = 0;
        if (zzblVar.zzo()) {
            return Pair.create(zzls.zzi(), 0L);
        }
        int iZzg = zzblVar.zzg(this.zzN);
        zzbk zzbkVar = this.zzl;
        zzbj zzbjVar = this.zzm;
        Pair pairZzl = zzblVar.zzl(zzbkVar, zzbjVar, iZzg, -9223372036854775807L);
        zzvh zzvhVarZzq = this.zzr.zzq(zzblVar, pairZzl.first, 0L);
        long jLongValue = ((Long) pairZzl.second).longValue();
        if (zzvhVarZzq.zzb()) {
            zzblVar.zzn(zzvhVarZzq.zza, zzbjVar);
            if (zzvhVarZzq.zzc == zzbjVar.zze(zzvhVarZzq.zzb)) {
                zzbjVar.zzh();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(zzvhVarZzq, Long.valueOf(j));
    }

    private final void zzX() throws zzin {
        zzW();
        zzad(true);
    }

    private static final void zzaA(zzlw zzlwVar) throws zzin {
        zzlwVar.zzi();
        try {
            zzlwVar.zzc().zzu(zzlwVar.zza(), zzlwVar.zzg());
        } finally {
            zzlwVar.zzh(true);
        }
    }

    private final void zzab(zzbl zzblVar, zzbl zzblVar2) {
        if (zzblVar.zzo() && zzblVar2.zzo()) {
            return;
        }
        ArrayList arrayList = this.zzp;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzkp) arrayList.get(size)).zzb;
            String str = zzex.zza;
            throw null;
        }
    }

    private final void zzas(zzbl zzblVar, zzvh zzvhVar, zzbl zzblVar2, zzvh zzvhVar2, long j, boolean z) throws zzin {
        Object obj;
        zzbb zzbbVar;
        if (!zzay(zzblVar, zzvhVar)) {
            if (zzvhVar.zzb()) {
                zzbbVar = zzbb.zza;
            } else {
                zzbbVar = this.zzE.zzo;
            }
            if (!this.zzo.zzc().equals(zzbbVar)) {
                zzaf(zzbbVar);
                zzQ(this.zzE.zzo, zzbbVar.zzb, false, false);
                return;
            }
            return;
        }
        Object obj2 = zzvhVar.zza;
        zzbj zzbjVar = this.zzm;
        int i = zzblVar.zzn(obj2, zzbjVar).zzc;
        zzbk zzbkVar = this.zzl;
        zzblVar.zze(i, zzbkVar, 0L);
        zzig zzigVar = this.zzac;
        zzaj zzajVar = zzbkVar.zzj;
        String str = zzex.zza;
        zzigVar.zzd(zzajVar);
        if (j != -9223372036854775807L) {
            zzigVar.zze(zzx(zzblVar, obj2, j));
            return;
        }
        Object obj3 = zzbkVar.zzb;
        if (!zzblVar2.zzo()) {
            obj = zzblVar2.zze(zzblVar2.zzn(zzvhVar2.zza, zzbjVar).zzc, zzbkVar, 0L).zzb;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        zzigVar.zze(-9223372036854775807L);
    }

    private final boolean zzay(zzbl zzblVar, zzvh zzvhVar) {
        if (!zzvhVar.zzb() && !zzblVar.zzo()) {
            int i = zzblVar.zzn(zzvhVar.zza, this.zzm).zzc;
            zzbk zzbkVar = this.zzl;
            zzblVar.zze(i, zzbkVar, 0L);
            if (zzbkVar.zzb() && zzbkVar.zzi && zzbkVar.zzf != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void zzg(zzkt zzktVar, zzlw zzlwVar) {
        try {
            zzaA(zzlwVar);
        } catch (zzin e) {
            zzea.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    public final void zzs(float f) {
        this.zzi.zzc(32, Float.valueOf(f)).zza();
    }
}
