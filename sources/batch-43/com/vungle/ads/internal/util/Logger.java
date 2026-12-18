package com.vungle.ads.internal.util;

import android.util.Log;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Logger {
    public static final Companion Companion = new Companion(null);
    private static boolean enabled;

    /* JADX INFO: compiled from: Logger.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final int e(String str, String str2) {
            p.g(str, "tag");
            p.g(str2, "message");
            if (Logger.enabled) {
                return Log.e(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        public final int i(String str, String str2) {
            p.g(str, "tag");
            p.g(str2, "message");
            if (Logger.enabled) {
                return Log.i(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        public final int w(String str, String str2) {
            p.g(str, "tag");
            p.g(str2, "message");
            if (Logger.enabled) {
                return Log.w(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        public final int d(String str, String str2) {
            p.g(str, "tag");
            p.g(str2, "message");
            if (Logger.enabled) {
                return Log.d(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        public final String eraseSensitiveData(String str) {
            p.g(str, "<this>");
            Pattern patternCompile = Pattern.compile("[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}");
            p.f(patternCompile, "compile(\"[\\\\d]{1,3}\\\\.[\\…[\\\\d]{1,3}\\\\.[\\\\d]{1,3}\")");
            return new Regex(patternCompile).replace(str, "xxx.xxx.xxx.xxx");
        }

        public final int e(String str, String str2, Throwable th) {
            p.g(str, "tag");
            p.g(str2, "message");
            p.g(th, "throwable");
            if (!Logger.enabled) {
                return -1;
            }
            return Log.e(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
        }

        public final void enable(boolean z) {
            Logger.enabled = z;
        }

        public final int i(String str, String str2, Throwable th) {
            p.g(str, "tag");
            p.g(str2, "message");
            p.g(th, "throwable");
            if (!Logger.enabled) {
                return -1;
            }
            return Log.i(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
        }

        public final int w(String str, String str2, Throwable th) {
            p.g(str, "tag");
            p.g(str2, "message");
            p.g(th, "throwable");
            if (!Logger.enabled) {
                return -1;
            }
            return Log.w(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
        }
    }

    public static final int d(String str, String str2) {
        return Companion.d(str, str2);
    }

    public static final int e(String str, String str2) {
        return Companion.e(str, str2);
    }

    public static final int e(String str, String str2, Throwable th) {
        return Companion.e(str, str2, th);
    }

    public static final int i(String str, String str2) {
        return Companion.i(str, str2);
    }

    public static final int i(String str, String str2, Throwable th) {
        return Companion.i(str, str2, th);
    }

    public static final int w(String str, String str2) {
        return Companion.w(str, str2);
    }

    public static final int w(String str, String str2, Throwable th) {
        return Companion.w(str, str2, th);
    }
}
