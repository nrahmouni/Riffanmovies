package org.fourthline.cling.registry;

import il.k;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class RegistrationException extends RuntimeException {
    public List<k> errors;

    public RegistrationException(String str) {
        super(str);
    }

    public RegistrationException(String str, Throwable th) {
        super(str, th);
    }

    public List<k> getErrors() {
        return this.errors;
    }

    public RegistrationException(String str, List<k> list) {
        super(str);
        this.errors = list;
    }
}
