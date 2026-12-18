package io.bidmachine.analytics.internal;

import android.util.Base64;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.analytics.internal.Y;
import java.io.BufferedOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class Y<Self extends Y<Self>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f194e = new a(null);
    private final o0 a;
    private final String b;
    private final p0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f195d;

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.network.NetworkRequest", f = "NetworkRequest.kt", l = {26}, m = "execute-IoAF18A")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object a;
        public final /* synthetic */ Y<Self> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Y<Self> y, mh.c<? super b> cVar) {
            super(cVar);
            this.b = y;
        }

        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = this.b.a(this);
            return objA == nh.a.f() ? objA : Result.box-impl(objA);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.network.NetworkRequest$execute$2", f = "NetworkRequest.kt", l = {32}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements vh.p<hi.i0, mh.c<? super Result<? extends Self>>, Object> {
        public int a;
        public final /* synthetic */ Y<Self> b;

        @oh.d(c = "io.bidmachine.analytics.sdk.tracker.network.NetworkRequest$execute$2$content$1", f = "NetworkRequest.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements vh.p<hi.i0, mh.c<? super byte[]>, Object> {
            public int a;
            public final /* synthetic */ Y<Self> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Y<Self> y, mh.c<? super a> cVar) {
                super(2, cVar);
                this.b = y;
            }

            public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
                return new a(this.b, cVar);
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(hi.i0 i0Var, mh.c<? super byte[]> cVar) {
                return ((a) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a == 0) {
                    kotlin.c.b(obj);
                    Y<Self> y = this.b;
                    return y.a(((Y) y).f195d, this.b.b());
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Y<Self> y, mh.c<? super c> cVar) {
            super(2, cVar);
            this.b = y;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return new c(this.b, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super Result<? extends Self>> cVar) {
            return ((c) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object objF = nh.a.f();
            int i = this.a;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        kotlin.c.b(obj);
                        if (((Y) this.b).f195d == null) {
                            Result.a aVar = Result.Companion;
                            return Result.box-impl(Result.constructor-impl(this.b.a()));
                        }
                        CoroutineDispatcher coroutineDispatcherB = ((Y) this.b).c.b();
                        a aVar2 = new a(this.b, null);
                        this.a = 1;
                        obj = hi.h.g(coroutineDispatcherB, aVar2, this);
                        if (obj == objF) {
                            return objF;
                        }
                    }
                    byte[] bArr = (byte[]) obj;
                    Y<Self> y = this.b;
                    y.a(((Y) y).b, bArr);
                    Result.a aVar3 = Result.Companion;
                    obj2 = Result.constructor-impl(this.b.a());
                } catch (Throwable unused) {
                    Result.a aVar4 = Result.Companion;
                    return Result.box-impl(Result.constructor-impl(this.b.a()));
                }
            } catch (Throwable th) {
                Result.a aVar5 = Result.Companion;
                obj2 = Result.constructor-impl(kotlin.c.a(th));
            }
            return Result.box-impl(obj2);
        }
    }

    public Y(o0 o0Var, String str, p0 p0Var, s sVar) {
        this.a = o0Var;
        this.b = str;
        this.c = p0Var;
        this.f195d = sVar;
    }

    public abstract Self a();

    public abstract byte[] b();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public /* synthetic */ Y(o0 o0Var, String str, p0 p0Var, s sVar, int i, wh.i iVar) {
        this(o0Var, str, p0Var, (i & 8) != 0 ? BidMachineAnalytics.INSTANCE.getEncryptionManager$bidmachine_android_sdk_bh_3_3_0() : sVar);
    }

    private final int b(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x008c */
    public final void a(String str, byte[] bArr) throws Throwable {
        Throwable th;
        String headerField;
        Throwable th2;
        HttpURLConnection httpURLConnection = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            wh.p.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                this.a.a(httpURLConnection2);
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.setConnectTimeout(40000);
                httpURLConnection2.setReadTimeout(40000);
                s sVar = this.f195d;
                if (sVar != null) {
                    httpURLConnection2.setRequestProperty("bm-data", Base64.encodeToString(sVar.a().b(), 2));
                }
                if (bArr != null) {
                    if (!(bArr.length == 0)) {
                        httpURLConnection2.setDoOutput(true);
                        try {
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                            try {
                                bufferedOutputStream2.write(bArr);
                                s0.a(bufferedOutputStream2);
                                s0.a(bufferedOutputStream2);
                            } catch (Throwable th3) {
                                th2 = th3;
                                bufferedOutputStream = bufferedOutputStream2;
                                if (bufferedOutputStream != null) {
                                    Result.box-impl(s0.a(bufferedOutputStream));
                                }
                                if (bufferedOutputStream != null) {
                                    Result.box-impl(s0.a(bufferedOutputStream));
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                        }
                    }
                }
                int iB = b(httpURLConnection2);
                if (iB == 200 || iB == 204) {
                    a(httpURLConnection2);
                    return;
                }
                if (iB != 305 && iB != 307 && iB != 308) {
                    switch (iB) {
                        case 301:
                        case 302:
                        case 303:
                            headerField = httpURLConnection2.getHeaderField("Location");
                            if (headerField != null) {
                                a(headerField, bArr);
                                a(httpURLConnection2);
                                return;
                            }
                            break;
                    }
                } else {
                    headerField = httpURLConnection2.getHeaderField("Location");
                    if (headerField != null && headerField.length() > 0) {
                        a(headerField, bArr);
                        a(httpURLConnection2);
                        return;
                    }
                }
                throw new IllegalStateException(("Invalid response code: " + iB).toString());
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
                a(httpURLConnection);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    private final Object a(URLConnection uRLConnection) {
        try {
            Result.a aVar = Result.Companion;
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).disconnect();
            }
            return Result.constructor-impl(ih.s.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] a(s sVar, byte[] bArr) {
        if (bArr != null) {
            return t.a(bArr, sVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object a(mh.c<? super Result<? extends Self>> cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i = bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.c = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objG = bVar.a;
        Object objF = nh.a.f();
        int i2 = bVar.c;
        if (i2 == 0) {
            kotlin.c.b(objG);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            c cVar2 = new c(this, null);
            bVar.c = 1;
            objG = hi.h.g(coroutineDispatcherC, cVar2, bVar);
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(objG);
        }
        return ((Result) objG).unbox-impl();
    }
}
