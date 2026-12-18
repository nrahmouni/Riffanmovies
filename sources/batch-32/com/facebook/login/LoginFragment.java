package com.facebook.login;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.R;

/* JADX INFO: compiled from: LoginFragment.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class LoginFragment extends Fragment {
    public static final a f = new a(null);
    public String a;
    public LoginClient.Request b;
    public LoginClient c;
    public ActivityResultLauncher<Intent> d;
    public View e;

    /* JADX INFO: compiled from: LoginFragment.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: LoginFragment.kt */
    public static final class b implements LoginClient.a {
        public b() {
        }

        public void a() {
            LoginFragment.this.s();
        }

        public void b() {
            LoginFragment.this.l();
        }
    }

    public final void p(LoginClient.Result result) {
        this.b = null;
        int i = result.a == LoginClient.Result.Code.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        FragmentActivity activity = getActivity();
        if (!isAdded() || activity == null) {
            return;
        }
        activity.setResult(i, intent);
        activity.finish();
    }

    public void q() {
    }

    public void r() {
    }

    public static final void n(LoginFragment loginFragment, LoginClient.Result result) {
        wh.p.g(loginFragment, "this$0");
        wh.p.g(result, "outcome");
        loginFragment.p(result);
    }

    public static final void o(vh.l lVar, ActivityResult activityResult) {
        wh.p.g(lVar, "$tmp0");
        lVar.invoke(activityResult);
    }

    public LoginClient g() {
        return new LoginClient(this);
    }

    public final ActivityResultLauncher<Intent> h() {
        ActivityResultLauncher<Intent> activityResultLauncher = this.d;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        wh.p.y("launcher");
        throw null;
    }

    @LayoutRes
    public int i() {
        return R.layout.com_facebook_login_fragment;
    }

    public final LoginClient j() {
        LoginClient loginClient = this.c;
        if (loginClient != null) {
            return loginClient;
        }
        wh.p.y("loginClient");
        throw null;
    }

    public final vh.l<ActivityResult, ih.s> k(final FragmentActivity fragmentActivity) {
        return new vh.l<ActivityResult, ih.s>() { // from class: com.facebook.login.LoginFragment$getLoginMethodHandlerCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ActivityResult) obj);
                return ih.s.a;
            }

            public final void invoke(ActivityResult activityResult) {
                wh.p.g(activityResult, "result");
                if (activityResult.getResultCode() == -1) {
                    this.this$0.j().t(LoginClient.m.b(), activityResult.getResultCode(), activityResult.getData());
                } else {
                    fragmentActivity.finish();
                }
            }
        };
    }

    public final void l() {
        View view = this.e;
        if (view == null) {
            wh.p.y("progressBar");
            throw null;
        }
        view.setVisibility(8);
        q();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        wh.p.g(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(i(), viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        wh.p.f(viewFindViewById, "view.findViewById<View>(R.id.com_facebook_login_fragment_progress_bar)");
        this.e = viewFindViewById;
        j().u(new b());
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        wh.p.g(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("loginClient", j());
    }

    public final void s() {
        View view = this.e;
        if (view == null) {
            wh.p.y("progressBar");
            throw null;
        }
        view.setVisibility(0);
        r();
    }

    public final void m(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.a = callingActivity.getPackageName();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        j().t(i, i2, intent);
    }

    public void onCreate(Bundle bundle) {
        LoginClient loginClientG;
        Bundle bundleExtra;
        super.onCreate(bundle);
        if (bundle == null) {
            loginClientG = null;
        } else {
            loginClientG = (LoginClient) bundle.getParcelable("loginClient");
        }
        if (loginClientG != null) {
            loginClientG.v(this);
        } else {
            loginClientG = g();
        }
        this.c = loginClientG;
        j().w(new l(this));
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        m(activity);
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.b = (LoginClient.Request) bundleExtra.getParcelable("request");
        }
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new m(k(activity)));
        wh.p.f(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(\n            ActivityResultContracts.StartActivityForResult(),\n            getLoginMethodHandlerCallback(activity))");
        this.d = activityResultLauncherRegisterForActivityResult;
    }

    public void onDestroy() {
        j().c();
        super.onDestroy();
    }

    public void onPause() {
        View viewFindViewById;
        super.onPause();
        View view = getView();
        if (view == null) {
            viewFindViewById = null;
        } else {
            viewFindViewById = view.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.a == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        j().x(this.b);
    }
}
