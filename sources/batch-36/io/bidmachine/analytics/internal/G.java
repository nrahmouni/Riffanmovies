package io.bidmachine.analytics.internal;

import hi.m1;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Iterator;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class G {
    private final J a;
    private final K b;
    private final hi.i0 c;
    private m1 d;

    public interface a {
        G a();
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.service.reader.alog.LogCatReader$read$1", f = "LogCatReader.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, mh.c<? super b> cVar) {
            super(2, cVar);
            this.d = str;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            b bVar = G.this.new b(this.d, cVar);
            bVar.b = obj;
            return bVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((b) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            BufferedReader bufferedReader;
            nh.a.f();
            if (this.a == 0) {
                kotlin.c.b(obj);
                K k2 = G.this.b;
                G g2 = G.this;
                String str = this.d;
                synchronized (k2) {
                    try {
                        Result.a aVar = Result.Companion;
                        InputStream inputStreamA = g2.b.a(fi.b0.K0(s0.b(str), new String[]{" "}, false, 0, 6, null));
                        ih.s sVar = null;
                        if (inputStreamA != null) {
                            Reader inputStreamReader = new InputStreamReader(inputStreamA, fi.c.b);
                            if (inputStreamReader instanceof BufferedReader) {
                                bufferedReader = (BufferedReader) inputStreamReader;
                            } else {
                                bufferedReader = new BufferedReader(inputStreamReader, 8192);
                            }
                        } else {
                            bufferedReader = null;
                        }
                        if (bufferedReader != null) {
                            try {
                                g2.a(str, th.k.d(bufferedReader));
                                ih.s sVar2 = ih.s.a;
                                th.b.a(bufferedReader, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th.b.a(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                            sVar = ih.s.a;
                        }
                        Result.constructor-impl(sVar);
                    } catch (Throwable th3) {
                        Result.a aVar2 = Result.Companion;
                        Result.constructor-impl(kotlin.c.a(th3));
                    }
                }
                return ih.s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean b() {
        m1 m1Var = this.d;
        return m1Var != null && m1Var.isActive();
    }

    public G(J j2, K k2, hi.i0 i0Var) {
        this.a = j2;
        this.b = k2;
        this.c = i0Var;
    }

    public final void a() {
        m1 m1Var = this.d;
        if (m1Var != null) {
            m1.a.a(m1Var, null, 1, null);
        }
        this.d = null;
        synchronized (this.b) {
            try {
                Result.a aVar = Result.Companion;
                this.b.a();
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
        }
    }

    public final void a(String str) {
        m1 m1Var = this.d;
        if (m1Var != null) {
            m1.a.a(m1Var, null, 1, null);
        }
        this.d = hi.h.d(this.c, null, null, new b(str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, ei.g<String> gVar) {
        Iterator<String> it = gVar.iterator();
        while (b() && it.hasNext()) {
            this.a.a(str, it.next());
        }
    }
}
