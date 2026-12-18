package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface zzdiu {
    void zzA(zzbie zzbieVar);

    void zzB(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener);

    void zzC(View view, Map map);

    boolean zzD();

    boolean zzE();

    boolean zzF(Bundle bundle);

    int zza();

    JSONObject zzf(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType);

    JSONObject zzg(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType);

    void zzi();

    void zzj();

    void zzk();

    void zzl(@Nullable com.google.android.gms.ads.internal.client.zzdj zzdjVar);

    void zzm(View view, View view2, Map map, Map map2, boolean z, @Nullable ImageView.ScaleType scaleType);

    void zzn(String str);

    void zzo(Bundle bundle);

    void zzq(@Nullable View view, View view2, Map map, Map map2, boolean z, @Nullable ImageView.ScaleType scaleType, int i);

    void zzr(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType);

    void zzs();

    void zzt(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType);

    void zzu();

    void zzv(@Nullable View view, MotionEvent motionEvent, View view2);

    void zzw(Bundle bundle);

    void zzx(View view);

    void zzy();

    void zzz(com.google.android.gms.ads.internal.client.zzdf zzdfVar);
}
