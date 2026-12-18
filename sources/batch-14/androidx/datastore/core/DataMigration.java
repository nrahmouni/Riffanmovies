package androidx.datastore.core;

import ih.s;
import mh.c;

/* JADX INFO: compiled from: DataMigration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface DataMigration<T> {
    Object cleanUp(c<? super s> cVar);

    Object migrate(T t, c<? super T> cVar);

    Object shouldMigrate(T t, c<? super Boolean> cVar);
}
