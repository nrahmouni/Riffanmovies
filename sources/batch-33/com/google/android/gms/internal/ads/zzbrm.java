package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzbrm extends zzays implements zzbrn {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.google.android.gms.internal.ads.zzbrq] */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.google.android.gms.internal.ads.zzbrk] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.google.android.gms.internal.ads.zzbrh] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.gms.internal.ads.zzbrk] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.google.android.gms.internal.ads.zzbrh] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.zzbrm, com.google.android.gms.internal.ads.zzbrn] */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.google.android.gms.internal.ads.zzbrb] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbrb] */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.google.android.gms.internal.ads.zzbqy] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.google.android.gms.internal.ads.zzbre] */
    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        IInterface zzbqwVar = null;
        if (i == 1) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) zzayt.zza(parcel, creator);
            Bundle bundle2 = (Bundle) zzayt.zza(parcel, creator);
            com.google.android.gms.ads.internal.client.zzr zzrVar = (com.google.android.gms.ads.internal.client.zzr) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                zzbqwVar = iInterfaceQueryLocalInterface instanceof zzbrq ? (zzbrq) iInterfaceQueryLocalInterface : new zzbro(strongBinder);
            }
            ?? r11 = zzbqwVar;
            zzayt.zzc(parcel);
            zzh(iObjectWrapperAsInterface, string, bundle, bundle2, zzrVar, r11);
            parcel2.writeNoException();
        } else if (i == 2) {
            zzbsc zzbscVarZzf = zzf();
            parcel2.writeNoException();
            zzayt.zze(parcel2, zzbscVarZzf);
        } else if (i == 3) {
            zzbsc zzbscVarZzg = zzg();
            parcel2.writeNoException();
            zzayt.zze(parcel2, zzbscVarZzg);
        } else if (i == 5) {
            com.google.android.gms.ads.internal.client.zzed zzedVarZze = zze();
            parcel2.writeNoException();
            zzayt.zzf(parcel2, zzedVarZze);
        } else if (i == 10) {
            IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzayt.zzc(parcel);
            parcel2.writeNoException();
        } else if (i != 11) {
            switch (i) {
                case zzbch$zzaf$zza.zzm /* 13 */:
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface2 instanceof zzbrb ? (zzbrb) iInterfaceQueryLocalInterface2 : new zzbqz(strongBinder2);
                    }
                    ?? r5 = zzbqwVar;
                    zzbpu zzbpuVarZzb = zzbpt.zzb(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar2 = (com.google.android.gms.ads.internal.client.zzr) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzayt.zzc(parcel);
                    zzj(string2, string3, zzmVar, iObjectWrapperAsInterface2, r5, zzbpuVarZzb, zzrVar2);
                    parcel2.writeNoException();
                    break;
                case 14:
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface3 instanceof zzbre ? (zzbre) iInterfaceQueryLocalInterface3 : new zzbrc(strongBinder3);
                    }
                    ?? r7 = zzbqwVar;
                    zzbpu zzbpuVarZzb2 = zzbpt.zzb(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    zzl(string4, string5, zzmVar2, iObjectWrapperAsInterface3, r7, zzbpuVarZzb2);
                    parcel2.writeNoException();
                    break;
                case 15:
                    IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    boolean zZzs = zzs(iObjectWrapperAsInterface4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzs ? 1 : 0);
                    break;
                case 16:
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar3 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface4 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface4 : new zzbri(strongBinder4);
                    }
                    ?? r12 = zzbqwVar;
                    zzbpu zzbpuVarZzb3 = zzbpt.zzb(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    zzp(string6, string7, zzmVar3, iObjectWrapperAsInterface5, r12, zzbpuVarZzb3);
                    parcel2.writeNoException();
                    break;
                case 17:
                    IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    boolean zZzt = zzt(iObjectWrapperAsInterface6);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzt ? 1 : 0);
                    break;
                case 18:
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar4 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null) {
                        IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface5 instanceof zzbrh ? (zzbrh) iInterfaceQueryLocalInterface5 : new zzbrf(strongBinder5);
                    }
                    ?? r13 = zzbqwVar;
                    zzbpu zzbpuVarZzb4 = zzbpt.zzb(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    zzm(string8, string9, zzmVar4, iObjectWrapperAsInterface7, r13, zzbpuVarZzb4);
                    parcel2.writeNoException();
                    break;
                case 19:
                    String string10 = parcel.readString();
                    zzayt.zzc(parcel);
                    zzq(string10);
                    parcel2.writeNoException();
                    break;
                case 20:
                    String string11 = parcel.readString();
                    String string12 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar5 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null) {
                        IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface6 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface6 : new zzbri(strongBinder6);
                    }
                    ?? r14 = zzbqwVar;
                    zzbpu zzbpuVarZzb5 = zzbpt.zzb(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    zzo(string11, string12, zzmVar5, iObjectWrapperAsInterface8, r14, zzbpuVarZzb5);
                    parcel2.writeNoException();
                    break;
                case 21:
                    String string13 = parcel.readString();
                    String string14 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar6 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder7 = parcel.readStrongBinder();
                    if (strongBinder7 != null) {
                        IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface7 instanceof zzbrb ? (zzbrb) iInterfaceQueryLocalInterface7 : new zzbqz(strongBinder7);
                    }
                    ?? r6 = zzbqwVar;
                    zzbpu zzbpuVarZzb6 = zzbpt.zzb(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar3 = (com.google.android.gms.ads.internal.client.zzr) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzayt.zzc(parcel);
                    zzk(string13, string14, zzmVar6, iObjectWrapperAsInterface9, r6, zzbpuVarZzb6, zzrVar3);
                    parcel2.writeNoException();
                    break;
                case 22:
                    String string15 = parcel.readString();
                    String string16 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar7 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder8 = parcel.readStrongBinder();
                    if (strongBinder8 != null) {
                        IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface8 instanceof zzbrh ? (zzbrh) iInterfaceQueryLocalInterface8 : new zzbrf(strongBinder8);
                    }
                    ?? r15 = zzbqwVar;
                    zzbpu zzbpuVarZzb7 = zzbpt.zzb(parcel.readStrongBinder());
                    zzbgc zzbgcVar = (zzbgc) zzayt.zza(parcel, zzbgc.CREATOR);
                    zzayt.zzc(parcel);
                    zzn(string15, string16, zzmVar7, iObjectWrapperAsInterface10, r15, zzbpuVarZzb7, zzbgcVar);
                    parcel2.writeNoException();
                    break;
                case 23:
                    String string17 = parcel.readString();
                    String string18 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar8 = (com.google.android.gms.ads.internal.client.zzm) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder9 = parcel.readStrongBinder();
                    if (strongBinder9 != null) {
                        IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                        zzbqwVar = iInterfaceQueryLocalInterface9 instanceof zzbqy ? (zzbqy) iInterfaceQueryLocalInterface9 : new zzbqw(strongBinder9);
                    }
                    ?? r8 = zzbqwVar;
                    zzbpu zzbpuVarZzb8 = zzbpt.zzb(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    zzi(string17, string18, zzmVar8, iObjectWrapperAsInterface11, r8, zzbpuVarZzb8);
                    parcel2.writeNoException();
                    break;
                case 24:
                    IObjectWrapper iObjectWrapperAsInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzayt.zzc(parcel);
                    boolean zZzr = zzr(iObjectWrapperAsInterface12);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzr ? 1 : 0);
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            zzayt.zzc(parcel);
            parcel2.writeNoException();
        }
        return true;
    }

    public zzbrm() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbrn zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof zzbrn ? (zzbrn) iInterfaceQueryLocalInterface : new zzbrl(iBinder);
    }
}
