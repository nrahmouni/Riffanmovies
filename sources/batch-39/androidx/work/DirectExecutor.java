package androidx.work;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import wh.p;

/* JADX INFO: compiled from: DirectExecutor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public enum DirectExecutor implements Executor {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        p.g(runnable, "command");
        runnable.run();
    }
}
