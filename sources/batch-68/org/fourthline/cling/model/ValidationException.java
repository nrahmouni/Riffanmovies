package org.fourthline.cling.model;

import il.k;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class ValidationException extends Exception {
    public List<k> errors;

    public ValidationException(String str) {
        super(str);
    }

    public ValidationException(String str, Throwable th) {
        super(str, th);
    }

    public List<k> getErrors() {
        return this.errors;
    }

    public ValidationException(String str, List<k> list) {
        super(str);
        this.errors = list;
    }
}
