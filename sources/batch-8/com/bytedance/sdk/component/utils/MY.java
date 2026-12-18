package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MY {
    private static IlO IlO;

    public interface IlO {
        ExecutorService getAsyncStartActivityThreadPool();

        boolean isEnableAsyncStartActivity();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.MY$MY, reason: collision with other inner class name */
    public interface InterfaceC0004MY {
        void IlO();

        void IlO(Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean EO(Context context, Intent intent, InterfaceC0004MY interfaceC0004MY) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                if (interfaceC0004MY == null) {
                    return true;
                }
                interfaceC0004MY.IlO();
                return true;
            } catch (Throwable th) {
                if (interfaceC0004MY != null) {
                    interfaceC0004MY.IlO(th);
                }
            }
        }
        return false;
    }

    public static void IlO(IlO ilO) {
        IlO = ilO;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bytedance.sdk");
        p0.startActivity(p1);
    }

    public static boolean IlO(Context context, Intent intent, InterfaceC0004MY interfaceC0004MY) {
        return IlO(context, intent, interfaceC0004MY, false);
    }

    public static boolean IlO(final Context context, final Intent intent, final InterfaceC0004MY interfaceC0004MY, boolean z) {
        IlO ilO;
        ExecutorService asyncStartActivityThreadPool;
        if (z && (ilO = IlO) != null && ilO.isEnableAsyncStartActivity() && (asyncStartActivityThreadPool = IlO.getAsyncStartActivityThreadPool()) != null) {
            asyncStartActivityThreadPool.execute(new com.bytedance.sdk.component.lEW.lEW("startAct") { // from class: com.bytedance.sdk.component.utils.MY.1
                @Override // java.lang.Runnable
                public void run() {
                    MY.EO(context, intent, interfaceC0004MY);
                }
            });
            return true;
        }
        return EO(context, intent, interfaceC0004MY);
    }

    public static Activity IlO(View view) {
        View viewFindViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (viewFindViewById = rootView.findViewById(R.id.content)) == null || (context = viewFindViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }
}
