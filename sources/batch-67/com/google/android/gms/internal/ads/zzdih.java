package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdih extends zzcqv {
    public static final zzfyf zzc = zzfyf.zzs("3010", "3008", "1005", "1009", "2011", "2007");
    private final List zzA;
    private final Executor zzd;
    private final zzdim zze;
    private final zzdiu zzf;
    private final zzdjm zzg;
    private final zzdir zzh;
    private final zzdix zzi;
    private final zzhfs zzj;
    private final zzhfs zzk;
    private final zzhfs zzl;
    private final zzhfs zzm;
    private final zzhfs zzn;

    @Nullable
    private zzdkk zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private final zzbyi zzt;
    private final zzavs zzu;
    private final VersionInfoParcel zzv;
    private final Context zzw;
    private final zzdij zzx;
    private final zzekt zzy;
    private final Map zzz;

    public zzdih(zzcqu zzcquVar, Executor executor, zzdim zzdimVar, zzdiu zzdiuVar, zzdjm zzdjmVar, zzdir zzdirVar, zzdix zzdixVar, zzhfs zzhfsVar, zzhfs zzhfsVar2, zzhfs zzhfsVar3, zzhfs zzhfsVar4, zzhfs zzhfsVar5, zzbyi zzbyiVar, zzavs zzavsVar, VersionInfoParcel versionInfoParcel, Context context, zzdij zzdijVar, zzekt zzektVar, zzazd zzazdVar) {
        super(zzcquVar);
        this.zzd = executor;
        this.zze = zzdimVar;
        this.zzf = zzdiuVar;
        this.zzg = zzdjmVar;
        this.zzh = zzdirVar;
        this.zzi = zzdixVar;
        this.zzj = zzhfsVar;
        this.zzk = zzhfsVar2;
        this.zzl = zzhfsVar3;
        this.zzm = zzhfsVar4;
        this.zzn = zzhfsVar5;
        this.zzt = zzbyiVar;
        this.zzu = zzavsVar;
        this.zzv = versionInfoParcel;
        this.zzw = context;
        this.zzx = zzdijVar;
        this.zzy = zzektVar;
        this.zzz = new HashMap();
        this.zzA = new ArrayList();
    }

    @Nullable
    private final synchronized View zzaa(Map map) {
        if (map != null) {
            zzfyf zzfyfVar = zzc;
            int size = zzfyfVar.size();
            int i = 0;
            while (i < size) {
                WeakReference weakReference = (WeakReference) map.get((String) zzfyfVar.get(i));
                i++;
                if (weakReference != null) {
                    return (View) weakReference.get();
                }
            }
        }
        return null;
    }

    @Nullable
    private final synchronized ImageView.ScaleType zzab() {
        zzdkk zzdkkVar = this.zzo;
        if (zzdkkVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        IObjectWrapper iObjectWrapperZzj = zzdkkVar.zzj();
        if (iObjectWrapperZzj != null) {
            return (ImageView.ScaleType) ObjectWrapper.unwrap(iObjectWrapperZzj);
        }
        return zzdjm.zza;
    }

    private final synchronized void zzad(View view, Map map, Map map2) {
        View viewZzaa;
        if (!this.zzr && (viewZzaa = zzaa(map)) != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznB)).booleanValue()) {
                Rect rect = new Rect();
                if (viewZzaa.getGlobalVisibleRect(rect, new Point()) && viewZzaa.getHeight() == rect.height() && viewZzaa.getWidth() == rect.width()) {
                    this.zzf.zzr(view, map, map2, zzab());
                    this.zzr = true;
                }
            } else if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznC)).booleanValue()) {
                zzbct zzbctVar = zzbdc.zznD;
                if (((Float) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).floatValue() > 0.0d) {
                    double dFloatValue = ((Float) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).floatValue();
                    Rect rect2 = new Rect();
                    if (viewZzaa.getGlobalVisibleRect(rect2, new Point())) {
                        if (rect2.height() * rect2.width() >= ((double) (viewZzaa.getHeight() * viewZzaa.getWidth())) * (dFloatValue / 100.0d)) {
                            this.zzf.zzr(view, map, map2, zzab());
                            this.zzr = true;
                        }
                    }
                }
            } else if (zzY(viewZzaa)) {
                this.zzf.zzr(view, map, map2, zzab());
                this.zzr = true;
            }
        }
    }

    private final synchronized void zzae(View view, Map map, Map map2) {
        this.zzg.zzd(this.zzo);
        this.zzf.zzt(view, map, map2, zzab());
        this.zzq = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzag(zzdkk zzdkkVar) {
        Iterator<String> itKeys;
        View view;
        zzavn zzavnVarZzc;
        if (!this.zzp) {
            this.zzo = zzdkkVar;
            this.zzg.zze(zzdkkVar);
            this.zzf.zzB(zzdkkVar.zzf(), zzdkkVar.zzm(), zzdkkVar.zzn(), zzdkkVar, zzdkkVar);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcR)).booleanValue() && (zzavnVarZzc = this.zzu.zzc()) != null) {
                zzavnVarZzc.zzo(zzdkkVar.zzf());
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbU)).booleanValue()) {
                zzfbt zzfbtVar = ((zzcqv) this).zzb;
                if (zzfbtVar.zzak && (itKeys = zzfbtVar.zzaj.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        zzdkk zzdkkVar2 = this.zzo;
                        WeakReference weakReference = zzdkkVar2 == null ? null : (WeakReference) zzdkkVar2.zzl().get(next);
                        this.zzz.put(next, Boolean.FALSE);
                        if (weakReference != null && (view = (View) weakReference.get()) != null) {
                            zzazc zzazcVar = new zzazc(this.zzw, view);
                            this.zzA.add(zzazcVar);
                            zzazcVar.zzd(new zzdie(this, next));
                        }
                    }
                }
            }
            if (zzdkkVar.zzi() != null) {
                zzdkkVar.zzi().zzd(this.zzt);
            }
        }
    }

    public final synchronized void zzA() {
        this.zzf.zzj();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047 */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 */
    /* JADX WARN: Code duplicated, block: B:34:0x008a */
    public final synchronized void zzB(View view, Map map, Map map2, boolean z) {
        Iterator it;
        View view2;
        if (this.zzq) {
            zzad(view, map, map2);
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbU)).booleanValue() && ((zzcqv) this).zzb.zzak) {
            Map map3 = this.zzz;
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                if (!((Boolean) map3.get((String) it2.next())).booleanValue()) {
                }
            }
            if (!z) {
                zzae(view, map, map2);
                zzad(view, map, map2);
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzef)).booleanValue()) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null) {
                    }
                }
            }
        } else {
            if (!z) {
                zzae(view, map, map2);
                zzad(view, map, map2);
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzef)).booleanValue() && map != null) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null && zzY(view2)) {
                        zzae(view, map, map2);
                        return;
                    }
                }
            }
        }
    }

    public final synchronized void zzC(@Nullable com.google.android.gms.ads.internal.client.zzdj zzdjVar) {
        this.zzf.zzl(zzdjVar);
    }

    public final synchronized void zzD(View view, View view2, Map map, Map map2, boolean z) {
        zzcfe zzcfeVarZzs;
        this.zzg.zzc(this.zzo);
        this.zzf.zzm(view, view2, map, map2, z, zzab());
        if (this.zzs) {
            zzdim zzdimVar = this.zze;
            if (zzdimVar.zzs() != null && (zzcfeVarZzs = zzdimVar.zzs()) != null) {
                zzcfeVarZzs.zzd("onSdkAdUserInteractionClick", new ArrayMap());
            }
        }
    }

    public final synchronized void zzE(@Nullable final View view, final int i) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlM)).booleanValue()) {
            zzdkk zzdkkVar = this.zzo;
            if (zzdkkVar == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                final boolean z = zzdkkVar instanceof zzdjg;
                this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdib
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzdih.zzu(this.zza, view, z, i);
                    }
                });
            }
        }
    }

    public final synchronized void zzF(String str) {
        this.zzf.zzn(str);
    }

    public final synchronized void zzG(Bundle bundle) {
        this.zzf.zzo(bundle);
    }

    public final synchronized void zzH() {
        zzdkk zzdkkVar = this.zzo;
        if (zzdkkVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            final boolean z = zzdkkVar instanceof zzdjg;
            this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdid
                @Override // java.lang.Runnable
                public final void run() {
                    zzdih.zzs(this.zza, z);
                }
            });
        }
    }

    public final synchronized void zzJ() {
        if (this.zzq) {
            return;
        }
        this.zzf.zzu();
    }

    public final synchronized void zzL(View view, MotionEvent motionEvent, View view2) {
        this.zzf.zzv(view, motionEvent, view2);
    }

    public final synchronized void zzM(Bundle bundle) {
        this.zzf.zzw(bundle);
    }

    public final synchronized void zzN(View view) {
        this.zzf.zzx(view);
    }

    public final synchronized void zzO() {
        this.zzf.zzy();
    }

    public final synchronized void zzP(com.google.android.gms.ads.internal.client.zzdf zzdfVar) {
        this.zzf.zzz(zzdfVar);
    }

    public final synchronized void zzQ(com.google.android.gms.ads.internal.client.zzdt zzdtVar) {
        this.zzy.zza(zzdtVar);
    }

    public final synchronized void zzR(zzbie zzbieVar) {
        this.zzf.zzA(zzbieVar);
    }

    public final synchronized void zzS(final zzdkk zzdkkVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbS)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdhw
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzag(zzdkkVar);
                }
            });
        } else {
            zzag(zzdkkVar);
        }
    }

    public final synchronized void zzT(final zzdkk zzdkkVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbS)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdhx
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzah(zzdkkVar);
                }
            });
        } else {
            zzah(zzdkkVar);
        }
    }

    public final synchronized boolean zzV() {
        return this.zzf.zzD();
    }

    public final synchronized boolean zzW() {
        return this.zzf.zzE();
    }

    public final synchronized boolean zzZ(Bundle bundle) {
        if (this.zzq) {
            return true;
        }
        boolean zZzF = this.zzf.zzF(bundle);
        this.zzq = zZzF;
        return zZzF;
    }

    public final synchronized int zza() {
        return this.zzf.zza();
    }

    public final synchronized void zzb() {
        this.zzp = true;
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdic
            @Override // java.lang.Runnable
            public final void run() {
                zzdih.zzv(this.zza);
            }
        });
        super.zzb();
    }

    public final zzdij zzc() {
        return this.zzx;
    }

    public final synchronized JSONObject zzi(View view, Map map, Map map2) {
        return this.zzf.zzf(view, map, map2, zzab());
    }

    public final synchronized JSONObject zzj(View view, Map map, Map map2) {
        return this.zzf.zzg(view, map, map2, zzab());
    }

    public static boolean zzY(View view) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkQ)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        long jZzx = com.google.android.gms.ads.internal.util.zzs.zzx(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            if (jZzx >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkR)).intValue()) {
                return true;
            }
        }
        return false;
    }

    private final void zzac(String str, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfB)).booleanValue()) {
            zzf("Google", true);
            return;
        }
        o5.i iVarZzw = this.zze.zzw();
        if (iVarZzw == null) {
            return;
        }
        zzgdb.zzr(iVarZzw, new zzdif(this, "Google", true), this.zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaf(View view, @Nullable zzecz zzeczVar) {
        zzcfe zzcfeVarZzr = this.zze.zzr();
        if (!this.zzh.zzd() || zzeczVar == null || zzcfeVarZzr == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzC().zzj(zzeczVar.zza(), view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzah(zzdkk zzdkkVar) {
        this.zzf.zzC(zzdkkVar.zzf(), zzdkkVar.zzl());
        if (zzdkkVar.zzh() != null) {
            zzdkkVar.zzh().setClickable(false);
            zzdkkVar.zzh().removeAllViews();
        }
        if (zzdkkVar.zzi() != null) {
            zzdkkVar.zzi().zze(this.zzt);
        }
        this.zzo = null;
    }

    public static /* synthetic */ void zzs(zzdih zzdihVar, boolean z) {
        zzdkk zzdkkVar = zzdihVar.zzo;
        if (zzdkkVar != null) {
            zzdihVar.zzf.zzq(null, zzdkkVar.zzf(), zzdihVar.zzo.zzl(), zzdihVar.zzo.zzm(), z, zzdihVar.zzab(), 0);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        }
    }

    public static /* synthetic */ void zzt(zzdih zzdihVar) {
        try {
            zzdim zzdimVar = zzdihVar.zze;
            int iZzc = zzdimVar.zzc();
            if (iZzc == 1) {
                zzbho zzbhoVarZzb = zzdihVar.zzi.zzb();
                if (zzbhoVarZzb != null) {
                    zzdihVar.zzac("Google", true);
                    zzbhoVarZzb.zze((zzbhe) zzdihVar.zzj.zzb());
                    return;
                }
                return;
            }
            if (iZzc == 2) {
                zzbhl zzbhlVarZza = zzdihVar.zzi.zza();
                if (zzbhlVarZza != null) {
                    zzdihVar.zzac("Google", true);
                    zzbhlVarZza.zze((zzbhc) zzdihVar.zzk.zzb());
                    return;
                }
                return;
            }
            if (iZzc == 3) {
                zzbhu zzbhuVarZzd = zzdihVar.zzi.zzd(zzdimVar.zzA());
                if (zzbhuVarZzd != null) {
                    if (zzdimVar.zzs() != null) {
                        zzdihVar.zzf("Google", true);
                    }
                    zzbhuVarZzd.zze((zzbhh) zzdihVar.zzn.zzb());
                    return;
                }
                return;
            }
            if (iZzc == 6) {
                zzbib zzbibVarZzf = zzdihVar.zzi.zzf();
                if (zzbibVarZzf != null) {
                    zzdihVar.zzac("Google", true);
                    zzbibVarZzf.zze((zzbih) zzdihVar.zzl.zzb());
                    return;
                }
                return;
            }
            if (iZzc != 7) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Wrong native template id!");
            } else {
                zzbmw zzbmwVarZzg = zzdihVar.zzi.zzg();
                if (zzbmwVarZzg != null) {
                    zzbmwVarZzg.zzg((zzbmq) zzdihVar.zzm.zzb());
                }
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("RemoteException when notifyAdLoad is called", e);
        }
    }

    public static /* synthetic */ void zzu(zzdih zzdihVar, View view, boolean z, int i) {
        zzdkk zzdkkVar = zzdihVar.zzo;
        if (zzdkkVar != null) {
            zzdihVar.zzf.zzq(view, zzdkkVar.zzf(), zzdihVar.zzo.zzl(), zzdihVar.zzo.zzm(), z, zzdihVar.zzab(), i);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Ad should be associated with an ad view before calling performClickForCustomGesture()");
        }
    }

    public static /* synthetic */ void zzv(zzdih zzdihVar) {
        zzdihVar.zzf.zzk();
        zzdihVar.zze.zzI();
    }

    public final void zzI(Bundle bundle) {
        final zzcfe zzcfeVarZzs = this.zze.zzs();
        if (zzcfeVarZzs == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Video webview is null");
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdia
                @Override // java.lang.Runnable
                public final void run() {
                    zzfyf zzfyfVar = zzdih.zzc;
                    zzcfeVarZzs.zze("onVideoEvent", jSONObject);
                }
            });
        } catch (JSONException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error reading event signals", e);
        }
    }

    public final void zzK(View view) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfB)).booleanValue()) {
            zzdim zzdimVar = this.zze;
            if (zzdimVar.zzc() != 3) {
                zzcai zzcaiVarZzp = zzdimVar.zzp();
                if (zzcaiVarZzp == null) {
                    return;
                }
                zzgdb.zzr(zzcaiVarZzp, new zzdig(this, view), this.zzd);
                return;
            }
        }
        zzaf(view, this.zze.zzu());
    }

    public final boolean zzU() {
        return this.zzh.zze();
    }

    public final boolean zzX() {
        return this.zzh.zzd();
    }

    @Nullable
    public final zzecz zzf(String str, boolean z) {
        boolean z2;
        String str2;
        zzecv zzecvVar;
        zzecw zzecwVar;
        String str3;
        zzdir zzdirVar = this.zzh;
        if (zzdirVar.zzd() && !TextUtils.isEmpty(str)) {
            zzdim zzdimVar = this.zze;
            zzcfe zzcfeVarZzr = zzdimVar.zzr();
            zzcfe zzcfeVarZzs = zzdimVar.zzs();
            if (zzcfeVarZzr == null && zzcfeVarZzs == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            zzdirVar.zza();
            int iZzc = zzdirVar.zza().zzc();
            int i2 = iZzc - 1;
            boolean z3 = false;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (iZzc != 1) {
                        str3 = iZzc != 2 ? "UNKNOWN" : "DISPLAY";
                    } else {
                        str3 = "VIDEO";
                    }
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Unknown omid media type: " + str3 + ". Not initializing Omid.");
                    return null;
                }
                if (zzcfeVarZzr == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid media type was display but there was no display webview.");
                    return null;
                }
                z2 = false;
                z3 = true;
            } else if (zzcfeVarZzs != null) {
                z2 = true;
            } else {
                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid media type was video but there was no video webview.");
            }
            if (z3) {
                str2 = null;
            } else {
                str2 = "javascript";
                zzcfeVarZzr = zzcfeVarZzs;
            }
            if (zzcfeVarZzr == null) {
                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Webview is null in InternalNativeAd");
                return null;
            }
            if (!com.google.android.gms.ads.internal.zzv.zzC().zzl(this.zzw)) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            VersionInfoParcel versionInfoParcel = this.zzv;
            String str4 = versionInfoParcel.buddyApkVersion + "." + versionInfoParcel.clientJarVersion;
            if (z2) {
                zzecvVar = zzecv.zzc;
                zzecwVar = zzecw.zzb;
            } else {
                zzecvVar = zzecv.zzb;
                zzecwVar = zzdimVar.zzc() == 3 ? zzecw.zzd : zzecw.zzc;
            }
            zzecz zzeczVarZzb = com.google.android.gms.ads.internal.zzv.zzC().zzb(str4, zzcfeVarZzr.zzG(), "", "javascript", str2, str, zzecwVar, zzecvVar, ((zzcqv) this).zzb.zzal);
            if (zzeczVarZzb == null) {
                int i8 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to create omid session in InternalNativeAd");
                return null;
            }
            zzdimVar.zzW(zzeczVarZzb);
            zzcfeVarZzr.zzat(zzeczVarZzb);
            if (z2) {
                zzfld zzfldVarZza = zzeczVarZzb.zza();
                if (zzcfeVarZzs != null) {
                    com.google.android.gms.ads.internal.zzv.zzC().zzj(zzfldVarZza, zzcfeVarZzs.zzF());
                }
                this.zzs = true;
            }
            if (z) {
                com.google.android.gms.ads.internal.zzv.zzC().zzk(zzeczVarZzb.zza());
                zzcfeVarZzr.zzd("onSdkLoaded", new ArrayMap());
            }
            return zzeczVarZzb;
        }
        return null;
    }

    public final String zzg() {
        return this.zzh.zzb();
    }

    @AnyThread
    public final void zzk() {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzdhy
            @Override // java.lang.Runnable
            public final void run() {
                zzdih.zzt(this.zza);
            }
        };
        Executor executor = this.zzd;
        executor.execute(runnable);
        if (this.zze.zzc() != 7) {
            final zzdiu zzdiuVar = this.zzf;
            Objects.requireNonNull(zzdiuVar);
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdhz
                @Override // java.lang.Runnable
                public final void run() {
                    zzdiuVar.zzs();
                }
            });
        }
        super.zzk();
    }

    public final void zzz(View view) {
        zzecz zzeczVarZzu = this.zze.zzu();
        if (!this.zzh.zzd() || zzeczVarZzu == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzC().zzg(zzeczVarZzu.zza(), view);
    }
}
