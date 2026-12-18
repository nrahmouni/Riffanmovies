package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgyb implements zzhca {
    private final zzgya zza;

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzN(i, (zzgxn) list.get(i2));
        }
    }

    public static zzgyb zza(zzgya zzgyaVar) {
        zzgyb zzgybVar = zzgyaVar.zze;
        return zzgybVar != null ? zzgybVar : new zzgyb(zzgyaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgzv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzgzv zzgzvVar = (zzgzv) list;
        if (!z) {
            while (i2 < zzgzvVar.size()) {
                this.zza.zzj(i, zzgzvVar.zza(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgzvVar.size(); i6++) {
            zzgzvVar.zza(i6);
            i5 += 8;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgzvVar.size()) {
            zzgyaVar2.zzk(zzgzvVar.zza(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzB(int i, int i2) throws IOException {
        this.zza.zzt(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyw)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzgya zzgyaVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzgyaVar.zzt(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar2 = this.zza;
            zzgyaVar2.zzs(i, 2);
            int iZzD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iZzD += zzgya.zzD((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzgyaVar2.zzu(iZzD);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzgyaVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzgyw zzgywVar = (zzgyw) list;
        if (!z) {
            while (i2 < zzgywVar.size()) {
                zzgya zzgyaVar3 = this.zza;
                int iZzd = zzgywVar.zzd(i2);
                zzgyaVar3.zzt(i, (iZzd >> 31) ^ (iZzd + iZzd));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar4 = this.zza;
        zzgyaVar4.zzs(i, 2);
        int iZzD2 = 0;
        for (int i4 = 0; i4 < zzgywVar.size(); i4++) {
            int iZzd2 = zzgywVar.zzd(i4);
            iZzD2 += zzgya.zzD((iZzd2 >> 31) ^ (iZzd2 + iZzd2));
        }
        zzgyaVar4.zzu(iZzD2);
        while (i2 < zzgywVar.size()) {
            int iZzd3 = zzgywVar.zzd(i2);
            zzgyaVar4.zzu((iZzd3 >> 31) ^ (iZzd3 + iZzd3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzD(int i, long j) throws IOException {
        this.zza.zzv(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgzv)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzgya zzgyaVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzgyaVar.zzv(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar2 = this.zza;
            zzgyaVar2.zzs(i, 2);
            int iZzE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iZzE += zzgya.zzE((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzgyaVar2.zzu(iZzE);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzgyaVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzgzv zzgzvVar = (zzgzv) list;
        if (!z) {
            while (i2 < zzgzvVar.size()) {
                zzgya zzgyaVar3 = this.zza;
                long jZza = zzgzvVar.zza(i2);
                zzgyaVar3.zzv(i, (jZza >> 63) ^ (jZza + jZza));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar4 = this.zza;
        zzgyaVar4.zzs(i, 2);
        int iZzE2 = 0;
        for (int i4 = 0; i4 < zzgzvVar.size(); i4++) {
            long jZza2 = zzgzvVar.zza(i4);
            iZzE2 += zzgya.zzE((jZza2 >> 63) ^ (jZza2 + jZza2));
        }
        zzgyaVar4.zzu(iZzE2);
        while (i2 < zzgzvVar.size()) {
            long jZza3 = zzgzvVar.zza(i2);
            zzgyaVar4.zzw((jZza3 >> 63) ^ (jZza3 + jZza3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    @Deprecated
    public final void zzF(int i) throws IOException {
        this.zza.zzs(i, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzG(int i, String str) throws IOException {
        this.zza.zzq(i, str);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzH(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgzs)) {
            while (i2 < list.size()) {
                this.zza.zzq(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        while (i2 < list.size()) {
            Object objZzc = zzgzsVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzq(i, (String) objZzc);
            } else {
                this.zza.zzN(i, (zzgxn) objZzc);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzI(int i, int i2) throws IOException {
        this.zza.zzt(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzt(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int iZzD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzD += zzgya.zzD(((Integer) list.get(i3)).intValue());
            }
            zzgyaVar.zzu(iZzD);
            while (i2 < list.size()) {
                zzgyaVar.zzu(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgyw zzgywVar = (zzgyw) list;
        if (!z) {
            while (i2 < zzgywVar.size()) {
                this.zza.zzt(i, zzgywVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int iZzD2 = 0;
        for (int i4 = 0; i4 < zzgywVar.size(); i4++) {
            iZzD2 += zzgya.zzD(zzgywVar.zzd(i4));
        }
        zzgyaVar2.zzu(iZzD2);
        while (i2 < zzgywVar.size()) {
            zzgyaVar2.zzu(zzgywVar.zzd(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzK(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgzv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int iZzE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzE += zzgya.zzE(((Long) list.get(i3)).longValue());
            }
            zzgyaVar.zzu(iZzE);
            while (i2 < list.size()) {
                zzgyaVar.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzgzv zzgzvVar = (zzgzv) list;
        if (!z) {
            while (i2 < zzgzvVar.size()) {
                this.zza.zzv(i, zzgzvVar.zza(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int iZzE2 = 0;
        for (int i4 = 0; i4 < zzgzvVar.size(); i4++) {
            iZzE2 += zzgya.zzE(zzgzvVar.zza(i4));
        }
        zzgyaVar2.zzu(iZzE2);
        while (i2 < zzgzvVar.size()) {
            zzgyaVar2.zzw(zzgzvVar.zza(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzM(i, z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$znv64g
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgxd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzM(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzL(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzgxd zzgxdVar = (zzgxd) list;
        if (!z) {
            while (i2 < zzgxdVar.size()) {
                this.zza.zzM(i, zzgxdVar.zzh(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgxdVar.size(); i6++) {
            zzgxdVar.zzh(i6);
            i5++;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgxdVar.size()) {
            zzgyaVar2.zzL(zzgxdVar.zzh(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzd(int i, zzgxn zzgxnVar) throws IOException {
        this.zza.zzN(i, zzgxnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzj(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyc)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzgyc zzgycVar = (zzgyc) list;
        if (!z) {
            while (i2 < zzgycVar.size()) {
                this.zza.zzj(i, Double.doubleToRawLongBits(zzgycVar.zzd(i2)));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgycVar.size(); i6++) {
            zzgycVar.zzd(i6);
            i5 += 8;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgycVar.size()) {
            zzgyaVar2.zzk(Double.doubleToRawLongBits(zzgycVar.zzd(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    @Deprecated
    public final void zzh(int i) throws IOException {
        this.zza.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzj(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int iZzE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzE += zzgya.zzE(((Integer) list.get(i3)).intValue());
            }
            zzgyaVar.zzu(iZzE);
            while (i2 < list.size()) {
                zzgyaVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgyw zzgywVar = (zzgyw) list;
        if (!z) {
            while (i2 < zzgywVar.size()) {
                this.zza.zzl(i, zzgywVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int iZzE2 = 0;
        for (int i4 = 0; i4 < zzgywVar.size(); i4++) {
            iZzE2 += zzgya.zzE(zzgywVar.zzd(i4));
        }
        zzgyaVar2.zzu(iZzE2);
        while (i2 < zzgywVar.size()) {
            zzgyaVar2.zzm(zzgywVar.zzd(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzl(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgyw zzgywVar = (zzgyw) list;
        if (!z) {
            while (i2 < zzgywVar.size()) {
                this.zza.zzh(i, zzgywVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgywVar.size(); i6++) {
            zzgywVar.zzd(i6);
            i5 += 4;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgywVar.size()) {
            zzgyaVar2.zzi(zzgywVar.zzd(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzm(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzn(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgzv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzgzv zzgzvVar = (zzgzv) list;
        if (!z) {
            while (i2 < zzgzvVar.size()) {
                this.zza.zzj(i, zzgzvVar.zza(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgzvVar.size(); i6++) {
            zzgzvVar.zza(i6);
            i5 += 8;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgzvVar.size()) {
            zzgyaVar2.zzk(zzgzvVar.zza(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzo(int i, float f) throws IOException {
        this.zza.zzh(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzp(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgym)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzi(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzgym zzgymVar = (zzgym) list;
        if (!z) {
            while (i2 < zzgymVar.size()) {
                this.zza.zzh(i, Float.floatToRawIntBits(zzgymVar.zzd(i2)));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgymVar.size(); i6++) {
            zzgymVar.zzd(i6);
            i5 += 4;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgymVar.size()) {
            zzgyaVar2.zzi(Float.floatToRawIntBits(zzgymVar.zzd(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzq(int i, Object obj, zzhaz zzhazVar) throws IOException {
        zzgya zzgyaVar = this.zza;
        zzgyaVar.zzs(i, 3);
        zzhazVar.zzj((zzhag) obj, zzgyaVar.zze);
        zzgyaVar.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzr(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzs(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int iZzE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzE += zzgya.zzE(((Integer) list.get(i3)).intValue());
            }
            zzgyaVar.zzu(iZzE);
            while (i2 < list.size()) {
                zzgyaVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgyw zzgywVar = (zzgyw) list;
        if (!z) {
            while (i2 < zzgywVar.size()) {
                this.zza.zzl(i, zzgywVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int iZzE2 = 0;
        for (int i4 = 0; i4 < zzgywVar.size(); i4++) {
            iZzE2 += zzgya.zzE(zzgywVar.zzd(i4));
        }
        zzgyaVar2.zzu(iZzE2);
        while (i2 < zzgywVar.size()) {
            zzgyaVar2.zzm(zzgywVar.zzd(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzt(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzu(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgzv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int iZzE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzE += zzgya.zzE(((Long) list.get(i3)).longValue());
            }
            zzgyaVar.zzu(iZzE);
            while (i2 < list.size()) {
                zzgyaVar.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzgzv zzgzvVar = (zzgzv) list;
        if (!z) {
            while (i2 < zzgzvVar.size()) {
                this.zza.zzv(i, zzgzvVar.zza(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int iZzE2 = 0;
        for (int i4 = 0; i4 < zzgzvVar.size(); i4++) {
            iZzE2 += zzgya.zzE(zzgzvVar.zza(i4));
        }
        zzgyaVar2.zzu(iZzE2);
        while (i2 < zzgzvVar.size()) {
            zzgyaVar2.zzw(zzgzvVar.zza(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzv(int i, Object obj, zzhaz zzhazVar) throws IOException {
        this.zza.zzn(i, (zzhag) obj, zzhazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzw(int i, Object obj) throws IOException {
        if (obj instanceof zzgxn) {
            this.zza.zzp(i, (zzgxn) obj);
        } else {
            this.zza.zzo(i, (zzhag) obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzx(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgyw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzgya zzgyaVar = this.zza;
            zzgyaVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzgyaVar.zzu(i3);
            while (i2 < list.size()) {
                zzgyaVar.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgyw zzgywVar = (zzgyw) list;
        if (!z) {
            while (i2 < zzgywVar.size()) {
                this.zza.zzh(i, zzgywVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzgya zzgyaVar2 = this.zza;
        zzgyaVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgywVar.size(); i6++) {
            zzgywVar.zzd(i6);
            i5 += 4;
        }
        zzgyaVar2.zzu(i5);
        while (i2 < zzgywVar.size()) {
            zzgyaVar2.zzi(zzgywVar.zzd(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzz(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    private zzgyb(zzgya zzgyaVar) {
        zzgzi.zzc(zzgyaVar, "output");
        this.zza = zzgyaVar;
        zzgyaVar.zze = this;
    }
}
