package com.unity3d.ads.core.data.datasource;

import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import hi.h;
import hi.i0;
import ih.s;
import java.io.File;
import java.io.IOException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import th.g;
import th.i;
import vh.p;

/* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidRemoteCacheDataSource implements CacheDataSource {
    private final CreateFile createFile;
    private final GetFileExtensionFromUrl getFileExtensionFromUrl;
    private final HttpClient httpClient;
    private final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource", f = "AndroidRemoteCacheDataSource.kt", l = {57, 65}, m = "getFile")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidRemoteCacheDataSource.this.getFile(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$saveToCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$saveToCache$2", f = "AndroidRemoteCacheDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super Object>, Object> {
        public final /* synthetic */ Object $body;
        public final /* synthetic */ File $dest;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, File file, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$body = obj;
            this.$dest = file;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.$body, this.$dest, cVar);
        }

        public final Object invoke(i0 i0Var, c<Object> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                Object obj2 = this.$body;
                if (obj2 instanceof File) {
                    i.s((File) obj2, this.$dest, true, 0, 4, null);
                    return oh.a.a(((File) this.$body).delete());
                }
                if (obj2 instanceof byte[]) {
                    this.$dest.createNewFile();
                    g.l(this.$dest, (byte[]) this.$body);
                    return s.a;
                }
                String simpleName = null;
                if (obj2 instanceof String) {
                    this.$dest.createNewFile();
                    g.n(this.$dest, (String) this.$body, null, 2, null);
                    return s.a;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Unknown body type ");
                Object obj3 = this.$body;
                if (obj3 != null) {
                    simpleName = obj3.getClass().getSimpleName();
                }
                sb.append(simpleName);
                throw new IllegalStateException(sb.toString().toString());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AndroidRemoteCacheDataSource(CoroutineDispatcher coroutineDispatcher, CreateFile createFile, GetFileExtensionFromUrl getFileExtensionFromUrl, HttpClient httpClient) {
        wh.p.g(coroutineDispatcher, "ioDispatcher");
        wh.p.g(createFile, "createFile");
        wh.p.g(getFileExtensionFromUrl, "getFileExtensionFromUrl");
        wh.p.g(httpClient, "httpClient");
        this.ioDispatcher = coroutineDispatcher;
        this.createFile = createFile;
        this.getFileExtensionFromUrl = getFileExtensionFromUrl;
        this.httpClient = httpClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadFile(String str, Integer num, c<? super HttpResponse> cVar) {
        return this.httpClient.execute(new HttpRequest(str, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, num != null ? num.intValue() : Integer.MAX_VALUE, 65534, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveToCache(File file, Object obj, c<? super s> cVar) {
        Object objG = h.g(this.ioDispatcher, new AnonymousClass2(obj, file, null), cVar);
        return objG == a.f() ? objG : s.a;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0114 */
    /* JADX WARN: Code duplicated, block: B:54:0x011e */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 */
    /* JADX WARN: Code duplicated, block: B:59:0x012f */
    /* JADX WARN: Code duplicated, block: B:60:0x0134 */
    /* JADX WARN: Code duplicated, block: B:7:0x001b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.unity3d.services.core.network.model.HttpResponse] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$1, mh.c] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public Object getFile(File file, String str, String str2, Integer num, c<? super CacheResult> cVar) {
        ?? anonymousClass1;
        Throwable th;
        Object obj;
        ?? r8;
        ?? r7;
        ?? r6;
        ?? r4;
        ?? r2;
        ?? r3;
        ?? r9;
        Object obj2;
        ?? r5;
        ?? r10;
        Throwable th2;
        int iIntValue;
        File file2;
        String str3;
        ?? r11;
        String str4;
        Object obj3;
        ?? r12;
        ?? r13 = num;
        if (cVar instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) cVar;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
                anonymousClass1 = anonymousClass2;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj4 = anonymousClass1.result;
        Object objF = a.f();
        ?? r14 = anonymousClass1.label;
        ?? r15 = 2;
        ?? r16 = 1;
        try {
            try {
                if (r14 != 0) {
                    if (r14 == 1) {
                        Integer num2 = (Integer) anonymousClass1.L$4;
                        str4 = (String) anonymousClass1.L$3;
                        str3 = (String) anonymousClass1.L$2;
                        File file3 = (File) anonymousClass1.L$1;
                        AndroidRemoteCacheDataSource androidRemoteCacheDataSource = (AndroidRemoteCacheDataSource) anonymousClass1.L$0;
                        kotlin.c.b(obj4);
                        r12 = num2;
                        obj3 = obj4;
                        file2 = file3;
                        r11 = androidRemoteCacheDataSource;
                    } else {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        File file4 = (File) anonymousClass1.L$5;
                        objF = (String) anonymousClass1.L$4;
                        HttpResponse httpResponse = (HttpResponse) anonymousClass1.L$3;
                        Integer num3 = (Integer) anonymousClass1.L$2;
                        String str5 = (String) anonymousClass1.L$1;
                        String str6 = (String) anonymousClass1.L$0;
                        kotlin.c.b(obj4);
                        r13 = file4;
                        anonymousClass1 = str6;
                        r14 = httpResponse;
                        r15 = num3;
                        r16 = str5;
                    }
                    obj = Result.constructor-impl(s.a);
                    r2 = r13;
                    r4 = anonymousClass1;
                    r6 = r14;
                    r7 = r15;
                    r8 = r16;
                    r3 = r6;
                    r9 = r2;
                    obj2 = objF;
                    r5 = r4;
                    r10 = r8;
                    th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        return new CacheResult.Failure(CacheError.FILE_STATE_WRONG, CacheSource.REMOTE, th2);
                    }
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    ?? r17 = obj2;
                    long contentSize = r3.getContentSize();
                    String protocol = r3.getProtocol();
                    if (r7 != 0) {
                        iIntValue = r7.intValue();
                    } else {
                        iIntValue = Integer.MAX_VALUE;
                    }
                    return new CacheResult.Success(new CachedFile("", r10, r5, r9, r17, contentSize, protocol, iIntValue), CacheSource.REMOTE);
                }
                kotlin.c.b(obj4);
                if (str2 == null) {
                    return new CacheResult.Failure(CacheError.MALFORMED_URL, CacheSource.REMOTE, null, 4, null);
                }
                anonymousClass1.L$0 = this;
                file2 = file;
                anonymousClass1.L$1 = file2;
                str3 = str;
                anonymousClass1.L$2 = str3;
                anonymousClass1.L$3 = str2;
                anonymousClass1.L$4 = r13;
                anonymousClass1.label = 1;
                Object objDownloadFile = downloadFile(str2, r13, anonymousClass1);
                if (objDownloadFile == objF) {
                    return objF;
                }
                r11 = this;
                str4 = str2;
                obj3 = objDownloadFile;
                r12 = r13;
                HttpResponse httpResponse2 = (HttpResponse) obj3;
                String strInvoke = str4.length() == 0 ? null : r11.getFileExtensionFromUrl.invoke(str4);
                if (!HttpResponseKt.isSuccessful(httpResponse2)) {
                    return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, null, 4, null);
                }
                File fileInvoke = r11.createFile.invoke(file2, str3);
                try {
                    Result.a aVar = Result.Companion;
                    Object body = httpResponse2.getBody();
                    anonymousClass1.L$0 = str3;
                    anonymousClass1.L$1 = str4;
                    anonymousClass1.L$2 = r12;
                    anonymousClass1.L$3 = httpResponse2;
                    anonymousClass1.L$4 = strInvoke;
                    anonymousClass1.L$5 = fileInvoke;
                    anonymousClass1.label = 2;
                    if (r11.saveToCache(fileInvoke, body, anonymousClass1) == objF) {
                        return objF;
                    }
                    anonymousClass1 = str3;
                    objF = strInvoke;
                    r15 = r12;
                    r14 = httpResponse2;
                    r16 = str4;
                    r13 = fileInvoke;
                    obj = Result.constructor-impl(s.a);
                    r2 = r13;
                    r4 = anonymousClass1;
                    r6 = r14;
                    r7 = r15;
                    r8 = r16;
                    r3 = r6;
                    r9 = r2;
                    obj2 = objF;
                    r5 = r4;
                    r10 = r8;
                    th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        return new CacheResult.Failure(CacheError.FILE_STATE_WRONG, CacheSource.REMOTE, th2);
                    }
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    ?? r18 = obj2;
                    long contentSize2 = r3.getContentSize();
                    String protocol2 = r3.getProtocol();
                    if (r7 != 0) {
                        iIntValue = r7.intValue();
                    } else {
                        iIntValue = Integer.MAX_VALUE;
                    }
                    return new CacheResult.Success(new CachedFile("", r10, r5, r9, r18, contentSize2, protocol2, iIntValue), CacheSource.REMOTE);
                } catch (Throwable th3) {
                    th = th3;
                    anonymousClass1 = str3;
                    objF = strInvoke;
                    r15 = r12;
                    r14 = httpResponse2;
                    r16 = str4;
                    r13 = fileInvoke;
                    Result.a aVar2 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                    r2 = r13;
                    r4 = anonymousClass1;
                    r6 = r14;
                    r7 = r15;
                    r8 = r16;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e2) {
            return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, e2);
        }
    }
}
