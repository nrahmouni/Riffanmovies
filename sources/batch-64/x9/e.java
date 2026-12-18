package x9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.feedback.FeedbackRecordActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Observer {
    public final /* synthetic */ FeedbackRecordActivity a;

    public /* synthetic */ e(FeedbackRecordActivity feedbackRecordActivity) {
        this.a = feedbackRecordActivity;
    }

    public final void onChanged(Object obj) {
        FeedbackRecordActivity.k(this.a, (String) obj);
    }
}
