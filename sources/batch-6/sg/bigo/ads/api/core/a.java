package sg.bigo.ads.api.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    private WeakReference<Activity> a;
    private final List<WeakReference<InterfaceC0005a>> b;

    /* JADX INFO: renamed from: sg.bigo.ads.api.core.a$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ InterfaceC0005a a;

        public AnonymousClass1(InterfaceC0005a interfaceC0005a) {
            this.a = interfaceC0005a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            Iterator it = a.this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                InterfaceC0005a interfaceC0005a = (InterfaceC0005a) ((WeakReference) it.next()).get();
                if (interfaceC0005a != null && interfaceC0005a == this.a) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return;
            }
            a.this.b.add(new WeakReference(this.a));
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.api.core.a$a, reason: collision with other inner class name */
    public interface InterfaceC0005a {
        void a();

        void b();
    }

    public static class b {
        private static final a a = new a((byte) 0);
    }

    private a() {
        this.b = new ArrayList();
    }

    public /* synthetic */ a(byte b2) {
        this();
    }

    public static a a() {
        return b.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator<WeakReference<InterfaceC0005a>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Iterator<WeakReference<InterfaceC0005a>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator<WeakReference<InterfaceC0005a>> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC0005a interfaceC0005a = it.next().get();
            if (interfaceC0005a != null) {
                interfaceC0005a.b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.a = new WeakReference<>(activity);
        Iterator<WeakReference<InterfaceC0005a>> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC0005a interfaceC0005a = it.next().get();
            if (interfaceC0005a != null) {
                interfaceC0005a.a();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
