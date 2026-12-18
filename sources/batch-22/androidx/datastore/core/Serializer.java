package androidx.datastore.core;

import ih.s;
import java.io.InputStream;
import java.io.OutputStream;
import mh.c;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface Serializer<T> {
    T getDefaultValue();

    Object readFrom(InputStream inputStream, c<? super T> cVar);

    Object writeTo(T t, OutputStream outputStream, c<? super s> cVar);
}
