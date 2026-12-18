package com.fyber.inneractive.sdk.web;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.DTExchangeNetworkBridge;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class C0045m extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f267a;
    public boolean b;
    public InterfaceC0044l c;
    public Z d;
    public final com.fyber.inneractive.sdk.util.g0 e;
    public int f;
    public int g;

    public final void a(String str) {
        IAlog.a("injecting JS: %s", new Object[]{str});
        if (str != null) {
            try {
                DTExchangeNetworkBridge.webviewLoadUrl(this, "javascript:".concat(str));
            } catch (Throwable th) {
                IAlog.a("Failed to inject JS", th, new Object[0]);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inneractive", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public C0045m() {
        super(IAConfigManager.O.v.a());
        this.f267a = false;
        this.e = new com.fyber.inneractive.sdk.util.g0();
    }

    public int getHeightDp() {
        return this.g;
    }

    public boolean getIsVisible() {
        return this.b;
    }

    public com.fyber.inneractive.sdk.util.g0 getLastClickedLocation() {
        return this.e;
    }

    public int getWidthDp() {
        return this.f;
    }

    public void setHeightDp(int i) {
        this.g = i;
    }

    public void setListener(InterfaceC0044l interfaceC0044l) {
        this.c = interfaceC0044l;
    }

    public void setTapListener(Y y) {
        this.d = new Z(y, IAConfigManager.O.v.a());
    }

    public void setWidthDp(int i) {
        this.f = i;
    }

    public final void b() {
        boolean z;
        boolean z2 = false;
        IAlog.e("updateVisibility called - is = %s hwf = %s atw = %swinToken - %s app token - %s", new Object[]{Boolean.valueOf(isShown()), Boolean.valueOf(hasWindowFocus()), Boolean.valueOf(this.f267a), getWindowToken(), getApplicationWindowToken()});
        if (getWindowToken() != getApplicationWindowToken()) {
            if (getWindowVisibility() != 8 && isShown() && this.f267a) {
                z2 = true;
            }
            a(z2);
            return;
        }
        if (isShown() && this.f267a) {
            z = true;
        } else {
            z = false;
        }
        if (!IAConfigManager.O.u.b.a(false, "ignore_w_f")) {
            if (z && hasWindowFocus()) {
                z2 = true;
            }
        } else {
            z2 = z;
        }
        a(z2);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        try {
            super.destroy();
        } catch (Throwable unused) {
        }
        this.c = null;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f267a) {
            this.f267a = true;
            InterfaceC0044l interfaceC0044l = this.c;
            if (interfaceC0044l != null) {
                interfaceC0044l.b();
            }
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        if (this.f267a) {
            this.f267a = false;
            InterfaceC0044l interfaceC0044l = this.c;
            if (interfaceC0044l != null) {
                interfaceC0044l.c();
            }
            a();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        a();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1 && motionEvent.getEventTime() - motionEvent.getDownTime() >= ViewConfiguration.getLongPressTimeout()) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, x, y, 0));
            dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, x, y, 0));
        }
        Z z = this.d;
        if (z != null) {
            z.onTouch(this, motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            com.fyber.inneractive.sdk.util.g0 g0Var = this.e;
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            g0Var.a = x2;
            g0Var.b = y2;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        a();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        IAlog.e("onWindowFocusChanged with: %s", new Object[]{Boolean.valueOf(z)});
        a();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            a(false);
        } else {
            a();
        }
    }

    public final void a(boolean z) {
        if (z) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                Rect rect = new Rect();
                viewGroup.getHitRect(rect);
                if (!getLocalVisibleRect(rect) && getWindowToken() == getApplicationWindowToken()) {
                    IAlog.e("updateVisibility - Cannot find local visible rect. Scrolled out?", new Object[0]);
                    z = false;
                }
            } else {
                IAlog.e("updateVisibility - No parent available", new Object[0]);
            }
        }
        if (this.b != z) {
            this.b = z;
            InterfaceC0044l interfaceC0044l = this.c;
            if (interfaceC0044l != null) {
                interfaceC0044l.a(z);
            }
        }
    }

    public final void a() {
        if (IAConfigManager.O.u.b.a(false, "update_v_mth")) {
            com.fyber.inneractive.sdk.util.r.b.post(new RunnableC0043k(this));
        } else {
            b();
        }
    }
}
