package x9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Observer {
    public final /* synthetic */ FeedbackActivity a;

    public /* synthetic */ c(FeedbackActivity feedbackActivity) {
        this.a = feedbackActivity;
    }

    public final void onChanged(Object obj) {
        FeedbackActivity.n(this.a, (Void) obj);
    }
}
