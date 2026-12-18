package com.facebook.appevents.cloudbridge;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ List b;

    public /* synthetic */ a(Integer num, List list) {
        this.a = num;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppEventsConversionsAPITransformerWebRequests.transformGraphRequestAndSendToCAPIGEndPoint.1.1.a(this.a, this.b);
    }
}
