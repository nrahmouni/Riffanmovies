package com.unity3d.ads.core.data.repository;

import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import ki.d;
import ki.g;
import ki.l;
import ki.m;
import kotlinx.coroutines.channels.BufferOverflow;
import wh.p;

/* JADX INFO: compiled from: AndroidTransactionEventRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AndroidTransactionEventRepository implements TransactionEventRepository {
    private final g<TransactionEventRequestOuterClass.TransactionEventRequest> _transactionEvents;
    private final l<TransactionEventRequestOuterClass.TransactionEventRequest> transactionEvents;

    public void addTransactionEvent(TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest) {
        p.g(transactionEventRequest, "transactionEventRequest");
        this._transactionEvents.c(transactionEventRequest);
    }

    public l<TransactionEventRequestOuterClass.TransactionEventRequest> getTransactionEvents() {
        return this.transactionEvents;
    }

    public AndroidTransactionEventRepository() {
        g<TransactionEventRequestOuterClass.TransactionEventRequest> gVarA = m.a(10, 10, BufferOverflow.DROP_OLDEST);
        this._transactionEvents = gVarA;
        this.transactionEvents = d.a(gVarA);
    }
}
