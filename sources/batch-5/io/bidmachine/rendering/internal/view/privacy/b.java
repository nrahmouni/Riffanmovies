package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.x1;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import ih.h;
import ih.s;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Lambda;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends FrameLayout {
    private final h a;
    private vh.a b;

    public static final class a extends Lambda implements vh.a {
        public a() {
            super(0);
        }

        public final void a() {
            b.this.getOnCloseClickListener().invoke();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return s.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.view.privacy.b$b, reason: collision with other inner class name */
    public static final class C0001b extends Lambda implements vh.a {
        public static final C0001b a = new C0001b();

        public C0001b() {
            super(0);
        }

        public final void a() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return s.a;
        }
    }

    public static final class c extends Lambda implements vh.a {
        public final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(View view) {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final io.bidmachine.rendering.internal.view.privacy.c invoke() {
            io.bidmachine.rendering.internal.view.privacy.c cVar = new io.bidmachine.rendering.internal.view.privacy.c(this.a);
            cVar.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.rendering.internal.view.privacy.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.c.a(view);
                }
            });
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        p.g(context, "context");
        this.a = kotlin.b.b(new c(context));
        this.b = C0001b.a;
        setOnClickListener(new yf.b(this));
        io.bidmachine.rendering.internal.view.privacy.c privacySheetView = getPrivacySheetView();
        privacySheetView.setOnCloseButtonClickListener(new a());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        s sVar = s.a;
        addView(privacySheetView, layoutParams);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(b bVar, View view) {
        p.g(bVar, "this$0");
        bVar.b.invoke();
    }

    private final void b() {
        setOnApplyWindowInsetsListener(new yf.a(this, getPrivacySheetView().getPaddingBottom()));
    }

    private final io.bidmachine.rendering.internal.view.privacy.c getPrivacySheetView() {
        return (io.bidmachine.rendering.internal.view.privacy.c) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final vh.a<s> getOnCloseClickListener() {
        return this.b;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        p.g(view, "child");
        int size = View.MeasureSpec.getSize(i);
        Context context = getContext();
        p.f(context, "context");
        int iDpToPx = UtilsKt.dpToPx(context, 600.0f);
        Context context2 = getContext();
        p.f(context2, "context");
        if (size >= UtilsKt.dpToPx(context2, 32.0f) + iDpToPx) {
            i = View.MeasureSpec.makeMeasureSpec(iDpToPx, 1073741824);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setOnCloseClickListener(vh.a<s> aVar) {
        p.g(aVar, "<set-?>");
        this.b = aVar;
    }

    public final void setSubtitle(String str) {
        p.g(str, "subtitle");
        getPrivacySheetView().setSubtitle(str);
    }

    public final void setTitle(String str) {
        p.g(str, "title");
        getPrivacySheetView().setTitle(str);
    }

    public final void a(String str, Drawable drawable, vh.a aVar) {
        p.g(str, "title");
        p.g(aVar, "clickListener");
        getPrivacySheetView().a(str, drawable, aVar);
    }

    public final void a() {
        getPrivacySheetView().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets a(b bVar, int i, View view, WindowInsets windowInsets) {
        Rect rect;
        p.g(bVar, "this$0");
        p.g(view, "<anonymous parameter 0>");
        p.g(windowInsets, "insets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insetsA = x1.a(windowInsets, WindowInsets.Type.systemBars());
            rect = new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
        } else {
            rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        bVar.getPrivacySheetView().setPadding(bVar.getPrivacySheetView().getPaddingLeft(), bVar.getPrivacySheetView().getPaddingTop(), bVar.getPrivacySheetView().getPaddingRight(), i + rect.bottom);
        bVar.setPadding(0, rect.top, 0, 0);
        return windowInsets;
    }
}
