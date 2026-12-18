package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ActivityResultCaller.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ActivityResultCallerKt {
    public static final <I, O> ActivityResultLauncher<s> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> activityResultContract, I i, ActivityResultRegistry activityResultRegistry, l<? super O, s> lVar) {
        p.g(activityResultCaller, "<this>");
        p.g(activityResultContract, "contract");
        p.g(activityResultRegistry, "registry");
        p.g(lVar, "callback");
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = activityResultCaller.registerForActivityResult(activityResultContract, activityResultRegistry, new b(lVar));
        p.f(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…egistry) { callback(it) }");
        return new ActivityResultCallerLauncher(activityResultLauncherRegisterForActivityResult, activityResultContract, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForActivityResult$lambda$0(l lVar, Object obj) {
        p.g(lVar, "$callback");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForActivityResult$lambda$1(l lVar, Object obj) {
        p.g(lVar, "$callback");
        lVar.invoke(obj);
    }

    public static final <I, O> ActivityResultLauncher<s> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> activityResultContract, I i, l<? super O, s> lVar) {
        p.g(activityResultCaller, "<this>");
        p.g(activityResultContract, "contract");
        p.g(lVar, "callback");
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = activityResultCaller.registerForActivityResult(activityResultContract, new a(lVar));
        p.f(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…ontract) { callback(it) }");
        return new ActivityResultCallerLauncher(activityResultLauncherRegisterForActivityResult, activityResultContract, i);
    }
}
