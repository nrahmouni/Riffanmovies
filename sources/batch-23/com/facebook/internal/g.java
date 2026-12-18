package com.facebook.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: FacebookDialogBase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class g<CONTENT, RESULT> {
    public static final a f = new a(null);
    public static final Object g = new Object();
    public final Activity a;
    public final u b;
    public List<? extends g<CONTENT, RESULT>.b> c;
    public int d;
    public o1.h e;

    /* JADX INFO: compiled from: FacebookDialogBase.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: FacebookDialogBase.kt */
    public abstract class b {
        public Object a;

        public abstract boolean a(CONTENT content, boolean z);

        public abstract com.facebook.internal.a b(CONTENT content);

        public Object c() {
            return this.a;
        }
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook");
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_u_startActivityForResult_5aab9be8fcf10930fe594d39dddaabfb(u p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/facebook/internal/u;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook");
        p0.startActivityForResult(p1, p2);
    }

    public abstract com.facebook.internal.a d();

    public abstract List<g<CONTENT, RESULT>.b> f();

    public final List<g<CONTENT, RESULT>.b> b() {
        if (this.c == null) {
            this.c = f();
        }
        List<? extends g<CONTENT, RESULT>.b> list = this.c;
        if (list != null) {
            return list;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
    }

    public final com.facebook.internal.a c(CONTENT content, Object obj) {
        boolean z = obj == g;
        for (g<CONTENT, RESULT>.b bVar : b()) {
            if (!z) {
                j0 j0Var = j0.a;
                if (!j0.e(bVar.c(), obj)) {
                    continue;
                }
            }
            if (bVar.a(content, true)) {
                try {
                    bVar.b(content);
                    break;
                } catch (FacebookException e) {
                    d();
                    DialogPresenter.d(null, e);
                }
            }
        }
        d();
        DialogPresenter.b(null);
        return null;
    }

    public final Activity e() {
        Activity activity = this.a;
        if (activity != null) {
            return activity;
        }
        u uVar = this.b;
        if (uVar == null) {
            return null;
        }
        return uVar.getActivity();
    }

    public final int g() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033 */
    /* JADX WARN: Code duplicated, block: B:15:? */
    /* JADX WARN: Multi-variable type inference failed */
    public final void startActivityForResult(Intent intent, int i) {
        String str;
        wh.p.g(intent, "intent");
        Activity activityE = e();
        if (activityE instanceof ActivityResultRegistryOwner) {
            DialogPresenter dialogPresenter = DialogPresenter.a;
            ActivityResultRegistry activityResultRegistry = ((ActivityResultRegistryOwner) activityE).getActivityResultRegistry();
            wh.p.f(activityResultRegistry, "activity as ActivityResultRegistryOwner).activityResultRegistry");
            DialogPresenter.e(activityResultRegistry, this.e, intent, i);
        } else {
            if (activityE == 0) {
                u uVar = this.b;
                if (uVar != null) {
                    safedk_u_startActivityForResult_5aab9be8fcf10930fe594d39dddaabfb(uVar, intent, i);
                } else {
                    str = "Failed to find Activity or Fragment to startActivityForResult ";
                }
                if (str != null) {
                    a0.a aVar = a0.e;
                    LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                    String name = getClass().getName();
                    wh.p.f(name, "this.javaClass.name");
                    aVar.a(loggingBehavior, 6, name, str);
                }
            }
            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activityE, intent, i);
        }
        str = null;
        if (str != null) {
            a0.a aVar2 = a0.e;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.DEVELOPER_ERRORS;
            String name2 = getClass().getName();
            wh.p.f(name2, "this.javaClass.name");
            aVar2.a(loggingBehavior2, 6, name2, str);
        }
    }

    public static final /* synthetic */ com.facebook.internal.a a(g gVar, Object obj, Object obj2) {
        gVar.c(obj, obj2);
        return null;
    }
}
