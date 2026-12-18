package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzduw {
    private final zzdug zza;
    private final zzdpp zzb;
    private final Object zzc = new Object();

    @GuardedBy("lock")
    private final List zzd = new ArrayList();

    @GuardedBy("lock")
    private boolean zze;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(List list) {
        zzdpo zzdpoVarZza;
        zzdpo zzdpoVarZza2;
        zzbsc zzbscVar;
        synchronized (this.zzc) {
            if (this.zze) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzbmb zzbmbVar = (zzbmb) it.next();
                String string = (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjC)).booleanValue() || (zzdpoVarZza2 = this.zzb.zza(zzbmbVar.zza)) == null || (zzbscVar = zzdpoVarZza2.zzc) == null) ? "" : zzbscVar.toString();
                String str = string;
                boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjD)).booleanValue() && (zzdpoVarZza = this.zzb.zza(zzbmbVar.zza)) != null && zzdpoVarZza.zzd;
                List list2 = this.zzd;
                String str2 = zzbmbVar.zza;
                list2.add(new zzduv(str2, str, this.zzb.zzb(str2), zzbmbVar.zzb ? 1 : 0, zzbmbVar.zzd, zzbmbVar.zzc, z));
            }
            this.zze = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d */
    public final JSONArray zza() throws JSONException {
        Iterator it;
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            if (this.zze) {
                it = this.zzd.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((zzduv) it.next()).zza());
                }
            } else {
                zzdug zzdugVar = this.zza;
                if (zzdugVar.zzt()) {
                    zzd(zzdugVar.zzg());
                    it = this.zzd.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((zzduv) it.next()).zza());
                    }
                } else {
                    zzc();
                }
            }
        }
        return jSONArray;
    }

    public final void zzc() {
        this.zza.zzs(new zzduu(this));
    }

    public zzduw(zzdug zzdugVar, zzdpp zzdppVar) {
        this.zza = zzdugVar;
        this.zzb = zzdppVar;
    }
}
