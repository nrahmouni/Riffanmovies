package com.unity3d.ads.core.data.manager;

import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.exception.TransactionException;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.services.store.StoreMonitor;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsBridge;
import com.unity3d.services.store.gpbl.listeners.BillingInitializationListener;
import hi.i0;
import hi.j;
import hi.n;
import hi.o;
import hi.w;
import ih.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.t;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import oh.f;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: TransactionEventManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class TransactionEventManager {
    public static final Companion Companion = new Companion(null);
    private static final String INAPP = "inapp";
    private static final int dummyOperationId = 42;
    private final GetTransactionData getTransactionData;
    private final GetTransactionRequest getTransactionRequest;
    private final ByteStringDataSource iapTransactionStore;
    private final i0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final StoreMonitor storeMonitor;
    private final TransactionEventRepository transactionEventRepository;

    /* JADX INFO: compiled from: TransactionEventManager.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionEventManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1", f = "TransactionEventManager.kt", l = {92, 109, 112}, m = "invokeSuspend")
    public static final class C00241 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ List<PurchaseBridge> $purchases;
        public int I$0;
        public int I$1;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public final /* synthetic */ TransactionEventManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00241(List<? extends PurchaseBridge> list, TransactionEventManager transactionEventManager, c<? super C00241> cVar) {
            super(2, cVar);
            this.$purchases = list;
            this.this$0 = transactionEventManager;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new C00241(this.$purchases, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00241) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$lambda$2(List list, int i, List list2, TransactionEventManager transactionEventManager, PurchaseBridge purchaseBridge, BillingResultBridge billingResultBridge, List list3) {
            if (list3 == null || billingResultBridge.getResponseCode() != BillingResultResponseCode.OK) {
                ((w) list.get(i)).m(s.a);
                return;
            }
            ArrayList arrayList = new ArrayList(t.r(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(transactionEventManager.getTransactionData.invoke(purchaseBridge, (SkuDetailsBridge) it.next()));
            }
            list2.addAll(arrayList);
            ((w) list.get(i)).m(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x009b */
        /* JADX WARN: Code duplicated, block: B:21:0x00a3 */
        /* JADX WARN: Code duplicated, block: B:24:0x00d9 */
        /* JADX WARN: Code duplicated, block: B:25:0x00da */
        /* JADX WARN: Code duplicated, block: B:28:0x0100 */
        /* JADX WARN: Code duplicated, block: B:29:0x0131 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00da -> B:26:0x00e9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
            ny4cht.kjvsq2: Regions stack size limit reached
            	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
            	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 407
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.manager.TransactionEventManager.C00241.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionEventManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1", f = "TransactionEventManager.kt", l = {123}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return TransactionEventManager.this.new AnonymousClass1(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = nh.a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    if (!TransactionEventManager.this.storeMonitor.isInitialized()) {
                        final TransactionEventManager transactionEventManager = TransactionEventManager.this;
                        this.L$0 = transactionEventManager;
                        this.label = 1;
                        final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(this), 1);
                        oVar.E();
                        transactionEventManager.storeMonitor.initialize(new BillingInitializationListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$1$1
                            private final void tryResume() {
                                if (oVar.isActive()) {
                                    n<s> nVar = oVar;
                                    Result.a aVar = Result.Companion;
                                    nVar.resumeWith(Result.constructor-impl(s.a));
                                }
                            }

                            private final void tryResumeWithException(Exception exc) {
                                if (oVar.isActive()) {
                                    n<s> nVar = oVar;
                                    Result.a aVar = Result.Companion;
                                    nVar.resumeWith(Result.constructor-impl(kotlin.c.a(exc)));
                                }
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                            public void onBillingServiceDisconnected() {
                                tryResumeWithException(new TransactionException("Billing service disconnected"));
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                            public void onBillingSetupFinished(BillingResultBridge billingResultBridge) {
                                wh.p.g(billingResultBridge, "billingResult");
                                if (billingResultBridge.getResponseCode() != BillingResultResponseCode.OK) {
                                    tryResumeWithException(new TransactionException("Billing setup failed"));
                                } else {
                                    tryResume();
                                }
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.PurchaseUpdatedResponseListener
                            public void onPurchaseUpdated(BillingResultBridge billingResultBridge, List<? extends PurchaseBridge> list) {
                                wh.p.g(billingResultBridge, "billingResult");
                                transactionEventManager.onPurchasesReceived(billingResultBridge, list);
                            }

                            public void onIsAlreadyInitialized() {
                                tryResume();
                            }
                        });
                        Object objY = oVar.y();
                        if (objY == nh.a.f()) {
                            f.c(this);
                        }
                        if (objY == objF) {
                            return objF;
                        }
                    }
                    return s.a;
                }
                TransactionEventManager.this.storeMonitor.getPurchases(42, TransactionEventManager.INAPP, new a(TransactionEventManager.this));
            } catch (Exception unused) {
                SendDiagnosticEvent.DefaultImpls.invoke$default(TransactionEventManager.this.sendDiagnosticEvent, "billing_service_unavailable", null, null, null, null, null, 62, null);
            }
            return s.a;
        }
    }

    public TransactionEventManager(i0 i0Var, StoreMonitor storeMonitor, GetTransactionData getTransactionData, GetTransactionRequest getTransactionRequest, TransactionEventRepository transactionEventRepository, ByteStringDataSource byteStringDataSource, SendDiagnosticEvent sendDiagnosticEvent) {
        wh.p.g(i0Var, "scope");
        wh.p.g(storeMonitor, "storeMonitor");
        wh.p.g(getTransactionData, "getTransactionData");
        wh.p.g(getTransactionRequest, "getTransactionRequest");
        wh.p.g(transactionEventRepository, "transactionEventRepository");
        wh.p.g(byteStringDataSource, "iapTransactionStore");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.scope = i0Var;
        this.storeMonitor = storeMonitor;
        this.getTransactionData = getTransactionData;
        this.getTransactionRequest = getTransactionRequest;
        this.transactionEventRepository = transactionEventRepository;
        this.iapTransactionStore = byteStringDataSource;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    public final void invoke() {
        j.d(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    public static final /* synthetic */ void access$onPurchasesReceived(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
        transactionEventManager.onPurchasesReceived(billingResultBridge, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPurchasesReceived(BillingResultBridge billingResultBridge, List<? extends PurchaseBridge> list) {
        boolean z;
        if (billingResultBridge.getResponseCode() == BillingResultResponseCode.OK) {
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                j.d(this.scope, null, null, new C00241(list, this, null), 3, null);
            }
        }
    }
}
