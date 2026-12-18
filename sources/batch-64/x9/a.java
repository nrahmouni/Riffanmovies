package x9;

import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;
import lg.g;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements g {
    public final /* synthetic */ FeedbackActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(FeedbackActivity feedbackActivity, int i) {
        this.a = feedbackActivity;
        this.b = i;
    }

    public final void accept(Object obj) {
        FeedbackActivity.k(this.a, this.b, (Boolean) obj);
    }
}
