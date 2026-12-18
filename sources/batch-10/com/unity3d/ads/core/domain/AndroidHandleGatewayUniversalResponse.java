package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.MutableDataOuterClass;
import gatewayprotocol.v1.SessionCountersOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import ih.s;
import ki.h;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: AndroidHandleGatewayUniversalResponse.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AndroidHandleGatewayUniversalResponse implements HandleGatewayUniversalResponse {
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayUniversalResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse", f = "AndroidHandleGatewayUniversalResponse.kt", l = {35, 41, 44}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidHandleGatewayUniversalResponse.this.invoke(null, this);
        }
    }

    public AndroidHandleGatewayUniversalResponse(SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository) {
        p.g(sessionRepository, "sessionRepository");
        p.g(deviceInfoRepository, "deviceInfoRepository");
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:46:0x0111 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object invoke(UniversalResponseOuterClass.UniversalResponse universalResponse, c<? super s> cVar) throws GatewayException {
        AnonymousClass1 anonymousClass1;
        MutableDataOuterClass.MutableData mutableData;
        Object value;
        AllowedPiiOuterClass.AllowedPii allowedPii;
        AndroidHandleGatewayUniversalResponse androidHandleGatewayUniversalResponse;
        SessionRepository sessionRepository;
        ByteString privacyFsm;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                mutableData = (MutableDataOuterClass.MutableData) anonymousClass1.L$1;
                androidHandleGatewayUniversalResponse = (AndroidHandleGatewayUniversalResponse) anonymousClass1.L$0;
                kotlin.c.b(obj);
            } else {
                if (i2 == 2) {
                    mutableData = (MutableDataOuterClass.MutableData) anonymousClass1.L$1;
                    androidHandleGatewayUniversalResponse = (AndroidHandleGatewayUniversalResponse) anonymousClass1.L$0;
                    kotlin.c.b(obj);
                    if (mutableData.hasPrivacyFsm()) {
                        sessionRepository = androidHandleGatewayUniversalResponse.sessionRepository;
                        privacyFsm = mutableData.getPrivacyFsm();
                        p.f(privacyFsm, "mutableData.privacyFsm");
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        if (sessionRepository.setPrivacyFsm(privacyFsm, anonymousClass1) == objF) {
                            return objF;
                        }
                    }
                    return s.a;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        if (universalResponse.hasError()) {
            String errorText = universalResponse.getError().getErrorText();
            p.f(errorText, "response.error.errorText");
            throw new GatewayException(errorText, new IllegalStateException(universalResponse.getError().getErrorText()), "gateway_universal", universalResponse.getError().getErrorText());
        }
        if (universalResponse.hasMutableData()) {
            mutableData = universalResponse.getMutableData();
            h allowedPii2 = this.deviceInfoRepository.getAllowedPii();
            do {
                value = allowedPii2.getValue();
                allowedPii = mutableData.getAllowedPii();
                p.f(allowedPii, "mutableData.allowedPii");
            } while (!allowedPii2.a(value, allowedPii));
            SessionRepository sessionRepository2 = this.sessionRepository;
            ByteString currentState = mutableData.getCurrentState();
            p.f(currentState, "mutableData.currentState");
            sessionRepository2.setGatewayState(currentState);
            if (mutableData.hasSessionToken()) {
                SessionRepository sessionRepository3 = this.sessionRepository;
                ByteString sessionToken = mutableData.getSessionToken();
                p.f(sessionToken, "mutableData.sessionToken");
                sessionRepository3.setSessionToken(sessionToken);
            }
            if (mutableData.hasPrivacy()) {
                SessionRepository sessionRepository4 = this.sessionRepository;
                ByteString privacy = mutableData.getPrivacy();
                p.f(privacy, "mutableData.privacy");
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = mutableData;
                anonymousClass1.label = 1;
                if (sessionRepository4.setPrivacy(privacy, anonymousClass1) == objF) {
                    return objF;
                }
            }
            androidHandleGatewayUniversalResponse = this;
        }
        return s.a;
        if (mutableData.hasSessionCounters()) {
            SessionRepository sessionRepository5 = androidHandleGatewayUniversalResponse.sessionRepository;
            SessionCountersOuterClass.SessionCounters sessionCounters = mutableData.getSessionCounters();
            p.f(sessionCounters, "mutableData.sessionCounters");
            sessionRepository5.setSessionCounters(sessionCounters);
        }
        if (mutableData.hasCache()) {
            SessionRepository sessionRepository6 = androidHandleGatewayUniversalResponse.sessionRepository;
            ByteString cache = mutableData.getCache();
            p.f(cache, "mutableData.cache");
            anonymousClass1.L$0 = androidHandleGatewayUniversalResponse;
            anonymousClass1.L$1 = mutableData;
            anonymousClass1.label = 2;
            if (sessionRepository6.setGatewayCache(cache, anonymousClass1) == objF) {
                return objF;
            }
        }
        if (mutableData.hasPrivacyFsm()) {
            sessionRepository = androidHandleGatewayUniversalResponse.sessionRepository;
            privacyFsm = mutableData.getPrivacyFsm();
            p.f(privacyFsm, "mutableData.privacyFsm");
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 3;
            if (sessionRepository.setPrivacyFsm(privacyFsm, anonymousClass1) == objF) {
                return objF;
            }
            return s.a;
        }
        return s.a;
    }
}
