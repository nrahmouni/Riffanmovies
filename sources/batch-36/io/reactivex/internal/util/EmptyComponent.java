package io.reactivex.internal.util;

import bh.a;
import fg.b;
import fg.f;
import fg.h;
import fg.r;
import fg.u;
import mm.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum EmptyComponent implements f<Object>, r<Object>, h<Object>, u<Object>, b, c, jg.b {
    INSTANCE;

    public void cancel() {
    }

    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    public void onComplete() {
    }

    public void onNext(Object obj) {
    }

    public void onSubscribe(jg.b bVar) {
        bVar.dispose();
    }

    public void onSuccess(Object obj) {
    }

    public void request(long j2) {
    }

    public static <T> r<T> asObserver() {
        return INSTANCE;
    }

    public static <T> mm.b<T> asSubscriber() {
        return INSTANCE;
    }

    public void onSubscribe(c cVar) {
        cVar.cancel();
    }

    public void onError(Throwable th) {
        a.s(th);
    }
}
