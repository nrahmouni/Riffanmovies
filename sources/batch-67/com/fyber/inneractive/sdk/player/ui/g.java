package com.fyber.inneractive.sdk.player.ui;

import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class g extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f207a;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inneractive", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        t tVar = (t) AbstractC0026t.a(this.f207a);
        if (tVar instanceof i) {
            tVar = ((i) tVar).A;
        }
        if (tVar != null) {
            i = View.MeasureSpec.makeMeasureSpec(tVar.t.a, 1073741824);
            i2 = View.MeasureSpec.makeMeasureSpec(tVar.t.b, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public g(t tVar) {
        super(tVar.getContext());
        this.f207a = new WeakReference(tVar);
    }
}
