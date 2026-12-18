package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@KeepForSdk
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
    private T zac;

    public SingleRefDataBufferIterator(@NonNull DataBuffer<T> dataBuffer) {
        super(dataBuffer);
    }

    @Override // java.util.Iterator
    @NonNull
    public final T next() {
        if (hasNext()) {
            int i = ((DataBufferIterator) this).zab + 1;
            ((DataBufferIterator) this).zab = i;
            if (i == 0) {
                T t = (T) Preconditions.checkNotNull(((DataBufferIterator) this).zaa.get(0));
                this.zac = t;
                if (!(t instanceof DataBufferRef)) {
                    String strValueOf = String.valueOf(t.getClass());
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 44);
                    sb.append("DataBuffer reference of type ");
                    sb.append(strValueOf);
                    sb.append(" is not movable");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                ((DataBufferRef) Preconditions.checkNotNull(this.zac)).zaa(((DataBufferIterator) this).zab);
            }
            return this.zac;
        }
        int i2 = ((DataBufferIterator) this).zab;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Cannot advance the iterator beyond ");
        sb2.append(i2);
        throw new NoSuchElementException(sb2.toString());
    }
}
