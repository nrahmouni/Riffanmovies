package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzeta implements zzetu {
    public static final /* synthetic */ int zzb = 0;
    private static final zzetb zzc = new zzetb(new JSONArray().toString(), new Bundle());
    public final String zza;
    private final zzgdm zzd;
    private final ScheduledExecutorService zze;
    private final zzejm zzf;
    private final Context zzg;
    private final zzfco zzh;
    private final zzeji zzi;
    private final zzdps zzj;
    private final zzdui zzk;
    private final int zzl;

    public zzeta(zzgdm zzgdmVar, ScheduledExecutorService scheduledExecutorService, String str, zzejm zzejmVar, Context context, zzfco zzfcoVar, zzeji zzejiVar, zzdps zzdpsVar, zzdui zzduiVar, int i) {
        this.zzd = zzgdmVar;
        this.zze = scheduledExecutorService;
        this.zza = str;
        this.zzf = zzejmVar;
        this.zzg = context;
        this.zzh = zzfcoVar;
        this.zzi = zzejiVar;
        this.zzj = zzdpsVar;
        this.zzk = zzduiVar;
        this.zzl = i;
    }

    public final int zza() {
        return 32;
    }

    public static /* synthetic */ o5.i zzc(zzeta zzetaVar) {
        String lowerCase = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlg)).booleanValue() ? zzetaVar.zzh.zzf.toLowerCase(Locale.ROOT) : zzetaVar.zzh.zzf;
        final Bundle bundleZzg = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbN)).booleanValue() ? zzetaVar.zzk.zzg() : new Bundle();
        final ArrayList arrayList = new ArrayList();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbW)).booleanValue()) {
            zzetaVar.zzi(arrayList, zzetaVar.zzf.zza(zzetaVar.zza, lowerCase));
        } else {
            zzejm zzejmVar = zzetaVar.zzf;
            for (Map.Entry entry : ((zzfyi) zzejmVar.zzb(zzetaVar.zza, lowerCase)).zzh()) {
                String str = (String) entry.getKey();
                arrayList.add(zzetaVar.zzg(str, (List) entry.getValue(), zzetaVar.zzf(str), true, true));
            }
            zzetaVar.zzi(arrayList, zzejmVar.zzc());
        }
        return zzgdb.zzb(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzesv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = zzeta.zzb;
                JSONArray jSONArray = new JSONArray();
                for (o5.i iVar : arrayList) {
                    if (((JSONObject) iVar.get()) != null) {
                        jSONArray.put(iVar.get());
                    }
                }
                if (jSONArray.length() == 0) {
                    return null;
                }
                return new zzetb(jSONArray.toString(), bundleZzg);
            }
        }, zzetaVar.zzd);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0024 */
    public static /* synthetic */ o5.i zzd(final zzeta zzetaVar, String str, final List list, final Bundle bundle, boolean z, boolean z2) throws RemoteException {
        zzbrn zzbrnVarZzb;
        final zzcai zzcaiVar = new zzcai();
        if (z2) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbO)).booleanValue()) {
                try {
                    zzbrnVarZzb = zzetaVar.zzj.zzb(str);
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", e);
                    zzbrnVarZzb = null;
                }
            } else {
                zzeji zzejiVar = zzetaVar.zzi;
                zzejiVar.zzb(str);
                zzbrnVarZzb = zzejiVar.zza(str);
            }
        } else {
            try {
                zzbrnVarZzb = zzetaVar.zzj.zzb(str);
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", e2);
                zzbrnVarZzb = null;
            }
        }
        if (zzbrnVarZzb == null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbE)).booleanValue()) {
                throw null;
            }
            zzejp.zzb(str, zzcaiVar);
        } else {
            final zzejp zzejpVar = new zzejp(str, zzbrnVarZzb, zzcaiVar, com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime());
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbJ)).booleanValue()) {
                zzetaVar.zze.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzesz
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzejpVar.zzc();
                    }
                }, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbC)).longValue(), TimeUnit.MILLISECONDS);
            }
            if (z) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbQ)).booleanValue()) {
                    final zzbrn zzbrnVar = zzbrnVarZzb;
                    zzetaVar.zzd.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzesw
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzeta.zze(this.zza, zzbrnVar, bundle, list, zzejpVar, zzcaiVar);
                        }
                    });
                } else {
                    zzetaVar.zzh(zzbrnVarZzb, bundle, list, zzejpVar);
                }
            } else {
                zzejpVar.zzd();
            }
        }
        return zzcaiVar;
    }

    @Nullable
    private final Bundle zzf(String str) {
        Bundle bundle = this.zzh.zzd.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    private final zzgcs zzg(final String str, final List list, final Bundle bundle, final boolean z, final boolean z2) {
        zzgch zzgchVar = new zzgch() { // from class: com.google.android.gms.internal.ads.zzesx
            public final o5.i zza() {
                return zzeta.zzd(this.zza, str, list, bundle, z, z2);
            }
        };
        zzgdm zzgdmVar = this.zzd;
        zzgcs zzgcsVarZzw = zzgcs.zzw(zzgdb.zzk(zzgchVar, zzgdmVar));
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbJ)).booleanValue()) {
            zzgcsVarZzw = (zzgcs) zzgdb.zzo(zzgcsVarZzw, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbC)).longValue(), TimeUnit.MILLISECONDS, this.zze);
        }
        return (zzgcs) zzgdb.zze(zzgcsVarZzw, Throwable.class, new zzfut() { // from class: com.google.android.gms.internal.ads.zzesy
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                int i = zzeta.zzb;
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                String str2 = str;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error calling adapter: ".concat(String.valueOf(str2)));
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznj)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzv(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                    return null;
                }
                com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                return null;
            }
        }, zzgdmVar);
    }

    private final void zzh(zzbrn zzbrnVar, Bundle bundle, @NonNull List list, zzejp zzejpVar) throws RemoteException {
        zzbrnVar.zzh(ObjectWrapper.wrap(this.zzg), this.zza, bundle, (Bundle) list.get(0), this.zzh.zze, zzejpVar);
    }

    public final o5.i zzb() {
        if (this.zzl == 2) {
            return zzgdb.zzh(zzc);
        }
        zzfco zzfcoVar = this.zzh;
        if (zzfcoVar.zzr) {
            if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbP)).split(",")).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzfcoVar.zzd)))) {
                return zzgdb.zzh(zzc);
            }
        }
        return zzgdb.zzk(new zzgch() { // from class: com.google.android.gms.internal.ads.zzesu
            public final o5.i zza() {
                return zzeta.zzc(this.zza);
            }
        }, this.zzd);
    }

    public static /* synthetic */ void zze(zzeta zzetaVar, zzbrn zzbrnVar, Bundle bundle, List list, zzejp zzejpVar, zzcai zzcaiVar) {
        try {
            zzetaVar.zzh(zzbrnVar, bundle, list, zzejpVar);
        } catch (RemoteException e) {
            zzcaiVar.zzd(e);
        }
    }

    private final void zzi(List list, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            zzejq zzejqVar = (zzejq) ((Map.Entry) it.next()).getValue();
            String str = zzejqVar.zza;
            list.add(zzg(str, Collections.singletonList(zzejqVar.zze), zzf(str), zzejqVar.zzb, zzejqVar.zzc));
        }
    }
}
