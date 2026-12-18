package io.bidmachine.util.network;

import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import hi.i2;
import hi.u0;
import ih.s;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.taskmanager.CancelableTask;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import io.bidmachine.util.taskmanager.coroutine.NetworkTaskManager;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: NetworkRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NetworkRequest<ResponseType> {
    public static final String HEADER_USER_AGENT = "User-Agent";
    private static final int MAX_CONNECTION_COUNT = 20;
    private final Integer connectTimeoutMs;
    private int connectionCount;
    private final Map<String, String> headers;
    private final AtomicBoolean isDataReceived;
    private final AtomicBoolean isDestroyed;
    private final AtomicBoolean isNotified;
    private final AtomicBoolean isSend;
    private TaskManager lastTaskManager;
    private final Listener<ResponseType> listener;
    private final Method method;
    private CancelableTask processTask;
    private final Map<String, String> queryParameters;
    private final Integer readTimeoutMs;
    private final Redirect redirect;
    private byte[] requestData;
    private final RequestProcessor requestProcessor;
    private final ResponseProcessor<ResponseType> responseProcessor;
    private final Long timeoutMs;
    private CancelableTask timeoutTask;
    private final String url;
    public static final Companion Companion = new Companion(null);
    private static final TaskManager TASK_MANAGER = new NetworkTaskManager();
    private static final TaskManager TIME_OUT_TASK_MANAGER = new CoroutineTaskManager(new kotlinx.coroutines.b("NetworkTimeOutTaskManager").plus(i2.b(null, 1, null)).plus(u0.b()));

    /* JADX INFO: compiled from: NetworkRequest.kt */
    public static final class Builder<ResponseType> {
        private Integer connectTimeoutMs;
        private final Map<String, String> headers;
        private Listener<ResponseType> listener;
        private final Method method;
        private final Map<String, String> queryParameters;
        private Integer readTimeoutMs;
        private Redirect redirect;
        private RequestProcessor requestProcessor;
        private ResponseProcessor<ResponseType> responseProcessor;
        private Long timeoutMs;
        private final String url;

        public final NetworkRequest<ResponseType> send() {
            return send$default(this, null, 1, null);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0010 */
        public final Builder<ResponseType> setUserAgentHeader(String str) {
            boolean z;
            if (str != null) {
                z = str.length() > 0;
            }
            if (z) {
                addHeader(NetworkRequest.HEADER_USER_AGENT, str);
            }
            return this;
        }

        public Builder(String str, Method method) {
            p.g(str, "url");
            p.g(method, "method");
            this.url = str;
            this.method = method;
            this.headers = new HashMap();
            this.queryParameters = new HashMap();
            this.redirect = Redirect.Manual;
        }

        public static /* synthetic */ NetworkRequest send$default(Builder builder, TaskManager taskManager, int i, Object obj) {
            if ((i & 1) != 0) {
                taskManager = NetworkRequest.TASK_MANAGER;
            }
            return builder.send(taskManager);
        }

        public final Builder<ResponseType> addHeader(String str, String str2) {
            p.g(str, "key");
            p.g(str2, "value");
            this.headers.put(str, str2);
            return this;
        }

        public final Builder<ResponseType> addQueryParameter(String str, String str2) {
            p.g(str, "key");
            p.g(str2, "value");
            this.queryParameters.put(str, str2);
            return this;
        }

        public final NetworkRequest<ResponseType> build() {
            return new NetworkRequest<>(this.url, this.method, this.headers, this.queryParameters, this.redirect, this.timeoutMs, this.connectTimeoutMs, this.readTimeoutMs, this.requestProcessor, this.responseProcessor, this.listener);
        }

        public final NetworkRequest<ResponseType> send(TaskManager taskManager) {
            p.g(taskManager, "taskManager");
            NetworkRequest<ResponseType> networkRequestBuild = build();
            networkRequestBuild.send(taskManager);
            return networkRequestBuild;
        }

        public final Builder<ResponseType> setConnectTimeoutMs(Integer num) {
            this.connectTimeoutMs = num;
            return this;
        }

        public final Builder<ResponseType> setHeaders(Map<String, String> map) {
            UtilsKt.setSafely(this.headers, map);
            return this;
        }

        public final Builder<ResponseType> setListener(Listener<ResponseType> listener) {
            this.listener = listener;
            return this;
        }

        public final Builder<ResponseType> setQueryParameters(Map<String, String> map) {
            UtilsKt.setSafely(this.queryParameters, map);
            return this;
        }

        public final Builder<ResponseType> setReadTimeoutMs(Integer num) {
            this.readTimeoutMs = num;
            return this;
        }

        public final Builder<ResponseType> setRedirect(Redirect redirect) {
            p.g(redirect, "redirect");
            this.redirect = redirect;
            return this;
        }

        public final Builder<ResponseType> setRequestProcessor(RequestProcessor requestProcessor) {
            this.requestProcessor = requestProcessor;
            return this;
        }

        public final Builder<ResponseType> setResponseProcessor(ResponseProcessor<ResponseType> responseProcessor) {
            this.responseProcessor = responseProcessor;
            return this;
        }

        public final Builder<ResponseType> setTimeoutMs(Long l) {
            this.timeoutMs = l;
            return this;
        }

        public final NetworkRequest<ResponseType> sendSync() {
            NetworkRequest<ResponseType> networkRequestBuild = build();
            networkRequestBuild.sendSync();
            return networkRequestBuild;
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    public interface Listener<ResponseType> {
        void onError(NetworkError networkError);

        void onSuccess(ResponseType responsetype);
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    public final class a extends CancelableTask {
        public a() {
        }

        public void runTask() {
            NetworkRequest.this.sendInternal();
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    public final class b extends CancelableTask {
        public b() {
        }

        public void runTask() {
            NetworkRequest.this.processTimeout();
        }
    }

    public NetworkRequest(String str, Method method, Map<String, String> map, Map<String, String> map2, Redirect redirect, Long l, Integer num, Integer num2, RequestProcessor requestProcessor, ResponseProcessor<ResponseType> responseProcessor, Listener<ResponseType> listener) {
        p.g(str, "url");
        p.g(method, "method");
        p.g(map, "headers");
        p.g(map2, "queryParameters");
        p.g(redirect, "redirect");
        this.url = str;
        this.method = method;
        this.headers = map;
        this.queryParameters = map2;
        this.redirect = redirect;
        this.timeoutMs = l;
        this.connectTimeoutMs = num;
        this.readTimeoutMs = num2;
        this.requestProcessor = requestProcessor;
        this.responseProcessor = responseProcessor;
        this.listener = listener;
        this.isSend = new AtomicBoolean(false);
        this.isNotified = new AtomicBoolean(false);
        this.isDestroyed = new AtomicBoolean(false);
        this.isDataReceived = new AtomicBoolean(false);
    }

    private final void notifyError(boolean z, Throwable th) {
        notifyError(z, new NetworkError(th));
    }

    public static /* synthetic */ void notifyError$default(NetworkRequest networkRequest, boolean z, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        networkRequest.notifyError(z, th);
    }

    public static /* synthetic */ void notifyWithAction$default(NetworkRequest networkRequest, boolean z, l lVar, int i, Object obj) {
        Listener listener;
        if ((i & 1) != 0) {
            z = false;
        }
        if (networkRequest.isNotified.compareAndSet(false, true) || z) {
            if ((!networkRequest.isDestroyed() || z) && (listener = networkRequest.getListener()) != null) {
                lVar.invoke(listener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void sendInternal() {
        Throwable th;
        HttpURLConnection httpURLConnectionOpenConnection;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionOpenConnection = openConnection(new URL(NetworkUtils.appendQueryParameters(this.url, this.queryParameters)));
            try {
                if (isDestroyed()) {
                    NetworkUtilsKt.disconnectSafely(httpURLConnectionOpenConnection);
                    return;
                }
                int responseCode = httpURLConnectionOpenConnection.getResponseCode();
                if (isDestroyed()) {
                    NetworkUtilsKt.disconnectSafely(httpURLConnectionOpenConnection);
                    return;
                }
                if (responseCode == 200) {
                    ResponseProcessor<ResponseType> responseProcessor = this.responseProcessor;
                    notifySuccess(responseProcessor != null ? responseProcessor.process(httpURLConnectionOpenConnection) : null);
                } else if (responseCode != 204) {
                    notifyError$default((NetworkRequest) this, false, (Throwable) new IllegalResponseException(responseCode), 1, (Object) null);
                } else {
                    notifySuccess(null);
                }
            } catch (RequestInDestroyedStateException unused) {
                httpURLConnection = httpURLConnectionOpenConnection;
                NetworkUtilsKt.disconnectSafely(httpURLConnection);
            } catch (Throwable th2) {
                th = th2;
                try {
                    notifyError$default((NetworkRequest) this, false, th, 1, (Object) null);
                } finally {
                    NetworkUtilsKt.disconnectSafely(httpURLConnectionOpenConnection);
                }
            }
        } catch (RequestInDestroyedStateException unused2) {
        } catch (Throwable th3) {
            th = th3;
            httpURLConnectionOpenConnection = null;
        }
    }

    @AnyThread
    public final void send() {
        send$default(this, null, 1, null);
    }

    private final void notifyError(boolean z, NetworkError networkError) {
        Listener<ResponseType> listener;
        if (this.isNotified.compareAndSet(false, true) || z) {
            if ((!isDestroyed() || z) && (listener = getListener()) != null) {
                listener.onError(networkError);
            }
        }
    }

    public static /* synthetic */ void notifyError$default(NetworkRequest networkRequest, boolean z, NetworkError networkError, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        networkRequest.notifyError(z, networkError);
    }

    private final HttpURLConnection openConnection(URL url) throws Throwable {
        Throwable th;
        boolean z = true;
        int i = this.connectionCount + 1;
        this.connectionCount = i;
        if (i > MAX_CONNECTION_COUNT) {
            throw new IllegalStateException("The maximum number of connections for one request has been reached");
        }
        if (isDestroyed()) {
            throw new RequestInDestroyedStateException();
        }
        HttpURLConnection httpURLConnection = null;
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            p.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(this.redirect == Redirect.Native);
            httpURLConnection2.setDoInput(true);
            httpURLConnection2.setUseCaches(false);
            httpURLConnection2.setAllowUserInteraction(false);
            try {
                RequestProcessor requestProcessor = this.requestProcessor;
                if (requestProcessor != null) {
                    requestProcessor.setupConnection(httpURLConnection2);
                }
                httpURLConnection2.setRequestMethod(this.method.getNetworkName());
                for (Map.Entry<String, String> entry : this.headers.entrySet()) {
                    httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
                Integer num = this.connectTimeoutMs;
                if (num != null && num.intValue() >= 0) {
                    httpURLConnection2.setConnectTimeout(this.connectTimeoutMs.intValue());
                }
                Integer num2 = this.readTimeoutMs;
                if (num2 != null && num2.intValue() >= 0) {
                    httpURLConnection2.setReadTimeout(this.readTimeoutMs.intValue());
                }
                if (this.isDataReceived.compareAndSet(false, true)) {
                    RequestProcessor requestProcessor2 = this.requestProcessor;
                    this.requestData = requestProcessor2 != null ? requestProcessor2.getBody() : null;
                }
                byte[] bArr = this.requestData;
                if (bArr != null) {
                    httpURLConnection2.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    p.f(outputStream, "httpURLConnection.outputStream");
                    BufferedOutputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192);
                    try {
                        bufferedOutputStream.write(bArr);
                        s sVar = s.a;
                        th.b.a(bufferedOutputStream, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th.b.a(bufferedOutputStream, th2);
                            throw th3;
                        }
                    }
                }
                if (isDestroyed()) {
                    throw new RequestInDestroyedStateException();
                }
                if (this.redirect == Redirect.Manual) {
                    int responseCode = httpURLConnection2.getResponseCode();
                    switch (responseCode) {
                        case 301:
                        case 302:
                        case 303:
                        case 305:
                        case 307:
                        case 308:
                            String headerField = httpURLConnection2.getHeaderField("Location");
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            if (headerField != null && headerField.length() != 0) {
                                z = false;
                            }
                            if (z) {
                                throw new IllegalArgumentException("Location header url could not be null or empty when server responds with " + responseCode + " code");
                            }
                            URL url2 = new URL(url, headerField);
                            if (NetworkUtilsKt.isHttp(url2)) {
                                return openConnection(url2);
                            }
                            throw new IllegalArgumentException("Location header url is not http or https, but has " + url2.getProtocol() + " protocol");
                        case 304:
                        case 306:
                        default:
                            break;
                    }
                }
                return httpURLConnection2;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                NetworkUtilsKt.disconnectSafely(httpURLConnection);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processTimeout$lambda$9(NetworkRequest networkRequest) {
        p.g(networkRequest, "this$0");
        networkRequest.notifyError(true, new NetworkError(new TimeoutException("NetworkRequest timeout reached")));
    }

    public static /* synthetic */ void send$default(NetworkRequest networkRequest, TaskManager taskManager, int i, Object obj) {
        if ((i & 1) != 0) {
            taskManager = TASK_MANAGER;
        }
        networkRequest.send(taskManager);
    }

    private final void stopTimeout() {
        CancelableTask cancelableTask = this.timeoutTask;
        if (cancelableTask != null) {
            TIME_OUT_TASK_MANAGER.cancel(cancelableTask);
        }
        this.timeoutTask = null;
    }

    public final void destroy() {
        TaskManager taskManager;
        this.isDestroyed.set(true);
        stopTimeout();
        CancelableTask cancelableTask = this.processTask;
        if (cancelableTask != null && (taskManager = this.lastTaskManager) != null) {
            taskManager.cancel(cancelableTask);
        }
        this.lastTaskManager = null;
        this.processTask = null;
        this.requestData = null;
    }

    public final Integer getConnectTimeoutMs() {
        return this.connectTimeoutMs;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Listener<ResponseType> getListener() {
        return this.listener;
    }

    public final Method getMethod() {
        return this.method;
    }

    public final Map<String, String> getQueryParameters() {
        return this.queryParameters;
    }

    public final Integer getReadTimeoutMs() {
        return this.readTimeoutMs;
    }

    public final Redirect getRedirect() {
        return this.redirect;
    }

    public final RequestProcessor getRequestProcessor() {
        return this.requestProcessor;
    }

    public final ResponseProcessor<ResponseType> getResponseProcessor() {
        return this.responseProcessor;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isDestroyed() {
        return this.isDestroyed.get();
    }

    @AnyThread
    public final void send(TaskManager taskManager) {
        p.g(taskManager, "taskManager");
        if (isDestroyed()) {
            notifyError(true, (Throwable) new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"));
            return;
        }
        if (this.isSend.compareAndSet(false, true)) {
            startTimeout();
            try {
                a aVar = new a();
                taskManager.execute(aVar);
                this.lastTaskManager = taskManager;
                this.processTask = aVar;
            } catch (Throwable th) {
                notifyError$default((NetworkRequest) this, false, th, 1, (Object) null);
            }
        }
    }

    private final void notifySuccess(ResponseType responsetype) {
        Listener<ResponseType> listener;
        if (this.isNotified.compareAndSet(false, true) && !isDestroyed() && (listener = getListener()) != null) {
            listener.onSuccess(responsetype);
        }
    }

    private final void notifyWithAction(boolean z, l<? super Listener<ResponseType>, s> lVar) {
        Listener<ResponseType> listener;
        if (!this.isNotified.compareAndSet(false, true) && !z) {
            return;
        }
        if ((!isDestroyed() || z) && (listener = getListener()) != null) {
            lVar.invoke(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processTimeout() {
        if (isDestroyed()) {
            return;
        }
        destroy();
        TaskManager taskManager = this.lastTaskManager;
        if (taskManager == null) {
            taskManager = TASK_MANAGER;
        }
        taskManager.executeSafely(new eg.a(this));
    }

    private final void sendWithAction(l<? super NetworkRequest<ResponseType>.a, s> lVar) {
        if (isDestroyed()) {
            notifyError(true, (Throwable) new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"));
            return;
        }
        if (!this.isSend.compareAndSet(false, true)) {
            return;
        }
        startTimeout();
        try {
            a aVar = new a();
            lVar.invoke(aVar);
            this.processTask = aVar;
        } catch (Throwable th) {
            notifyError$default((NetworkRequest) this, false, th, 1, (Object) null);
        }
    }

    private final void startTimeout() {
        stopTimeout();
        Long l = this.timeoutMs;
        if (l != null && l.longValue() > 0) {
            try {
                b bVar = new b();
                TIME_OUT_TASK_MANAGER.scheduleSafely(bVar, this.timeoutMs.longValue());
                this.timeoutTask = bVar;
                s sVar = s.a;
            } catch (Throwable unused) {
            }
        }
    }

    @WorkerThread
    public final void sendSync() {
        if (isDestroyed()) {
            notifyError(true, (Throwable) new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"));
            return;
        }
        if (this.isSend.compareAndSet(false, true)) {
            startTimeout();
            try {
                a aVar = new a();
                aVar.run();
                this.processTask = aVar;
            } catch (Throwable th) {
                notifyError$default((NetworkRequest) this, false, th, 1, (Object) null);
            }
        }
    }

    public /* synthetic */ NetworkRequest(String str, Method method, Map map, Map map2, Redirect redirect, Long l, Integer num, Integer num2, RequestProcessor requestProcessor, ResponseProcessor responseProcessor, Listener listener, int i, i iVar) {
        this(str, method, (i & 4) != 0 ? new HashMap() : map, (i & 8) != 0 ? new HashMap() : map2, (i & 16) != 0 ? Redirect.Manual : redirect, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : num2, (i & 256) != 0 ? null : requestProcessor, (i & 512) != 0 ? null : responseProcessor, (i & 1024) != 0 ? null : listener);
    }
}
