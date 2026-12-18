package io.bidmachine.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.models.RequestParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class RequestParams<SelfType extends RequestParams<SelfType>> {
    public abstract void merge(@NonNull SelfType selftype);

    public static <T extends RequestParams<T>> T resolveParams(@Nullable T t, @Nullable T t2) {
        if (t == null) {
            return t2;
        }
        if (t2 != null) {
            t.merge(t2);
        }
        return t;
    }
}
