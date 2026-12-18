package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzabk implements zzca {
    private final zzby zza = new zzabj(false);

    public final zzcc zza(Context context, zzk zzkVar, zzn zznVar, zzcb zzcbVar, Executor executor, zzbv zzbvVar, List list, long j, boolean z) {
        Exception e;
        try {
            Constructor<?> constructor = Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(zzby.class);
            Object[] objArr = new Object[1];
            try {
                objArr[0] = this.zza;
                return ((zzca) constructor.newInstance(objArr)).zza(context, zzkVar, zznVar, zzcbVar, executor, zzbvVar, list, 0L, false);
            } catch (Exception e2) {
                e = e2;
                throw new IllegalStateException(e);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public zzabk(boolean z) {
    }
}
