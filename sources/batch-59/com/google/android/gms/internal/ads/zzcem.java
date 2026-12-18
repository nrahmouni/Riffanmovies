package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcem extends zzcbq implements zzhj, zzmr {
    public static final /* synthetic */ int zza = 0;
    private final Context zzb;
    private final zzcdx zzc;
    private final zzyu zzd;
    private final zzcby zze;
    private final WeakReference zzf;
    private final zzwo zzg;

    @Nullable
    private zziy zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private zzcbp zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private final String zzo;
    private final int zzp;

    @Nullable
    private Integer zzr;
    private final ArrayList zzs;

    @Nullable
    private volatile zzcdz zzt;
    private final Object zzq = new Object();
    private final Set zzu = new HashSet();

    public static /* synthetic */ zzgj zzW(zzcem zzcemVar, String str, boolean z) {
        zzcem zzcemVar2 = true != z ? null : zzcemVar;
        zzcby zzcbyVar = zzcemVar.zze;
        return new zzcep(str, zzcemVar2, zzcbyVar.zzd, zzcbyVar.zze, zzcbyVar.zzm, zzcbyVar.zzn);
    }

    public static /* synthetic */ zzgj zzX(zzcem zzcemVar, String str, boolean z) {
        zzcem zzcemVar2 = true != z ? null : zzcemVar;
        zzcby zzcbyVar = zzcemVar.zze;
        zzcdw zzcdwVar = new zzcdw(str, zzcemVar2, zzcbyVar.zzd, zzcbyVar.zze, zzcbyVar.zzh);
        zzcemVar.zzu.add(new WeakReference(zzcdwVar));
        return zzcdwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    @Nullable
    public final Integer zzC() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzF(Uri[] uriArr, String str) {
        zzG(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzL(zzcbp zzcbpVar) {
        this.zzk = zzcbpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzP(@Nullable Integer num) {
        this.zzr = num;
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final boolean zzV() {
        return this.zzh != null;
    }

    public final void zza(zzgj zzgjVar, zzgo zzgoVar, boolean z, int i) {
        this.zzl += i;
    }

    public final void zzb(zzgj zzgjVar, zzgo zzgoVar, boolean z) {
    }

    public final void zzc(zzgj zzgjVar, zzgo zzgoVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final /* synthetic */ void zzf(zzmp zzmpVar, int i, long j, long j2) {
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final /* synthetic */ void zzg(zzmp zzmpVar, zzvd zzvdVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzh(zzmp zzmpVar, int i, long j) {
        this.zzm += i;
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final /* synthetic */ void zzi(zzbh zzbhVar, zzmq zzmqVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final /* synthetic */ void zzm(zzmp zzmpVar, zzbf zzbfVar, zzbf zzbfVar2, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final /* synthetic */ void zzo(zzmp zzmpVar, zzid zzidVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final int zzr() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzw() {
        return this.zzl;
    }

    public static /* synthetic */ zzgj zzY(zzcem zzcemVar, String str, boolean z) {
        zzgr zzgrVar = new zzgr();
        zzgrVar.zzf(str);
        zzgrVar.zze(true != z ? null : zzcemVar);
        zzcby zzcbyVar = zzcemVar.zze;
        zzgrVar.zzc(zzcbyVar.zzd);
        zzgrVar.zzd(zzcbyVar.zze);
        zzgrVar.zzb(true);
        return zzgrVar.zzg();
    }

    public static /* synthetic */ zzgj zzZ(zzcem zzcemVar, zzgi zzgiVar) {
        zzgj zzgjVarZza = zzgiVar.zza();
        zzcej zzcejVar = new zzcej(zzcemVar);
        return new zzcdz(zzcemVar.zzb, zzgjVarZza, zzcemVar.zzo, zzcemVar.zzp, zzcemVar, zzcejVar);
    }

    public static /* synthetic */ void zzab(zzcem zzcemVar, boolean z, long j) {
        zzcbp zzcbpVar = zzcemVar.zzk;
        if (zzcbpVar != null) {
            zzcbpVar.zzi(z, j);
        }
    }

    public static /* synthetic */ zzma[] zzac(zzcem zzcemVar, Handler handler, zzaci zzaciVar, zzqh zzqhVar, zzxn zzxnVar, zzuf zzufVar) {
        zztr zztrVar = zztr.zza;
        Context context = zzcemVar.zzb;
        zzru zzruVar = new zzru(context, new zzsx(context, null, null), zztrVar, false, handler, zzqhVar, new zzrc(context).zzc());
        zzaay zzaayVar = new zzaay(context);
        zzaayVar.zzg(zztrVar);
        zzaayVar.zze(handler);
        zzaayVar.zzf(zzaciVar);
        return new zzma[]{zzruVar, zzaayVar.zzh()};
    }

    private final boolean zzad() {
        return this.zzt != null && this.zzt.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzG(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        zzvj zzvzVar;
        if (this.zzh != null) {
            this.zzi = byteBuffer;
            this.zzj = z;
            int length = uriArr.length;
            if (length == 1) {
                zzvzVar = zzaa(uriArr[0]);
            } else {
                zzvj[] zzvjVarArr = new zzvj[length];
                for (int i = 0; i < uriArr.length; i++) {
                    zzvjVarArr[i] = zzaa(uriArr[i]);
                }
                zzvzVar = new zzvz(false, false, new zzus(), zzvjVarArr);
            }
            this.zzh.zzC(zzvzVar);
            this.zzh.zzq();
            zzcbq.zzE().incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzH() {
        zziy zziyVar = this.zzh;
        if (zziyVar != null) {
            zziyVar.zzB(this);
            this.zzh.zzA();
            this.zzh = null;
            zzcbq.zzE().decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzI(long j) {
        this.zzh.zza(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzJ(int i) {
        this.zzc.zzl(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzK(int i) {
        this.zzc.zzm(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzM(int i) {
        this.zzc.zzn(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzN(int i) {
        this.zzc.zzo(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzO(boolean z) {
        this.zzh.zzr(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzQ(boolean z) {
        if (this.zzh == null) {
            return;
        }
        int i = 0;
        while (true) {
            this.zzh.zzy();
            if (i >= 2) {
                return;
            }
            zzyu zzyuVar = this.zzd;
            zzyh zzyhVarZzc = zzyuVar.zzf().zzc();
            zzyhVarZzc.zzx(i, !z);
            zzyuVar.zzl(zzyhVarZzc);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzR(int i) {
        Iterator it = this.zzu.iterator();
        while (it.hasNext()) {
            zzcdw zzcdwVar = (zzcdw) ((WeakReference) it.next()).get();
            if (zzcdwVar != null) {
                zzcdwVar.zzm(i);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzS(Surface surface, boolean z) {
        zziy zziyVar = this.zzh;
        if (zziyVar != null) {
            zziyVar.zzs(surface);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzT(float f, boolean z) {
        zziy zziyVar = this.zzh;
        if (zziyVar != null) {
            zziyVar.zzt(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final void zzU() {
        this.zzh.zzu();
    }

    @VisibleForTesting
    public final zzvj zzaa(Uri uri) {
        zzad zzadVar = new zzad();
        zzadVar.zzb(uri);
        zzap zzapVarZzc = zzadVar.zzc();
        zzwo zzwoVar = this.zzg;
        zzwoVar.zza(this.zze.zzf);
        return zzwoVar.zzb(zzapVarZzc);
    }

    public final void zzd(zzgj zzgjVar, zzgo zzgoVar, boolean z) {
        if (zzgjVar instanceof zzhe) {
            synchronized (this.zzq) {
                this.zzs.add((zzhe) zzgjVar);
            }
        } else if (zzgjVar instanceof zzcdz) {
            this.zzt = (zzcdz) zzgjVar;
            final zzcbz zzcbzVar = (zzcbz) this.zzf.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue() && zzcbzVar != null && this.zzt.zzn()) {
                final HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.zzt.zzp()));
                map.put("gcacheDownloaded", String.valueOf(this.zzt.zzo()));
                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcei
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = zzcem.zza;
                        zzcbzVar.zzd("onGcacheInfoEvent", map);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zze(zzmp zzmpVar, zzz zzzVar, @Nullable zzie zzieVar) {
        zzcbz zzcbzVar = (zzcbz) this.zzf.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue() || zzcbzVar == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = zzzVar.zzn;
        if (str != null) {
            map.put("audioMime", str);
        }
        String str2 = zzzVar.zzo;
        if (str2 != null) {
            map.put("audioSampleMime", str2);
        }
        String str3 = zzzVar.zzk;
        if (str3 != null) {
            map.put("audioCodec", str3);
        }
        zzcbzVar.zzd("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzj(zzmp zzmpVar, zzuy zzuyVar, zzvd zzvdVar, IOException iOException, boolean z) {
        zzcbp zzcbpVar = this.zzk;
        if (zzcbpVar != null) {
            if (this.zze.zzj) {
                zzcbpVar.zzl("onLoadException", iOException);
            } else {
                zzcbpVar.zzk("onLoadError", iOException);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzk(zzmp zzmpVar, int i) {
        zzcbp zzcbpVar = this.zzk;
        if (zzcbpVar != null) {
            zzcbpVar.zzm(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzl(zzmp zzmpVar, zzba zzbaVar) {
        zzcbp zzcbpVar = this.zzk;
        if (zzcbpVar != null) {
            zzcbpVar.zzk("onPlayerError", zzbaVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzn(zzmp zzmpVar, Object obj, long j) {
        zzcbp zzcbpVar = this.zzk;
        if (zzcbpVar != null) {
            zzcbpVar.zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzp(zzmp zzmpVar, zzz zzzVar, @Nullable zzie zzieVar) {
        zzcbz zzcbzVar = (zzcbz) this.zzf.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue() || zzcbzVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(zzzVar.zzz));
        map.put("bitRate", String.valueOf(zzzVar.zzj));
        map.put("resolution", zzzVar.zzv + "x" + zzzVar.zzw);
        String str = zzzVar.zzn;
        if (str != null) {
            map.put("videoMime", str);
        }
        String str2 = zzzVar.zzo;
        if (str2 != null) {
            map.put("videoSampleMime", str2);
        }
        String str3 = zzzVar.zzk;
        if (str3 != null) {
            map.put("videoCodec", str3);
        }
        zzcbzVar.zzd("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zzmr
    public final void zzq(zzmp zzmpVar, zzcd zzcdVar) {
        zzcbp zzcbpVar = this.zzk;
        if (zzcbpVar != null) {
            zzcbpVar.zzD(zzcdVar.zzb, zzcdVar.zzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final int zzt() {
        return this.zzh.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzv() {
        return this.zzh.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzy() {
        return this.zzh.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzz() {
        return this.zzh.zzm();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:23:0x00e9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.gms.internal.ads.zzcek] */
    public zzcem(Context context, zzcby zzcbyVar, zzcbz zzcbzVar, @Nullable Integer num) {
        int iZzf;
        final boolean z;
        final zzgi zzgiVar;
        final zzgi zzgiVar2;
        zzady zzadyVar;
        this.zzb = context;
        this.zze = zzcbyVar;
        this.zzr = num;
        this.zzf = new WeakReference(zzcbzVar);
        zzcdx zzcdxVar = new zzcdx();
        this.zzc = zzcdxVar;
        zzyu zzyuVar = new zzyu(context);
        this.zzd = zzyuVar;
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        zzcbq.zzD().incrementAndGet();
        zzmj zzmjVar = new zzmj(context, new Object() { // from class: com.google.android.gms.internal.ads.zzcek
        });
        zzmjVar.zzb(zzyuVar);
        zzmjVar.zza(zzcdxVar);
        zzmk zzmkVarZzc = zzmjVar.zzc();
        this.zzh = zzmkVarZzc;
        zzmkVarZzc.zzz(this);
        this.zzl = 0;
        this.zzn = 0L;
        this.zzm = 0;
        this.zzs = new ArrayList();
        this.zzt = null;
        this.zzo = (String) zzfvc.zzd(zzcbzVar != null ? zzcbzVar.zzr() : null).zzb("");
        if (zzcbzVar != null) {
            iZzf = zzcbzVar.zzf();
        } else {
            iZzf = 0;
        }
        this.zzp = iZzf;
        final String strZzc = com.google.android.gms.ads.internal.zzv.zzr().zzc(context, zzcbzVar.zzm().afmaVersion);
        if (this.zzj && this.zzi.limit() > 0) {
            final byte[] bArr = new byte[this.zzi.limit()];
            this.zzi.get(bArr);
            zzgiVar2 = new zzgi() { // from class: com.google.android.gms.internal.ads.zzceb
                public final zzgj zza() {
                    int i = zzcem.zza;
                    return new zzge(bArr);
                }
            };
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzci)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue()) {
                    z = zzcbyVar.zzi ? false : true;
                }
            } else if (zzcbyVar.zzi) {
            }
            if (zzcbyVar.zzl) {
                zzgiVar = new zzgi() { // from class: com.google.android.gms.internal.ads.zzced
                    public final zzgj zza() {
                        return zzcem.zzW(this.zza, strZzc, z);
                    }
                };
            } else if (zzcbyVar.zzh > 0) {
                zzgiVar = new zzgi() { // from class: com.google.android.gms.internal.ads.zzcee
                    public final zzgj zza() {
                        return zzcem.zzX(this.zza, strZzc, z);
                    }
                };
            } else {
                zzgiVar = new zzgi() { // from class: com.google.android.gms.internal.ads.zzcef
                    public final zzgj zza() {
                        return zzcem.zzY(this.zza, strZzc, z);
                    }
                };
            }
            if (zzcbyVar.zzi) {
                zzgiVar2 = new zzgi() { // from class: com.google.android.gms.internal.ads.zzceg
                    public final zzgj zza() {
                        return zzcem.zzZ(this.zza, zzgiVar);
                    }
                };
            } else {
                zzgiVar2 = zzgiVar;
            }
            ByteBuffer byteBuffer = this.zzi;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                final byte[] bArr2 = new byte[this.zzi.limit()];
                this.zzi.get(bArr2);
                zzgiVar2 = new zzgi() { // from class: com.google.android.gms.internal.ads.zzceh
                    public final zzgj zza() {
                        int i = zzcem.zza;
                        zzgj zzgjVarZza = zzgiVar2.zza();
                        byte[] bArr3 = bArr2;
                        return new zzcea(new zzge(bArr3), bArr3.length, zzgjVarZza);
                    }
                };
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzm)).booleanValue()) {
            zzadyVar = new zzady() { // from class: com.google.android.gms.internal.ads.zzcel
                public final /* synthetic */ zzadt[] zza(Uri uri, Map map) {
                    int i = zzcem.zza;
                    return new zzadt[]{new zzajh(), new zzahw(), new zzajb(zzakp.zza, 32, null, null, zzfyf.zzn(), null)};
                }
            };
        } else {
            zzadyVar = new zzady() { // from class: com.google.android.gms.internal.ads.zzcec
                public final /* synthetic */ zzadt[] zza(Uri uri, Map map) {
                    int i = zzcem.zza;
                    return new zzadt[]{new zzajh(), new zzahw()};
                }
            };
        }
        this.zzg = new zzwo(zzgiVar2, new zzwn(zzadyVar));
    }

    public final void finalize() {
        zzcbq.zzD().decrementAndGet();
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzA() {
        if (!zzad()) {
            return this.zzl;
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzB() {
        if (!zzad()) {
            synchronized (this.zzq) {
                while (true) {
                    ArrayList arrayList = this.zzs;
                    if (!arrayList.isEmpty()) {
                        long j = this.zzn;
                        Map mapZze = ((zzhe) arrayList.remove(0)).zze();
                        long j2 = 0;
                        if (mapZze != null) {
                            for (Map.Entry entry : mapZze.entrySet()) {
                                if (entry != null) {
                                    try {
                                        if (entry.getKey() != null && zzfuk.zzc("content-length", (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                            j2 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                            break;
                                        }
                                    } catch (NumberFormatException unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        this.zzn = j + j2;
                    }
                }
            }
            return this.zzn;
        }
        return this.zzt.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzcbq
    public final long zzx() {
        if (zzad() && this.zzt.zzp()) {
            return Math.min(this.zzl, this.zzt.zzk());
        }
        return 0L;
    }
}
