package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContract;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DialogPresenter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DialogPresenter {
    public static final DialogPresenter a = new DialogPresenter();

    public static final void b(a aVar) {
        wh.p.g(aVar, "appCall");
        d(aVar, new FacebookException("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    public static final void c(a aVar, FacebookException facebookException) {
        wh.p.g(aVar, "appCall");
        if (facebookException == null) {
            return;
        }
        k0 k0Var = k0.a;
        k0.e(o1.t.l());
        Intent intent = new Intent();
        intent.setClass(o1.t.l(), FacebookActivity.class);
        intent.setAction(FacebookActivity.PASS_THROUGH_CANCEL_ACTION);
        d0 d0Var = d0.a;
        throw null;
    }

    public static final void d(a aVar, FacebookException facebookException) {
        wh.p.g(aVar, "appCall");
        c(aVar, facebookException);
    }

    public static final void e(ActivityResultRegistry activityResultRegistry, o1.h hVar, Intent intent, int i) {
        wh.p.g(activityResultRegistry, "registry");
        wh.p.g(intent, "intent");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ActivityResultLauncher activityResultLauncherRegister = activityResultRegistry.register(wh.p.p("facebook-dialog-request-", Integer.valueOf(i)), new ActivityResultContract<Intent, Pair<Integer, Intent>>() { // from class: com.facebook.internal.DialogPresenter$startActivityForResultWithAndroidX$1
            public Intent createIntent(Context context, Intent intent2) {
                wh.p.g(context, "context");
                wh.p.g(intent2, "input");
                return intent2;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public Pair<Integer, Intent> parseResult(int i2, Intent intent2) {
                Pair<Integer, Intent> pairCreate = Pair.create(Integer.valueOf(i2), intent2);
                wh.p.f(pairCreate, "create(resultCode, intent)");
                return pairCreate;
            }
        }, new f(hVar, i, objectRef));
        objectRef.element = activityResultLauncherRegister;
        if (activityResultLauncherRegister == null) {
            return;
        }
        activityResultLauncherRegister.launch(intent);
    }

    public static final void f(o1.h hVar, int i, Ref.ObjectRef objectRef, Pair pair) {
        wh.p.g(objectRef, "$launcher");
        if (hVar == null) {
            hVar = new CallbackManagerImpl();
        }
        Object obj = pair.first;
        wh.p.f(obj, "result.first");
        hVar.onActivityResult(i, ((Number) obj).intValue(), (Intent) pair.second);
        ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) objectRef.element;
        if (activityResultLauncher == null) {
            return;
        }
        synchronized (activityResultLauncher) {
            activityResultLauncher.unregister();
            objectRef.element = null;
            ih.s sVar = ih.s.a;
        }
    }
}
