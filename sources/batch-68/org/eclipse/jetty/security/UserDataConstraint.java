package org.eclipse.jetty.security;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public enum UserDataConstraint {
    None,
    Integral,
    Confidential;

    public static UserDataConstraint get(int i) {
        if (i >= -1 && i <= 2) {
            return i == -1 ? None : values()[i];
        }
        throw new IllegalArgumentException("Expected -1, 0, 1, or 2, not: " + i);
    }

    public UserDataConstraint combine(UserDataConstraint userDataConstraint) {
        if (compareTo(userDataConstraint) < 0) {
            return this;
        }
        return userDataConstraint;
    }
}
