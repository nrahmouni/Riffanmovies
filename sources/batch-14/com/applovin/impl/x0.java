package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class x0 extends Activity {
    private y0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameLayout f259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListView f260c;

    public class a implements k2.a {
        public final /* synthetic */ c a;

        /* JADX INFO: renamed from: com.applovin.impl.x0$a$a, reason: collision with other inner class name */
        public class C0012a implements d.b {
            public final /* synthetic */ d2 a;

            public C0012a(d2 d2Var) {
                this.a = d2Var;
            }

            public void a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                maxCreativeDebuggerDisplayedAdActivity.a((l1) x0.this.a.d().get(this.a.a()), x0.this.a.e());
            }
        }

        public a(c cVar) {
            this.a = cVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            if (d2Var.b() != y0.a.a.ordinal()) {
                return;
            }
            d.a(x0.this, MaxCreativeDebuggerDisplayedAdActivity.class, this.a, new C0012a(d2Var));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Creative Debugger");
        setContentView(R.layout.mediation_debugger_list_view);
        this.f259b = (FrameLayout) findViewById(android.R.id.content);
        this.f260c = (ListView) findViewById(R.id.listView);
        r7.a(this.f259b, com.applovin.impl.sdk.k.C0);
    }

    public void a(y0 y0Var, c cVar) {
        this.a = y0Var;
        y0Var.a(new a(cVar));
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        y0 y0Var = this.a;
        if (y0Var != null) {
            y0Var.a(null);
            this.a.g();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        y0 y0Var = this.a;
        if (y0Var == null) {
            finish();
            return;
        }
        this.f260c.setAdapter((ListAdapter) y0Var);
        y0 y0Var2 = this.a;
        if (y0Var2 != null && !y0Var2.e().z().g()) {
            a(R.string.applovin_creative_debugger_disabled_text);
            return;
        }
        y0 y0Var3 = this.a;
        if (y0Var3 != null && y0Var3.f()) {
            a(R.string.applovin_creative_debugger_no_ads_text);
        }
    }

    private void a(int i) {
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(i);
        this.f259b.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f259b.bringChildToFront(textView);
    }
}
