package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfpv {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzfpw zzc;
    private final zzfnz zzd;
    private final zzfnu zze;

    @Nullable
    private zzfpk zzf;
    private final Object zzg = new Object();

    public zzfpv(@NonNull Context context, @NonNull zzfpw zzfpwVar, @NonNull zzfnz zzfnzVar, @NonNull zzfnu zzfnuVar, boolean z) {
        this.zzb = context;
        this.zzc = zzfpwVar;
        this.zzd = zzfnzVar;
        this.zze = zzfnuVar;
    }

    private final synchronized Class zzd(@NonNull zzfpl zzfplVar) throws zzfpu {
        String strZzk = zzfplVar.zza().zzk();
        HashMap map = zza;
        Class cls = (Class) map.get(strZzk);
        if (cls != null) {
            return cls;
        }
        try {
            if (!this.zze.zza(zzfplVar.zzc())) {
                throw new zzfpu(2026, "VM did not pass signature verification");
            }
            try {
                File fileZzb = zzfplVar.zzb();
                if (!fileZzb.exists()) {
                    fileZzb.mkdirs();
                }
                Class<?> clsLoadClass = new DexClassLoader(zzfplVar.zzc().getAbsolutePath(), fileZzb.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                map.put(strZzk, clsLoadClass);
                return clsLoadClass;
            } catch (ClassNotFoundException | IllegalArgumentException | SecurityException e) {
                throw new zzfpu(2008, e);
            }
        } catch (GeneralSecurityException e2) {
            throw new zzfpu(2026, e2);
        }
    }

    @Nullable
    public final zzfoc zza() {
        zzfpk zzfpkVar;
        synchronized (this.zzg) {
            zzfpkVar = this.zzf;
        }
        return zzfpkVar;
    }

    @Nullable
    public final zzfpl zzb() {
        synchronized (this.zzg) {
            zzfpk zzfpkVar = this.zzf;
            if (zzfpkVar == null) {
                return null;
            }
            return zzfpkVar.zzf();
        }
    }

    public final boolean zzc(@NonNull zzfpl zzfplVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzfpk zzfpkVar = new zzfpk(zzd(zzfplVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzfplVar.zze(), null, new Bundle(), 2), zzfplVar, this.zzc, this.zzd, false);
                if (!zzfpkVar.zzh()) {
                    throw new zzfpu(4000, "init failed");
                }
                int iZze = zzfpkVar.zze();
                if (iZze != 0) {
                    throw new zzfpu(4001, "ci: " + iZze);
                }
                synchronized (this.zzg) {
                    zzfpk zzfpkVar2 = this.zzf;
                    if (zzfpkVar2 != null) {
                        try {
                            zzfpkVar2.zzg();
                        } catch (zzfpu e) {
                            this.zzd.zzc(e.zza(), -1L, e);
                        }
                    }
                    this.zzf = zzfpkVar;
                }
                this.zzd.zzd(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzfpu(2004, e2);
            }
        } catch (zzfpu e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }
}
