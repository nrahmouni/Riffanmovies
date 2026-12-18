package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class zg extends FrameLayout implements zh {
    private static final String b = "IronSourceAdContainer";
    private eh a;

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            zg zgVar = zg.this;
            zgVar.removeView(zgVar.a.getPresentingView());
            zg.this.a.a(this.a, this.b);
            zg.this.a = null;
        }
    }

    public zg(Context context) {
        super(context);
    }

    public zg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public zg(eh ehVar, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(ehVar.d().c(), ehVar.d().a()));
        this.a = ehVar;
        addView(ehVar.getPresentingView());
    }

    private void b() throws Exception {
        JSONObject jSONObjectJsonObjectInit;
        try {
            jSONObjectJsonObjectInit = this.a.c().a().getJSONObject(yg.p).getJSONObject(yg.s);
        } catch (Exception e) {
            n9.d().a(e);
            jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        }
        jSONObjectJsonObjectInit.put(a9.h.o0, this.a.b());
        this.a.c().a(a9.g.S, jSONObjectJsonObjectInit);
    }

    public void a() throws Exception {
        eh ehVar = this.a;
        if (ehVar == null || ehVar.c() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        b();
    }

    public synchronized void a(String str, String str2) {
        eh ehVar = this.a;
        if (ehVar != null && ehVar.c() != null && this.a.getPresentingView() != null) {
            this.a.c().e();
            lg.a.d(new a(str, str2));
        }
    }

    public void a(String str, String str2, String str3) {
        eh ehVar = this.a;
        if (ehVar == null) {
            return;
        }
        ehVar.a(str, str2, str3);
    }

    public void a(JSONObject jSONObject, String str, String str2) {
        this.a.a(jSONObject, str, str2);
    }

    public void b(JSONObject jSONObject, String str, String str2) {
        this.a.b(jSONObject, str, str2);
    }

    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        this.a.c(jSONObject, str, str2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.supersonicads", this, me);
        return super.dispatchTouchEvent(me);
    }

    public WebView getPresentingView() {
        return this.a.getPresentingView();
    }

    public xg getSize() {
        eh ehVar = this.a;
        return ehVar != null ? ehVar.d() : new xg();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        Logger.i(b, "onVisibilityChanged: " + i);
        eh ehVar = this.a;
        if (ehVar == null) {
            return;
        }
        try {
            ehVar.c().a(yg.k, i, isShown());
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        Logger.i(b, "onWindowVisibilityChanged: " + i);
        eh ehVar = this.a;
        if (ehVar == null) {
            return;
        }
        try {
            ehVar.c().a(yg.l, i, isShown());
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }
}
