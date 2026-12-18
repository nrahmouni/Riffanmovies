package com.unity3d.ads.core.domain;

import com.google.android.material.button.MaterialButton;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gi.j;
import ih.i;
import ih.s;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: AndroidTriggerInitializationCompletedRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AndroidTriggerInitializationCompletedRequest implements TriggerInitializationCompletedRequest {
    private final GatewayClient gatewayClient;
    private final GetInitializationCompletedRequest getInitializationCompletedRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTriggerInitializationCompletedRequest.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest", f = "AndroidTriggerInitializationCompletedRequest.kt", l = {MaterialButton.ICON_GRAVITY_TEXT_TOP, 34}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidTriggerInitializationCompletedRequest.this.invoke(this);
        }
    }

    public AndroidTriggerInitializationCompletedRequest(GetInitializationCompletedRequest getInitializationCompletedRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient, SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(getInitializationCompletedRequest, "getInitializationCompletedRequest");
        p.g(getRequestPolicy, "getRequestPolicy");
        p.g(gatewayClient, "gatewayClient");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getInitializationCompletedRequest = getInitializationCompletedRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bc */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:44:0x0116 */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object invoke(c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        long jB;
        Exception e;
        int i;
        char c;
        long j;
        AndroidTriggerInitializationCompletedRequest androidTriggerInitializationCompletedRequest;
        AndroidTriggerInitializationCompletedRequest androidTriggerInitializationCompletedRequest2;
        long j2;
        AndroidTriggerInitializationCompletedRequest androidTriggerInitializationCompletedRequest3;
        long j3;
        UniversalRequestOuterClass.UniversalRequest universalRequest;
        RequestPolicy requestPolicyInvoke;
        GatewayClient gatewayClient;
        OperationType operationType;
        UniversalResponseOuterClass.UniversalResponse universalResponse;
        SendDiagnosticEvent sendDiagnosticEvent;
        Double dB;
        Pair[] pairArr;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i2 = anonymousClass1.label;
            if ((i2 & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i2 - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objInvoke = anonymousClass2.result;
        Object objF = nh.a.f();
        int i3 = anonymousClass2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                jB = anonymousClass2.J$0;
                androidTriggerInitializationCompletedRequest2 = (AndroidTriggerInitializationCompletedRequest) anonymousClass2.L$0;
                try {
                    kotlin.c.b(objInvoke);
                    j2 = jB;
                    try {
                        universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                        requestPolicyInvoke = androidTriggerInitializationCompletedRequest2.getRequestPolicy.invoke();
                        gatewayClient = androidTriggerInitializationCompletedRequest2.gatewayClient;
                        operationType = OperationType.INITIALIZATION_COMPLETED;
                        anonymousClass2.L$0 = androidTriggerInitializationCompletedRequest2;
                        anonymousClass2.J$0 = j2;
                        anonymousClass2.label = 2;
                        androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                        j3 = j2;
                        c = 2;
                        try {
                            objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass2, 1, null);
                            if (objInvoke == objF) {
                                return objF;
                            }
                            androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                            j = j3;
                            try {
                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                                if (!universalResponse.hasError()) {
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialization_completed_event_request_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, null, null, 60, null);
                                    return s.a;
                                }
                                sendDiagnosticEvent = androidTriggerInitializationCompletedRequest.sendDiagnosticEvent;
                                dB = oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j)));
                                pairArr = new Pair[3];
                                pairArr[0] = i.a("operation", OperationType.INITIALIZATION_COMPLETED.toString());
                                i = 1;
                                try {
                                    pairArr[1] = i.a("reason", "gateway");
                                    pairArr[c] = i.a("reason_debug", universalResponse.getError().getErrorText());
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_initialization_completed_event_request_failure_time", dB, kotlin.collections.a.k(pairArr), null, null, null, 56, null);
                                    return s.a;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                i = 1;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            i = 1;
                            androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                            j = j3;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                        j3 = j2;
                        i = 1;
                        c = 2;
                    }
                } catch (Exception e6) {
                    e = e6;
                    j = jB;
                    androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest2;
                    i = 1;
                    c = 2;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = anonymousClass2.J$0;
                androidTriggerInitializationCompletedRequest = (AndroidTriggerInitializationCompletedRequest) anonymousClass2.L$0;
                try {
                    kotlin.c.b(objInvoke);
                    c = 2;
                    try {
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                        if (!universalResponse.hasError()) {
                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialization_completed_event_request_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, null, null, 60, null);
                            return s.a;
                        }
                        sendDiagnosticEvent = androidTriggerInitializationCompletedRequest.sendDiagnosticEvent;
                        dB = oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j)));
                        pairArr = new Pair[3];
                        pairArr[0] = i.a("operation", OperationType.INITIALIZATION_COMPLETED.toString());
                        i = 1;
                        try {
                            pairArr[1] = i.a("reason", "gateway");
                            pairArr[c] = i.a("reason_debug", universalResponse.getError().getErrorText());
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_initialization_completed_event_request_failure_time", dB, kotlin.collections.a.k(pairArr), null, null, null, 56, null);
                            return s.a;
                        } catch (Exception e7) {
                            e = e7;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        i = 1;
                    }
                } catch (Exception e9) {
                    e = e9;
                    i = 1;
                    c = 2;
                }
            }
            i = 1;
            c = 2;
        } else {
            kotlin.c.b(objInvoke);
            jB = j.a.b();
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialization_completed_event_request_started", null, null, null, null, null, 62, null);
            try {
                GetInitializationCompletedRequest getInitializationCompletedRequest = this.getInitializationCompletedRequest;
                anonymousClass2.L$0 = this;
                anonymousClass2.J$0 = jB;
                anonymousClass2.label = 1;
                objInvoke = getInitializationCompletedRequest.invoke(anonymousClass2);
                if (objInvoke == objF) {
                    return objF;
                }
                androidTriggerInitializationCompletedRequest2 = this;
                j2 = jB;
                try {
                    universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                    requestPolicyInvoke = androidTriggerInitializationCompletedRequest2.getRequestPolicy.invoke();
                    gatewayClient = androidTriggerInitializationCompletedRequest2.gatewayClient;
                    operationType = OperationType.INITIALIZATION_COMPLETED;
                    anonymousClass2.L$0 = androidTriggerInitializationCompletedRequest2;
                    anonymousClass2.J$0 = j2;
                    anonymousClass2.label = 2;
                    androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                    j3 = j2;
                    c = 2;
                    try {
                        objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass2, 1, null);
                        if (objInvoke == objF) {
                            return objF;
                        }
                        androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                        j = j3;
                        try {
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                            if (!universalResponse.hasError()) {
                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialization_completed_event_request_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, null, null, 60, null);
                                return s.a;
                            }
                            sendDiagnosticEvent = androidTriggerInitializationCompletedRequest.sendDiagnosticEvent;
                            dB = oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j)));
                            pairArr = new Pair[3];
                            pairArr[0] = i.a("operation", OperationType.INITIALIZATION_COMPLETED.toString());
                            i = 1;
                            try {
                                pairArr[1] = i.a("reason", "gateway");
                                pairArr[c] = i.a("reason_debug", universalResponse.getError().getErrorText());
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_initialization_completed_event_request_failure_time", dB, kotlin.collections.a.k(pairArr), null, null, null, 56, null);
                                return s.a;
                            } catch (Exception e10) {
                                e = e10;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            i = 1;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        i = 1;
                        androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                        j = j3;
                    }
                } catch (Exception e13) {
                    e = e13;
                    androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                    j3 = j2;
                    i = 1;
                    c = 2;
                }
            } catch (Exception e14) {
                e = e14;
                i = 1;
                c = 2;
                j = jB;
                androidTriggerInitializationCompletedRequest = this;
            }
        }
        SendDiagnosticEvent sendDiagnosticEvent2 = androidTriggerInitializationCompletedRequest.sendDiagnosticEvent;
        Double dB2 = oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j)));
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = i.a("operation", OperationType.INITIALIZATION_COMPLETED.toString());
        pairArr2[i] = i.a("reason", "uncaught_exception");
        pairArr2[c] = i.a("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, i, null));
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, "native_initialization_completed_event_request_failure_time", dB2, kotlin.collections.a.k(pairArr2), null, null, null, 56, null);
        return s.a;
    }
}
