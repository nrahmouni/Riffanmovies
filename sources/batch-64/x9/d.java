package x9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Observer {
    public final /* synthetic */ FeedbackActivity a;

    public /* synthetic */ d(FeedbackActivity feedbackActivity) {
        this.a = feedbackActivity;
    }

    public final void onChanged(Object obj) {
        FeedbackActivity.l(this.a, (String) obj);
    }
}
