package da;

import android.content.Context;
import android.content.Intent;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.homecontent.more.VideoMoreListActivity;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: JumpTypeUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class q {
    public static void a(Context context, int i, String str, String str2) {
        if (i == 3) {
            a.a(context, str);
            return;
        }
        if (i == 4) {
            Intent intent = new Intent(context, (Class<?>) VideoMoreListActivity.class);
            intent.putExtra("videoTitle", str2);
            intent.putExtra("videoModuleId", Integer.parseInt(str));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return;
        }
        if (i == 7) {
            Intent intent2 = new Intent(context, (Class<?>) SpecialDetailNewActivity.class);
            intent2.putExtra("id", Integer.parseInt(str));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
        } else {
            if (i <= 100 || i >= 106) {
                return;
            }
            nj.a.a().b(new j9.b0(i));
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }
}
