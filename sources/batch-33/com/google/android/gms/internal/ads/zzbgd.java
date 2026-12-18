package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbgd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = false;
        int i4 = 0;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        com.google.android.gms.ads.internal.client.zzgc zzgcVar = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i = SafeParcelReader.readInt(parcel, header);
                    break;
                case 2:
                    z = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 3:
                    i2 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 4:
                    z2 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 5:
                    i3 = SafeParcelReader.readInt(parcel, header);
                    break;
                case zzbch$zzaf$zza.zzf /* 6 */:
                    zzgcVar = (com.google.android.gms.ads.internal.client.zzgc) SafeParcelReader.createParcelable(parcel, header, com.google.android.gms.ads.internal.client.zzgc.CREATOR);
                    break;
                case zzbch$zzaf$zza.zzg /* 7 */:
                    z3 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case zzbch$zzaf$zza.zzh /* 8 */:
                    i4 = SafeParcelReader.readInt(parcel, header);
                    break;
                case zzbch$zzaf$zza.zzi /* 9 */:
                    i5 = SafeParcelReader.readInt(parcel, header);
                    break;
                case zzbch$zzaf$zza.zzj /* 10 */:
                    z4 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case zzbch$zzaf$zza.zzk /* 11 */:
                    i6 = SafeParcelReader.readInt(parcel, header);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzbgc(i, z, i2, z2, i3, zzgcVar, z3, i4, i5, z4, i6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbgc[i];
    }
}
