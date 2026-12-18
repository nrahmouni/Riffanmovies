package androidx.activity;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.RequiresApi;
import ih.s;

/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class PipHintTrackerKt {
    @RequiresApi(26)
    public static final Object trackPipAnimationHintView(final Activity activity, View view, mh.c<? super s> cVar) {
        Object objCollect = ki.d.e(new PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, null)).collect(new ki.c() { // from class: androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.2
            public /* bridge */ /* synthetic */ Object emit(Object obj, mh.c cVar2) {
                return emit((Rect) obj, (mh.c<? super s>) cVar2);
            }

            public final Object emit(Rect rect, mh.c<? super s> cVar2) {
                Api26Impl.INSTANCE.setPipParamsSourceRectHint(activity, rect);
                return s.a;
            }
        }, cVar);
        return objCollect == nh.a.f() ? objCollect : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect trackPipAnimationHintView$positionInWindow(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
