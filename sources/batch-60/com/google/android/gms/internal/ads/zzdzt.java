package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdzt extends zzbvb {
    private final Context zza;
    private final zzgdm zzb;
    private final zzeab zzc;
    private final zzcky zzd;
    private final ArrayDeque zze;
    private final zzfhp zzf;
    private final zzbvw zzg;

    @Nullable
    private final synchronized zzdzq zzl(String str) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            zzdzq zzdzqVar = (zzdzq) it.next();
            if (zzdzqVar.zzc.equals(str)) {
                it.remove();
                return zzdzqVar;
            }
        }
        return null;
    }

    private final synchronized void zzo(zzdzq zzdzqVar) {
        zzp();
        this.zze.addLast(zzdzqVar);
    }

    private final synchronized void zzp() {
        int iIntValue = ((Long) zzbfj.zzb.zze()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.zze;
            if (arrayDeque.size() >= iIntValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    private static o5.i zzm(o5.i iVar, zzfgs zzfgsVar, zzbou zzbouVar, zzfhm zzfhmVar, zzfhb zzfhbVar) {
        zzbok zzbokVarZza = zzbouVar.zza("AFMA_getAdDictionary", zzbor.zza, new zzbom() { // from class: com.google.android.gms.internal.ads.zzdzk
            public final Object zza(JSONObject jSONObject) {
                return new zzbvq(jSONObject);
            }
        });
        zzfhl.zzd(iVar, zzfhbVar);
        zzffy zzffyVarZza = zzfgsVar.zzb(zzfgm.zzg, iVar).zzf(zzbokVarZza).zza();
        zzfhl.zzc(zzffyVarZza, zzfhmVar, zzfhbVar);
        return zzffyVarZza;
    }

    private static o5.i zzn(final zzbvo zzbvoVar, zzfgs zzfgsVar, final zzeux zzeuxVar) {
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzdze
            public final o5.i zza(Object obj) {
                return zzeuxVar.zzb().zza(com.google.android.gms.ads.internal.client.zzbb.zzb().zzn((Bundle) obj), zzbvoVar.zzm, false);
            }
        };
        return zzfgsVar.zzb(zzfgm.zze, zzgdb.zzh(zzbvoVar.zza)).zzf(zzgciVar).zze(new zzffw() { // from class: com.google.android.gms.internal.ads.zzdzf
            public final Object zza(Object obj) {
                JSONObject jSONObject = (JSONObject) obj;
                com.google.android.gms.ads.internal.util.zze.zza("Ad request signals:");
                com.google.android.gms.ads.internal.util.zze.zza(jSONObject.toString(2));
                return jSONObject;
            }
        }).zza();
    }

    private final void zzq(o5.i iVar, zzbvg zzbvgVar, zzbvo zzbvoVar) {
        zzgdb.zzr(zzgdb.zzn(iVar, new zzgci(this) { // from class: com.google.android.gms.internal.ads.zzdzl
            public final o5.i zza(Object obj) throws IOException {
                ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
                zzcad.zza.execute(new zzfdo((InputStream) obj, parcelFileDescriptorArrCreatePipe[1]));
                return zzgdb.zzh(parcelFileDescriptor);
            }
        }, zzcad.zza), new zzdzp(this, zzbvoVar, zzbvgVar), zzcad.zzg);
    }

    public final o5.i zzb(final zzbvo zzbvoVar, int i) {
        if (!((Boolean) zzbfj.zza.zze()).booleanValue()) {
            return zzgdb.zzg(new Exception("Split request is disabled."));
        }
        zzfei zzfeiVar = zzbvoVar.zzi;
        if (zzfeiVar == null) {
            return zzgdb.zzg(new Exception("Pool configuration missing from request."));
        }
        if (zzfeiVar.zzc == 0 || zzfeiVar.zzd == 0) {
            return zzgdb.zzg(new Exception("Caching is disabled."));
        }
        Context context = this.zza;
        zzbou zzbouVarZzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(context, VersionInfoParcel.forPackage(), this.zzf);
        zzeux zzeuxVarZzq = this.zzd.zzq(zzbvoVar, i);
        zzfgs zzfgsVarZze = zzeuxVarZzq.zze();
        final o5.i iVarZzn = zzn(zzbvoVar, zzfgsVarZze, zzeuxVarZzq);
        zzfhm zzfhmVarZzf = zzeuxVarZzq.zzf();
        final zzfhb zzfhbVarZza = zzfha.zza(context, 9);
        final o5.i iVarZzm = zzm(iVarZzn, zzfgsVarZze, zzbouVarZzb, zzfhmVarZzf, zzfhbVarZza);
        return zzfgsVarZze.zza(zzfgm.zzz, new o5.i[]{iVarZzn, iVarZzm}).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdzi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzdzt.zzk(this.zza, iVarZzm, iVarZzn, zzbvoVar, zzfhbVarZza);
            }
        }).zza();
    }

    public final o5.i zzc(final zzbvo zzbvoVar, int i) {
        zzffy zzffyVarZza;
        zzbol zzbolVarZzg = com.google.android.gms.ads.internal.zzv.zzg();
        Context context = this.zza;
        zzbou zzbouVarZzb = zzbolVarZzg.zzb(context, VersionInfoParcel.forPackage(), this.zzf);
        zzeux zzeuxVarZzq = this.zzd.zzq(zzbvoVar, i);
        zzbok zzbokVarZza = zzbouVarZzb.zza("google.afma.response.normalize", zzdzs.zza, zzbor.zzb);
        zzdzq zzdzqVarZzl = null;
        if (((Boolean) zzbfj.zza.zze()).booleanValue()) {
            zzdzqVarZzl = zzl(zzbvoVar.zzh);
            if (zzdzqVarZzl == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzbvoVar.zzj;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzfhb zzfhbVarZza = zzdzqVarZzl == null ? zzfha.zza(context, 9) : zzdzqVarZzl.zzd;
        zzfhm zzfhmVarZzf = zzeuxVarZzq.zzf();
        zzfhmVarZzf.zzd(zzbvoVar.zza.getStringArrayList("ad_types"));
        zzeaa zzeaaVar = new zzeaa(zzbvoVar.zzg, zzfhmVarZzf, zzfhbVarZza);
        zzdzx zzdzxVar = new zzdzx(context, zzbvoVar.zzb.afmaVersion, this.zzg, i);
        zzfgs zzfgsVarZze = zzeuxVarZzq.zze();
        zzfhb zzfhbVarZza2 = zzfha.zza(context, 11);
        if (zzdzqVarZzl == null) {
            final o5.i iVarZzn = zzn(zzbvoVar, zzfgsVarZze, zzeuxVarZzq);
            final o5.i iVarZzm = zzm(iVarZzn, zzfgsVarZze, zzbouVarZzb, zzfhmVarZzf, zzfhbVarZza);
            zzfhb zzfhbVarZza3 = zzfha.zza(context, 10);
            final zzffy zzffyVarZza2 = zzfgsVarZze.zza(zzfgm.zzi, new o5.i[]{iVarZzm, iVarZzn}).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdzg
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundle;
                    zzbvq zzbvqVar = (zzbvq) iVarZzm.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && (bundle = zzbvoVar.zzm) != null) {
                        bundle.putLong(zzdrk.zzl.zza(), zzbvqVar.zzc());
                        bundle.putLong(zzdrk.zzm.zza(), zzbvqVar.zzb());
                    }
                    return new zzdzz((JSONObject) iVarZzn.get(), zzbvqVar);
                }
            }).zze(zzeaaVar).zze(new zzfhh(zzfhbVarZza3)).zze(zzdzxVar).zza();
            zzfhl.zza(zzffyVarZza2, zzfhmVarZzf, zzfhbVarZza3);
            zzfhl.zzd(zzffyVarZza2, zzfhbVarZza2);
            zzffyVarZza = zzfgsVarZze.zza(zzfgm.zzk, new o5.i[]{iVarZzn, iVarZzm, zzffyVarZza2}).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdzh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && (bundle = zzbvoVar.zzm) != null) {
                        bundle.putLong(zzdrk.zzn.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
                    }
                    return new zzdzs((zzdzw) zzffyVarZza2.get(), (JSONObject) iVarZzn.get(), (zzbvq) iVarZzm.get());
                }
            }).zzf(zzbokVarZza).zza();
        } else {
            zzdzz zzdzzVar = new zzdzz(zzdzqVarZzl.zzb, zzdzqVarZzl.zza);
            zzfhb zzfhbVarZza4 = zzfha.zza(context, 10);
            final zzffy zzffyVarZza3 = zzfgsVarZze.zzb(zzfgm.zzi, zzgdb.zzh(zzdzzVar)).zze(zzeaaVar).zze(new zzfhh(zzfhbVarZza4)).zze(zzdzxVar).zza();
            zzfhl.zza(zzffyVarZza3, zzfhmVarZzf, zzfhbVarZza4);
            final o5.i iVarZzh = zzgdb.zzh(zzdzqVarZzl);
            zzfhl.zzd(zzffyVarZza3, zzfhbVarZza2);
            zzffyVarZza = zzfgsVarZze.zza(zzfgm.zzk, new o5.i[]{zzffyVarZza3, iVarZzh}).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdzd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    zzdzw zzdzwVar = (zzdzw) zzffyVarZza3.get();
                    o5.i iVar = iVarZzh;
                    return new zzdzs(zzdzwVar, ((zzdzq) iVar.get()).zzb, ((zzdzq) iVar.get()).zza);
                }
            }).zzf(zzbokVarZza).zza();
        }
        zzfhl.zza(zzffyVarZza, zzfhmVarZzf, zzfhbVarZza2);
        return zzffyVarZza;
    }

    public final void zzf(zzbvo zzbvoVar, zzbvg zzbvgVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && (bundle = zzbvoVar.zzm) != null) {
            bundle.putLong(zzdrk.zzg.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        zzq(zzd(zzbvoVar, Binder.getCallingUid()), zzbvgVar, zzbvoVar);
    }

    public final void zzg(zzbvo zzbvoVar, zzbvg zzbvgVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && (bundle = zzbvoVar.zzm) != null) {
            bundle.putLong(zzdrk.zzg.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        o5.i iVarZzc = zzc(zzbvoVar, Binder.getCallingUid());
        zzq(iVarZzc, zzbvgVar, zzbvoVar);
        if (((Boolean) zzbfc.zze.zze()).booleanValue()) {
            zzeab zzeabVar = this.zzc;
            Objects.requireNonNull(zzeabVar);
            iVarZzc.addListener(new zzdzj(zzeabVar), this.zzb);
        }
    }

    public final void zzi(zzbuy zzbuyVar, zzbvh zzbvhVar) {
        if (((Boolean) zzbfq.zza.zze()).booleanValue()) {
            this.zzd.zzD();
            String str = zzbuyVar.zza;
            zzgdb.zzr(zzgdb.zzh(null), new zzdzn(this, zzbvhVar, zzbuyVar), zzcad.zzg);
        } else {
            try {
                zzbvhVar.zzf("", zzbuyVar);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
            }
        }
    }

    public final o5.i zzj(String str) {
        if (((Boolean) zzbfj.zza.zze()).booleanValue()) {
            return zzl(str) == null ? zzgdb.zzg(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzgdb.zzh(new zzdzo(this));
        }
        return zzgdb.zzg(new Exception("Split request is disabled."));
    }

    public zzdzt(Context context, zzgdm zzgdmVar, zzbvw zzbvwVar, zzcky zzckyVar, zzeab zzeabVar, ArrayDeque arrayDeque, zzdzy zzdzyVar, zzfhp zzfhpVar) {
        zzbdc.zza(context);
        this.zza = context;
        this.zzb = zzgdmVar;
        this.zzg = zzbvwVar;
        this.zzc = zzeabVar;
        this.zzd = zzckyVar;
        this.zze = arrayDeque;
        this.zzf = zzfhpVar;
    }

    public static /* synthetic */ InputStream zzk(zzdzt zzdztVar, o5.i iVar, o5.i iVar2, zzbvo zzbvoVar, zzfhb zzfhbVar) {
        String strZze = ((zzbvq) iVar.get()).zze();
        zzdztVar.zzo(new zzdzq((zzbvq) iVar.get(), (JSONObject) iVar2.get(), zzbvoVar.zzh, strZze, zzfhbVar));
        return new ByteArrayInputStream(strZze.getBytes(StandardCharsets.UTF_8));
    }

    public final o5.i zzd(final zzbvo zzbvoVar, int i) {
        zzbol zzbolVarZzg = com.google.android.gms.ads.internal.zzv.zzg();
        Context context = this.zza;
        zzbou zzbouVarZzb = zzbolVarZzg.zzb(context, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbfo.zza.zze()).booleanValue()) {
            return zzgdb.zzg(new Exception("Signal collection disabled."));
        }
        zzeux zzeuxVarZzq = this.zzd.zzq(zzbvoVar, i);
        final zzetx zzetxVarZza = zzeuxVarZzq.zza();
        zzbok zzbokVarZza = zzbouVarZzb.zza("google.afma.request.getSignals", zzbor.zza, zzbor.zzb);
        zzfhb zzfhbVarZza = zzfha.zza(context, 22);
        zzfgs zzfgsVarZze = zzeuxVarZzq.zze();
        zzfgm zzfgmVar = zzfgm.zzl;
        Bundle bundle = zzbvoVar.zza;
        zzffy zzffyVarZza = zzfgsVarZze.zzb(zzfgmVar, zzgdb.zzh(bundle)).zze(new zzfhh(zzfhbVarZza)).zzf(new zzgci() { // from class: com.google.android.gms.internal.ads.zzdzm
            public final o5.i zza(Object obj) {
                return zzetxVarZza.zza(com.google.android.gms.ads.internal.client.zzbb.zzb().zzn((Bundle) obj), zzbvoVar.zzm, false);
            }
        }).zzb(zzfgm.zzm).zzf(zzbokVarZza).zza();
        zzfhm zzfhmVarZzf = zzeuxVarZzq.zzf();
        zzfhmVarZzf.zzd(bundle.getStringArrayList("ad_types"));
        zzfhmVarZzf.zzf(bundle.getBundle("extras"));
        zzfhl.zzb(zzffyVarZza, zzfhmVarZzf, zzfhbVarZza);
        if (((Boolean) zzbfc.zzf.zze()).booleanValue()) {
            zzeab zzeabVar = this.zzc;
            Objects.requireNonNull(zzeabVar);
            zzffyVarZza.addListener(new zzdzj(zzeabVar), this.zzb);
        }
        return zzffyVarZza;
    }

    public final void zze(zzbvo zzbvoVar, zzbvg zzbvgVar) {
        zzq(zzb(zzbvoVar, Binder.getCallingUid()), zzbvgVar, zzbvoVar);
    }

    public final void zzh(String str, zzbvg zzbvgVar) {
        zzq(zzj(str), zzbvgVar, null);
    }
}
