package com.google.android.gms.internal.ads;

import com.google.protobuf.ByteString;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgao extends zzgar {
    public final char[] zza;

    private zzgao(zzgan zzganVar) {
        super(zzganVar, null);
        this.zza = new char[512];
        zzfve.zze(zzganVar.zzf.length == 16);
        for (int i = 0; i < 256; i++) {
            this.zza[i] = zzganVar.zza(i >>> 4);
            this.zza[i | ByteString.MIN_READ_FROM_CHUNK_SIZE] = zzganVar.zza(i & 15);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgar, com.google.android.gms.internal.ads.zzgas
    public final void zzc(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzfve.zzk(0, i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i3] & 255;
            char[] cArr = this.zza;
            appendable.append(cArr[i4]);
            appendable.append(cArr[i4 | ByteString.MIN_READ_FROM_CHUNK_SIZE]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgas zzb(zzgan zzganVar, Character ch) {
        return new zzgao(zzganVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgar, com.google.android.gms.internal.ads.zzgas
    public final int zza(byte[] bArr, CharSequence charSequence) throws zzgaq {
        if (charSequence.length() % 2 != 1) {
            int i = 0;
            int i2 = 0;
            while (i < charSequence.length()) {
                zzgan zzganVar = this.zzb;
                bArr[i2] = (byte) (zzganVar.zzb(charSequence.charAt(i + 1)) | (zzganVar.zzb(charSequence.charAt(i)) << 4));
                i += 2;
                i2++;
            }
            return i2;
        }
        throw new zzgaq("Invalid input length " + charSequence.length());
    }

    public zzgao(String str, String str2) {
        this(new zzgan("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
