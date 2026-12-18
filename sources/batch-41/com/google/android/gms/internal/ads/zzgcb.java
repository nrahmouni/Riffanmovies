package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
abstract class zzgcb extends zzgcg {
    private static final zzgdk zza = new zzgdk(zzgcb.class);
    private zzfya zzb;
    private final boolean zzc;
    private final boolean zzd;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzH(int i, o5.i iVar) {
        try {
            if (iVar.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzD(i, iVar);
            }
        } finally {
            zzE(null);
        }
    }

    public void zzA(int i) {
        this.zzb = null;
    }

    public abstract void zzx(int i, Object obj);

    public abstract void zzy();

    private static void zzG(Throwable th) {
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    private static boolean zzI(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final String zza() {
        zzfya zzfyaVar = this.zzb;
        return zzfyaVar != null ? "futures=".concat(zzfyaVar.toString()) : super.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final void zzb() {
        zzfya zzfyaVar = this.zzb;
        zzA(1);
        if ((zzfyaVar != null) && isCancelled()) {
            boolean zZzo = zzo();
            zzgal zzgalVarZze = zzfyaVar.zze();
            while (zzgalVarZze.hasNext()) {
                ((Future) zzgalVarZze.next()).cancel(zZzo);
            }
        }
    }

    public final void zzz() {
        Objects.requireNonNull(this.zzb);
        if (this.zzb.isEmpty()) {
            zzy();
            return;
        }
        if (this.zzc) {
            zzgal zzgalVarZze = this.zzb.zze();
            final int i = 0;
            while (zzgalVarZze.hasNext()) {
                final o5.i iVar = (o5.i) zzgalVarZze.next();
                int i2 = i + 1;
                if (iVar.isDone()) {
                    zzH(i, iVar);
                } else {
                    iVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgbz
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzH(i, iVar);
                        }
                    }, zzgcp.INSTANCE);
                }
                i = i2;
            }
            return;
        }
        zzfya zzfyaVar = this.zzb;
        final zzfya zzfyaVar2 = true != this.zzd ? null : zzfyaVar;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzgca
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzE(zzfyaVar2);
            }
        };
        zzgal zzgalVarZze2 = zzfyaVar.zze();
        while (zzgalVarZze2.hasNext()) {
            o5.i iVar2 = (o5.i) zzgalVarZze2.next();
            if (iVar2.isDone()) {
                zzE(zzfyaVar2);
            } else {
                iVar2.addListener(runnable, zzgcp.INSTANCE);
            }
        }
    }

    public zzgcb(zzfya zzfyaVar, boolean z, boolean z2) {
        super(zzfyaVar.size());
        this.zzb = zzfyaVar;
        this.zzc = z;
        this.zzd = z2;
    }

    private final void zzD(int i, Future future) {
        try {
            zzx(i, zzgee.zza(future));
        } catch (ExecutionException e) {
            zzF(e.getCause());
        } catch (Throwable th) {
            zzF(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzE(zzfya zzfyaVar) {
        boolean z;
        int iZzB = zzB();
        int i = 0;
        if (iZzB >= 0) {
            z = true;
        } else {
            z = false;
        }
        zzfve.zzm(z, "Less than 0 remaining futures");
        if (iZzB == 0) {
            if (zzfyaVar != null) {
                zzgal zzgalVarZze = zzfyaVar.zze();
                while (zzgalVarZze.hasNext()) {
                    Future future = (Future) zzgalVarZze.next();
                    if (!future.isCancelled()) {
                        zzD(i, future);
                    }
                    i++;
                }
            }
            this.seenExceptionsField = null;
            zzy();
            zzA(2);
        }
    }

    private final void zzF(Throwable th) {
        th.getClass();
        if (this.zzc && !zzd(th) && zzI(zzC(), th)) {
            zzG(th);
        } else if (th instanceof Error) {
            zzG(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final void zzw(Set set) {
        set.getClass();
        if (!isCancelled()) {
            Throwable thZzi = zzi();
            Objects.requireNonNull(thZzi);
            zzI(set, thZzi);
        }
    }
}
