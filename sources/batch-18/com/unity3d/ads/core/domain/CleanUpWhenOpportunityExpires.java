package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import hi.g0;
import hi.h;
import hi.i0;
import hi.i2;
import hi.j0;
import hi.m1;
import hi.p1;
import ih.s;
import kotlinx.coroutines.CoroutineDispatcher;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: CleanUpWhenOpportunityExpires.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class CleanUpWhenOpportunityExpires {
    private final g0 coroutineExceptionHandler;
    private final i0 coroutineScope;

    public CleanUpWhenOpportunityExpires(CoroutineDispatcher coroutineDispatcher) {
        p.g(coroutineDispatcher, "defaultDispatcher");
        CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 = new CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(g0.W7);
        this.coroutineExceptionHandler = cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineScope = j0.a(i2.b(null, 1, null).plus(coroutineDispatcher).plus(cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1));
    }

    public final void invoke(AdObject adObject) {
        p.g(adObject, "adObject");
        if (adObject.getAdPlayer() == null) {
            throw new IllegalArgumentException("AdObject does not have an adPlayer.".toString());
        }
        final m1 m1VarD = h.d(this.coroutineScope, null, null, new CleanUpWhenOpportunityExpires$invoke$job$1(adObject, null), 3, null);
        p1.i(adObject.getAdPlayer().getScope().getCoroutineContext()).s(new l<Throwable, s>() { // from class: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires.invoke.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th) {
                m1.a.a(m1VarD, null, 1, null);
            }
        });
    }
}
