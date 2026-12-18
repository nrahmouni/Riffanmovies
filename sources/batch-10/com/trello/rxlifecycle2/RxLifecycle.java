package com.trello.rxlifecycle2;

import com.trello.rxlifecycle2.internal.Preconditions;
import fg.k;
import lg.c;
import lg.o;
import lg.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RxLifecycle {
    public static <T, R> LifecycleTransformer<T> bind(k<R> kVar) {
        return new LifecycleTransformer<>(kVar);
    }

    public static <T, R> LifecycleTransformer<T> bind(k<R> kVar, o<R, R> oVar) {
        Preconditions.checkNotNull(kVar, "lifecycle == null");
        Preconditions.checkNotNull(oVar, "correspondingEvents == null");
        return bind(takeUntilCorrespondingEvent(kVar.share(), oVar));
    }

    public static <T, R> LifecycleTransformer<T> bindUntilEvent(k<R> kVar, R r) {
        Preconditions.checkNotNull(kVar, "lifecycle == null");
        Preconditions.checkNotNull(r, "event == null");
        return bind(takeUntilEvent(kVar, r));
    }

    private static <R> k<Boolean> takeUntilCorrespondingEvent(k<R> kVar, o<R, R> oVar) {
        return k.combineLatest(kVar.take(1L).map(oVar), kVar.skip(1L), new c<R, R, Boolean>() { // from class: com.trello.rxlifecycle2.RxLifecycle.2
            /* JADX INFO: renamed from: apply, reason: from bridge method before code generation */
            public Boolean m332apply(R r, R r2) throws Exception {
                return Boolean.valueOf(r2.equals(r));
            }
        }).onErrorReturn(Functions.RESUME_FUNCTION).filter(Functions.SHOULD_COMPLETE);
    }

    private static <R> k<R> takeUntilEvent(k<R> kVar, final R r) {
        return kVar.filter(new q<R>() { // from class: com.trello.rxlifecycle2.RxLifecycle.1
            public boolean test(R r2) throws Exception {
                return r2.equals(r);
            }
        });
    }

    private RxLifecycle() {
        throw new AssertionError("No instances");
    }
}
