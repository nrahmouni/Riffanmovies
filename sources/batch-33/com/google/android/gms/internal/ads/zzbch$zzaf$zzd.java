package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum zzbch$zzaf$zzd implements zzgyz {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);

    public static final int zzg = 0;
    public static final int zzh = 1;
    public static final int zzi = 2;
    public static final int zzj = 3;
    public static final int zzk = 4;
    public static final int zzl = 5;
    private static final zzgza<zzbch$zzaf$zzd> zzm = new zzgza<zzbch$zzaf$zzd>() { // from class: com.google.android.gms.internal.ads.zzbch$zzaf$zzd.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzaf$zzd zzb(int i) {
            return zzbch$zzaf$zzd.zzb(i);
        }
    };
    private final int zzo;

    public static zzbch$zzaf$zzd zzb(int i) {
        if (i == 0) {
            return UNSPECIFIED;
        }
        if (i == 1) {
            return CONNECTING;
        }
        if (i == 2) {
            return CONNECTED;
        }
        if (i == 3) {
            return DISCONNECTING;
        }
        if (i == 4) {
            return DISCONNECTED;
        }
        if (i != 5) {
            return null;
        }
        return SUSPENDED;
    }

    public static zzgza<zzbch$zzaf$zzd> zzd() {
        return zzm;
    }

    public static zzgzb zze() {
        return zza.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzo);
    }

    public final int zza() {
        return this.zzo;
    }

    zzbch$zzaf$zzd(int i) {
        this.zzo = i;
    }
}
