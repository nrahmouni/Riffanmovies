package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgub extends zzgyv implements zzhah {
    private static final zzgub zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgzh zzd = zzgyv.zzbK();

    public final int zzb() {
        return this.zzc;
    }

    public final List zzh() {
        return this.zzd;
    }

    static {
        zzgub zzgubVar = new zzgub();
        zza = zzgubVar;
        zzgyv.zzbZ(zzgub.class, zzgubVar);
    }

    public static zzgtx zzc() {
        return (zzgtx) zza.zzaZ();
    }

    public static zzgub zzg(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzgub) zzgyv.zzbu(zza, inputStream, zzgyfVar);
    }

    public final int zza() {
        return this.zzd.size();
    }

    public final zzgtz zzd(int i) {
        return (zzgtz) this.zzd.get(i);
    }

    private zzgub() {
    }

    public static /* synthetic */ void zzi(zzgub zzgubVar, zzgtz zzgtzVar) {
        zzgtzVar.getClass();
        zzgzh zzgzhVar = zzgubVar.zzd;
        if (!zzgzhVar.zzc()) {
            zzgubVar.zzd = zzgyv.zzbL(zzgzhVar);
        }
        zzgubVar.zzd.add(zzgtzVar);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgua zzguaVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgub.class) {
                                        zzgyqVar = zzb;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq(zza);
                                            zzb = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zza;
                    }
                    return new zzgtx(zzguaVar);
                }
                return new zzgub();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", zzgtz.class});
        }
        return (byte) 1;
    }
}
