package aj;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.yk.e.util.AdLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AdLifecycleManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    public static volatile c b;
    public final List<f> a = Collections.synchronizedList(new ArrayList());

    public static c a() {
        if (b == null) {
            synchronized (c.class) {
                if (b == null) {
                    b = new c();
                }
            }
        }
        return b;
    }

    public final void b(Context context) {
        try {
            if (context instanceof Activity) {
                new WeakReference((Activity) context);
            }
            c cVarA = a();
            c0.b bVar = c0.e().i;
            cVarA.getClass();
            try {
                cVarA.a.add(bVar);
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
            }
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            Iterator<f> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        try {
            Iterator<f> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator<f> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        new WeakReference(activity);
        try {
            Iterator<f> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().onActivityResumed(activity);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        try {
            Iterator<f> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            Iterator<f> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            Iterator<f> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
