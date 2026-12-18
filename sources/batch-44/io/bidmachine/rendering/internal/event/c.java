package io.bidmachine.rendering.internal.event;

import hi.i0;
import ih.s;
import io.bidmachine.rendering.internal.h;
import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jh.n;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import vh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c implements b {
    private final String a;
    private final e b;
    private final e c;
    private final d d;
    private final i0 e;
    private final h f;
    private final Map g;

    public static final class a extends SuspendLambda implements p {
        public int a;
        public final /* synthetic */ Object[] c;
        public final /* synthetic */ EventType d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object[] objArr, EventType eventType, mh.c cVar) {
            super(2, cVar);
            this.c = objArr;
            this.d = eventType;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((a) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return c.this.new a(this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            e eVar = c.this.c;
            List listZ = n.Z(this.c);
            listZ.add(0, this.d);
            if (eVar.a(listZ)) {
                return s.a;
            }
            List list = (List) c.this.g.get(this.d);
            if (list != null) {
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    c cVar = c.this;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!cVar.b.a(((EventTaskParams) obj2).getStateGroups())) {
                            arrayList.add(obj2);
                        }
                    }
                    c cVar2 = c.this;
                    EventType eventType = this.d;
                    Object[] objArr = this.c;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        cVar2.d.a(eventType, (EventTaskParams) it.next(), Arrays.copyOf(objArr, objArr.length));
                    }
                }
            }
            return s.a;
        }
    }

    public c(String str, e eVar, e eVar2, d dVar, i0 i0Var, h hVar, Map map) {
        wh.p.g(str, "sourceName");
        wh.p.g(eVar, "stateGroupEventInterceptor");
        wh.p.g(eVar2, "animationEventInterceptor");
        wh.p.g(dVar, "callbackProcessor");
        wh.p.g(i0Var, "coroutineScope");
        wh.p.g(hVar, "coroutineDispatchers");
        this.a = str;
        this.b = eVar;
        this.c = eVar2;
        this.d = dVar;
        this.e = i0Var;
        this.f = hVar;
        this.g = map == null ? new EnumMap(EventType.class) : map;
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void e() {
        a(EventType.OnSkip, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void f() {
        a(EventType.OnMute, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public String g() {
        return this.a;
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void h() {
        a(EventType.OnPause, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void i() {
        a(EventType.OnMidpoint, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void j() {
        a(EventType.OnScheduled, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void k() {
        a(EventType.OnFirstQuartile, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void l() {
        a(EventType.OnStart, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void m() {
        a(EventType.OnImpression, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void onClose() {
        a(EventType.OnClose, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void onUseCustomClose(boolean z) {
        a(EventType.OnUseCustomClose, Boolean.valueOf(z));
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(int i) {
        a(EventType.OnClick, Integer.valueOf(i));
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void b() {
        a(EventType.OnResume, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void c() {
        a(EventType.OnUnMute, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void d() {
        a(EventType.OnThirdQuartile, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a() {
        a(EventType.OnComplete, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(String str) {
        wh.p.g(str, "url");
        a(EventType.OnNavigate, str);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(long j2, long j5) {
        a(EventType.OnProgress, Long.valueOf(j2), Long.valueOf(j5));
    }

    public final void a(EventType eventType, Object... objArr) {
        wh.p.g(eventType, "eventType");
        wh.p.g(objArr, "params");
        hi.h.d(this.e, this.f.b(), null, new a(objArr, eventType, null), 2, null);
    }
}
