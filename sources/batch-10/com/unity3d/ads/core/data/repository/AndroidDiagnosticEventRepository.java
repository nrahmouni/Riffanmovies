package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.services.core.log.DeviceLog;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import hi.i0;
import hi.j0;
import ih.s;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jh.b0;
import ki.g;
import ki.h;
import ki.l;
import ki.m;
import ki.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.b;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidDiagnosticEventRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AndroidDiagnosticEventRepository implements DiagnosticEventRepository {
    private final g<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> _diagnosticEvents;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEvents;
    private final h<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> batch;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEvents;
    private final h<Boolean> configured;
    private final i0 coroutineScope;
    private final l<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> diagnosticEvents;
    private final h<Boolean> enabled;
    private final CoroutineTimer flushTimer;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private int maxBatchSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDiagnosticEventRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$1", f = "AndroidDiagnosticEventRepository.kt", l = {68}, m = "invokeSuspend")
    public static final class C00301 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ List<DiagnosticEventRequestOuterClass.DiagnosticEvent> $events;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00301(List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list, c<? super C00301> cVar) {
            super(2, cVar);
            this.$events = list;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidDiagnosticEventRepository.this.new C00301(this.$events, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00301) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                g gVar = AndroidDiagnosticEventRepository.this._diagnosticEvents;
                List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list = this.$events;
                this.label = 1;
                if (gVar.emit(list, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public AndroidDiagnosticEventRepository(CoroutineTimer coroutineTimer, GetDiagnosticEventRequest getDiagnosticEventRequest, CoroutineDispatcher coroutineDispatcher) {
        wh.p.g(coroutineTimer, "flushTimer");
        wh.p.g(getDiagnosticEventRequest, "getDiagnosticEventRequest");
        wh.p.g(coroutineDispatcher, "dispatcher");
        this.flushTimer = coroutineTimer;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.coroutineScope = j0.h(j0.a(coroutineDispatcher), new b("DiagnosticEventRepository"));
        this.batch = r.a(jh.s.h());
        this.maxBatchSize = Integer.MAX_VALUE;
        this.allowedEvents = Collections.synchronizedSet(new LinkedHashSet());
        this.blockedEvents = Collections.synchronizedSet(new LinkedHashSet());
        Boolean bool = Boolean.FALSE;
        this.enabled = r.a(bool);
        this.configured = r.a(bool);
        g<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> gVarB = m.b(100, 0, null, 6, null);
        this._diagnosticEvents = gVarB;
        this.diagnosticEvents = ki.d.a(gVarB);
    }

    public void addDiagnosticEvent(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        Object value;
        Object value2;
        wh.p.g(diagnosticEvent, "diagnosticEvent");
        if (!((Boolean) this.configured.getValue()).booleanValue()) {
            h<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> hVar = this.batch;
            do {
                value2 = hVar.getValue();
            } while (!hVar.a(value2, b0.o0((List) value2, diagnosticEvent)));
        } else if (((Boolean) this.enabled.getValue()).booleanValue()) {
            h<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> hVar2 = this.batch;
            do {
                value = hVar2.getValue();
            } while (!hVar2.a(value, b0.o0((List) value, diagnosticEvent)));
            if (((List) this.batch.getValue()).size() >= this.maxBatchSize) {
                flush();
            }
        }
    }

    public void clear() {
        Object value;
        h<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> hVar = this.batch;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, jh.s.h()));
    }

    public void configure(NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticEventsConfiguration) {
        wh.p.g(diagnosticEventsConfiguration, "diagnosticsEventsConfiguration");
        this.configured.setValue(Boolean.TRUE);
        this.enabled.setValue(Boolean.valueOf(diagnosticEventsConfiguration.getEnabled()));
        if (!((Boolean) this.enabled.getValue()).booleanValue()) {
            clear();
            return;
        }
        this.maxBatchSize = diagnosticEventsConfiguration.getMaxBatchSize();
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set = this.allowedEvents;
        List allowedEventsList = diagnosticEventsConfiguration.getAllowedEventsList();
        wh.p.f(allowedEventsList, "diagnosticsEventsConfiguration.allowedEventsList");
        set.addAll(allowedEventsList);
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set2 = this.blockedEvents;
        List blockedEventsList = diagnosticEventsConfiguration.getBlockedEventsList();
        wh.p.f(blockedEventsList, "diagnosticsEventsConfiguration.blockedEventsList");
        set2.addAll(blockedEventsList);
        this.flushTimer.start(0L, diagnosticEventsConfiguration.getMaxBatchIntervalMs(), new vh.a<s>() { // from class: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository.configure.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m343invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m343invoke() {
                AndroidDiagnosticEventRepository.this.flush();
            }
        });
    }

    public void flush() {
        Object value;
        if (((Boolean) this.enabled.getValue()).booleanValue()) {
            h<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> hVar = this.batch;
            do {
                value = hVar.getValue();
            } while (!hVar.a(value, jh.s.h()));
            List listF = SequencesKt___SequencesKt.F(SequencesKt___SequencesKt.p(SequencesKt___SequencesKt.p(SequencesKt___SequencesKt.y(b0.J((Iterable) value), new vh.l<DiagnosticEventRequestOuterClass.DiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEvent>() { // from class: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$events$2
                {
                    super(1);
                }

                public final DiagnosticEventRequestOuterClass.DiagnosticEvent invoke(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
                    return diagnosticEvent == null ? this.this$0.getDiagnosticEventRequest.invoke("null_diagnostic_event", null, null, null, null, null, null, null, null) : diagnosticEvent;
                }
            }), new vh.l<DiagnosticEventRequestOuterClass.DiagnosticEvent, Boolean>() { // from class: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$events$3
                {
                    super(1);
                }

                public final Boolean invoke(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
                    wh.p.g(diagnosticEvent, "it");
                    return Boolean.valueOf(this.this$0.allowedEvents.isEmpty() || this.this$0.allowedEvents.contains(diagnosticEvent.getEventType()));
                }
            }), new vh.l<DiagnosticEventRequestOuterClass.DiagnosticEvent, Boolean>() { // from class: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$events$4
                {
                    super(1);
                }

                public final Boolean invoke(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
                    wh.p.g(diagnosticEvent, "it");
                    return Boolean.valueOf(!this.this$0.blockedEvents.contains(diagnosticEvent.getEventType()));
                }
            }));
            if (!listF.isEmpty()) {
                DeviceLog.debug("Unity Ads Sending diagnostic batch enabled: " + ((Boolean) this.enabled.getValue()).booleanValue() + " size: " + listF.size() + " :: " + listF);
                hi.h.d(this.coroutineScope, null, null, new C00301(listF, null), 3, null);
            }
        }
    }

    public l<List<DiagnosticEventRequestOuterClass.DiagnosticEvent>> getDiagnosticEvents() {
        return this.diagnosticEvents;
    }
}
