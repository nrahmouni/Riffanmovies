package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdeu extends zzcqv {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdda zze;
    private final zzdgg zzf;
    private final zzcrq zzg;
    private final zzfok zzh;
    private final zzcwe zzi;
    private final zzbzu zzj;
    private boolean zzk;

    public final void finalize() throws Throwable {
        try {
            final zzcfe zzcfeVar = (zzcfe) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgP)).booleanValue()) {
                if (!this.zzk && zzcfeVar != null) {
                    zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdet
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzcfeVar.destroy();
                        }
                    });
                }
            } else if (zzcfeVar != null) {
                zzcfeVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    public final boolean zza() {
        return this.zzg.zzg();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005f */
    /* JADX WARN: Code duplicated, block: B:13:0x007a */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:23:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:26:0x00bf */
    /* JADX WARN: Code duplicated, block: B:27:0x00c1 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$znv64g
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    public final boolean zzc(boolean z, Activity activity) {
        Context context;
        zzfbt zzfbtVarZzD;
        zzdda zzddaVar = this.zze;
        zzddaVar.zzb();
        com.google.android.gms.ads.internal.zzv.zzr();
        zzdgg zzdggVar = this.zzf;
        if (com.google.android.gms.ads.internal.util.zzs.zzO(zzdggVar.zza())) {
            zzcfe zzcfeVar = (zzcfe) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmf)).booleanValue()) {
                if (this.zzk) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("The interstitial ad has been shown.");
                    this.zzi.zzc(zzfdp.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzk) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    try {
                        zzdggVar.zzb(z, context, this.zzi);
                        zzddaVar.zza();
                        this.zzk = true;
                        return true;
                    } catch (zzdgf e) {
                        this.zzi.zze(e);
                    }
                }
            } else {
                if (this.zzk) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("The interstitial ad has been shown.");
                    this.zzi.zzc(zzfdp.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzk) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    try {
                        zzdggVar.zzb(z, context, this.zzi);
                        zzddaVar.zza();
                        this.zzk = true;
                        return true;
                    } catch (zzdgf e2) {
                        this.zzi.zze(e2);
                    }
                }
            }
        } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaO)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzr();
            if (com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc)) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                this.zzi.zzd();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaP)).booleanValue()) {
                    this.zzh.zza(((zzcqv) this).zza.zzb.zzb.zzb);
                }
            } else {
                zzcfe zzcfeVar2 = (zzcfe) this.zzd.get();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmf)).booleanValue() || zzcfeVar2 == null || (zzfbtVarZzD = zzcfeVar2.zzD()) == null || !zzfbtVarZzD.zzar || zzfbtVarZzD.zzas == this.zzj.zzb()) {
                    if (this.zzk) {
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("The interstitial ad has been shown.");
                        this.zzi.zzc(zzfdp.zzd(10, null, null));
                    }
                    context = activity;
                    if (!this.zzk) {
                        if (activity == null) {
                            context = this.zzc;
                        }
                        try {
                            zzdggVar.zzb(z, context, this.zzi);
                            zzddaVar.zza();
                            this.zzk = true;
                            return true;
                        } catch (zzdgf e3) {
                            this.zzi.zze(e3);
                        }
                    }
                } else {
                    int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("The interstitial consent form has been shown.");
                    this.zzi.zzc(zzfdp.zzd(12, "The consent form has already been shown.", null));
                }
            }
        } else {
            zzcfe zzcfeVar3 = (zzcfe) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmf)).booleanValue()) {
                if (this.zzk) {
                    int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("The interstitial ad has been shown.");
                    this.zzi.zzc(zzfdp.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzk) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    try {
                        zzdggVar.zzb(z, context, this.zzi);
                        zzddaVar.zza();
                        this.zzk = true;
                        return true;
                    } catch (zzdgf e4) {
                        this.zzi.zze(e4);
                    }
                }
            } else {
                if (this.zzk) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("The interstitial ad has been shown.");
                    this.zzi.zzc(zzfdp.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzk) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    try {
                        zzdggVar.zzb(z, context, this.zzi);
                        zzddaVar.zza();
                        this.zzk = true;
                        return true;
                    } catch (zzdgf e5) {
                        this.zzi.zze(e5);
                    }
                }
            }
        }
        return false;
    }

    public zzdeu(zzcqu zzcquVar, Context context, zzcfe zzcfeVar, zzdda zzddaVar, zzdgg zzdggVar, zzcrq zzcrqVar, zzfok zzfokVar, zzcwe zzcweVar, zzbzu zzbzuVar) {
        super(zzcquVar);
        this.zzk = false;
        this.zzc = context;
        this.zzd = new WeakReference(zzcfeVar);
        this.zze = zzddaVar;
        this.zzf = zzdggVar;
        this.zzg = zzcrqVar;
        this.zzh = zzfokVar;
        this.zzi = zzcweVar;
        this.zzj = zzbzuVar;
    }
}
