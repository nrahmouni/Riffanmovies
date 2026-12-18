package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class zzgar extends zzgas {
    private volatile zzgas zza;
    public final zzgan zzb;
    public final Character zzc;

    public zzgar(zzgan zzganVar, Character ch) {
        this.zzb = zzganVar;
        boolean z = true;
        if (ch != null) {
            ch.charValue();
            if (zzganVar.zze('=')) {
                z = false;
            }
        }
        zzfve.zzi(z, "Padding character %s was already in alphabet", ch);
        this.zzc = ch;
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    public void zzc(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzfve.zzk(0, i2, bArr.length);
        while (i3 < i2) {
            int i4 = this.zzb.zzd;
            zzh(appendable, bArr, i3, Math.min(i4, i2 - i3));
            i3 += i4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    public final int zzd(int i) {
        return (int) (((((long) this.zzb.zzb) * ((long) i)) + 7) / 8);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgar) {
            zzgar zzgarVar = (zzgar) obj;
            if (this.zzb.equals(zzgarVar.zzb) && Objects.equals(this.zzc, zzgarVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzc;
        return Objects.hashCode(ch) ^ this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        zzgan zzganVar = this.zzb;
        sb.append(zzganVar);
        if (8 % zzganVar.zzb != 0) {
            Character ch = this.zzc;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    public int zza(byte[] bArr, CharSequence charSequence) throws zzgaq {
        int i;
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzgan zzganVar = this.zzb;
        if (!zzganVar.zzd(length)) {
            throw new zzgaq("Invalid input length " + charSequenceZzg.length());
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < charSequenceZzg.length()) {
            long jZzb = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = zzganVar.zzc;
                if (i4 >= i) {
                    break;
                }
                jZzb <<= zzganVar.zzb;
                if (i2 + i4 < charSequenceZzg.length()) {
                    jZzb |= (long) zzganVar.zzb(charSequenceZzg.charAt(i5 + i2));
                    i5++;
                }
                i4++;
            }
            int i6 = zzganVar.zzd;
            int i7 = i5 * zzganVar.zzb;
            int i8 = (i6 - 1) * 8;
            while (i8 >= (i6 * 8) - i7) {
                bArr[i3] = (byte) ((jZzb >>> i8) & 255);
                i8 -= 8;
                i3++;
            }
            i2 += i;
        }
        return i3;
    }

    public zzgas zzb(zzgan zzganVar, Character ch) {
        return new zzgar(zzganVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    public final int zze(int i) {
        zzgan zzganVar = this.zzb;
        return zzganVar.zzc * zzgbb.zzb(i, zzganVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    public final zzgas zzf() {
        zzgas zzgasVarZzb = this.zza;
        if (zzgasVarZzb == null) {
            zzgan zzganVar = this.zzb;
            zzgan zzganVarZzc = zzganVar.zzc();
            zzgasVarZzb = zzganVarZzc == zzganVar ? this : zzb(zzganVarZzc, this.zzc);
            this.zza = zzgasVarZzb;
        }
        return zzgasVarZzb;
    }

    public final void zzh(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzfve.zzk(i, i + i2, bArr.length);
        zzgan zzganVar = this.zzb;
        int i3 = zzganVar.zzd;
        int i4 = 0;
        zzfve.zze(i2 <= i3);
        long j = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            j = (j | ((long) (bArr[i + i5] & 255))) << 8;
        }
        int i6 = (i2 + 1) * 8;
        int i7 = zzganVar.zzb;
        while (i4 < i2 * 8) {
            appendable.append(zzganVar.zza(zzganVar.zza & ((int) (j >>> ((i6 - i7) - i4)))));
            i4 += i7;
        }
        Character ch = this.zzc;
        if (ch != null) {
            while (i4 < i3 * 8) {
                ch.charValue();
                appendable.append('=');
                i4 += i7;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    public final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.zzc;
        if (ch == null) {
            return charSequence;
        }
        ch.charValue();
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public zzgar(String str, String str2, Character ch) {
        this(new zzgan(str, str2.toCharArray()), ch);
    }
}
