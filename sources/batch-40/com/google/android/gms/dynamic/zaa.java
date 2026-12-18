package com.google.android.gms.dynamic;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zaa implements OnDelegateCreatedListener {
    public final /* synthetic */ DeferredLifecycleHelper zaa;

    public zaa(DeferredLifecycleHelper deferredLifecycleHelper) {
        this.zaa = deferredLifecycleHelper;
    }

    public final void onDelegateCreated(LifecycleDelegate lifecycleDelegate) {
        DeferredLifecycleHelper.zac(this.zaa, lifecycleDelegate);
        Iterator it = DeferredLifecycleHelper.zab(this.zaa).iterator();
        while (it.hasNext()) {
            ((zah) it.next()).zab(DeferredLifecycleHelper.zaa(this.zaa));
        }
        DeferredLifecycleHelper.zab(this.zaa).clear();
        DeferredLifecycleHelper.zad(this.zaa, null);
    }
}
