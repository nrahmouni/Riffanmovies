package com.trello.rxlifecycle2;

import java.util.concurrent.CancellationException;
import kg.a;
import lg.o;
import lg.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class Functions {
    public static final o<Throwable, Boolean> RESUME_FUNCTION = new o<Throwable, Boolean>() { // from class: com.trello.rxlifecycle2.Functions.1
        public Boolean apply(Throwable th) throws Exception {
            if (th instanceof OutsideLifecycleException) {
                return Boolean.TRUE;
            }
            a.a(th);
            return Boolean.FALSE;
        }
    };
    public static final q<Boolean> SHOULD_COMPLETE = new q<Boolean>() { // from class: com.trello.rxlifecycle2.Functions.2
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    };
    public static final o<Object, fg.a> CANCEL_COMPLETABLE = new o<Object, fg.a>() { // from class: com.trello.rxlifecycle2.Functions.3
        /* JADX INFO: renamed from: apply, reason: from bridge method before code generation */
        public fg.a m0apply(Object obj) throws Exception {
            return fg.a.e(new CancellationException());
        }
    };

    private Functions() {
        throw new AssertionError("No instances!");
    }
}
