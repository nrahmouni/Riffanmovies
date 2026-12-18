package androidx.datastore;

import android.content.Context;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import hi.i0;
import hi.i2;
import hi.j0;
import hi.u0;
import java.util.List;
import jh.s;
import vh.l;
import wh.p;
import zh.c;

/* JADX INFO: compiled from: DataStoreDelegate.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DataStoreDelegateKt {
    public static final <T> c<Context, DataStore<T>> dataStore(String str, Serializer<T> serializer, ReplaceFileCorruptionHandler<T> replaceFileCorruptionHandler, l<? super Context, ? extends List<? extends DataMigration<T>>> lVar, i0 i0Var) {
        p.g(str, "fileName");
        p.g(serializer, "serializer");
        p.g(lVar, "produceMigrations");
        p.g(i0Var, "scope");
        return new DataStoreSingletonDelegate(str, serializer, replaceFileCorruptionHandler, lVar, i0Var);
    }

    public static /* synthetic */ c dataStore$default(String str, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, l lVar, i0 i0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 8) != 0) {
            lVar = new l() { // from class: androidx.datastore.DataStoreDelegateKt.dataStore.1
                public final List invoke(Context context) {
                    p.g(context, "it");
                    return s.h();
                }
            };
        }
        if ((i & 16) != 0) {
            i0Var = j0.a(u0.b().plus(i2.b(null, 1, null)));
        }
        return dataStore(str, serializer, replaceFileCorruptionHandler, lVar, i0Var);
    }
}
