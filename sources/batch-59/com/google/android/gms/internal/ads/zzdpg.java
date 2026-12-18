package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdpg {

    @Nullable
    private Context zza;

    @Nullable
    private PopupWindow zzb;

    public final void zzb() {
        PopupWindow popupWindow;
        Context context = this.zza;
        if (context == null || this.zzb == null) {
            return;
        }
        if ((!(context instanceof Activity) || !((Activity) context).isDestroyed()) && (popupWindow = this.zzb) != null && popupWindow.isShowing()) {
            this.zzb.dismiss();
        }
        this.zza = null;
        this.zzb = null;
    }

    public final void zza(Context context, View view) {
        Window window;
        PopupWindow popupWindow;
        if (PlatformVersion.isAtLeastKitKat() && !PlatformVersion.isAtLeastLollipop()) {
            if (context instanceof Activity) {
                window = ((Activity) context).getWindow();
            } else {
                window = null;
            }
            if (window != null && window.getDecorView() != null && !((Activity) context).isDestroyed()) {
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                frameLayout.addView(view, -1, -1);
                popupWindow = new PopupWindow((View) frameLayout, 1, 1, false);
                popupWindow.setOutsideTouchable(true);
                popupWindow.setClippingEnabled(false);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Displaying the 1x1 popup off the screen.");
                try {
                    popupWindow.showAtLocation(window.getDecorView(), 0, -1, -1);
                } catch (Exception unused) {
                    popupWindow = null;
                }
            } else {
                popupWindow = null;
            }
            this.zzb = popupWindow;
            if (popupWindow == null) {
                context = null;
            }
            this.zza = context;
        }
    }
}
