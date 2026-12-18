package com.applovin.impl;

import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class w2 extends d3 {
    private x2 a;
    private ListView b;

    public class a implements k2.a {
        public final /* synthetic */ v2 a;

        /* JADX INFO: renamed from: com.applovin.impl.w2$a$a, reason: collision with other inner class name */
        public class C0001a implements d.b {
            public C0001a() {
            }

            public void a(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                maxDebuggerMultiAdActivity.initialize(a.this.a);
            }
        }

        public a(v2 v2Var) {
            this.a = v2Var;
        }

        public void a(d2 d2Var, j2 j2Var) {
            if (d2Var.b() == x2.a.TEST_ADS.ordinal()) {
                com.applovin.impl.sdk.k kVarO = this.a.o();
                v2.b bVarY = this.a.y();
                if (w2.this.a.a(d2Var)) {
                    if (v2.b.READY == bVarY) {
                        d.a(w2.this, MaxDebuggerMultiAdActivity.class, kVarO.e(), new C0001a());
                        return;
                    } else if (v2.b.DISABLED == bVarY) {
                        kVarO.s0().a();
                        a7.a(j2Var.c(), j2Var.b(), w2.this);
                        return;
                    } else {
                        a7.a(j2Var.c(), j2Var.b(), w2.this);
                        return;
                    }
                }
                a7.a(j2Var.c(), j2Var.b(), w2.this);
                return;
            }
            a7.a(j2Var.c(), j2Var.b(), w2.this);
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
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.b = listView;
        listView.setAdapter((ListAdapter) this.a);
    }

    public com.applovin.impl.sdk.k getSdk() {
        x2 x2Var = this.a;
        if (x2Var != null) {
            return x2Var.h().o();
        }
        return null;
    }

    public w2() {
        ((d3) this).communicatorTopics.add("adapter_initialization_status");
        ((d3) this).communicatorTopics.add("network_sdk_version_updated");
    }

    public void initialize(v2 v2Var) {
        setTitle(v2Var.g());
        x2 x2Var = new x2(v2Var, this);
        this.a = x2Var;
        x2Var.a(new a(v2Var));
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (this.a.h().b().equals(appLovinCommunicatorMessage.getMessageData().getString("adapter_class", ""))) {
            this.a.k();
            this.a.c();
        }
    }
}
