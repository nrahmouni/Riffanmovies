package com.unity3d.services.ads.token;

import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.device.reader.GameSessionIdReader;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderBuilder;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import ih.h;
import ih.s;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ki.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import org.json.JSONArray;
import org.json.JSONException;
import wh.p;

/* JADX INFO: compiled from: InMemoryTokenStorage.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class InMemoryTokenStorage implements TokenStorage, IServiceComponent {
    private final h asyncTokenStorage$delegate;
    private final ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();
    private final ki.h<Integer> accessCounter = r.a(-1);
    private final ki.h<String> initToken = r.a(null);
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    private final AsyncTokenStorage getAsyncTokenStorage() {
        return (AsyncTokenStorage) this.asyncTokenStorage$delegate.getValue();
    }

    public void appendTokens(JSONArray jSONArray) throws JSONException {
        p.g(jSONArray, "tokens");
        this.accessCounter.a(-1, 0);
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            this.queue.add(jSONArray.getString(i2));
        }
        if (length > 0) {
            triggerTokenAvailable(false);
            getAsyncTokenStorage().onTokenAvailable();
        }
    }

    public void createTokens(JSONArray jSONArray) throws JSONException {
        p.g(jSONArray, "tokens");
        deleteTokens();
        appendTokens(jSONArray);
    }

    public void deleteTokens() {
        Object value;
        this.queue.clear();
        ki.h<Integer> hVar = this.accessCounter;
        do {
            value = hVar.getValue();
            ((Number) value).intValue();
        } while (!hVar.a(value, -1));
    }

    public s getNativeGeneratedToken() {
        new NativeTokenGenerator(this.executorService, new DeviceInfoReaderBuilder(new ConfigurationReader(), PrivacyConfigStorage.getInstance(), GameSessionIdReader.getInstance()), null).generateToken(new a());
        return s.a;
    }

    public String getToken() {
        Object value;
        Number number;
        if (((Number) this.accessCounter.getValue()).intValue() == -1) {
            return (String) this.initToken.getValue();
        }
        if (this.queue.isEmpty()) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.TOKEN, TokenEvent.QUEUE_EMPTY, new Object[0]);
            return null;
        }
        ki.h<Integer> hVar = this.accessCounter;
        do {
            value = hVar.getValue();
            number = (Number) value;
        } while (!hVar.a(value, Integer.valueOf(number.intValue() + 1)));
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.TOKEN, TokenEvent.TOKEN_ACCESS, new Object[]{Integer.valueOf(number.intValue())});
        return this.queue.poll();
    }

    public void setInitToken(String str) {
        Object value;
        if (str == null) {
            return;
        }
        ki.h<String> hVar = this.initToken;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, str));
        triggerTokenAvailable(true);
        getAsyncTokenStorage().onTokenAvailable();
    }

    public InMemoryTokenStorage() {
        final String str = "";
        this.asyncTokenStorage$delegate = b.a(LazyThreadSafetyMode.NONE, new vh.a<AsyncTokenStorage>() { // from class: com.unity3d.services.ads.token.InMemoryTokenStorage$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.ads.token.AsyncTokenStorage, java.lang.Object] */
            public final AsyncTokenStorage invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, wh.s.b(AsyncTokenStorage.class));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_nativeGeneratedToken_$lambda$2(String str) {
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.TOKEN, TokenEvent.TOKEN_NATIVE_DATA, new Object[]{str});
    }

    private final void triggerTokenAvailable(boolean z) {
        InitializeEventsMetricSender.getInstance().sdkTokenDidBecomeAvailableWithConfig(z);
    }

    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }
}
