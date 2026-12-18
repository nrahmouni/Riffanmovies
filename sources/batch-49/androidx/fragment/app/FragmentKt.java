package androidx.fragment.app;

import android.os.Bundle;
import ih.s;
import wh.p;

/* JADX INFO: compiled from: Fragment.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FragmentKt {
    public static final void clearFragmentResult(Fragment fragment, String str) {
        p.g(fragment, "<this>");
        p.g(str, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResult(str);
    }

    public static final void clearFragmentResultListener(Fragment fragment, String str) {
        p.g(fragment, "<this>");
        p.g(str, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResultListener(str);
    }

    public static final void setFragmentResult(Fragment fragment, String str, Bundle bundle) {
        p.g(fragment, "<this>");
        p.g(str, "requestKey");
        p.g(bundle, "result");
        fragment.getParentFragmentManager().setFragmentResult(str, bundle);
    }

    public static final void setFragmentResultListener(Fragment fragment, String str, vh.p<? super String, ? super Bundle, s> pVar) {
        p.g(fragment, "<this>");
        p.g(str, "requestKey");
        p.g(pVar, "listener");
        fragment.getParentFragmentManager().setFragmentResultListener(str, fragment, new e(pVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setFragmentResultListener$lambda-0, reason: not valid java name */
    public static final void m5setFragmentResultListener$lambda0(vh.p pVar, String str, Bundle bundle) {
        p.g(pVar, "$tmp0");
        p.g(str, "p0");
        p.g(bundle, "p1");
        pVar.invoke(str, bundle);
    }
}
