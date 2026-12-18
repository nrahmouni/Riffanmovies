package com.unity3d.services.core.domain;

import com.unity3d.services.core.domain.task.InitializationException;
import kotlin.Result;
import wh.p;

/* JADX INFO: compiled from: ResultExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ResultExtensionsKt {
    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrNull(Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        p.m(3, "E");
        if (th instanceof Exception) {
            return (E) th;
        }
        return null;
    }

    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrThrow(Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        p.m(3, "E");
        if (th instanceof Exception) {
            return (E) th;
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }

    public static final InitializationException getInitializationExceptionOrNull(Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th instanceof InitializationException) {
            return (InitializationException) th;
        }
        return null;
    }

    public static final InitializationException getInitializationExceptionOrThrow(Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th instanceof InitializationException) {
            return (InitializationException) th;
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }
}
