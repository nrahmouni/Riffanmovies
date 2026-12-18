package io.bidmachine.analytics;

import android.content.Context;
import android.util.Base64;
import hi.e1;
import hi.i0;
import hi.i2;
import hi.j0;
import ih.h;
import io.bidmachine.analytics.internal.C;
import io.bidmachine.analytics.internal.e;
import io.bidmachine.analytics.internal.k;
import io.bidmachine.analytics.internal.m;
import io.bidmachine.analytics.internal.s;
import java.util.Map;
import java.util.concurrent.Executors;
import jh.n;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class BidMachineAnalytics {
    public static final BidMachineAnalytics INSTANCE = new BidMachineAnalytics();
    private static final h a = kotlin.b.b(b.a);
    private static String b = "";
    private static s c;

    @d(c = "io.bidmachine.analytics.BidMachineAnalytics$configure$2", f = "BidMachineAnalytics.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements p<i0, c<? super ih.s>, Object> {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ AnalyticsConfig c;
        public final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f83e;
        public final /* synthetic */ ConfigureListener f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AnalyticsConfig analyticsConfig, String str, Context context, ConfigureListener configureListener, c<? super a> cVar) {
            super(2, cVar);
            this.c = analyticsConfig;
            this.d = str;
            this.f83e = context;
            this.f = configureListener;
        }

        @Override // vh.p
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, c<? super ih.s> cVar) {
            return ((a) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            a aVar = new a(this.c, this.d, this.f83e, this.f, cVar);
            aVar.b = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            AnalyticsConfig analyticsConfig = this.c;
            try {
                Result.a aVar = Result.Companion;
                BidMachineAnalytics bidMachineAnalytics = BidMachineAnalytics.INSTANCE;
                bidMachineAnalytics.setEncryptionManager$bidmachine_android_sdk_bh_3_3_0(bidMachineAnalytics.a(Base64.decode(analyticsConfig.getBpk(), 2)));
                obj2 = Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj2 = Result.constructor-impl(kotlin.c.a(th));
            }
            if (Result.isSuccess-impl(obj2)) {
            }
            Result.exceptionOrNull-impl(obj2);
            try {
                BidMachineAnalytics.INSTANCE.a(this.f83e, this.c, this.f);
                obj3 = Result.constructor-impl(ih.s.a);
            } catch (Throwable th2) {
                Result.a aVar3 = Result.Companion;
                obj3 = Result.constructor-impl(kotlin.c.a(th2));
            }
            if (Result.isSuccess-impl(obj3)) {
            }
            Result.exceptionOrNull-impl(obj3);
            return ih.s.a;
        }
    }

    public static final class b extends Lambda implements vh.a<i0> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final i0 invoke() {
            return j0.a(i2.b(null, 1, null).plus(e1.c(Executors.newSingleThreadExecutor())));
        }
    }

    private BidMachineAnalytics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, AnalyticsConfig analyticsConfig, ConfigureListener configureListener) {
        m.a.a(context, analyticsConfig);
        k.a.a(context, analyticsConfig);
        if (configureListener != null) {
            configureListener.onConfigured();
        }
    }

    public static final void configure(Context context, AnalyticsConfig analyticsConfig) {
        configure(context, analyticsConfig, null);
    }

    public static final Map<String, Map<String, Object>> getImpData(int i2) {
        e.a aVar = (e.a) n.F(e.a.values(), i2);
        return aVar == null ? kotlin.collections.a.h() : k.a.a(aVar);
    }

    public static /* synthetic */ void getScope$bidmachine_android_sdk_bh_3_3_0$annotations() {
    }

    public static final void initialize(Context context) {
        k.a.b(context.getApplicationContext());
    }

    public final i0 getScope$bidmachine_android_sdk_bh_3_3_0() {
        return (i0) a.getValue();
    }

    public final String getSessionId$bidmachine_android_sdk_bh_3_3_0() {
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s a(byte[] bArr) {
        io.bidmachine.analytics.internal.a aVar = new io.bidmachine.analytics.internal.a();
        return new s(aVar, new C(bArr, aVar.getName(), null, false, 12, null));
    }

    public static final void configure(Context context, AnalyticsConfig analyticsConfig, ConfigureListener configureListener) {
        String sessionId = analyticsConfig.getSessionId();
        b = sessionId;
        initialize(context);
        hi.h.d(INSTANCE.getScope$bidmachine_android_sdk_bh_3_3_0(), null, null, new a(analyticsConfig, sessionId, context.getApplicationContext(), configureListener, null), 3, null);
    }

    public final s getEncryptionManager$bidmachine_android_sdk_bh_3_3_0() {
        return c;
    }

    public final void setEncryptionManager$bidmachine_android_sdk_bh_3_3_0(s sVar) {
        c = sVar;
    }
}
