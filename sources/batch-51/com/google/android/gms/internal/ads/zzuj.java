package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzuj implements zzwa {
    private final zzady zza;

    @Nullable
    private zzadt zzb;

    @Nullable
    private zzadu zzc;

    public zzuj(zzady zzadyVar) {
        this.zza = zzadyVar;
    }

    public final long zzb() {
        zzadu zzaduVar = this.zzc;
        if (zzaduVar != null) {
            return zzaduVar.zzf();
        }
        return -1L;
    }

    public final void zze() {
        if (this.zzb != null) {
            this.zzb = null;
        }
        this.zzc = null;
    }

    public final int zza(zzaep zzaepVar) throws IOException {
        zzadt zzadtVar = this.zzb;
        zzadtVar.getClass();
        zzadu zzaduVar = this.zzc;
        zzaduVar.getClass();
        return zzadtVar.zzb(zzaduVar, zzaepVar);
    }

    public final void zzc() {
        zzadt zzadtVar = this.zzb;
        if (zzadtVar != null && (zzadtVar instanceof zzaic)) {
            ((zzaic) zzadtVar).zza();
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0070 */
    public final void zzd(zzl zzlVar, Uri uri, Map map, long j, long j2, zzadw zzadwVar) throws IOException {
        zzadj zzadjVar = new zzadj(zzlVar, j, j2);
        this.zzc = zzadjVar;
        if (this.zzb != null) {
            return;
        }
        zzadt[] zzadtVarArrZza = this.zza.zza(uri, map);
        int length = zzadtVarArrZza.length;
        zzfyc zzfycVarZzi = zzfyf.zzi(length);
        if (length == 1) {
            this.zzb = zzadtVarArrZza[0];
        } else {
            for (zzadt zzadtVar : zzadtVarArrZza) {
                try {
                    if (zzadtVar.zzi(zzadjVar)) {
                        this.zzb = zzadtVar;
                        zzdd.zzf(true);
                        zzadjVar.zzj();
                        break;
                    } else {
                        zzfycVarZzi.zzh(zzadtVar.zzd());
                        boolean z = this.zzb != null || zzadjVar.zzf() == j;
                        zzdd.zzf(z);
                        zzadjVar.zzj();
                    }
                } catch (EOFException unused) {
                    if (this.zzb != null || zzadjVar.zzf() == j) {
                    }
                } catch (Throwable th) {
                    zzdd.zzf(this.zzb != null || zzadjVar.zzf() == j);
                    zzadjVar.zzj();
                    throw th;
                }
                zzdd.zzf(z);
                zzadjVar.zzj();
            }
            if (this.zzb == null) {
                Iterator it = zzfyv.zzc(zzfyf.zzm(zzadtVarArrZza), new zzfut() { // from class: com.google.android.gms.internal.ads.zzui
                    public final Object apply(Object obj) {
                        zzadt zzadtVar2 = (zzadt) obj;
                        zzadtVar2.zzc();
                        return zzadtVar2.getClass().getSimpleName();
                    }
                }).iterator();
                StringBuilder sb = new StringBuilder();
                zzfuw.zzc(sb, it, ", ");
                throw new zzxl("None of the available extractors (" + sb.toString() + ") could read the stream.", uri, zzfycVarZzi.zzi());
            }
        }
        this.zzb.zze(zzadwVar);
    }

    public final void zzf(long j, long j2) {
        zzadt zzadtVar = this.zzb;
        zzadtVar.getClass();
        zzadtVar.zzf(j, j2);
    }
}
