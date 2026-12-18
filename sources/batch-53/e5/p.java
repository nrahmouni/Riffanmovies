package e5;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.StringRes;

/* JADX INFO: compiled from: NotificationUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@SuppressLint({"InlinedApi"})
public final class p {
    public static void a(Context context, String str, @StringRes int i, @StringRes int i2, int i3) {
        if (h0.a >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = new NotificationChannel(str, context.getString(i), i3);
            if (i2 != 0) {
                notificationChannel.setDescription(context.getString(i2));
            }
            androidx.browser.trusted.b.a(notificationManager, notificationChannel);
        }
    }
}
