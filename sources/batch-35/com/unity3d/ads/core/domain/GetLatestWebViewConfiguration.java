package com.unity3d.ads.core.domain;

import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: GetLatestWebViewConfiguration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class GetLatestWebViewConfiguration {
    private final WebviewConfigurationDataSource webviewConfigurationDataSource;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.GetLatestWebViewConfiguration$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetLatestWebViewConfiguration.kt */
    @d(c = "com.unity3d.ads.core.domain.GetLatestWebViewConfiguration", f = "GetLatestWebViewConfiguration.kt", l = {17, 33}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetLatestWebViewConfiguration.this.invoke(null, null, null, null, this);
        }
    }

    public GetLatestWebViewConfiguration(WebviewConfigurationDataSource webviewConfigurationDataSource) {
        p.g(webviewConfigurationDataSource, "webviewConfigurationDataSource");
        this.webviewConfigurationDataSource = webviewConfigurationDataSource;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invoke(String str, Integer num, List<String> list, String str2, c<? super WebViewConfiguration> cVar) {
        AnonymousClass1 anonymousClass1;
        GetLatestWebViewConfiguration getLatestWebViewConfiguration;
        WebViewConfiguration webViewConfiguration;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = (String) anonymousClass1.L$4;
                list = (List) anonymousClass1.L$3;
                num = (Integer) anonymousClass1.L$2;
                str = (String) anonymousClass1.L$1;
                getLatestWebViewConfiguration = (GetLatestWebViewConfiguration) anonymousClass1.L$0;
                kotlin.c.b(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                webViewConfiguration = (WebViewConfiguration) anonymousClass1.L$0;
                kotlin.c.b(obj);
            }
            return webViewConfiguration;
        }
        kotlin.c.b(obj);
        WebviewConfigurationDataSource webviewConfigurationDataSource = this.webviewConfigurationDataSource;
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = str;
        anonymousClass1.L$2 = num;
        anonymousClass1.L$3 = list;
        anonymousClass1.L$4 = str2;
        anonymousClass1.label = 1;
        obj = webviewConfigurationDataSource.get(anonymousClass1);
        if (obj == objF) {
            return objF;
        }
        getLatestWebViewConfiguration = this;
        WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore = (WebviewConfigurationStore.WebViewConfigurationStore) obj;
        int version = webViewConfigurationStore.getVersion();
        String entryPoint = webViewConfigurationStore.getEntryPoint();
        p.f(entryPoint, "it.entryPoint");
        List additionalFilesList = webViewConfigurationStore.getAdditionalFilesList();
        p.f(additionalFilesList, "it.additionalFilesList");
        String type = webViewConfigurationStore.getType();
        p.f(type, "it.type");
        WebViewConfiguration webViewConfiguration2 = new WebViewConfiguration(version, entryPoint, additionalFilesList, type);
        if (str == null && num == null && list == null && str2 == null) {
            return webViewConfiguration2;
        }
        int iIntValue = num != null ? num.intValue() : webViewConfiguration2.getVersion();
        if (str == null) {
            str = webViewConfiguration2.getEntryPoint();
        }
        if (list == null) {
            list = webViewConfiguration2.getAdditionalFiles();
        }
        if (str2 == null) {
            str2 = webViewConfiguration2.getType();
        }
        WebViewConfiguration webViewConfiguration3 = new WebViewConfiguration(iIntValue, str, list, str2);
        if (p.b(webViewConfiguration3, webViewConfiguration2)) {
            return webViewConfiguration3;
        }
        WebviewConfigurationDataSource webviewConfigurationDataSource2 = getLatestWebViewConfiguration.webviewConfigurationDataSource;
        WebviewConfigurationStore.WebViewConfigurationStore.Builder builderNewBuilder = WebviewConfigurationStore.WebViewConfigurationStore.newBuilder();
        builderNewBuilder.setVersion(webViewConfiguration3.getVersion());
        builderNewBuilder.setEntryPoint(webViewConfiguration3.getEntryPoint());
        builderNewBuilder.addAllAdditionalFiles(webViewConfiguration3.getAdditionalFiles());
        builderNewBuilder.setType(webViewConfiguration3.getType());
        GeneratedMessageLite generatedMessageLiteBuild = builderNewBuilder.build();
        p.f(generatedMessageLiteBuild, "newBuilder().apply {\n   …                }.build()");
        anonymousClass1.L$0 = webViewConfiguration3;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.label = 2;
        if (webviewConfigurationDataSource2.set((WebviewConfigurationStore.WebViewConfigurationStore) generatedMessageLiteBuild, anonymousClass1) == objF) {
            return objF;
        }
        webViewConfiguration = webViewConfiguration3;
        return webViewConfiguration;
    }
}
