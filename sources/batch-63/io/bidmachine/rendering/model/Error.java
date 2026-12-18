package io.bidmachine.rendering.model;

import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Error {
    public static final Companion Companion = new Companion(null);
    private final String a;

    public Error(String str) {
        p.g(str, "message");
        this.a = str;
    }

    public static final Error create(Throwable th) {
        return Companion.create(th);
    }

    public final String getMessage() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final Error create(Throwable th) {
            p.g(th, "throwable");
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new Error(message);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
