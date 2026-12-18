package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface rg<T> {

    public static class a<ListenerType> implements rg<ListenerType> {
        private ListenerType a;

        /* JADX INFO: renamed from: com.ironsource.rg$a$a, reason: collision with other inner class name */
        public static final class C0006a extends lr {
            public final /* synthetic */ Runnable a;

            public C0006a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // com.ironsource.lr
            public void a() {
                this.a.run();
            }
        }

        public static /* synthetic */ void a(a aVar, Runnable runnable, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeOnUIThreadIfConditionMet");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            aVar.a(runnable, z);
        }

        public final ListenerType a() {
            return this.a;
        }

        @Override // com.ironsource.rg
        public void a(ListenerType listenertype) {
            this.a = listenertype;
        }

        public final void a(Runnable runnable, boolean z) {
            wh.p.g(runnable, "runnable");
            if (z) {
                IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C0006a(runnable), 0L, 2, null);
            }
        }

        public final void a(String str, String str2) {
            wh.p.g(str, "instanceId");
            wh.p.g(str2, "message");
            IronLog.CALLBACK.info(str2 + " instanceId=" + str);
        }

        public final void b(ListenerType listenertype) {
            this.a = listenertype;
        }
    }

    void a(T t);
}
