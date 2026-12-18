package com.facebook.login;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class m implements ActivityResultCallback {
    public final /* synthetic */ vh.l a;

    public /* synthetic */ m(vh.l lVar) {
        this.a = lVar;
    }

    public final void onActivityResult(Object obj) {
        LoginFragment.d(this.a, (ActivityResult) obj);
    }
}
