package da;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.esmoviecine.movie_es.R;

/* JADX INFO: compiled from: NotifyUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class w {
    public static void a(Context context, Class cls, String str, String str2, int i) {
        int iCurrentTimeMillis = (int) System.currentTimeMillis();
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setFlags(268435456);
        if (i > 0) {
            intent.putExtra("id", i);
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            androidx.browser.trusted.b.a(notificationManager, new NotificationChannel("default", "默认通知", 4));
        }
        notificationManager.notify(iCurrentTimeMillis, new NotificationCompat.Builder(context, "default").setSmallIcon(R.mipmap.ic_launcher).setContentTitle(str).setContentText(str2).setAutoCancel(true).setDefaults(-1).setWhen(System.currentTimeMillis()).setContentIntent(PendingIntent.getActivity(context, iCurrentTimeMillis, intent, 134217728)).build());
    }
}
