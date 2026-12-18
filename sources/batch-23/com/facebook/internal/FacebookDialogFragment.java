package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.FacebookException;
import java.util.Arrays;

/* JADX INFO: compiled from: FacebookDialogFragment.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class FacebookDialogFragment extends DialogFragment {
    public static final a b = new a(null);
    public Dialog a;

    /* JADX INFO: compiled from: FacebookDialogFragment.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final void f(FacebookDialogFragment facebookDialogFragment, Bundle bundle, FacebookException facebookException) {
        wh.p.g(facebookDialogFragment, "this$0");
        facebookDialogFragment.h(bundle, facebookException);
    }

    public static final void g(FacebookDialogFragment facebookDialogFragment, Bundle bundle, FacebookException facebookException) {
        wh.p.g(facebookDialogFragment, "this$0");
        facebookDialogFragment.i(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    @VisibleForTesting
    public final void e() {
        FragmentActivity activity;
        o0 o0VarA;
        if (this.a == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            d0 d0Var = d0.a;
            wh.p.f(intent, "intent");
            Bundle bundleV = d0.v(intent);
            if (bundleV == null ? false : bundleV.getBoolean("is_fallback", false)) {
                String string = bundleV != null ? bundleV.getString("url") : null;
                if (j0.X(string)) {
                    j0.e0("FacebookDialogFragment", "Cannot start a fallback WebDialog with an empty/missing 'url'");
                    activity.finish();
                    return;
                }
                wh.v vVar = wh.v.a;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{o1.t.m()}, 1));
                wh.p.f(str, "java.lang.String.format(format, *args)");
                m.a aVar = m.r;
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                o0VarA = aVar.a(activity, string, str);
                o0VarA.B(new o0.e() { // from class: com.facebook.internal.i
                    public final void a(Bundle bundle, FacebookException facebookException) {
                        FacebookDialogFragment.g(this.a, bundle, facebookException);
                    }
                });
            } else {
                String string2 = bundleV == null ? null : bundleV.getString("action");
                Bundle bundle = bundleV != null ? bundleV.getBundle("params") : null;
                if (j0.X(string2)) {
                    j0.e0("FacebookDialogFragment", "Cannot start a WebDialog with an empty/missing 'actionName'");
                    activity.finish();
                    return;
                } else {
                    if (string2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    o0VarA = new o0.a(activity, string2, bundle).g(new o0.e() { // from class: com.facebook.internal.h
                        public final void a(Bundle bundle2, FacebookException facebookException) {
                            FacebookDialogFragment.f(this.a, bundle2, facebookException);
                        }
                    }).a();
                }
            }
            this.a = o0VarA;
        }
    }

    public final void j(Dialog dialog) {
        this.a = dialog;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        wh.p.g(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if ((this.a instanceof o0) && isResumed()) {
            Dialog dialog = this.a;
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((o0) dialog).x();
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.a;
        if (dialog != null) {
            if (dialog != null) {
                return dialog;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Dialog");
        }
        h(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        wh.p.f(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    public final void h(Bundle bundle, FacebookException facebookException) {
        int i;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        d0 d0Var = d0.a;
        Intent intent = activity.getIntent();
        wh.p.f(intent, "fragmentActivity.intent");
        Intent intentM = d0.m(intent, bundle, facebookException);
        if (facebookException == null) {
            i = -1;
        } else {
            i = 0;
        }
        activity.setResult(i, intentM);
        activity.finish();
    }

    public final void i(Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        activity.setResult(-1, intent);
        activity.finish();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e();
    }

    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        Dialog dialog = this.a;
        if (dialog instanceof o0) {
            if (dialog != null) {
                ((o0) dialog).x();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
        }
    }
}
