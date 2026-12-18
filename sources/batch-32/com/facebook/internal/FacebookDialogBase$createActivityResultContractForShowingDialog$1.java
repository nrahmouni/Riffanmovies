package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import com.facebook.FacebookException;

/* JADX INFO: compiled from: FacebookDialogBase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class FacebookDialogBase$createActivityResultContractForShowingDialog$1 extends ActivityResultContract<Object, o1.h.a> {
    public final /* synthetic */ g<Object, Object> a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ o1.h c;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public o1.h.a parseResult(int i, Intent intent) {
        o1.h hVar = this.c;
        if (hVar != null) {
            hVar.onActivityResult(this.a.g(), i, intent);
        }
        return new o1.h.a(this.a.g(), i, intent);
    }

    public Intent createIntent(Context context, Object obj) {
        wh.p.g(context, "context");
        g.a(this.a, obj, this.b);
        throw new FacebookException("Content " + obj + " is not supported");
    }
}
