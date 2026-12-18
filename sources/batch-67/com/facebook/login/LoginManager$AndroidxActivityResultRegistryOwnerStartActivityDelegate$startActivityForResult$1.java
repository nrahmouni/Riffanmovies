package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import androidx.activity.result.contract.ActivityResultContract;

/* JADX INFO: compiled from: LoginManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class LoginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$1 extends ActivityResultContract<Intent, Pair<Integer, Intent>> {
    public Intent createIntent(Context context, Intent intent) {
        wh.p.g(context, "context");
        wh.p.g(intent, "input");
        return intent;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Pair<Integer, Intent> parseResult(int i, Intent intent) {
        Pair<Integer, Intent> pairCreate = Pair.create(Integer.valueOf(i), intent);
        wh.p.f(pairCreate, "create(resultCode, intent)");
        return pairCreate;
    }
}
