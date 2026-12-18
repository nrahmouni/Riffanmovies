package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class u0 {
    private final com.applovin.impl.sdk.k a;
    private final int b;
    private List c;
    private String d;
    private q0 e;
    private p0.c f;
    private q0 g;
    private Dialog h;
    private p0.b i = new p0.b();
    private final com.applovin.impl.b j = new a();

    public class a extends com.applovin.impl.b {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || u0.this.g == null) {
                return;
            }
            if (u0.this.h != null) {
                u0 u0Var = u0.this;
                if (!com.applovin.impl.d.a(u0Var.a(u0Var.h))) {
                    u0.this.h.dismiss();
                }
                u0.this.h = null;
            }
            q0 q0Var = u0.this.g;
            u0.this.g = null;
            u0 u0Var2 = u0.this;
            u0Var2.a(u0Var2.e, q0Var, activity);
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ s0 a;
        public final /* synthetic */ q0 b;
        public final /* synthetic */ Activity c;

        public b(s0 s0Var, q0 q0Var, Activity activity) {
            this.a = s0Var;
            this.b = q0Var;
            this.c = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            u0.this.g = null;
            u0.this.h = null;
            q0 q0VarA = u0.this.a(this.a.a());
            if (q0VarA == null) {
                u0.this.a("Destination state for TOS/PP alert is null");
                return;
            }
            u0.this.a(this.b, q0VarA, this.c);
            if (q0VarA.c() != q0.b.a) {
                dialogInterface.dismiss();
            }
        }
    }

    public class c extends ClickableSpan {
        public final /* synthetic */ Uri a;
        public final /* synthetic */ Activity b;

        public c(Uri uri, Activity activity) {
            this.a = uri;
            this.b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            a7.a(this.a, this.b, u0.this.a);
        }
    }

    public class d extends ClickableSpan {
        public final /* synthetic */ Uri a;
        public final /* synthetic */ Activity b;

        public d(Uri uri, Activity activity) {
            this.a = uri;
            this.b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            a7.a(this.a, this.b, u0.this.a);
        }
    }

    public class e implements CmpServiceImpl.e {
        public final /* synthetic */ q0 a;
        public final /* synthetic */ Activity b;

        public e(q0 q0Var, Activity activity) {
            this.a = q0Var;
            this.b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            u0.this.i.a(appLovinCmpError);
            u0.this.a(this.a, this.b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    public class f implements CmpServiceImpl.e {
        public final /* synthetic */ q0 a;
        public final /* synthetic */ Activity b;

        public f(q0 q0Var, Activity activity) {
            this.a = q0Var;
            this.b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            u0.this.i.a(appLovinCmpError);
            u0.this.a(this.a, this.b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    public class g implements CmpServiceImpl.f {
        public final /* synthetic */ q0 a;
        public final /* synthetic */ Activity b;

        public g(q0 q0Var, Activity activity) {
            this.a = q0Var;
            this.b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                u0.this.i.a(appLovinCmpError);
            } else {
                u0.this.i.c();
            }
            u0.this.b(this.a, this.b);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ q0 a;

        public h(q0 q0Var) {
            this.a = q0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            u0 u0Var = u0.this;
            u0Var.a(u0Var.e, this.a, u0.this.a.u0());
        }
    }

    private void c(final q0 q0Var, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ud
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(q0Var, activity);
            }
        });
    }

    public u0(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = ((Integer) kVar.a(l4.t6)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q0 q0Var, Activity activity) {
        a(q0Var, activity, (Boolean) null);
    }

    private void b() {
        this.c = null;
        this.e = null;
        this.a.e().b(this.j);
        p0.c cVar = this.f;
        if (cVar != null) {
            cVar.a(this.i);
            this.f = null;
        }
        this.i = new p0.b();
    }

    public void a(Activity activity, p0.c cVar) {
        a(q0.a.c.b(), activity, cVar);
    }

    public void a(int i, Activity activity, p0.c cVar) {
        if (this.c != null) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("ConsentFlowStateMachine", "Unable to start states: " + this.c);
            }
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("ConsentFlowStateMachine", "Consent flow already in progress for states: " + this.c);
            }
            cVar.a(new p0.b(new o0(o0.d, "Consent flow is already in progress.")));
            return;
        }
        List listA = v0.a(this.a);
        this.c = listA;
        this.d = String.valueOf(listA);
        this.f = cVar;
        q0 q0VarA = a(i);
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("ConsentFlowStateMachine", "Starting consent flow with states: " + this.c + "\nInitial state: " + q0VarA);
        }
        com.applovin.impl.sdk.k.a(activity).a(this.j);
        a((q0) null, q0VarA, activity);
    }

    public boolean a() {
        return this.c != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q0 q0Var, Activity activity, Boolean bool) {
        a(q0Var, a(q0Var.a(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q0 q0Var, q0 q0Var2, Activity activity) {
        this.e = q0Var;
        c(q0Var2, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(q0 q0Var, final Activity activity) {
        if (q0Var == null) {
            a("Consent flow state is null");
            return;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("ConsentFlowStateMachine", "Transitioning to state: " + q0Var);
        }
        if (q0Var.c() == q0.b.a) {
            if (com.applovin.impl.d.a(activity)) {
                a(q0Var);
                return;
            }
            this.a.G().trackEvent("cf_start");
            r0 r0Var = (r0) q0Var;
            this.g = r0Var;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            for (s0 s0Var : r0Var.d()) {
                b bVar = new b(s0Var, q0Var, activity);
                if (s0Var.c() == s0.a.b) {
                    builder.setPositiveButton(s0Var.d(), bVar);
                } else if (s0Var.c() == s0.a.c) {
                    builder.setNegativeButton(s0Var.d(), bVar);
                } else {
                    builder.setNeutralButton(s0Var.d(), bVar);
                }
            }
            String strF = r0Var.f();
            SpannableString spannableString = null;
            if (StringUtils.isValidString(strF)) {
                spannableString = new SpannableString(strF);
                String strA = com.applovin.impl.sdk.k.a(R.string.applovin_terms_of_service_text);
                String strA2 = com.applovin.impl.sdk.k.a(R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(strF, Arrays.asList(strA, strA2))) {
                    Uri uriH = this.a.y().h();
                    if (uriH != null) {
                        StringUtils.addLinks(spannableString, Pattern.compile(strA), new c(uriH, activity), true);
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(strA2), new d(this.a.y().f(), activity), true);
                }
            }
            final AlertDialog alertDialogCreate = builder.setTitle(spannableString).setMessage(r0Var.e()).create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.vd
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.a.a(alertDialogCreate, activity, dialogInterface);
                }
            });
            this.h = alertDialogCreate;
            alertDialogCreate.show();
            this.i.d();
            return;
        }
        if (q0Var.c() == q0.b.b) {
            if (this.a.y().k() && this.a.y().m()) {
                if (com.applovin.impl.d.a(activity)) {
                    a(q0Var);
                    return;
                } else {
                    this.a.t().loadCmp(activity, new e(q0Var, activity));
                    return;
                }
            }
            a(q0Var, activity, Boolean.FALSE);
            return;
        }
        if (q0Var.c() == q0.b.c) {
            t0 t0Var = (t0) q0Var;
            String strE = t0Var.e();
            Map mapD = t0Var.d();
            if (mapD == null) {
                mapD = new HashMap(1);
            }
            mapD.put("flow_type", "unified");
            this.a.G().trackEvent(strE, mapD);
            b(t0Var, activity);
            return;
        }
        if (q0Var.c() == q0.b.e) {
            if (com.applovin.impl.d.a(activity)) {
                a(q0Var);
                return;
            } else if (this.a.y().m()) {
                this.a.t().preloadCmp(activity);
                a(q0Var, activity, Boolean.FALSE);
                return;
            } else {
                this.a.t().loadCmp(activity, new f(q0Var, activity));
                return;
            }
        }
        if (q0Var.c() == q0.b.f) {
            if (com.applovin.impl.d.a(activity)) {
                a(q0Var);
                return;
            }
            if (!this.a.y().m()) {
                this.a.G().trackEvent("cf_start");
            }
            this.a.t().showCmp(activity, new g(q0Var, activity));
            return;
        }
        if (q0Var.c() == q0.b.g) {
            q0.a aVarA = q0Var.a();
            if (aVarA == q0.a.c) {
                a(q0Var, activity, Boolean.valueOf(this.a.y().k()));
                return;
            }
            if (aVarA == q0.a.d) {
                a(q0Var, activity, Boolean.valueOf((this.a.z0() ^ true) || ((Boolean) this.a.a(n4.r, Boolean.FALSE)).booleanValue()));
                return;
            }
            if (aVarA == q0.a.e) {
                a(q0Var, activity, Boolean.valueOf(this.a.y().h() != null));
                return;
            }
            a("Invalid consent flow decision type: " + aVarA);
            return;
        }
        if (q0Var.c() == q0.b.d) {
            b();
            return;
        }
        a("Invalid consent flow destination state: " + q0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AlertDialog alertDialog, Activity activity, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
    }

    private void a(q0 q0Var) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(q0Var), TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        g1.a(str, new Object[0]);
        this.a.E().a(y1.t0, str, CollectionUtils.hashMap("details", "Last started states: " + this.d + "\nLast successful state: " + this.e));
        p0.b bVar = this.i;
        if (bVar != null) {
            bVar.a(new o0(o0.e, str));
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q0 a(int i) {
        List<q0> list = this.c;
        if (list == null) {
            return null;
        }
        for (q0 q0Var : list) {
            if (i == q0Var.b()) {
                return q0Var;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }
}
