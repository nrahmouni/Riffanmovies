package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class j1 extends Activity {
    private l1 a;
    private com.applovin.impl.sdk.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f34c;
    private Button d;

    public void a(l1 l1Var, com.applovin.impl.sdk.k kVar) {
        this.a = l1Var;
        this.b = kVar;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!a()) {
            finish();
            return;
        }
        setTitle(this.a.c() + " - " + this.a.d());
        setContentView(R.layout.creative_debugger_displayed_ad_detail_activity);
        b();
        r7.a(findViewById(android.R.id.content), this.b);
        Button button = (Button) findViewById(R.id.report_ad_button);
        this.d = button;
        button.setOnClickListener(new z9(this));
    }

    private void b() {
        n2 n2Var = new n2();
        n2Var.a(this.b.z().a(this.a));
        String strB = this.b.z().b(this.a.a());
        if (strB != null) {
            n2Var.a("\nBid Response Preview:\n");
            n2Var.a(strB);
        }
        TextView textView = (TextView) findViewById(R.id.email_report_tv);
        this.f34c = textView;
        textView.setText(n2Var.toString());
        this.f34c.setTextColor(-16777216);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.b.z().a(this.a, this, true);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.creative_debugger_displayed_ad_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!a()) {
            finish();
            return false;
        }
        if (R.id.action_share == menuItem.getItemId()) {
            this.b.z().a(this.a, this, false);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    private boolean a() {
        return (this.a == null || this.b == null) ? false : true;
    }
}
