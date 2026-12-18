package com.fyber.inneractive.sdk.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0030x extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f242a;

    public C0030x(A a2) {
        this.f242a = a2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        A a2 = this.f242a;
        a2.getClass();
        IAlog.a("%sonReceive. action = %s", new Object[]{IAlog.a(a2), intent.getAction()});
        A.a(this.f242a, context, intent);
    }
}
