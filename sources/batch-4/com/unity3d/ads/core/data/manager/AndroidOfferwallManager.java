package com.unity3d.ads.core.data.manager;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.f;
import com.unity3d.ads.core.data.model.exception.LoadException;
import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.core.log.DeviceLog;
import ih.s;
import jh.n;
import ki.l;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: AndroidOfferwallManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AndroidOfferwallManager implements OfferwallManager {
    private final OfferwallAdapterBridge offerwallBridge;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOfferwallManager$loadAd$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidOfferwallManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidOfferwallManager", f = "AndroidOfferwallManager.kt", l = {28}, m = f.H)
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOfferwallManager.this.loadAd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOfferwallManager$loadAd$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidOfferwallManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidOfferwallManager$loadAd$2", f = "AndroidOfferwallManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<ki.c<? super OfferwallEventData>, c<? super s>, Object> {
        public final /* synthetic */ String $placementName;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$placementName = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidOfferwallManager.this.new AnonymousClass2(this.$placementName, cVar);
        }

        public final Object invoke(ki.c<? super OfferwallEventData> cVar, c<? super s> cVar2) {
            return ((AnonymousClass2) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AndroidOfferwallManager.this.offerwallBridge.loadAd(this.$placementName);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOfferwallManager$loadAd$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidOfferwallManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidOfferwallManager$loadAd$3", f = "AndroidOfferwallManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements p<OfferwallEventData, c<? super Boolean>, Object> {
        public final /* synthetic */ String $placementName;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, c<? super AnonymousClass3> cVar) {
            super(2, cVar);
            this.$placementName = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$placementName, cVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(OfferwallEventData offerwallEventData, c<? super Boolean> cVar) {
            return ((AnonymousClass3) create(offerwallEventData, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                OfferwallEventData offerwallEventData = (OfferwallEventData) this.L$0;
                boolean z = false;
                if (jh.s.k(new OfferwallEvent[]{OfferwallEvent.REQUEST_SUCCESS, OfferwallEvent.REQUEST_FAILED}).contains(offerwallEventData.getOfferwallEvent()) && wh.p.b(offerwallEventData.getPlacementName(), this.$placementName)) {
                    z = true;
                }
                return oh.a.a(z);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOfferwallManager$showAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidOfferwallManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidOfferwallManager$showAd$1", f = "AndroidOfferwallManager.kt", l = {}, m = "invokeSuspend")
    public static final class C00301 extends SuspendLambda implements p<ki.c<? super OfferwallEventData>, c<? super s>, Object> {
        public final /* synthetic */ String $placementName;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00301(String str, c<? super C00301> cVar) {
            super(2, cVar);
            this.$placementName = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidOfferwallManager.this.new C00301(this.$placementName, cVar);
        }

        public final Object invoke(ki.c<? super OfferwallEventData> cVar, c<? super s> cVar2) {
            return ((C00301) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AndroidOfferwallManager.this.offerwallBridge.showAd(this.$placementName);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOfferwallManager$showAd$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidOfferwallManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidOfferwallManager$showAd$2", f = "AndroidOfferwallManager.kt", l = {44}, m = "invokeSuspend")
    public static final class C00312 extends SuspendLambda implements q<ki.c<? super OfferwallEventData>, OfferwallEventData, c<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public C00312(c<? super C00312> cVar) {
            super(3, cVar);
        }

        public final Object invoke(ki.c<? super OfferwallEventData> cVar, OfferwallEventData offerwallEventData, c<? super Boolean> cVar2) {
            C00312 c00312 = new C00312(cVar2);
            c00312.L$0 = cVar;
            c00312.L$1 = offerwallEventData;
            return c00312.invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            OfferwallEventData offerwallEventData;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    offerwallEventData = (OfferwallEventData) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                ki.c cVar = (ki.c) this.L$0;
                OfferwallEventData offerwallEventData2 = (OfferwallEventData) this.L$1;
                this.L$0 = offerwallEventData2;
                this.label = 1;
                if (cVar.emit(offerwallEventData2, this) == objF) {
                    return objF;
                }
                offerwallEventData = offerwallEventData2;
            }
            return oh.a.a(!n.v(new OfferwallEvent[]{OfferwallEvent.ON_CONTENT_DISMISS, OfferwallEvent.SHOW_FAILED}, offerwallEventData.getOfferwallEvent()));
        }
    }

    public AndroidOfferwallManager(OfferwallAdapterBridge offerwallAdapterBridge) {
        wh.p.g(offerwallAdapterBridge, "offerwallBridge");
        this.offerwallBridge = offerwallAdapterBridge;
    }

    public Object getVersion(c<? super String> cVar) {
        return this.offerwallBridge.getVersion();
    }

    public Object isAdReady(String str, c<? super Boolean> cVar) {
        return oh.a.a(this.offerwallBridge.isAdReady(str));
    }

    public Object isConnected(c<? super Boolean> cVar) {
        return oh.a.a(this.offerwallBridge.isConnected());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object loadAd(String str, c<? super s> cVar) throws LoadException {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objS = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.c.b(objS);
            DeviceLog.debug("Offerwall Manager - loadAd: " + str);
            l lVarB = ki.d.B(this.offerwallBridge.getOfferwallEventFlow(), new AnonymousClass2(str, null));
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(str, null);
            anonymousClass1.label = 1;
            objS = ki.d.s(lVarB, anonymousClass3, anonymousClass1);
            if (objS == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(objS);
        }
        OfferwallEventData offerwallEventData = (OfferwallEventData) (((OfferwallEventData) objS).getOfferwallEvent() != OfferwallEvent.REQUEST_SUCCESS ? objS : null);
        if (offerwallEventData == null) {
            return s.a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Error loading offerwall ad: ");
        Object errorMessage = offerwallEventData.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = offerwallEventData.getOfferwallEvent();
        }
        sb.append(errorMessage);
        throw new LoadException(0, sb.toString());
    }

    public ki.b<OfferwallEventData> showAd(String str) {
        wh.p.g(str, "placementName");
        DeviceLog.debug("Offerwall Manager - showAd: " + str);
        return ki.d.G(ki.d.B(this.offerwallBridge.getOfferwallEventFlow(), new C00301(str, null)), new C00312(null));
    }
}
