package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import gi.b;
import hi.h;
import hi.i0;
import hi.o0;
import hi.z1;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: CleanUpWhenOpportunityExpires.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@d(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1", f = "CleanUpWhenOpportunityExpires.kt", l = {33, 34, 39}, m = "invokeSuspend")
public final class CleanUpWhenOpportunityExpires$invoke$job$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ AdObject $adObject;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1(AdObject adObject, c<? super CleanUpWhenOpportunityExpires$invoke$job$1> cVar) {
        super(2, cVar);
        this.$adObject = adObject;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1(this.$adObject, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CleanUpWhenOpportunityExpires.kt */
    @d(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1", f = "CleanUpWhenOpportunityExpires.kt", l = {41}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ AdObject $adObject;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$adObject = adObject;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$adObject, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                this.$adObject.getState().setValue(AdObjectState.EXPIRED);
                AdPlayer adPlayer = this.$adObject.getAdPlayer();
                this.label = 1;
                if (adPlayer.destroy(this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059 */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 */
    /* JADX WARN: Code duplicated, block: B:27:0x006c */
    /* JADX WARN: Code duplicated, block: B:29:0x007e */
    public final Object invokeSuspend(Object obj) {
        b bVar;
        long jK;
        z1 z1Var;
        AnonymousClass1 anonymousClass1;
        Object objF = nh.a.f();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    if (this.$adObject.getState().getValue() == AdObjectState.SHOWING) {
                        z = false;
                    }
                    if (z) {
                        z1Var = z1.a;
                        anonymousClass1 = new AnonymousClass1(this.$adObject, null);
                        this.label = 3;
                        if (h.g(z1Var, anonymousClass1, this) == objF) {
                            return objF;
                        }
                    }
                }
            } else {
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        bVar = (b) this.$adObject.getTtl().getValue();
        if (bVar == null) {
            ki.b bVarQ = ki.d.q(this.$adObject.getTtl());
            this.label = 1;
            obj = ki.d.r(bVarQ, this);
            if (obj == objF) {
                return objF;
            }
        }
        jK = bVar.K();
        this.label = 2;
        if (o0.b(jK, this) == objF) {
            return objF;
        }
        if (this.$adObject.getState().getValue() == AdObjectState.SHOWING) {
            z = false;
        }
        if (z) {
            z1Var = z1.a;
            anonymousClass1 = new AnonymousClass1(this.$adObject, null);
            this.label = 3;
            if (h.g(z1Var, anonymousClass1, this) == objF) {
                return objF;
            }
        }
        return s.a;
        bVar = (b) obj;
        jK = bVar.K();
        this.label = 2;
        if (o0.b(jK, this) == objF) {
            return objF;
        }
        if (this.$adObject.getState().getValue() == AdObjectState.SHOWING) {
            z = false;
        }
        if (z) {
            z1Var = z1.a;
            anonymousClass1 = new AnonymousClass1(this.$adObject, null);
            this.label = 3;
            if (h.g(z1Var, anonymousClass1, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
