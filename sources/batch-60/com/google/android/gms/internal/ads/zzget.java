package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzget {
    private final List zza = new ArrayList();
    private final zzgmv zzb = zzgmv.zza;
    private boolean zzc = false;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzger) it.next()).zza = false;
        }
    }

    public final zzgew zzb() throws GeneralSecurityException {
        int i;
        int i2;
        if (this.zzc) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        char c = 1;
        this.zzc = true;
        List<zzger> list = this.zza;
        zzgtx zzgtxVarZzc = zzgub.zzc();
        ArrayList arrayList = new ArrayList(list.size());
        int i3 = 0;
        int i4 = 0;
        while (i4 < list.size() - 1) {
            int i5 = i4 + 1;
            if (((zzger) list.get(i4)).zze == zzges.zza && ((zzger) list.get(i5)).zze != zzges.zza) {
                throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
            }
            i4 = i5;
        }
        HashSet hashSet = new HashSet();
        Integer num = null;
        for (zzger zzgerVar : list) {
            zzgep unused = zzgerVar.zzb;
            if (zzgerVar.zze == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            if (zzgerVar.zze == zzges.zza) {
                i = i3;
                while (true) {
                    if (i != 0 && !hashSet.contains(Integer.valueOf(i))) {
                        break;
                    }
                    int i6 = zzgox.zza;
                    i = i3;
                    while (i == 0) {
                        byte[] bArrZzb = zzgoo.zzb(4);
                        i = (bArrZzb[3] & 255) | ((bArrZzb[i3] & 255) << 24) | ((bArrZzb[c] & 255) << 16) | ((bArrZzb[2] & 255) << 8);
                    }
                }
            } else {
                zzges unused2 = zzgerVar.zze;
                i = i3;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (hashSet.contains(numValueOf)) {
                throw new GeneralSecurityException("Id " + i + " is used twice in the keyset");
            }
            hashSet.add(numValueOf);
            zzger.zza(zzgerVar);
            zzgen zzgenVarZza = zzgnc.zzb().zza(zzgerVar.zzd, c != (zzgerVar.zzd.zza() ? 1 : 0) ? null : numValueOf);
            zzgeu zzgeuVar = new zzgeu(zzgenVarZza, zzgerVar.zzb, i, zzgerVar.zza, null);
            zzgep zzgepVar = zzgerVar.zzb;
            zzgol zzgolVar = (zzgol) zzgnm.zzc().zzd(zzgenVarZza, zzgol.class, zzgfb.zza());
            Integer numZzf = zzgolVar.zzf();
            if (numZzf != null && numZzf.intValue() != i) {
                throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
            }
            zzgep zzgepVar2 = zzgep.zza;
            if (zzgepVar2.equals(zzgepVar)) {
                i2 = 3;
            } else if (zzgep.zzb.equals(zzgepVar)) {
                i2 = 4;
            } else {
                if (!zzgep.zzc.equals(zzgepVar)) {
                    throw new IllegalStateException("Unknown key status");
                }
                i2 = 5;
            }
            zzgty zzgtyVarZzc = zzgtz.zzc();
            zzgtm zzgtmVarZza = zzgtp.zza();
            zzgtmVarZza.zzb(zzgolVar.zzg());
            zzgtmVarZza.zzc(zzgolVar.zze());
            zzgtmVarZza.zza(zzgolVar.zzb());
            zzgtyVarZzc.zza(zzgtmVarZza);
            zzgtyVarZzc.zzd(i2);
            zzgtyVarZzc.zzb(i);
            zzgtyVarZzc.zzc(zzgolVar.zzc());
            zzgtxVarZzc.zza((zzgtz) zzgtyVarZzc.zzbn());
            if (zzgerVar.zza) {
                if (num != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                if (zzgerVar.zzb != zzgepVar2) {
                    throw new GeneralSecurityException("Primary key is not enabled");
                }
                num = numValueOf;
            }
            arrayList.add(zzgeuVar);
            c = 1;
            i3 = 0;
        }
        if (num == null) {
            throw new GeneralSecurityException("No primary was set");
        }
        zzgtxVarZzc.zzb(num.intValue());
        zzgub zzgubVar = (zzgub) zzgtxVarZzc.zzbn();
        zzgew.zzj(zzgubVar);
        return new zzgew(zzgubVar, arrayList, this.zzb);
    }

    public final zzget zza(zzger zzgerVar) {
        if (zzgerVar.zzf == null) {
            if (zzgerVar.zza) {
                zzd();
            }
            zzgerVar.zzf = this;
            this.zza.add(zzgerVar);
            return this;
        }
        throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
    }
}
