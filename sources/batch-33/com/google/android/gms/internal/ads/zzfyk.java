package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzfyk extends zzfya implements Set {
    private transient zzfyf zza;

    public static int zzh(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            zzfve.zzf(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static zzfyk zzm(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? zzv(length, (Object[]) objArr.clone()) : new zzgai(objArr[0]);
        }
        return zzfzx.zza;
    }

    public static zzfyk zzp(Object obj, Object obj2) {
        return zzv(2, obj, obj2);
    }

    public static zzfyk zzq(Object obj, Object obj2, Object obj3) {
        return zzv(3, obj, obj2, obj3);
    }

    public static zzfyk zzr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return zzv(5, obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzw(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    @Override // com.google.android.gms.internal.ads.zzfya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zze */
    public abstract zzgal iterator();

    public boolean zzu() {
        return false;
    }

    public static zzfyj zzj(int i) {
        return new zzfyj(i, true);
    }

    public static zzfyk zzl(Collection collection) {
        if ((collection instanceof zzfyk) && !(collection instanceof SortedSet)) {
            zzfyk zzfykVar = (zzfyk) collection;
            if (!zzfykVar.zzf()) {
                return zzfykVar;
            }
        }
        Object[] array = collection.toArray();
        return zzv(array.length, array);
    }

    public static zzfyk zzn() {
        return zzfzx.zza;
    }

    public static zzfyk zzo(Object obj) {
        return new zzgai(obj);
    }

    @SafeVarargs
    public static zzfyk zzs(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        Object[] objArr2 = new Object[9];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, 3);
        return zzv(9, objArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzfyk zzv(int i, Object... objArr) {
        if (i == 0) {
            return zzfzx.zza;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzgai(obj);
        }
        int iZzh = zzh(i);
        Object[] objArr2 = new Object[iZzh];
        int i2 = iZzh - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            zzfzp.zza(obj2, i5);
            int iHashCode = obj2.hashCode();
            int iZza = zzfxx.zza(iHashCode);
            while (true) {
                int i6 = iZza & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iZza++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzgai(obj4);
        }
        if (zzh(i4) < iZzh / 2) {
            return zzv(i4, objArr);
        }
        if (zzw(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new zzfzx(objArr, i3, objArr2, i2, i4);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzfyk) && zzu() && ((zzfyk) obj).zzu() && hashCode() != obj.hashCode()) {
            return false;
        }
        return zzgah.zzd(this, obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfya
    public zzfyf zzd() {
        zzfyf zzfyfVar = this.zza;
        if (zzfyfVar != null) {
            return zzfyfVar;
        }
        zzfyf zzfyfVarZzi = zzi();
        this.zza = zzfyfVarZzi;
        return zzfyfVarZzi;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzgah.zza(this);
    }

    public zzfyf zzi() {
        Object[] array = toArray();
        int i = zzfyf.zzd;
        return zzfyf.zzj(array, array.length);
    }
}
