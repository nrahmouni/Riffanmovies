package com.ironsource;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class t3 implements l4 {

    public static final class a implements LifecycleEventObserver {
        private final qk a;

        /* JADX INFO: renamed from: com.ironsource.t3$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0009a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        public a(qk qkVar) {
            wh.p.g(qkVar, "listener");
            this.a = qkVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(Lifecycle.Event event, a aVar) {
            wh.p.g(event, "$event");
            wh.p.g(aVar, "this$0");
            int i = C0009a.a[event.ordinal()];
            if (i == 1) {
                aVar.a.c();
                return;
            }
            if (i == 2) {
                aVar.a.a();
            } else if (i == 3) {
                aVar.a.d();
            } else {
                if (i != 4) {
                    return;
                }
                aVar.a.b();
            }
        }

        public boolean equals(Object obj) {
            qk qkVar = this.a;
            a aVar = obj instanceof a ? (a) obj : null;
            return wh.p.b(qkVar, aVar != null ? aVar.a : null);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            wh.p.g(lifecycleOwner, "source");
            wh.p.g(event, "event");
            IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, new p10(event, this), 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(qk qkVar) {
        wh.p.g(qkVar, "$observer");
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(new a(qkVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(qk qkVar) {
        wh.p.g(qkVar, "$observer");
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(new a(qkVar));
    }

    @Override // com.ironsource.l4
    public void a(qk qkVar) {
        wh.p.g(qkVar, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new n10(qkVar), 0L, 2, null);
    }

    @Override // com.ironsource.l4
    public void b(qk qkVar) {
        wh.p.g(qkVar, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new o10(qkVar), 0L, 2, null);
    }
}
