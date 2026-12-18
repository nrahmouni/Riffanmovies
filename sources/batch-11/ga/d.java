package ga;

import android.content.Context;
import android.provider.Settings;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d {
    @RequiresApi(api = 23)
    public static boolean a(Context context) {
        return Settings.canDrawOverlays(context);
    }
}
