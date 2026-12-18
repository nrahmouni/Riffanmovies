package com.ironsource;

import android.os.Handler;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class du {
    private final c a;
    private final d b;
    private final b c;

    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.du$a$a, reason: collision with other inner class name */
        public static final class C0007a extends Lambda implements vh.a<mu> {
            public final /* synthetic */ TestSuiteActivity a;
            public final /* synthetic */ Handler b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0007a(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.a = testSuiteActivity;
                this.b = handler;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final mu invoke() {
                return new mu(this.a, this.b);
            }
        }

        public static final class b extends Lambda implements vh.a<tu> {
            public final /* synthetic */ TestSuiteActivity a;
            public final /* synthetic */ Handler b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.a = testSuiteActivity;
                this.b = handler;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final tu invoke() {
                return new tu(this.a, this.b);
            }
        }

        private static final mu a(ih.h<mu> hVar) {
            return (mu) hVar.getValue();
        }

        private static final tu b(ih.h<tu> hVar) {
            return (tu) hVar.getValue();
        }

        public final du a(List<? extends IronSource.AD_UNIT> list, TestSuiteActivity testSuiteActivity, Handler handler) {
            wh.p.g(list, "maduEnabledAdUnits");
            wh.p.g(testSuiteActivity, "activity");
            wh.p.g(handler, "handler");
            ih.h hVarB = kotlin.b.b(new C0007a(testSuiteActivity, handler));
            ih.h hVarB2 = kotlin.b.b(new b(testSuiteActivity, handler));
            return new du(list.contains(IronSource.AD_UNIT.INTERSTITIAL) ? a(hVarB) : b(hVarB2), list.contains(IronSource.AD_UNIT.REWARDED_VIDEO) ? a(hVarB) : b(hVarB2), list.contains(IronSource.AD_UNIT.BANNER) ? a(hVarB) : b(hVarB2), null);
        }
    }

    public interface b {
        void a(double d);

        void a(ju juVar, String str, int i, int i2);

        void b();
    }

    public interface c {
        void a(ju juVar);

        void c();

        boolean e();
    }

    public interface d {
        boolean a();

        void b(ju juVar);

        void d();
    }

    private du(c cVar, d dVar, b bVar) {
        this.a = cVar;
        this.b = dVar;
        this.c = bVar;
    }

    public /* synthetic */ du(c cVar, d dVar, b bVar, wh.i iVar) {
        this(cVar, dVar, bVar);
    }

    public final b a() {
        return this.c;
    }

    public final c b() {
        return this.a;
    }

    public final d c() {
        return this.b;
    }
}
