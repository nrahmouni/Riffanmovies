package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhay extends zzgxn {
    public static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzgxn zzd;
    private final zzgxn zze;
    private final int zzf;
    private final int zzg;

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxn)) {
            return false;
        }
        zzgxn zzgxnVar = (zzgxn) obj;
        int i = this.zzc;
        if (i != zzgxnVar.zzd()) {
            return false;
        }
        if (i == 0) {
            return true;
        }
        int iZzr = zzr();
        int iZzr2 = zzgxnVar.zzr();
        if (iZzr != 0 && iZzr2 != 0 && iZzr != iZzr2) {
            return false;
        }
        zzhax zzhaxVar = null;
        zzhaw zzhawVar = new zzhaw(this, zzhaxVar);
        zzgxj next = zzhawVar.next();
        zzhaw zzhawVar2 = new zzhaw(zzgxnVar, zzhaxVar);
        zzgxj next2 = zzhawVar2.next();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int iZzd = next.zzd() - i2;
            int iZzd2 = next2.zzd() - i3;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i2 == 0 ? next.zzg(next2, i3, iMin) : next2.zzg(next, i2, iMin))) {
                return false;
            }
            i4 += iMin;
            if (i4 >= i) {
                if (i4 == i) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzd) {
                next = zzhawVar.next();
                i2 = 0;
            } else {
                i2 += iMin;
                next = next;
            }
            if (iMin == iZzd2) {
                next2 = zzhawVar2.next();
                i3 = 0;
            } else {
                i3 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final ByteBuffer zzn() {
        throw null;
    }

    public static int zzc(int i) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    @Override // com.google.android.gms.internal.ads.zzgxn, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzhau(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final byte zza(int i) {
        zzgxn.zzy(i, this.zzc);
        return zzb(i);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final byte zzb(int i) {
        int i2 = this.zzf;
        return i < i2 ? this.zzd.zzb(i) : this.zze.zzb(i - i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            this.zzd.zze(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.zze.zze(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.zzd.zze(bArr, i, i2, i6);
            this.zze.zze(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final int zzi(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzi(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zze.zzi(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zze.zzi(this.zzd.zzi(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final int zzj(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzj(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zze.zzj(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zze.zzj(this.zzd.zzj(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final zzgxn zzk(int i, int i2) {
        int i3 = this.zzc;
        int iZzq = zzgxn.zzq(i, i2, i3);
        if (iZzq == 0) {
            return zzgxn.zzb;
        }
        if (iZzq == i3) {
            return this;
        }
        int i4 = this.zzf;
        if (i2 <= i4) {
            return this.zzd.zzk(i, i2);
        }
        int i5 = i2 - i4;
        if (i >= i4) {
            return this.zze.zzk(i - i4, i5);
        }
        zzgxn zzgxnVar = this.zzd;
        return new zzhay(zzgxnVar.zzk(i, zzgxnVar.zzd()), this.zze.zzk(0, i5));
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final zzgxt zzl() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        zzgxs zzgxsVar = null;
        zzhaw zzhawVar = new zzhaw(this, null);
        while (zzhawVar.hasNext()) {
            arrayList.add(zzhawVar.next().zzn());
        }
        int i = zzgxt.zze;
        int i2 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i2 = byteBuffer.hasArray() ? i2 | 1 : byteBuffer.isDirect() ? i2 | 2 : i2 | 4;
        }
        return i2 == 2 ? new zzgxp(arrayList, iRemaining, true, zzgxsVar) : zzgxt.zzG(new zzgzl(arrayList), 4096);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final String zzm(Charset charset) {
        return new String(zzA(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final void zzo(zzgxe zzgxeVar) throws IOException {
        this.zzd.zzo(zzgxeVar);
        this.zze.zzo(zzgxeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    public final boolean zzp() {
        zzgxn zzgxnVar = this.zzd;
        zzgxn zzgxnVar2 = this.zze;
        return zzgxnVar2.zzj(zzgxnVar.zzj(0, 0, this.zzf), 0, zzgxnVar2.zzd()) == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxn
    /* JADX INFO: renamed from: zzs */
    public final zzgxi iterator() {
        return new zzhau(this);
    }

    private zzhay(zzgxn zzgxnVar, zzgxn zzgxnVar2) {
        this.zzd = zzgxnVar;
        this.zze = zzgxnVar2;
        int iZzd = zzgxnVar.zzd();
        this.zzf = iZzd;
        this.zzc = iZzd + zzgxnVar2.zzd();
        this.zzg = Math.max(zzgxnVar.zzf(), zzgxnVar2.zzf()) + 1;
    }

    public static zzgxn zzC(zzgxn zzgxnVar, zzgxn zzgxnVar2) {
        if (zzgxnVar2.zzd() == 0) {
            return zzgxnVar;
        }
        if (zzgxnVar.zzd() == 0) {
            return zzgxnVar2;
        }
        int iZzd = zzgxnVar.zzd() + zzgxnVar2.zzd();
        if (iZzd < 128) {
            return zzD(zzgxnVar, zzgxnVar2);
        }
        if (zzgxnVar instanceof zzhay) {
            zzhay zzhayVar = (zzhay) zzgxnVar;
            zzgxn zzgxnVar3 = zzhayVar.zze;
            if (zzgxnVar3.zzd() + zzgxnVar2.zzd() < 128) {
                return new zzhay(zzhayVar.zzd, zzD(zzgxnVar3, zzgxnVar2));
            }
            zzgxn zzgxnVar4 = zzhayVar.zzd;
            if (zzgxnVar4.zzf() > zzgxnVar3.zzf() && zzhayVar.zzg > zzgxnVar2.zzf()) {
                return new zzhay(zzgxnVar4, new zzhay(zzgxnVar3, zzgxnVar2));
            }
        }
        if (iZzd >= zzc(Math.max(zzgxnVar.zzf(), zzgxnVar2.zzf()) + 1)) {
            return new zzhay(zzgxnVar, zzgxnVar2);
        }
        return zzhav.zza(new zzhav(null), zzgxnVar, zzgxnVar2);
    }

    private static zzgxn zzD(zzgxn zzgxnVar, zzgxn zzgxnVar2) {
        int iZzd = zzgxnVar.zzd();
        int iZzd2 = zzgxnVar2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        zzgxnVar.zzz(bArr, 0, 0, iZzd);
        zzgxnVar2.zzz(bArr, 0, iZzd, iZzd2);
        return new zzgxk(bArr);
    }
}
