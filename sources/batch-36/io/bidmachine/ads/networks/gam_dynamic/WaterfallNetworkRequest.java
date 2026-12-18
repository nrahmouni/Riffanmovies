package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class WaterfallNetworkRequest extends NetworkRequest<Waterfall.Result, Waterfall.Configuration, BMError> {
    private final int timeOut;

    @NonNull
    private final String url;

    public interface Callback extends NetworkRequest.Callback<Waterfall.Configuration, BMError>, NetworkRequest.CancelCallback {
        /* synthetic */ void onCanceled();

        /* synthetic */ void onFail(@Nullable Object obj);

        /* synthetic */ void onSuccess(@Nullable Object obj);
    }

    public static class b extends NetworkRequest.RequestDataBinder<Waterfall.Result, Waterfall.Configuration, BMError> {
        private b() {
        }

        /* JADX INFO: renamed from: createSuccessResult, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m10createSuccessResult(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr) throws Exception {
            return m10createSuccessResult((NetworkRequest<Waterfall.Result, Waterfall.Configuration, BMError>) networkRequest, uRLConnection, bArr);
        }

        @Nullable
        public /* bridge */ /* synthetic */ byte[] obtainData(NetworkRequest networkRequest, URLConnection uRLConnection, @Nullable Object obj) throws Exception {
            return obtainData((NetworkRequest<Waterfall.Result, Waterfall.Configuration, BMError>) networkRequest, uRLConnection, (Waterfall.Result) obj);
        }

        /* JADX INFO: renamed from: createSuccessResult, reason: from bridge method before code generation */
        public Waterfall.Configuration m10createSuccessResult(NetworkRequest<Waterfall.Result, Waterfall.Configuration, BMError> networkRequest, URLConnection uRLConnection, byte[] bArr) throws Exception {
            return Waterfall.parseFrom(bArr).getResponse();
        }

        @Nullable
        public byte[] obtainData(NetworkRequest<Waterfall.Result, Waterfall.Configuration, BMError> networkRequest, URLConnection uRLConnection, @Nullable Waterfall.Result result) throws Exception {
            return Waterfall.newBuilder().setRequest(result).build().toByteArray();
        }

        public void prepareHeaders(NetworkRequest<Waterfall.Result, Waterfall.Configuration, BMError> networkRequest, URLConnection uRLConnection) {
            uRLConnection.setRequestProperty("Content-Type", "application/x-protobuf");
        }
    }

    public WaterfallNetworkRequest(@NonNull String str, @NonNull Waterfall.Result result, int i) {
        super(NetworkRequest.Method.Post, null, result);
        this.url = str;
        this.timeOut = i;
        setDataBinder(new b());
    }

    public String getBaseUrl() throws Exception {
        return this.url;
    }

    @NonNull
    /* JADX INFO: renamed from: obtainError, reason: from bridge method before code generation */
    public BMError m8obtainError(@Nullable URLConnection uRLConnection, int i) {
        BMError bMErrorInternal;
        if (i >= 200 && i < 300) {
            return BMError.BMServerNoFill;
        }
        if (i >= 400 && i < 500) {
            bMErrorInternal = BMError.Request;
        } else if (i >= 500 && i < 600) {
            bMErrorInternal = BMError.Server;
        } else {
            bMErrorInternal = BMError.internal("Unknown server error");
        }
        return new BMError(bMErrorInternal, i, "Server returned " + i + " code");
    }

    public void prepareRequestParams(URLConnection uRLConnection) {
        super.prepareRequestParams(uRLConnection);
        uRLConnection.setConnectTimeout(this.timeOut);
        uRLConnection.setReadTimeout(this.timeOut);
    }

    @NonNull
    /* JADX INFO: renamed from: obtainError, reason: from bridge method before code generation */
    public BMError m9obtainError(@Nullable URLConnection uRLConnection, @Nullable Throwable th) {
        if (th instanceof UnknownHostException) {
            return BMError.NoConnection;
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof ConnectTimeoutException)) {
            return BMError.throwable("Unknown api request error", th);
        }
        return BMError.TimeoutError;
    }
}
