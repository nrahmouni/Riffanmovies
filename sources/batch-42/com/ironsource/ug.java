package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ug extends Throwable {
    private final IronSourceError a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(IronSourceError ironSourceError) {
        super(ironSourceError.getErrorMessage());
        wh.p.g(ironSourceError, "error");
        this.a = ironSourceError;
    }

    public final IronSourceError a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wh.p.b(ug.class, obj.getClass())) {
            return false;
        }
        ug ugVar = (ug) obj;
        if (this.a.getErrorCode() != ugVar.a.getErrorCode()) {
            return false;
        }
        return wh.p.b(this.a.getErrorMessage(), ugVar.a.getErrorMessage());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a.getErrorCode()), this.a.getErrorMessage());
    }
}
