package com.unity3d.ads.core.data.repository;

import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import ki.d;
import ki.g;
import ki.l;
import ki.m;
import kotlinx.coroutines.channels.BufferOverflow;
import wh.p;

/* JADX INFO: compiled from: OperativeEventRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class OperativeEventRepository {
    private final g<OperativeEventRequestOuterClass.OperativeEventRequest> _operativeEvents;
    private final l<OperativeEventRequestOuterClass.OperativeEventRequest> operativeEvents;

    public final void addOperativeEvent(OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest) {
        p.g(operativeEventRequest, "operativeEventRequest");
        this._operativeEvents.c(operativeEventRequest);
    }

    public final l<OperativeEventRequestOuterClass.OperativeEventRequest> getOperativeEvents() {
        return this.operativeEvents;
    }

    public OperativeEventRepository() {
        g<OperativeEventRequestOuterClass.OperativeEventRequest> gVarA = m.a(10, 10, BufferOverflow.DROP_OLDEST);
        this._operativeEvents = gVarA;
        this.operativeEvents = d.a(gVarA);
    }
}
