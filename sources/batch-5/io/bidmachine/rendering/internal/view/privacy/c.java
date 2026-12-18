package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import ih.h;
import ih.s;
import io.bidmachine.rendering.R;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Lambda;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends LinearLayout {
    private final h a;
    private final h b;
    private final h c;
    private final h d;

    public static final class a extends Lambda implements vh.a {
        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final LinearLayout invoke() {
            return (LinearLayout) c.this.findViewById(R.id.bmPrivacySheetActionButtonsContainer);
        }
    }

    public static final class b extends Lambda implements vh.a {
        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final View invoke() {
            return c.this.findViewById(R.id.bmPrivacySheetClose);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.view.privacy.c$c, reason: collision with other inner class name */
    public static final class C0002c extends Lambda implements vh.a {
        public C0002c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final TextView invoke() {
            return (TextView) c.this.findViewById(R.id.bmPrivacySheetSubtitle);
        }
    }

    public static final class d extends Lambda implements vh.a {
        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final TextView invoke() {
            return (TextView) c.this.findViewById(R.id.bmPrivacySheetTitle);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        p.g(context, "context");
        this.a = kotlin.b.b(new d());
        this.b = kotlin.b.b(new C0002c());
        this.c = kotlin.b.b(new b());
        this.d = kotlin.b.b(new a());
        View.inflate(context, R.layout.bm_privacy_sheet, this);
        setOrientation(1);
        setBackgroundResource(R.drawable.bm_bg_privacy_sheet);
        int iDpToPx = UtilsKt.dpToPx(context, 16.0f);
        setPadding(iDpToPx, iDpToPx, iDpToPx, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(vh.a aVar, View view) {
        p.g(aVar, "$clickListener");
        aVar.invoke();
    }

    private final LinearLayout getActionButtonsContainer() {
        Object value = this.d.getValue();
        p.f(value, "<get-actionButtonsContainer>(...)");
        return (LinearLayout) value;
    }

    private final View getCloseButton() {
        Object value = this.c.getValue();
        p.f(value, "<get-closeButton>(...)");
        return (View) value;
    }

    private final TextView getSubtitleTextView() {
        Object value = this.b.getValue();
        p.f(value, "<get-subtitleTextView>(...)");
        return (TextView) value;
    }

    private final TextView getTitleTextView() {
        Object value = this.a.getValue();
        p.f(value, "<get-titleTextView>(...)");
        return (TextView) value;
    }

    public final void a(String str, Drawable drawable, vh.a aVar) {
        p.g(str, "title");
        p.g(aVar, "clickListener");
        LinearLayout actionButtonsContainer = getActionButtonsContainer();
        Context context = getContext();
        p.f(context, "context");
        io.bidmachine.rendering.internal.view.privacy.a aVar2 = new io.bidmachine.rendering.internal.view.privacy.a(context);
        aVar2.setText(str);
        aVar2.setActionIcon(drawable);
        aVar2.setOnClickListener(new yf.c(aVar));
        actionButtonsContainer.addView(aVar2, -1, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setOnCloseButtonClickListener(vh.a<s> aVar) {
        p.g(aVar, "clickListener");
        getCloseButton().setOnClickListener(new yf.d(aVar));
    }

    public final void setSubtitle(String str) {
        p.g(str, "subtitle");
        getSubtitleTextView().setText(str);
    }

    public final void setTitle(String str) {
        p.g(str, "title");
        getTitleTextView().setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(vh.a aVar, View view) {
        p.g(aVar, "$clickListener");
        aVar.invoke();
    }

    public final void a() {
        getActionButtonsContainer().removeAllViews();
    }
}
