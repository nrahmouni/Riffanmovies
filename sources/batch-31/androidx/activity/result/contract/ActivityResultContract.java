package androidx.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import wh.p;

/* JADX INFO: compiled from: ActivityResultContract.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class ActivityResultContract<I, O> {

    /* JADX INFO: compiled from: ActivityResultContract.kt */
    public static final class SynchronousResult<T> {
        private final T value;

        public final T getValue() {
            return this.value;
        }

        public SynchronousResult(T t) {
            this.value = t;
        }
    }

    public abstract Intent createIntent(Context context, I i);

    public SynchronousResult<O> getSynchronousResult(Context context, I i) {
        p.g(context, "context");
        return null;
    }

    public abstract O parseResult(int i, Intent intent);
}
