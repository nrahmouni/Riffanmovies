package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzel {

    @Nullable
    private static zzel zza;
    private final Executor zzb;
    private final CopyOnWriteArrayList zzc;
    private final Object zzd;

    @GuardedBy("lock")
    private int zze;

    @GuardedBy("lock")
    private boolean zzf;

    public static synchronized zzel zzb(Context context) {
        if (zza == null) {
            zza = new zzel(context);
        }
        return zza;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0036 */
    /* JADX WARN: Code duplicated, block: B:20:0x0038 */
    /* JADX WARN: Code duplicated, block: B:22:0x003f */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 */
    /* JADX WARN: Code duplicated, block: B:25:0x0047 */
    /* JADX WARN: Code duplicated, block: B:26:0x0049 */
    /* JADX WARN: Code duplicated, block: B:27:0x004b */
    /* JADX WARN: Code duplicated, block: B:4:0x0012 */
    public static /* synthetic */ void zzd(zzel zzelVar, Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 2;
        if (connectivityManager == null) {
            i = 0;
        } else {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    i = 1;
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case zzbch$zzaf$zza.zzf /* 6 */:
                            case zzbch$zzaf$zza.zzg /* 7 */:
                            case zzbch$zzaf$zza.zzh /* 8 */:
                            case zzbch$zzaf$zza.zzi /* 9 */:
                            case zzbch$zzaf$zza.zzj /* 10 */:
                            case zzbch$zzaf$zza.zzk /* 11 */:
                            case zzbch$zzaf$zza.zzl /* 12 */:
                            case 14:
                            case 15:
                            case 17:
                                i = 4;
                                break;
                            case zzbch$zzaf$zza.zzm /* 13 */:
                                i = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i = 6;
                                break;
                            case 18:
                                break;
                            case 20:
                                if (Build.VERSION.SDK_INT >= 29) {
                                    i = 0;
                                } else {
                                    i = 9;
                                }
                                break;
                        }
                    } else if (type != 1) {
                        if (type == 4 || type == 5) {
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case zzbch$zzaf$zza.zzf /* 6 */:
                                case zzbch$zzaf$zza.zzg /* 7 */:
                                case zzbch$zzaf$zza.zzh /* 8 */:
                                case zzbch$zzaf$zza.zzi /* 9 */:
                                case zzbch$zzaf$zza.zzj /* 10 */:
                                case zzbch$zzaf$zza.zzk /* 11 */:
                                case zzbch$zzaf$zza.zzl /* 12 */:
                                case 14:
                                case 15:
                                case 17:
                                    i = 4;
                                    break;
                                case zzbch$zzaf$zza.zzm /* 13 */:
                                    i = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i = 6;
                                    break;
                                case 18:
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i = 0;
                                    } else {
                                        i = 9;
                                    }
                                    break;
                            }
                        } else if (type != 6) {
                            i = type != 9 ? 8 : 7;
                        } else {
                            i = 5;
                        }
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT < 31 || i != 5) {
            zzelVar.zzh(i);
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            zzef zzefVar = new zzef(zzelVar);
            n2.a.a(telephonyManager, zzelVar.zzb, zzefVar);
            n2.b.a(telephonyManager, zzefVar);
        } catch (RuntimeException unused2) {
            zzelVar.zzh(5);
        }
    }

    private final void zzg() {
        CopyOnWriteArrayList<zzeh> copyOnWriteArrayList = this.zzc;
        for (zzeh zzehVar : copyOnWriteArrayList) {
            if (zzehVar.zzc()) {
                copyOnWriteArrayList.remove(zzehVar);
            }
        }
    }

    public final int zza() {
        int i;
        synchronized (this.zzd) {
            i = this.zze;
        }
        return i;
    }

    private zzel(final Context context) {
        Executor executorZza = zzde.zza();
        this.zzb = executorZza;
        this.zzc = new CopyOnWriteArrayList();
        this.zzd = new Object();
        this.zze = 0;
        executorZza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzee
            @Override // java.lang.Runnable
            public final void run() {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new zzej(this.zza, null), intentFilter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh(int i) {
        zzg();
        synchronized (this.zzd) {
            if (this.zzf && this.zze == i) {
                return;
            }
            this.zzf = true;
            this.zze = i;
            Iterator it = this.zzc.iterator();
            while (it.hasNext()) {
                ((zzeh) it.next()).zzb();
            }
        }
    }

    public final void zzf(zzzn zzznVar, Executor executor) {
        boolean z;
        zzg();
        zzeh zzehVar = new zzeh(this, zzznVar, executor);
        synchronized (this.zzd) {
            this.zzc.add(zzehVar);
            z = this.zzf;
        }
        if (z) {
            zzehVar.zzb();
        }
    }
}
