package com.facebook.internal;

import android.util.Pair;
import androidx.activity.result.ActivityResultCallback;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f implements ActivityResultCallback {
    public final /* synthetic */ o1.h a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Ref.ObjectRef c;

    public /* synthetic */ f(o1.h hVar, int i, Ref.ObjectRef objectRef) {
        this.a = hVar;
        this.b = i;
        this.c = objectRef;
    }

    public final void onActivityResult(Object obj) {
        DialogPresenter.a(this.a, this.b, this.c, (Pair) obj);
    }
}
