package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdim {
    private int zza;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzed zzb;

    @Nullable
    private zzbgg zzc;

    @Nullable
    private View zzd;

    @Nullable
    private List zze;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzfa zzg;

    @Nullable
    private Bundle zzh;

    @Nullable
    private zzcfe zzi;

    @Nullable
    private zzcfe zzj;

    @Nullable
    private zzcfe zzk;

    @Nullable
    private zzecz zzl;

    @Nullable
    private o5.i zzm;

    @Nullable
    private zzcai zzn;

    @Nullable
    private View zzo;

    @Nullable
    private View zzp;

    @Nullable
    private IObjectWrapper zzq;
    private double zzr;

    @Nullable
    private zzbgn zzs;

    @Nullable
    private zzbgn zzt;

    @Nullable
    private String zzu;
    private float zzx;

    @Nullable
    private String zzy;
    private final SimpleArrayMap zzv = new SimpleArrayMap();
    private final SimpleArrayMap zzw = new SimpleArrayMap();
    private List zzf = Collections.emptyList();

    @Nullable
    public static zzdim zzag(zzbpz zzbpzVar) {
        try {
            zzdil zzdilVarZzak = zzak(zzbpzVar.zzg(), null);
            zzbgg zzbggVarZzh = zzbpzVar.zzh();
            View view = (View) zzam(zzbpzVar.zzj());
            String strZzo = zzbpzVar.zzo();
            List listZzr = zzbpzVar.zzr();
            String strZzm = zzbpzVar.zzm();
            Bundle bundleZzf = zzbpzVar.zzf();
            String strZzn = zzbpzVar.zzn();
            View view2 = (View) zzam(zzbpzVar.zzk());
            IObjectWrapper iObjectWrapperZzl = zzbpzVar.zzl();
            String strZzq = zzbpzVar.zzq();
            String strZzp = zzbpzVar.zzp();
            double dZze = zzbpzVar.zze();
            zzbgn zzbgnVarZzi = zzbpzVar.zzi();
            zzdim zzdimVar = new zzdim();
            zzdimVar.zza = 2;
            zzdimVar.zzb = zzdilVarZzak;
            zzdimVar.zzc = zzbggVarZzh;
            zzdimVar.zzd = view;
            zzdimVar.zzZ("headline", strZzo);
            zzdimVar.zze = listZzr;
            zzdimVar.zzZ("body", strZzm);
            zzdimVar.zzh = bundleZzf;
            zzdimVar.zzZ("call_to_action", strZzn);
            zzdimVar.zzo = view2;
            zzdimVar.zzq = iObjectWrapperZzl;
            zzdimVar.zzZ("store", strZzq);
            zzdimVar.zzZ("price", strZzp);
            zzdimVar.zzr = dZze;
            zzdimVar.zzs = zzbgnVarZzi;
            return zzdimVar;
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get native ad from app install ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdim zzah(zzbqa zzbqaVar) {
        try {
            zzdil zzdilVarZzak = zzak(zzbqaVar.zzf(), null);
            zzbgg zzbggVarZzg = zzbqaVar.zzg();
            View view = (View) zzam(zzbqaVar.zzi());
            String strZzo = zzbqaVar.zzo();
            List listZzp = zzbqaVar.zzp();
            String strZzm = zzbqaVar.zzm();
            Bundle bundleZze = zzbqaVar.zze();
            String strZzn = zzbqaVar.zzn();
            View view2 = (View) zzam(zzbqaVar.zzj());
            IObjectWrapper iObjectWrapperZzk = zzbqaVar.zzk();
            String strZzl = zzbqaVar.zzl();
            zzbgn zzbgnVarZzh = zzbqaVar.zzh();
            zzdim zzdimVar = new zzdim();
            zzdimVar.zza = 1;
            zzdimVar.zzb = zzdilVarZzak;
            zzdimVar.zzc = zzbggVarZzg;
            zzdimVar.zzd = view;
            zzdimVar.zzZ("headline", strZzo);
            zzdimVar.zze = listZzp;
            zzdimVar.zzZ("body", strZzm);
            zzdimVar.zzh = bundleZze;
            zzdimVar.zzZ("call_to_action", strZzn);
            zzdimVar.zzo = view2;
            zzdimVar.zzq = iObjectWrapperZzk;
            zzdimVar.zzZ("advertiser", strZzl);
            zzdimVar.zzt = zzbgnVarZzh;
            return zzdimVar;
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get native ad from content ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdim zzai(zzbpz zzbpzVar) {
        try {
            return zzal(zzak(zzbpzVar.zzg(), null), zzbpzVar.zzh(), (View) zzam(zzbpzVar.zzj()), zzbpzVar.zzo(), zzbpzVar.zzr(), zzbpzVar.zzm(), zzbpzVar.zzf(), zzbpzVar.zzn(), (View) zzam(zzbpzVar.zzk()), zzbpzVar.zzl(), zzbpzVar.zzq(), zzbpzVar.zzp(), zzbpzVar.zze(), zzbpzVar.zzi(), null, 0.0f);
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get native ad assets from app install ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdim zzaj(zzbqa zzbqaVar) {
        try {
            return zzal(zzak(zzbqaVar.zzf(), null), zzbqaVar.zzg(), (View) zzam(zzbqaVar.zzi()), zzbqaVar.zzo(), zzbqaVar.zzp(), zzbqaVar.zzm(), zzbqaVar.zze(), zzbqaVar.zzn(), (View) zzam(zzbqaVar.zzj()), zzbqaVar.zzk(), null, null, -1.0d, zzbqaVar.zzh(), zzbqaVar.zzl(), 0.0f);
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get native ad assets from content ad mapper", e);
            return null;
        }
    }

    private static zzdim zzal(@Nullable com.google.android.gms.ads.internal.client.zzed zzedVar, zzbgg zzbggVar, @Nullable View view, String str, List list, String str2, Bundle bundle, String str3, @Nullable View view2, IObjectWrapper iObjectWrapper, @Nullable String str4, @Nullable String str5, double d, zzbgn zzbgnVar, @Nullable String str6, float f) {
        zzdim zzdimVar = new zzdim();
        zzdimVar.zza = 6;
        zzdimVar.zzb = zzedVar;
        zzdimVar.zzc = zzbggVar;
        zzdimVar.zzd = view;
        zzdimVar.zzZ("headline", str);
        zzdimVar.zze = list;
        zzdimVar.zzZ("body", str2);
        zzdimVar.zzh = bundle;
        zzdimVar.zzZ("call_to_action", str3);
        zzdimVar.zzo = view2;
        zzdimVar.zzq = iObjectWrapper;
        zzdimVar.zzZ("store", str4);
        zzdimVar.zzZ("price", str5);
        zzdimVar.zzr = d;
        zzdimVar.zzs = zzbgnVar;
        zzdimVar.zzZ("advertiser", str6);
        zzdimVar.zzR(f);
        return zzdimVar;
    }

    @Nullable
    public final synchronized String zzA() {
        return this.zzu;
    }

    @Nullable
    public final synchronized String zzB() {
        return zzF("headline");
    }

    @Nullable
    public final synchronized String zzC() {
        return this.zzy;
    }

    @Nullable
    public final synchronized String zzD() {
        return zzF("price");
    }

    @Nullable
    public final synchronized String zzE() {
        return zzF("store");
    }

    @Nullable
    public final synchronized String zzF(String str) {
        return (String) this.zzw.get(str);
    }

    @Nullable
    public final synchronized List zzG() {
        return this.zze;
    }

    public final synchronized List zzH() {
        return this.zzf;
    }

    public final synchronized void zzI() {
        zzcfe zzcfeVar = this.zzi;
        if (zzcfeVar != null) {
            zzcfeVar.destroy();
            this.zzi = null;
        }
        zzcfe zzcfeVar2 = this.zzj;
        if (zzcfeVar2 != null) {
            zzcfeVar2.destroy();
            this.zzj = null;
        }
        zzcfe zzcfeVar3 = this.zzk;
        if (zzcfeVar3 != null) {
            zzcfeVar3.destroy();
            this.zzk = null;
        }
        o5.i iVar = this.zzm;
        if (iVar != null) {
            iVar.cancel(false);
            this.zzm = null;
        }
        zzcai zzcaiVar = this.zzn;
        if (zzcaiVar != null) {
            zzcaiVar.cancel(false);
            this.zzn = null;
        }
        this.zzl = null;
        this.zzv.clear();
        this.zzw.clear();
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = null;
        this.zzh = null;
        this.zzo = null;
        this.zzp = null;
        this.zzq = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
    }

    public final synchronized void zzJ(zzbgg zzbggVar) {
        this.zzc = zzbggVar;
    }

    public final synchronized void zzK(String str) {
        this.zzu = str;
    }

    public final synchronized void zzL(@Nullable com.google.android.gms.ads.internal.client.zzfa zzfaVar) {
        this.zzg = zzfaVar;
    }

    public final synchronized void zzM(zzbgn zzbgnVar) {
        this.zzs = zzbgnVar;
    }

    public final synchronized void zzN(String str, zzbga zzbgaVar) {
        try {
            if (zzbgaVar == null) {
                this.zzv.remove(str);
            } else {
                this.zzv.put(str, zzbgaVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzO(zzcfe zzcfeVar) {
        this.zzj = zzcfeVar;
    }

    public final synchronized void zzP(List list) {
        this.zze = list;
    }

    public final synchronized void zzQ(zzbgn zzbgnVar) {
        this.zzt = zzbgnVar;
    }

    public final synchronized void zzR(float f) {
        this.zzx = f;
    }

    public final synchronized void zzS(List list) {
        this.zzf = list;
    }

    public final synchronized void zzT(zzcfe zzcfeVar) {
        this.zzk = zzcfeVar;
    }

    public final synchronized void zzU(o5.i iVar) {
        this.zzm = iVar;
    }

    public final synchronized void zzV(@Nullable String str) {
        this.zzy = str;
    }

    public final synchronized void zzW(zzecz zzeczVar) {
        this.zzl = zzeczVar;
    }

    public final synchronized void zzX(zzcai zzcaiVar) {
        this.zzn = zzcaiVar;
    }

    public final synchronized void zzY(double d) {
        this.zzr = d;
    }

    public final synchronized void zzZ(String str, @Nullable String str2) {
        try {
            if (str2 == null) {
                this.zzw.remove(str);
            } else {
                this.zzw.put(str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized double zza() {
        return this.zzr;
    }

    public final synchronized void zzaa(int i) {
        this.zza = i;
    }

    public final synchronized void zzab(com.google.android.gms.ads.internal.client.zzed zzedVar) {
        this.zzb = zzedVar;
    }

    public final synchronized void zzac(View view) {
        this.zzo = view;
    }

    public final synchronized void zzad(zzcfe zzcfeVar) {
        this.zzi = zzcfeVar;
    }

    public final synchronized void zzae(View view) {
        this.zzp = view;
    }

    public final synchronized boolean zzaf() {
        return this.zzj != null;
    }

    public final synchronized float zzb() {
        return this.zzx;
    }

    public final synchronized int zzc() {
        return this.zza;
    }

    public final synchronized Bundle zzd() {
        if (this.zzh == null) {
            this.zzh = new Bundle();
        }
        return this.zzh;
    }

    @Nullable
    public final synchronized View zze() {
        return this.zzd;
    }

    @Nullable
    public final synchronized View zzf() {
        return this.zzo;
    }

    @Nullable
    public final synchronized View zzg() {
        return this.zzp;
    }

    @Nullable
    public final synchronized SimpleArrayMap zzh() {
        return this.zzv;
    }

    public final synchronized SimpleArrayMap zzi() {
        return this.zzw;
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzed zzj() {
        return this.zzb;
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzfa zzk() {
        return this.zzg;
    }

    @Nullable
    public final synchronized zzbgg zzl() {
        return this.zzc;
    }

    @Nullable
    public final synchronized zzbgn zzn() {
        return this.zzs;
    }

    @Nullable
    public final synchronized zzbgn zzo() {
        return this.zzt;
    }

    @Nullable
    public final synchronized zzcai zzp() {
        return this.zzn;
    }

    @Nullable
    public final synchronized zzcfe zzq() {
        return this.zzj;
    }

    @Nullable
    public final synchronized zzcfe zzr() {
        return this.zzk;
    }

    @Nullable
    public final synchronized zzcfe zzs() {
        return this.zzi;
    }

    @Nullable
    public final synchronized zzecz zzu() {
        return this.zzl;
    }

    @Nullable
    public final synchronized IObjectWrapper zzv() {
        return this.zzq;
    }

    @Nullable
    public final synchronized o5.i zzw() {
        return this.zzm;
    }

    @Nullable
    public final synchronized String zzx() {
        return zzF("advertiser");
    }

    @Nullable
    public final synchronized String zzy() {
        return zzF("body");
    }

    @Nullable
    public final synchronized String zzz() {
        return zzF("call_to_action");
    }

    @Nullable
    private static zzdil zzak(@Nullable com.google.android.gms.ads.internal.client.zzed zzedVar, @Nullable zzbqd zzbqdVar) {
        if (zzedVar == null) {
            return null;
        }
        return new zzdil(zzedVar, zzbqdVar);
    }

    @Nullable
    private static Object zzam(@Nullable IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper == null) {
            return null;
        }
        return ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Nullable
    public final zzbgn zzm() {
        List list = this.zze;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.zze.get(0);
        if (obj instanceof IBinder) {
            return zzbgm.zzg((IBinder) obj);
        }
        return null;
    }

    @Nullable
    public static zzdim zzt(zzbqd zzbqdVar) {
        try {
            return zzal(zzak(zzbqdVar.zzj(), zzbqdVar), zzbqdVar.zzk(), (View) zzam(zzbqdVar.zzm()), zzbqdVar.zzs(), zzbqdVar.zzv(), zzbqdVar.zzq(), zzbqdVar.zzi(), zzbqdVar.zzr(), (View) zzam(zzbqdVar.zzn()), zzbqdVar.zzo(), zzbqdVar.zzu(), zzbqdVar.zzt(), zzbqdVar.zze(), zzbqdVar.zzl(), zzbqdVar.zzp(), zzbqdVar.zzf());
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get native ad assets from unified ad mapper", e);
            return null;
        }
    }
}
