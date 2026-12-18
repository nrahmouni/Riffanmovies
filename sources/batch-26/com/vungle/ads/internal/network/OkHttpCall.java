package com.vungle.ads.internal.network;

import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.vungle.ads.internal.network.converters.Converter;
import com.vungle.ads.internal.util.Logger;
import ih.s;
import java.io.IOException;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: OkHttpCall.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class OkHttpCall<T> implements Call<T> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OkHttpCall";
    private volatile boolean canceled;
    private final okhttp3.Call rawCall;
    private final Converter<ResponseBody, T> responseConverter;

    /* JADX INFO: compiled from: OkHttpCall.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void throwIfFatal(Throwable th) throws Throwable {
            if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof LinkageError)) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.kt */
    public static final class ExceptionCatchingResponseBody extends ResponseBody {
        private final ResponseBody delegate;
        private final BufferedSource delegateSource;
        private IOException thrownException;

        public ExceptionCatchingResponseBody(ResponseBody responseBody) {
            p.g(responseBody, "delegate");
            this.delegate = responseBody;
            this.delegateSource = Okio.buffer(new ForwardingSource(LiftoffMonetizeNetworkBridge.retrofitExceptionCatchingRequestBody_source(responseBody)) { // from class: com.vungle.ads.internal.network.OkHttpCall.ExceptionCatchingResponseBody.1
                public long read(Buffer buffer, long j) throws IOException {
                    p.g(buffer, "sink");
                    try {
                        return super.read(buffer, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.setThrownException(e);
                        throw e;
                    }
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        public long contentLength() {
            return this.delegate.contentLength();
        }

        public MediaType contentType() {
            return this.delegate.contentType();
        }

        public final IOException getThrownException() {
            return this.thrownException;
        }

        public final void setThrownException(IOException iOException) {
            this.thrownException = iOException;
        }

        public BufferedSource source() {
            return this.delegateSource;
        }

        public final void throwIfCaught() throws IOException {
            IOException iOException = this.thrownException;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.kt */
    public static final class NoContentResponseBody extends ResponseBody {
        private final long contentLength;
        private final MediaType contentType;

        public long contentLength() {
            return this.contentLength;
        }

        public MediaType contentType() {
            return this.contentType;
        }

        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        public NoContentResponseBody(MediaType mediaType, long j) {
            this.contentType = mediaType;
            this.contentLength = j;
        }
    }

    public void cancel() {
        okhttp3.Call call;
        this.canceled = true;
        synchronized (this) {
            call = this.rawCall;
            s sVar = s.a;
        }
        call.cancel();
    }

    public Response<T> execute() throws IOException {
        okhttp3.Call call;
        synchronized (this) {
            call = this.rawCall;
            s sVar = s.a;
        }
        if (this.canceled) {
            call.cancel();
        }
        return parseResponse(LiftoffMonetizeNetworkBridge.okhttp3CallExecute(call));
    }

    public OkHttpCall(okhttp3.Call call, Converter<ResponseBody, T> converter) {
        p.g(call, "rawCall");
        p.g(converter, "responseConverter");
        this.rawCall = call;
        this.responseConverter = converter;
    }

    private final ResponseBody buffer(ResponseBody responseBody) throws IOException {
        Buffer buffer = new Buffer();
        LiftoffMonetizeNetworkBridge.retrofitExceptionCatchingRequestBody_source(responseBody).readAll(buffer);
        return ResponseBody.Companion.create(buffer, responseBody.contentType(), responseBody.contentLength());
    }

    public void enqueue(final Callback<T> callback) {
        okhttp3.Call call;
        p.g(callback, "callback");
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            call = this.rawCall;
            s sVar = s.a;
        }
        if (this.canceled) {
            call.cancel();
        }
        LiftoffMonetizeNetworkBridge.okhttp3CallEnqueue(call, new okhttp3.Callback(this) { // from class: com.vungle.ads.internal.network.OkHttpCall.enqueue.2
            public final /* synthetic */ OkHttpCall<T> this$0;

            {
                this.this$0 = this;
            }

            private final void callFailure(Throwable th) throws Throwable {
                try {
                    callback.onFailure(this.this$0, th);
                } catch (Throwable th2) {
                    OkHttpCall.Companion.throwIfFatal(th2);
                    Logger.Companion.e(OkHttpCall.TAG, "Cannot pass failure to callback", th2);
                }
            }

            public void onFailure(okhttp3.Call call2, IOException iOException) throws Throwable {
                p.g(call2, "call");
                p.g(iOException, "e");
                callFailure(iOException);
            }

            public void onResponse(okhttp3.Call call2, okhttp3.Response response) throws Throwable {
                p.g(call2, "call");
                p.g(response, "response");
                try {
                    try {
                        callback.onResponse(this.this$0, this.this$0.parseResponse(response));
                    } catch (Throwable th) {
                        OkHttpCall.Companion.throwIfFatal(th);
                        Logger.Companion.e(OkHttpCall.TAG, "Cannot pass response to callback", th);
                    }
                } catch (Throwable th2) {
                    OkHttpCall.Companion.throwIfFatal(th2);
                    callFailure(th2);
                }
            }
        });
    }

    public boolean isCanceled() {
        boolean zIsCanceled;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            zIsCanceled = this.rawCall.isCanceled();
        }
        return zIsCanceled;
    }

    public final Response<T> parseResponse(okhttp3.Response response) throws IOException {
        p.g(response, "rawResp");
        ResponseBody responseBodyOkhttp3Response_body = LiftoffMonetizeNetworkBridge.okhttp3Response_body(response);
        if (responseBodyOkhttp3Response_body == null) {
            return null;
        }
        okhttp3.Response responseBuild = response.newBuilder().body(new NoContentResponseBody(responseBodyOkhttp3Response_body.contentType(), responseBodyOkhttp3Response_body.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                Response<T> responseError = Response.Companion.error(buffer(responseBodyOkhttp3Response_body), responseBuild);
                th.b.a(responseBodyOkhttp3Response_body, null);
                return responseError;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    th.b.a(responseBodyOkhttp3Response_body, th);
                    throw th2;
                }
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyOkhttp3Response_body.close();
            return Response.Companion.success(null, responseBuild);
        }
        ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(responseBodyOkhttp3Response_body);
        try {
            return Response.Companion.success(this.responseConverter.convert(exceptionCatchingResponseBody), responseBuild);
        } catch (Throwable th3) {
            exceptionCatchingResponseBody.throwIfCaught();
            throw th3;
        }
    }
}
