package bk;

import android.os.Looper;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class e {
    public static void a() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
        } else {
            throw new IllegalStateException("You must only modify the ObservableList on the main thread.");
        }
    }

    @Nullable
    @MainThread
    public static LifecycleOwner b(View view) {
        LifecycleOwner lifecycleOwner;
        ViewDataBinding viewDataBindingFindBinding = DataBindingUtil.findBinding(view);
        if (viewDataBindingFindBinding != null) {
            lifecycleOwner = viewDataBindingFindBinding.getLifecycleOwner();
        } else {
            lifecycleOwner = null;
        }
        Object context = view.getContext();
        if (lifecycleOwner == null && (context instanceof LifecycleOwner)) {
            return (LifecycleOwner) context;
        }
        return lifecycleOwner;
    }

    public static void c(ViewDataBinding viewDataBinding, int i, @LayoutRes int i2) {
        String resourceName = viewDataBinding.getRoot().getContext().getResources().getResourceName(i2);
        throw new IllegalStateException("Could not bind variable '" + DataBindingUtil.convertBrIdToString(i) + "' in layout '" + resourceName + "'");
    }
}
