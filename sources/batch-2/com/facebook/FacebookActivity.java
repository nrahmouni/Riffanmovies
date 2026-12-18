package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.facebook.common.R;
import com.facebook.internal.FacebookDialogFragment;
import com.facebook.internal.d0;
import com.facebook.internal.j0;
import com.facebook.login.LoginFragment;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import o1.t;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FacebookActivity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FacebookActivity extends FragmentActivity {
    public static final String PASS_THROUGH_CANCEL_ACTION = "PassThrough";
    public Fragment a;
    public static final a Companion = new a(null);
    public static final String b = FacebookActivity.class.getName();

    /* JADX INFO: compiled from: FacebookActivity.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.facebook", me);
        return super.dispatchTouchEvent(me);
    }

    public final Fragment getCurrentFragment() {
        return this.a;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        p.g(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Fragment fragment = this.a;
        if (fragment == null) {
            return;
        }
        fragment.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Boolean boolValueOf;
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(str, "prefix");
            p.g(printWriter, "writer");
            j2.a aVarA = j2.a.a.a();
            if (aVarA == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(aVarA.a(str, printWriter, strArr));
            }
            if (p.b(boolValueOf, Boolean.TRUE)) {
                return;
            }
            super.dump(str, fileDescriptor, printWriter, strArr);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public Fragment h() {
        Fragment fragment;
        Intent intent = getIntent();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        p.f(supportFragmentManager, "supportFragmentManager");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("SingleFragment");
        if (fragmentFindFragmentByTag == null) {
            if (p.b("FacebookDialogFragment", intent.getAction())) {
                FacebookDialogFragment facebookDialogFragment = new FacebookDialogFragment();
                facebookDialogFragment.setRetainInstance(true);
                facebookDialogFragment.show(supportFragmentManager, "SingleFragment");
                fragment = facebookDialogFragment;
            } else {
                LoginFragment loginFragment = new LoginFragment();
                loginFragment.setRetainInstance(true);
                supportFragmentManager.beginTransaction().add(R.id.com_facebook_fragment_container, loginFragment, "SingleFragment").commit();
                fragment = loginFragment;
            }
            return fragment;
        }
        return fragmentFindFragmentByTag;
    }

    public final void i() {
        Intent intent = getIntent();
        d0 d0Var = d0.a;
        p.f(intent, "requestIntent");
        FacebookException facebookExceptionR = d0.r(d0.v(intent));
        Intent intent2 = getIntent();
        p.f(intent2, "intent");
        setResult(0, d0.m(intent2, null, facebookExceptionR));
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!t.F()) {
            j0 j0Var = j0.a;
            j0.e0(b, "Facebook SDK not initialized. Make sure you call sdkInitialize inside your Application's onCreate method.");
            Context applicationContext = getApplicationContext();
            p.f(applicationContext, "applicationContext");
            t.M(applicationContext);
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if (p.b(PASS_THROUGH_CANCEL_ACTION, intent.getAction())) {
            i();
        } else {
            this.a = h();
        }
    }
}
