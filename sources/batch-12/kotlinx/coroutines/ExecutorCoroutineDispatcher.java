package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;
import vh.l;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ExecutorCoroutineDispatcher extends CoroutineDispatcher implements Closeable {
    public static final Key a = new Key(null);

    /* JADX INFO: compiled from: Executors.kt */
    public static final class Key extends kotlin.coroutines.b<CoroutineDispatcher, ExecutorCoroutineDispatcher> {
        public Key() {
            super(CoroutineDispatcher.Key, new l<kotlin.coroutines.d.b, ExecutorCoroutineDispatcher>() { // from class: kotlinx.coroutines.ExecutorCoroutineDispatcher.Key.1
                public final ExecutorCoroutineDispatcher invoke(kotlin.coroutines.d.b bVar) {
                    if (bVar instanceof ExecutorCoroutineDispatcher) {
                        return (ExecutorCoroutineDispatcher) bVar;
                    }
                    return null;
                }
            });
        }

        public /* synthetic */ Key(wh.i iVar) {
            this();
        }
    }

    public abstract Executor r();
}
