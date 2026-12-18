package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgap extends zzgar {
    private zzgap(zzgan zzganVar, Character ch) {
        super(zzganVar, ch);
        zzfve.zze(zzganVar.zzf.length == 64);
    }

    @Override // com.google.android.gms.internal.ads.zzgar, com.google.android.gms.internal.ads.zzgas
    public final void zzc(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzfve.zzk(0, i2, bArr.length);
        for (int i4 = i2; i4 >= 3; i4 -= 3) {
            int i5 = i3 + 1;
            int i6 = bArr[i3] & 255;
            int i7 = bArr[i5] & 255;
            int i8 = i5 + 1;
            int i9 = bArr[i8] & 255;
            zzgan zzganVar = this.zzb;
            int i10 = (i6 << 16) | (i7 << 8) | i9;
            appendable.append(zzganVar.zza(i10 >>> 18));
            appendable.append(zzganVar.zza((i10 >>> 12) & 63));
            appendable.append(zzganVar.zza((i10 >>> 6) & 63));
            appendable.append(zzganVar.zza(i10 & 63));
            i3 = i8 + 1;
        }
        if (i3 < i2) {
            zzh(appendable, bArr, i3, i2 - i3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgas zzb(zzgan zzganVar, Character ch) {
        return new zzgap(zzganVar, ch);
    }

    public zzgap(String str, String str2, Character ch) {
        this(new zzgan(str, str2.toCharArray()), ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgar, com.google.android.gms.internal.ads.zzgas
    public final int zza(byte[] bArr, CharSequence charSequence) throws zzgaq {
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzgan zzganVar = this.zzb;
        if (zzganVar.zzd(length)) {
            int i = 0;
            int i2 = 0;
            while (i < charSequenceZzg.length()) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                int iZzb = (zzganVar.zzb(charSequenceZzg.charAt(i)) << 18) | (zzganVar.zzb(charSequenceZzg.charAt(i3)) << 12);
                bArr[i2] = (byte) (iZzb >>> 16);
                int i5 = i3 + 1;
                if (i5 < charSequenceZzg.length()) {
                    int i6 = i5 + 1;
                    int iZzb2 = iZzb | (zzganVar.zzb(charSequenceZzg.charAt(i5)) << 6);
                    i2 = i4 + 1;
                    bArr[i4] = (byte) ((iZzb2 >>> 8) & 255);
                    if (i6 < charSequenceZzg.length()) {
                        bArr[i2] = (byte) ((iZzb2 | zzganVar.zzb(charSequenceZzg.charAt(i6))) & 255);
                        i2++;
                        i = i6 + 1;
                    } else {
                        i = i6;
                    }
                } else {
                    i = i5;
                    i2 = i4;
                }
            }
            return i2;
        }
        throw new zzgaq("Invalid input length " + charSequenceZzg.length());
    }
}
