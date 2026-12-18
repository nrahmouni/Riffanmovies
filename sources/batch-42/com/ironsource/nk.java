package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class nk extends WebView implements zk {
    private yk a;
    private wo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(Context context) {
        super(context);
        wh.p.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        wh.p.g(context, "context");
        wh.p.g(attributeSet, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        wh.p.g(context, "context");
        wh.p.g(attributeSet, "attrs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nk(Context context, yk ykVar) {
        this(context);
        wh.p.g(context, "context");
        wh.p.g(ykVar, "javascriptEngine");
        this.a = ykVar;
    }

    public /* synthetic */ nk(Context context, yk ykVar, int i, wh.i iVar) {
        this(context, (i & 2) != 0 ? new yk.a(0, 1, null) : ykVar);
    }

    public final void a() {
        this.b = null;
    }

    public final void a(wo woVar) {
        this.b = woVar;
    }

    public void a(String str) {
        wh.p.g(str, "script");
        yk ykVar = this.a;
        yk ykVar2 = null;
        if (ykVar == null) {
            wh.p.y("javascriptEngine");
            ykVar = null;
        }
        if (!ykVar.a()) {
            yk ykVar3 = this.a;
            if (ykVar3 == null) {
                wh.p.y("javascriptEngine");
                ykVar3 = null;
            }
            ykVar3.a(this);
        }
        yk ykVar4 = this.a;
        if (ykVar4 == null) {
            wh.p.y("javascriptEngine");
        } else {
            ykVar2 = ykVar4;
        }
        ykVar2.a(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.supersonicads", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        wh.p.g(keyEvent, "event");
        if (i == 4) {
            wo woVar = this.b;
            if (woVar != null && woVar.onBackButtonPressed()) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}
