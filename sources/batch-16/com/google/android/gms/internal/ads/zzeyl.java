package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeyl implements zzezk {
    private zzcux zza;
    private final Executor zzb = zzgdt.zzc();

    public final zzcux zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final /* bridge */ /* synthetic */ o5.i zzc(zzezl zzezlVar, zzezj zzezjVar, @Nullable Object obj) {
        return zzb(zzezlVar, zzezjVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final /* synthetic */ Object zzd() {
        return this.zza;
    }

    public final o5.i zzb(zzezl zzezlVar, zzezj zzezjVar, @Nullable zzcux zzcuxVar) {
        zzcuw zzcuwVarZza = zzezjVar.zza(zzezlVar.zzb);
        zzcuwVarZza.zzb(new zzezo(true));
        zzcux zzcuxVar2 = (zzcux) zzcuwVarZza.zzh();
        this.zza = zzcuxVar2;
        final zzcrz zzcrzVarZzb = zzcuxVar2.zzb();
        final zzfek zzfekVar = new zzfek();
        zzgcs zzgcsVarZzw = zzgcs.zzw(zzcrzVarZzb.zzi());
        zzgci zzgciVar = new zzgci(this) { // from class: com.google.android.gms.internal.ads.zzeyj
            public final o5.i zza(Object obj) {
                zzfcf zzfcfVar = (zzfcf) obj;
                zzfekVar.zzb = zzfcfVar;
                Iterator it = zzfcfVar.zzb.zza.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator it2 = ((zzfbt) it.next()).zza.iterator();
                    while (it2.hasNext()) {
                        if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                            return zzgdb.zzh(null);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return zzcrzVarZzb.zzh(zzgdb.zzh(zzfcfVar));
                }
                return zzgdb.zzh(null);
            }
        };
        Executor executor = this.zzb;
        return (zzgcs) zzgdb.zzm((zzgcs) zzgdb.zzn(zzgcsVarZzw, zzgciVar, executor), new zzfut() { // from class: com.google.android.gms.internal.ads.zzeyk
            public final Object apply(Object obj) {
                zzfek zzfekVar2 = zzfekVar;
                zzfekVar2.zzc = (zzcqv) obj;
                return zzfekVar2;
            }
        }, executor);
    }
}
