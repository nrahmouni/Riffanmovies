package com.unity3d.ads.core.data.datasource;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import ih.s;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import nh.a;
import oh.d;
import vh.q;
import wh.p;

/* JADX INFO: compiled from: WebviewConfigurationDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WebviewConfigurationDataSource {
    private final DataStore<WebviewConfigurationStore.WebViewConfigurationStore> webviewConfigurationStore;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebviewConfigurationDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$get$2", f = "WebviewConfigurationDataSource.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements q<c<? super WebviewConfigurationStore.WebViewConfigurationStore>, Throwable, mh.c<? super s>, Object> {
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public AnonymousClass2(mh.c<? super AnonymousClass2> cVar) {
            super(3, cVar);
        }

        public final Object invoke(c<? super WebviewConfigurationStore.WebViewConfigurationStore> cVar, Throwable th, mh.c<? super s> cVar2) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar2);
            anonymousClass2.L$0 = cVar;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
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
                c cVar = (c) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (th instanceof CorruptionException) {
                    WebviewConfigurationStore.WebViewConfigurationStore defaultInstance = WebviewConfigurationStore.WebViewConfigurationStore.getDefaultInstance();
                    p.f(defaultInstance, "getDefaultInstance()");
                    this.L$0 = null;
                    this.label = 1;
                    if (cVar.emit(defaultInstance, this) == objF) {
                        return objF;
                    }
                } else {
                    throw th;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebviewConfigurationDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$set$2", f = "WebviewConfigurationDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00292 extends SuspendLambda implements vh.p<WebviewConfigurationStore.WebViewConfigurationStore, mh.c<? super WebviewConfigurationStore.WebViewConfigurationStore>, Object> {
        public final /* synthetic */ WebviewConfigurationStore.WebViewConfigurationStore $data;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00292(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, mh.c<? super C00292> cVar) {
            super(2, cVar);
            this.$data = webViewConfigurationStore;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            return new C00292(this.$data, cVar);
        }

        public final Object invoke(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, mh.c<? super WebviewConfigurationStore.WebViewConfigurationStore> cVar) {
            return ((C00292) create(webViewConfigurationStore, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                return this.$data;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public WebviewConfigurationDataSource(DataStore<WebviewConfigurationStore.WebViewConfigurationStore> dataStore) {
        p.g(dataStore, "webviewConfigurationStore");
        this.webviewConfigurationStore = dataStore;
    }

    public final Object get(mh.c<? super WebviewConfigurationStore.WebViewConfigurationStore> cVar) {
        return ki.d.r(ki.d.f(this.webviewConfigurationStore.getData(), new AnonymousClass2(null)), cVar);
    }

    public final Object set(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, mh.c<? super s> cVar) {
        Object objUpdateData = this.webviewConfigurationStore.updateData(new C00292(webViewConfigurationStore, null), cVar);
        return objUpdateData == a.f() ? objUpdateData : s.a;
    }
}
