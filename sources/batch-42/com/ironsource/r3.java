package com.ironsource;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r3 {

    public static final class a implements OutcomeReceiver {
        public final /* synthetic */ mh.c<ih.s> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(mh.c<? super ih.s> cVar) {
            this.a = cVar;
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onError(Exception exc) {
            wh.p.g(exc, "error");
            mh.c<ih.s> cVar = this.a;
            Result.a aVar = Result.Companion;
            cVar.resumeWith(Result.constructor-impl(kotlin.c.a(exc)));
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            mh.c<ih.s> cVar = this.a;
            Result.a aVar = Result.Companion;
            cVar.resumeWith(Result.constructor-impl(ih.s.a));
        }
    }

    @RequiresApi(31)
    public static final OutcomeReceiver a(mh.c<? super ih.s> cVar) {
        wh.p.g(cVar, "<this>");
        return new a(cVar);
    }
}
