package io.bidmachine.rendering.internal.view;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.bidmachine.BuildConfig;
import io.bidmachine.rendering.internal.controller.g;
import io.bidmachine.rendering.internal.controller.h;
import io.bidmachine.rendering.internal.i;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.Tag;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.ViewUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends FrameLayout {
    private final Tag a;
    private final io.bidmachine.rendering.internal.view.d b;
    private final io.bidmachine.rendering.internal.controller.e c;
    private d d;

    public final class b implements io.bidmachine.rendering.internal.controller.f {
        private b() {
        }

        public void a(io.bidmachine.rendering.internal.controller.e eVar, Error error) {
            o.a(f.this.a, "onAdPhaseFailToLoad (%s) - %s", new Object[]{eVar, error});
            eVar.a();
        }

        public void a(io.bidmachine.rendering.internal.controller.e eVar) {
            o.b(f.this.a, "onAdPhaseLoaded (%s)", new Object[]{eVar});
            if (eVar.a(f.this)) {
                eVar.a(new c());
                f.this.g();
            }
        }
    }

    public final class c implements g {
        private c() {
        }

        public void a() {
            f.this.b.c();
        }

        public void a(PrivacySheetParams privacySheetParams) {
        }

        public void b() {
            f.this.a();
        }

        public void c() {
            f.this.b.a();
        }

        public void d() {
        }

        public void e() {
            f.this.a();
        }

        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            f.this.b(brokenCreativeEvent);
        }
    }

    public interface d {
        void a();

        void a(BrokenCreativeEvent brokenCreativeEvent);

        void onLoaded();
    }

    public f(Context context, AdPhaseParams adPhaseParams, io.bidmachine.rendering.internal.animation.b bVar) {
        super(context);
        this.a = new Tag("PlaceholderView");
        AdPhaseParams adPhaseParamsA = adPhaseParams == null ? i.a() : adPhaseParams;
        Tag tag = new Tag("PlaceholderViewAdPhaseController");
        this.c = new h(context, adPhaseParamsA, tag, new io.bidmachine.rendering.internal.state.c(tag.toString(), io.bidmachine.rendering.internal.h.f()), new b(), bVar);
        io.bidmachine.rendering.internal.view.d dVar = new io.bidmachine.rendering.internal.view.d(context);
        this.b = dVar;
        addView(dVar, ViewUtils.createMatchParentParams());
        dVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d dVar = this.d;
        if (dVar != null) {
            dVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        d dVar = this.d;
        if (dVar != null) {
            dVar.onLoaded();
        }
    }

    private void f() {
        o.b(this.a, "notifyPlaceholderClosed", new Object[0]);
        UiUtils.onUiThread(new xf.e(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(BuildConfig.LIBRARY_PACKAGE_NAME, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void e() {
        o.b(this.a, "load", new Object[0]);
        this.c.c();
    }

    public void g() {
        o.b(this.a, "notifyPlaceholderLoaded", new Object[0]);
        UiUtils.onUiThread(new xf.c(this));
    }

    public void h() {
        this.c.onShown();
    }

    public void i() {
        this.c.a(true);
    }

    public void j() {
        this.c.d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setListener(@Nullable d dVar) {
        this.d = dVar;
    }

    public void b() {
        this.d = null;
        this.c.a();
        UiUtils.onUiThread(new xf.f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BrokenCreativeEvent brokenCreativeEvent) {
        o.b(this.a, "notifyBrokenCreativeEvent", new Object[0]);
        UiUtils.onUiThread(new xf.d(this, brokenCreativeEvent));
    }

    public void a() {
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BrokenCreativeEvent brokenCreativeEvent) {
        d dVar = this.d;
        if (dVar != null) {
            dVar.a(brokenCreativeEvent);
        }
    }
}
