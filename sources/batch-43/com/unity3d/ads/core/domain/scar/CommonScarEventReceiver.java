package com.unity3d.ads.core.domain.scar;

import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.banners.bridge.BannerBridge;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import hi.i0;
import hi.j;
import ih.s;
import jh.b0;
import jh.p0;
import ki.g;
import ki.l;
import ki.m;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: CommonScarEventReceiver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CommonScarEventReceiver implements IEventSender {
    private final g<GmaEventData> _gmaEventFlow;
    private final g<String> _versionFlow;
    private final l<GmaEventData> gmaEventFlow;
    private final i0 scope;
    private final l<String> versionFlow;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.scar.CommonScarEventReceiver$sendEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonScarEventReceiver.kt */
    @d(c = "com.unity3d.ads.core.domain.scar.CommonScarEventReceiver$sendEvent$1", f = "CommonScarEventReceiver.kt", l = {35, 41, 52, 66, 73}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ Enum<?> $eventId;
        public final /* synthetic */ Object[] $params;
        public int label;
        public final /* synthetic */ CommonScarEventReceiver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Enum<?> r1, Object[] objArr, CommonScarEventReceiver commonScarEventReceiver, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$eventId = r1;
            this.$params = objArr;
            this.this$0 = commonScarEventReceiver;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$eventId, this.$params, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0104 */
        /* JADX WARN: Code duplicated, block: B:42:0x0133 */
        public final Object invokeSuspend(Object obj) {
            g gVar;
            GmaEventData gmaEventData;
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1 && i != 2 && i != 3) {
                    if (i == 4) {
                        kotlin.c.b(obj);
                        if (this.$eventId instanceof BannerBridge.BannerEvent) {
                            gVar = this.this$0._gmaEventFlow;
                            GMAEvent gMAEvent = GMAEvent.BANNER;
                            BannerBridge.BannerEvent bannerEvent = (BannerBridge.BannerEvent) this.$eventId;
                            Object obj2 = this.$params[0];
                            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.String");
                            gmaEventData = new GmaEventData(gMAEvent, bannerEvent, (String) obj2, null, null, null, null, 120, null);
                            this.label = 5;
                            if (gVar.emit(gmaEventData, this) == objF) {
                                return objF;
                            }
                        }
                    } else if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                kotlin.c.b(obj);
            } else {
                kotlin.c.b(obj);
                Enum<?> r2 = this.$eventId;
                if (r2 == GMAEvent.VERSION) {
                    Object[] objArr = this.$params;
                    CommonScarEventReceiver commonScarEventReceiver = this.this$0;
                    String str = (String) objArr[0];
                    g gVar2 = commonScarEventReceiver._versionFlow;
                    if (!(!wh.p.b(str, "0.0.0"))) {
                        str = null;
                    }
                    this.label = 1;
                    if (gVar2.emit(str, this) == objF) {
                        return objF;
                    }
                } else {
                    GMAEvent gMAEvent2 = GMAEvent.AD_LOADED;
                    if (r2 == gMAEvent2) {
                        Object[] objArr2 = this.$params;
                        g gVar3 = this.this$0._gmaEventFlow;
                        Object obj3 = objArr2[0];
                        wh.p.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        GmaEventData gmaEventData2 = new GmaEventData(gMAEvent2, null, null, (String) obj3, null, null, null, 118, null);
                        this.label = 2;
                        if (gVar3.emit(gmaEventData2, this) == objF) {
                            return objF;
                        }
                    } else {
                        GMAEvent gMAEvent3 = GMAEvent.LOAD_ERROR;
                        if (r2 == gMAEvent3) {
                            Object[] objArr3 = this.$params;
                            g gVar4 = this.this$0._gmaEventFlow;
                            Object obj4 = objArr3[0];
                            wh.p.e(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = objArr3[1];
                            wh.p.e(obj5, "null cannot be cast to non-null type kotlin.String");
                            Object obj6 = objArr3[2];
                            wh.p.e(obj6, "null cannot be cast to non-null type kotlin.String");
                            Object obj7 = objArr3[3];
                            wh.p.e(obj7, "null cannot be cast to non-null type kotlin.Int");
                            GmaEventData gmaEventData3 = new GmaEventData(gMAEvent3, null, null, str2, (String) obj5, (String) obj6, (Integer) obj7, 6, null);
                            this.label = 3;
                            if (gVar4.emit(gmaEventData3, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (r2 instanceof GMAEvent) {
                                g gVar5 = this.this$0._gmaEventFlow;
                                GmaEventData gmaEventData4 = new GmaEventData((GMAEvent) this.$eventId, null, null, null, null, null, null, 126, null);
                                this.label = 4;
                                if (gVar5.emit(gmaEventData4, this) == objF) {
                                    return objF;
                                }
                            }
                            if (this.$eventId instanceof BannerBridge.BannerEvent) {
                                gVar = this.this$0._gmaEventFlow;
                                GMAEvent gMAEvent4 = GMAEvent.BANNER;
                                BannerBridge.BannerEvent bannerEvent2 = (BannerBridge.BannerEvent) this.$eventId;
                                Object obj8 = this.$params[0];
                                wh.p.e(obj8, "null cannot be cast to non-null type kotlin.String");
                                gmaEventData = new GmaEventData(gMAEvent4, bannerEvent2, (String) obj8, null, null, null, null, 120, null);
                                this.label = 5;
                                if (gVar.emit(gmaEventData, this) == objF) {
                                    return objF;
                                }
                            }
                        }
                    }
                }
            }
            return s.a;
        }
    }

    public boolean canSend() {
        return true;
    }

    public CommonScarEventReceiver(i0 i0Var) {
        wh.p.g(i0Var, "scope");
        this.scope = i0Var;
        g<String> gVarB = m.b(0, 0, null, 7, null);
        this._versionFlow = gVarB;
        this.versionFlow = ki.d.a(gVarB);
        g<GmaEventData> gVarB2 = m.b(0, 0, null, 7, null);
        this._gmaEventFlow = gVarB2;
        this.gmaEventFlow = ki.d.a(gVarB2);
    }

    public final l<GmaEventData> getGmaEventFlow() {
        return this.gmaEventFlow;
    }

    public final l<String> getVersionFlow() {
        return this.versionFlow;
    }

    public boolean sendEvent(Enum<?> r11, Enum<?> r12, Object... objArr) {
        wh.p.g(r11, "eventCategory");
        wh.p.g(r12, "eventId");
        wh.p.g(objArr, "params");
        if (!b0.L(p0.f(new WebViewEventCategory[]{WebViewEventCategory.INIT_GMA, WebViewEventCategory.GMA, WebViewEventCategory.BANNER}), r11)) {
            return false;
        }
        j.d(this.scope, null, null, new AnonymousClass1(r12, objArr, this, null), 3, null);
        return true;
    }
}
