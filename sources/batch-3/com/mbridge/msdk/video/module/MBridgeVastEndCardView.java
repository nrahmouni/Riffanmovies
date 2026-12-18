package com.mbridge.msdk.video.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.tools.g0;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MBridgeVastEndCardView extends MBridgeBaseView {
    private ViewGroup m;
    private View n;
    private View o;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((MBridgeBaseView) MBridgeVastEndCardView.this).notifyListener.a(104, "");
        }
    }

    public class b extends com.mbridge.msdk.widget.a {
        public b() {
        }

        public void a(View view) {
            MBridgeVastEndCardView mBridgeVastEndCardView = MBridgeVastEndCardView.this;
            ((MBridgeBaseView) mBridgeVastEndCardView).notifyListener.a(108, mBridgeVastEndCardView.c());
        }
    }

    public MBridgeVastEndCardView(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
    }

    public MBridgeVastEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private boolean e() {
        this.m = (ViewGroup) findViewById(findID("mbridge_rl_content"));
        this.n = findViewById(findID("mbridge_iv_vastclose"));
        View viewFindViewById = findViewById(findID("mbridge_iv_vastok"));
        this.o = viewFindViewById;
        return isNotNULL(new View[]{this.m, this.n, viewFindViewById});
    }

    private void f() {
        if (((MBridgeBaseView) this).e) {
            setMatchParent();
            setBackgroundResource(findColor("mbridge_reward_endcard_vast_bg"));
            setClickable(true);
            ((RelativeLayout.LayoutParams) this.m.getLayoutParams()).addRule(13, -1);
        }
    }

    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_endcard_vast");
        if (g0.a(iFindLayout)) {
            ((MBridgeBaseView) this).c.inflate(iFindLayout, this);
            ((MBridgeBaseView) this).e = e();
            d();
            f();
        }
    }

    public void notifyShowListener() {
        ((MBridgeBaseView) this).notifyListener.a(111, "");
    }

    public void d() {
        super.d();
        if (((MBridgeBaseView) this).e) {
            this.n.setOnClickListener(new a());
            this.o.setOnClickListener(new b());
        }
    }
}
