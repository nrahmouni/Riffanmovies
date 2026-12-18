package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzgwa {
    public static final zzgwa zza = new zzgwa(new zzgwb());
    public static final zzgwa zzb = new zzgwa(new zzgwf());
    private final zzgvy zzc;

    static {
        new zzgwa(new zzgwh());
        new zzgwa(new zzgwg());
        new zzgwa(new zzgwc());
        new zzgwa(new zzgwe());
        new zzgwa(new zzgwd());
    }

    public static List zzb(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public final Object zza(String str) throws GeneralSecurityException {
        return this.zzc.zza(str);
    }

    public zzgwa(zzgwi zzgwiVar) {
        zzgvy zzgvxVar;
        if (!zzglv.zzb()) {
            if ("The Android Project".equals(System.getProperty("java.vendor"))) {
                zzgvxVar = new zzgvv(zzgwiVar, null);
            } else {
                zzgvxVar = new zzgvw(zzgwiVar, null);
            }
        } else {
            zzgvxVar = new zzgvx(zzgwiVar, null);
        }
        this.zzc = zzgvxVar;
    }
}
