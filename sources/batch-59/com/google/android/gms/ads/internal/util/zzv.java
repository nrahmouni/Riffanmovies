package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.browser.trusted.b;
import androidx.browser.trusted.c;
import com.google.android.gms.internal.ads.zzbch;
import com.google.android.gms.internal.ads.zzbdc;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@TargetApi(26)
public class zzv extends zzu {
    @Override // com.google.android.gms.ads.internal.util.zzaa
    @Nullable
    public final Intent zzf(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        return intent;
    }

    @Override // com.google.android.gms.ads.internal.util.zzaa
    public final void zzh(Context context, String str, String str2) {
        NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziK)).intValue());
        notificationChannel.setShowBadge(false);
        b.a((NotificationManager) context.getSystemService(NotificationManager.class), notificationChannel);
    }

    @Override // com.google.android.gms.ads.internal.util.zzaa
    public final boolean zzi(Context context, String str) {
        NotificationChannel notificationChannelA = c.a((NotificationManager) context.getSystemService(NotificationManager.class), "offline_notification_channel");
        return notificationChannelA != null && notificationChannelA.getImportance() == 0;
    }

    @Override // com.google.android.gms.ads.internal.util.zzaa
    public final zzbch.zzq zzg(Context context, TelephonyManager telephonyManager) {
        com.google.android.gms.ads.internal.zzv.zzr();
        if (zzs.zzB(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (a.a(telephonyManager)) {
                return zzbch.zzq.zzb;
            }
            return zzbch.zzq.zza;
        }
        return zzbch.zzq.zza;
    }
}
