package com.unity3d.ads.core.domain;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import hi.h;
import hi.i0;
import ih.s;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import jh.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import org.json.JSONArray;
import vh.p;

/* JADX INFO: compiled from: AndroidExecuteAdViewerRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidExecuteAdViewerRequest implements ExecuteAdViewerRequest {
    private final GetCachedAsset getCachedAsset;
    private final HttpClient httpClient;
    private final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: compiled from: AndroidExecuteAdViewerRequest.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RequestType.values().length];
            try {
                iArr[RequestType.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestType.HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestType.POST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidExecuteAdViewerRequest.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest$invoke$2", f = "AndroidExecuteAdViewerRequest.kt", l = {29}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ Object[] $parameters;
        public final /* synthetic */ RequestType $type;
        public int label;
        public final /* synthetic */ AndroidExecuteAdViewerRequest this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object[] objArr, AndroidExecuteAdViewerRequest androidExecuteAdViewerRequest, RequestType requestType, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$parameters = objArr;
            this.this$0 = androidExecuteAdViewerRequest;
            this.$type = requestType;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.$parameters, this.this$0, this.$type, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super HttpResponse> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            WebResourceResponse webResourceResponseInvoke$default;
            InputStream data;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                return obj;
            }
            kotlin.c.b(obj);
            Object objF2 = n.F(this.$parameters, 1);
            byte[] bArrC = null;
            String str = objF2 instanceof String ? (String) objF2 : null;
            if (str == null) {
                str = "";
            }
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            try {
                Result.a aVar = Result.Companion;
                Uri uri = Uri.parse(str);
                wh.p.f(uri, "parse(this)");
                obj2 = Result.constructor-impl(uri);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj2 = Result.constructor-impl(kotlin.c.a(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Uri uri2 = (Uri) obj2;
            if (uri2 != null) {
                if (!(this.$type == RequestType.GET)) {
                    uri2 = null;
                }
                if (uri2 != null && (webResourceResponseInvoke$default = GetCachedAsset.invoke$default(this.this$0.getCachedAsset, uri2, null, 2, null)) != null && (data = webResourceResponseInvoke$default.getData()) != null) {
                    wh.p.f(data, "data");
                    bArrC = th.a.c(data);
                }
            }
            byte[] bArr = bArrC;
            if (bArr != null) {
                return new HttpResponse(bArr, 0, null, null, null, null, 0L, 126, null);
            }
            HttpClient httpClient = this.this$0.httpClient;
            HttpRequest httpRequestCreateRequest = this.this$0.createRequest(this.$type, this.$parameters);
            this.label = 1;
            Object objExecute = httpClient.execute(httpRequestCreateRequest, this);
            return objExecute == objF ? objF : objExecute;
        }
    }

    public AndroidExecuteAdViewerRequest(CoroutineDispatcher coroutineDispatcher, HttpClient httpClient, GetCachedAsset getCachedAsset) {
        wh.p.g(coroutineDispatcher, "ioDispatcher");
        wh.p.g(httpClient, "httpClient");
        wh.p.g(getCachedAsset, "getCachedAsset");
        this.ioDispatcher = coroutineDispatcher;
        this.httpClient = httpClient;
        this.getCachedAsset = getCachedAsset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpRequest createRequest(RequestType requestType, Object[] objArr) {
        Map<String, List<String>> mapH;
        Map<String, List<String>> mapH2;
        String str = (String) n.F(objArr, 1);
        if (!(!(str == null || str.length() == 0))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[requestType.ordinal()];
        if (i == 1 || i == 2) {
            JSONArray jSONArray = (JSONArray) n.F(objArr, 2);
            Integer num = (Integer) n.F(objArr, 3);
            Integer num2 = (Integer) n.F(objArr, 4);
            if (jSONArray == null || (mapH = JSONArrayExtensionsKt.getHeadersMap(jSONArray)) == null) {
                mapH = kotlin.collections.a.h();
            }
            return new HttpRequest(str, null, requestType, null, mapH, null, null, null, null, num != null ? num.intValue() : 30000, num2 != null ? num2.intValue() : 30000, 0, 0, false, null, null, 0, 129514, null);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String str2 = (String) n.F(objArr, 2);
        JSONArray jSONArray2 = (JSONArray) n.F(objArr, 3);
        Integer num3 = (Integer) n.F(objArr, 4);
        Integer num4 = (Integer) n.F(objArr, 5);
        if (jSONArray2 == null || (mapH2 = JSONArrayExtensionsKt.getHeadersMap(jSONArray2)) == null) {
            mapH2 = kotlin.collections.a.h();
        }
        return new HttpRequest(str, null, requestType, str2, mapH2, null, null, null, null, num3 != null ? num3.intValue() : 30000, num4 != null ? num4.intValue() : 30000, 0, 0, false, null, null, 0, 129506, null);
    }

    public Object invoke(RequestType requestType, Object[] objArr, c<? super HttpResponse> cVar) {
        return h.g(this.ioDispatcher, new AnonymousClass2(objArr, this, requestType, null), cVar);
    }
}
