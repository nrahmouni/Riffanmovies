package kotlin.jvm.internal;

import di.c;
import di.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i, f fVar, String str, String str2) {
        super(i, CallableReference.NO_RECEIVER, ((wh.f) fVar).a(), str, str2, !(fVar instanceof c) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i, Class cls, String str, String str2, int i3) {
        super(i, CallableReference.NO_RECEIVER, cls, str, str2, i3);
    }

    public FunctionReferenceImpl(int i, Object obj, Class cls, String str, String str2, int i3) {
        super(i, obj, cls, str, str2, i3);
    }
}
