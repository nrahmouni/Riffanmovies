package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdmz extends zzbhg {
    private final Context zza;
    private final zzdim zzb;
    private zzdjm zzc;
    private zzdih zzd;

    public final com.google.android.gms.ads.internal.client.zzed zze() {
        return this.zzb.zzj();
    }

    public final zzbgk zzf() throws RemoteException {
        try {
            return this.zzd.zzc().zza();
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    public final zzbgn zzg(String str) {
        return (zzbgn) this.zzb.zzh().get(str);
    }

    public final IObjectWrapper zzh() {
        return ObjectWrapper.wrap(this.zza);
    }

    public final String zzi() {
        return this.zzb.zzA();
    }

    public final String zzj(String str) {
        return (String) this.zzb.zzi().get(str);
    }

    public final List zzk() {
        try {
            zzdim zzdimVar = this.zzb;
            SimpleArrayMap simpleArrayMapZzh = zzdimVar.zzh();
            SimpleArrayMap simpleArrayMapZzi = zzdimVar.zzi();
            String[] strArr = new String[simpleArrayMapZzh.size() + simpleArrayMapZzi.size()];
            int i = 0;
            for (int i2 = 0; i2 < simpleArrayMapZzh.size(); i2++) {
                strArr[i] = (String) simpleArrayMapZzh.keyAt(i2);
                i++;
            }
            for (int i3 = 0; i3 < simpleArrayMapZzi.size(); i3++) {
                strArr[i] = (String) simpleArrayMapZzi.keyAt(i3);
                i++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    public final void zzl() {
        zzdih zzdihVar = this.zzd;
        if (zzdihVar != null) {
            zzdihVar.zzb();
        }
        this.zzd = null;
        this.zzc = null;
    }

    public final void zzm() {
        try {
            String strZzC = this.zzb.zzC();
            if (Objects.equals(strZzC, "Google")) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Illegal argument specified for omid partner name.");
            } else if (TextUtils.isEmpty(strZzC)) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Not starting OMID session. OM partner name has not been configured.");
            } else {
                zzdih zzdihVar = this.zzd;
                if (zzdihVar != null) {
                    zzdihVar.zzf(strZzC, false);
                }
            }
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    public final void zzn(String str) {
        zzdih zzdihVar = this.zzd;
        if (zzdihVar != null) {
            zzdihVar.zzF(str);
        }
    }

    public final void zzo() {
        zzdih zzdihVar = this.zzd;
        if (zzdihVar != null) {
            zzdihVar.zzJ();
        }
    }

    public final boolean zzq() {
        zzdih zzdihVar = this.zzd;
        if (zzdihVar != null && !zzdihVar.zzX()) {
            return false;
        }
        zzdim zzdimVar = this.zzb;
        return zzdimVar.zzr() != null && zzdimVar.zzs() == null;
    }

    public final boolean zzt() {
        zzdim zzdimVar = this.zzb;
        zzecz zzeczVarZzu = zzdimVar.zzu();
        if (zzeczVarZzu == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Trying to start OMID session before creation.");
            return false;
        }
        com.google.android.gms.ads.internal.zzv.zzC().zzk(zzeczVarZzu.zza());
        if (zzdimVar.zzr() == null) {
            return true;
        }
        zzdimVar.zzr().zzd("onSdkLoaded", new ArrayMap());
        return true;
    }

    public zzdmz(Context context, zzdim zzdimVar, zzdjm zzdjmVar, zzdih zzdihVar) {
        this.zza = context;
        this.zzb = zzdimVar;
        this.zzc = zzdjmVar;
        this.zzd = zzdihVar;
    }

    public final void zzp(IObjectWrapper iObjectWrapper) {
        zzdih zzdihVar;
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if ((objUnwrap instanceof View) && this.zzb.zzu() != null && (zzdihVar = this.zzd) != null) {
            zzdihVar.zzK((View) objUnwrap);
        }
    }

    public final boolean zzr(IObjectWrapper iObjectWrapper) {
        zzdjm zzdjmVar;
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if ((objUnwrap instanceof ViewGroup) && (zzdjmVar = this.zzc) != null && zzdjmVar.zzf((ViewGroup) objUnwrap)) {
            this.zzb.zzq().zzar(new zzdmy(this, "_videoMediaView"));
            return true;
        }
        return false;
    }

    public final boolean zzs(IObjectWrapper iObjectWrapper) {
        zzdjm zzdjmVar;
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if ((objUnwrap instanceof ViewGroup) && (zzdjmVar = this.zzc) != null && zzdjmVar.zzg((ViewGroup) objUnwrap)) {
            this.zzb.zzs().zzar(new zzdmy(this, "_videoMediaView"));
            return true;
        }
        return false;
    }
}
