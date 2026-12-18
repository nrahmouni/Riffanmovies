package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfly extends zzfmb {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfly zzb = new zzfly();

    private zzfly() {
    }

    public static zzfly zza() {
        return zzb;
    }

    public final void zzb(boolean z) {
        Iterator it = zzflz.zza().zzc().iterator();
        while (it.hasNext()) {
            ((zzflh) it.next()).zzg().zzk(z);
        }
    }

    public final boolean zzc() {
        Iterator it = zzflz.zza().zzb().iterator();
        while (it.hasNext()) {
            View viewZzf = ((zzflh) it.next()).zzf();
            if (viewZzf != null && viewZzf.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
