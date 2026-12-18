package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@SafeParcelable.Class(creator = "NativeAdOptionsParcelCreator")
public final class zzbgc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbgc> CREATOR = new zzbgd();

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final boolean zzb;

    @SafeParcelable.Field(id = 3)
    public final int zzc;

    @SafeParcelable.Field(id = 4)
    public final boolean zzd;

    @SafeParcelable.Field(id = 5)
    public final int zze;

    @Nullable
    @SafeParcelable.Field(id = zzbch$zzaf$zza.zzf)
    public final com.google.android.gms.ads.internal.client.zzgc zzf;

    @SafeParcelable.Field(id = zzbch$zzaf$zza.zzg)
    public final boolean zzg;

    @SafeParcelable.Field(id = zzbch$zzaf$zza.zzh)
    public final int zzh;

    @SafeParcelable.Field(id = zzbch$zzaf$zza.zzi)
    public final int zzi;

    @SafeParcelable.Field(id = zzbch$zzaf$zza.zzj)
    public final boolean zzj;

    @SafeParcelable.Field(id = zzbch$zzaf$zza.zzk)
    public final int zzk;

    @SafeParcelable.Constructor
    public zzbgc(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) boolean z, @SafeParcelable.Param(id = 3) int i2, @SafeParcelable.Param(id = 4) boolean z2, @SafeParcelable.Param(id = 5) int i3, @SafeParcelable.Param(id = zzbch$zzaf$zza.zzf) com.google.android.gms.ads.internal.client.zzgc zzgcVar, @SafeParcelable.Param(id = zzbch$zzaf$zza.zzg) boolean z3, @SafeParcelable.Param(id = zzbch$zzaf$zza.zzh) int i4, @SafeParcelable.Param(id = zzbch$zzaf$zza.zzi) int i5, @SafeParcelable.Param(id = zzbch$zzaf$zza.zzj) boolean z4, @SafeParcelable.Param(id = zzbch$zzaf$zza.zzk) int i6) {
        this.zza = i;
        this.zzb = z;
        this.zzc = i2;
        this.zzd = z2;
        this.zze = i3;
        this.zzf = zzgcVar;
        this.zzg = z3;
        this.zzh = i4;
        this.zzj = z4;
        this.zzi = i5;
        this.zzk = i6;
    }

    @Deprecated
    public zzbgc(@NonNull NativeAdOptions nativeAdOptions) {
        this(4, nativeAdOptions.shouldReturnUrlsForImageAssets(), nativeAdOptions.getImageOrientation(), nativeAdOptions.shouldRequestMultipleImages(), nativeAdOptions.getAdChoicesPlacement(), nativeAdOptions.getVideoOptions() != null ? new com.google.android.gms.ads.internal.client.zzgc(nativeAdOptions.getVideoOptions()) : null, nativeAdOptions.zza(), nativeAdOptions.getMediaAspectRatio(), 0, false, 0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e */
    @NonNull
    public static com.google.android.gms.ads.nativead.NativeAdOptions zza(@Nullable zzbgc zzbgcVar) {
        com.google.android.gms.ads.nativead.NativeAdOptions.Builder builder = new com.google.android.gms.ads.nativead.NativeAdOptions.Builder();
        if (zzbgcVar == null) {
            return builder.build();
        }
        int i = zzbgcVar.zza;
        int i2 = 2;
        if (i == 2) {
            builder.setAdChoicesPlacement(zzbgcVar.zze);
        } else {
            if (i != 3) {
                if (i == 4) {
                    builder.setRequestCustomMuteThisAd(zzbgcVar.zzg);
                    builder.setMediaAspectRatio(zzbgcVar.zzh);
                    builder.enableCustomClickGestureDirection(zzbgcVar.zzi, zzbgcVar.zzj);
                    int i3 = zzbgcVar.zzk;
                    if (i3 == 0) {
                        i2 = 1;
                    } else if (i3 == 2) {
                        i2 = 3;
                    } else if (i3 != 1) {
                        i2 = 1;
                    }
                    builder.zzi(i2);
                }
            }
            com.google.android.gms.ads.internal.client.zzgc zzgcVar = zzbgcVar.zzf;
            if (zzgcVar != null) {
                builder.setVideoOptions(new VideoOptions(zzgcVar));
            }
            builder.setAdChoicesPlacement(zzbgcVar.zze);
        }
        builder.setReturnUrlsForImageAssets(zzbgcVar.zzb);
        builder.setRequestMultipleImages(zzbgcVar.zzd);
        return builder.build();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzd);
        SafeParcelWriter.writeInt(parcel, 5, this.zze);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzf, i, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzg);
        SafeParcelWriter.writeInt(parcel, 8, this.zzh);
        SafeParcelWriter.writeInt(parcel, 9, this.zzi);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzj);
        SafeParcelWriter.writeInt(parcel, 11, this.zzk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
