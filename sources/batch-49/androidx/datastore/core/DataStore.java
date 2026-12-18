package androidx.datastore.core;

import ki.b;
import mh.c;
import vh.p;

/* JADX INFO: compiled from: DataStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface DataStore<T> {
    b<T> getData();

    Object updateData(p<? super T, ? super c<? super T>, ? extends Object> pVar, c<? super T> cVar);
}
