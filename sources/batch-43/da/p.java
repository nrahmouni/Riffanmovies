package da;

import android.R;
import android.app.Activity;
import android.content.Intent;
import com.mgs.carparking.jiajia.MJMainActivity;
import com.mgs.carparking.ui.MainActivity;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: JumpActUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class p {
    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void a(Activity activity) {
        ak.k.h(activity).i("key_first_splash", false);
        if (((zj.a) ak.r.c(zj.a.class)).a()) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent(activity, (Class<?>) MJMainActivity.class));
        } else {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent(activity, (Class<?>) MainActivity.class));
            activity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }
}
