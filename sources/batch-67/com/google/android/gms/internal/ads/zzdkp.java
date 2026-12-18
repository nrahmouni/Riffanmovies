package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdkp implements zzdiu, zzdaq {

    @Nullable
    private final zzbqd zza;
    private final zzcwj zzb;
    private final zzcyf zzc;
    private final zzcvp zzd;
    private final zzddu zze;
    private final Context zzf;
    private final zzfbt zzg;
    private final VersionInfoParcel zzh;
    private final zzfco zzi;
    private boolean zzj = false;
    private boolean zzk = false;
    private boolean zzl = true;

    @Nullable
    private final zzbpz zzm;

    @Nullable
    private final zzbqa zzn;

    public zzdkp(@Nullable zzbpz zzbpzVar, @Nullable zzbqa zzbqaVar, @Nullable zzbqd zzbqdVar, zzcwj zzcwjVar, zzcyf zzcyfVar, zzcvp zzcvpVar, zzddu zzdduVar, Context context, zzfbt zzfbtVar, VersionInfoParcel versionInfoParcel, zzfco zzfcoVar) {
        this.zzm = zzbpzVar;
        this.zzn = zzbqaVar;
        this.zza = zzbqdVar;
        this.zzb = zzcwjVar;
        this.zzc = zzcyfVar;
        this.zzd = zzcvpVar;
        this.zze = zzdduVar;
        this.zzf = context;
        this.zzg = zzfbtVar;
        this.zzh = versionInfoParcel;
        this.zzi = zzfcoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzA(zzbie zzbieVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final boolean zzD() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final boolean zzE() {
        return this.zzg.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final boolean zzF(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdaq
    public final void zzdp() {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    @Nullable
    public final JSONObject zzf(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    @Nullable
    public final JSONObject zzg(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzj() {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzk() {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzn(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzo(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzr(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzs() {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzu() {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzv(View view, MotionEvent motionEvent, @Nullable View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzw(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzx(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzy() {
        this.zzk = true;
    }

    private final void zzc(View view) {
        try {
            zzbqd zzbqdVar = this.zza;
            if (zzbqdVar != null && !zzbqdVar.zzA()) {
                zzbqdVar.zzw(ObjectWrapper.wrap(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkY)).booleanValue()) {
                    this.zze.zzdf();
                    return;
                }
                return;
            }
            zzbpz zzbpzVar = this.zzm;
            if (zzbpzVar != null && !zzbpzVar.zzx()) {
                zzbpzVar.zzs(ObjectWrapper.wrap(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkY)).booleanValue()) {
                    this.zze.zzdf();
                    return;
                }
                return;
            }
            zzbqa zzbqaVar = this.zzn;
            if (zzbqaVar == null || zzbqaVar.zzv()) {
                return;
            }
            zzbqaVar.zzq(ObjectWrapper.wrap(view));
            this.zzd.onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkY)).booleanValue()) {
                this.zze.zzdf();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call handleClick", e);
        }
    }

    private static final HashMap zzd(Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            synchronized (map) {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        map2.put((String) entry.getKey(), view);
                    }
                }
            }
        }
        return map2;
    }

    @Override // com.google.android.gms.internal.ads.zzdaq
    public final void zzdq() {
        try {
            zzbqd zzbqdVar = this.zza;
            if (zzbqdVar == null || !zzbqdVar.zzB()) {
                return;
            }
            zzfbt zzfbtVar = this.zzg;
            if (zzfbtVar.zze == 4 || zzfbtVar.zzaC) {
                zzbqdVar.zzx();
                this.zzb.zza();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to report impression from an adapter", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzi() {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzl(@Nullable com.google.android.gms.ads.internal.client.zzdj zzdjVar) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzm(View view, @Nullable View view2, @Nullable Map map, @Nullable Map map2, boolean z, @Nullable ImageView.ScaleType scaleType) {
        if (this.zzk && this.zzg.zzL) {
            return;
        }
        zzc(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzq(View view, View view2, Map map, Map map2, boolean z, @Nullable ImageView.ScaleType scaleType, int i) {
        if (!this.zzk) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.zzg.zzL) {
            zzc(view2);
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzt(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
        try {
            if (!this.zzj) {
                this.zzj = com.google.android.gms.ads.internal.zzv.zzu().zzn(this.zzf, this.zzh.afmaVersion, this.zzg.zzC.toString(), this.zzi.zzf);
            }
            if (this.zzl) {
                zzbqd zzbqdVar = this.zza;
                if (zzbqdVar == null) {
                    zzbpz zzbpzVar = this.zzm;
                    if (zzbpzVar != null && !zzbpzVar.zzy()) {
                        zzbpzVar.zzt();
                        this.zzb.zza();
                        return;
                    }
                    zzbqa zzbqaVar = this.zzn;
                    if (zzbqaVar == null || zzbqaVar.zzw()) {
                        return;
                    }
                    zzbqaVar.zzr();
                    this.zzb.zza();
                    return;
                }
                zzfbt zzfbtVar = this.zzg;
                if (zzfbtVar.zzaC) {
                    if (zzbqdVar.zzB()) {
                        return;
                    }
                    zzbqdVar.zzx();
                    this.zzb.zza();
                    return;
                }
                if (zzbqdVar.zzB() && zzfbtVar.zze == 4) {
                    this.zzc.zza();
                } else {
                    zzbqdVar.zzx();
                    this.zzb.zza();
                }
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call recordImpression", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzz(com.google.android.gms.ads.internal.client.zzdf zzdfVar) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cc */
    /* JADX WARN: Code duplicated, block: B:84:0x005f */
    /* JADX WARN: Code duplicated, block: B:87:0x0045 */
    /* JADX WARN: Code duplicated, block: B:90:0x00c6 */
    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzB(View view, @Nullable Map map, @Nullable Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Map map3;
        Map map4;
        Object obj;
        ClassLoader classLoader;
        Iterator it;
        IObjectWrapper iObjectWrapperZzj;
        try {
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(view);
            JSONObject jSONObject = this.zzg.zzaj;
            boolean z = true;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbH)).booleanValue() && jSONObject.length() != 0) {
                if (map == null) {
                    map3 = new HashMap();
                } else {
                    map3 = map;
                }
                if (map2 == null) {
                    map4 = new HashMap();
                } else {
                    map4 = map2;
                }
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbI)).booleanValue() && next.equals("3010")) {
                                zzbqd zzbqdVar = this.zza;
                                Object objUnwrap = null;
                                try {
                                    if (zzbqdVar != null) {
                                        iObjectWrapperZzj = zzbqdVar.zzn();
                                    } else {
                                        zzbpz zzbpzVar = this.zzm;
                                        if (zzbpzVar != null) {
                                            iObjectWrapperZzj = zzbpzVar.zzk();
                                        } else {
                                            zzbqa zzbqaVar = this.zzn;
                                            if (zzbqaVar != null) {
                                                iObjectWrapperZzj = zzbqaVar.zzj();
                                            } else {
                                                iObjectWrapperZzj = null;
                                            }
                                        }
                                    }
                                    if (iObjectWrapperZzj != null) {
                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzj);
                                    }
                                } catch (RemoteException | IllegalArgumentException unused) {
                                }
                                if (objUnwrap != null) {
                                    cls = objUnwrap.getClass();
                                    try {
                                        ArrayList arrayList = new ArrayList();
                                        com.google.android.gms.ads.internal.util.zzbs.zzc(jSONArrayOptJSONArray, arrayList);
                                        com.google.android.gms.ads.internal.zzv.zzr();
                                        classLoader = this.zzf.getClassLoader();
                                        it = arrayList.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                                }
                                            }
                                        }
                                    } catch (JSONException unused2) {
                                        continue;
                                    }
                                }
                            } else {
                                try {
                                    ArrayList arrayList2 = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbs.zzc(jSONArrayOptJSONArray, arrayList2);
                                    com.google.android.gms.ads.internal.zzv.zzr();
                                    classLoader = this.zzf.getClassLoader();
                                    it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused3) {
                                    continue;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.zzl = z;
            HashMap mapZzd = zzd(map);
            HashMap mapZzd2 = zzd(map2);
            zzbqd zzbqdVar2 = this.zza;
            if (zzbqdVar2 != null) {
                zzbqdVar2.zzy(iObjectWrapperWrap, ObjectWrapper.wrap(mapZzd), ObjectWrapper.wrap(mapZzd2));
                return;
            }
            zzbpz zzbpzVar2 = this.zzm;
            if (zzbpzVar2 != null) {
                zzbpzVar2.zzv(iObjectWrapperWrap, ObjectWrapper.wrap(mapZzd), ObjectWrapper.wrap(mapZzd2));
                zzbpzVar2.zzu(iObjectWrapperWrap);
                return;
            }
            zzbqa zzbqaVar2 = this.zzn;
            if (zzbqaVar2 != null) {
                zzbqaVar2.zzt(iObjectWrapperWrap, ObjectWrapper.wrap(mapZzd), ObjectWrapper.wrap(mapZzd2));
                zzbqaVar2.zzs(iObjectWrapperWrap);
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call trackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdiu
    public final void zzC(View view, @Nullable Map map) {
        try {
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(view);
            zzbqd zzbqdVar = this.zza;
            if (zzbqdVar != null) {
                zzbqdVar.zzz(iObjectWrapperWrap);
                return;
            }
            zzbpz zzbpzVar = this.zzm;
            if (zzbpzVar != null) {
                zzbpzVar.zzw(iObjectWrapperWrap);
                return;
            }
            zzbqa zzbqaVar = this.zzn;
            if (zzbqaVar != null) {
                zzbqaVar.zzu(iObjectWrapperWrap);
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call untrackView", e);
        }
    }
}
