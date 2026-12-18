package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.utils.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DownloadRequestBuilder<T> implements RequestBuilder<T> {
    public long connectTimeout;
    public String directoryPathExternal;
    public String directoryPathInternal;
    public DownloadMessage<T> downloadMessage;
    public DownloadPriority downloadPriority = DownloadPriority.MEDIUM;
    public OnDownloadStateListener downloadStateListener;
    public Map<String, String> extraMap;
    public HashMap<String, List<String>> headerMap;
    public OnProgressStateListener progressStateListener;
    public long readTimeout;
    public int retry;
    public long timeout;
    public String userAgent;
    public long writeTimeout;

    /* JADX INFO: renamed from: withConnectTimeout, reason: from bridge method before code generation */
    public DownloadRequestBuilder<T> m139withConnectTimeout(long j) {
        this.connectTimeout = j;
        return this;
    }

    public RequestBuilder<T> withDirectoryPathExternal(String str) {
        this.directoryPathExternal = str;
        return this;
    }

    public RequestBuilder<T> withDirectoryPathInternal(String str) {
        this.directoryPathInternal = str;
        return this;
    }

    public RequestBuilder<T> withDownloadPriority(DownloadPriority downloadPriority) {
        this.downloadPriority = downloadPriority;
        return this;
    }

    public RequestBuilder<T> withDownloadStateListener(OnDownloadStateListener onDownloadStateListener) {
        this.downloadStateListener = onDownloadStateListener;
        return this;
    }

    /* JADX INFO: renamed from: withHeader, reason: from bridge method before code generation */
    public DownloadRequestBuilder<T> m140withHeader(String str, String str2) {
        if (this.headerMap == null) {
            this.headerMap = new HashMap<>(4);
        }
        List<String> arrayList = this.headerMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.headerMap.put(str, arrayList);
        }
        if (!arrayList.contains(str2)) {
            arrayList.add(str2);
        }
        return this;
    }

    /* JADX INFO: renamed from: withHttpRetryCounter, reason: from bridge method before code generation */
    public DownloadRequestBuilder<T> m141withHttpRetryCounter(int i) {
        this.retry = i;
        return this;
    }

    public RequestBuilder<T> withProgressStateListener(OnProgressStateListener onProgressStateListener) {
        this.progressStateListener = onProgressStateListener;
        return this;
    }

    /* JADX INFO: renamed from: withReadTimeout, reason: from bridge method before code generation */
    public DownloadRequestBuilder<T> m142withReadTimeout(long j) {
        this.readTimeout = j;
        return this;
    }

    public RequestBuilder<T> withTimeout(long j) {
        this.timeout = j;
        return this;
    }

    /* JADX INFO: renamed from: withUserAgent, reason: from bridge method before code generation */
    public DownloadRequestBuilder<T> m143withUserAgent(String str) {
        this.userAgent = str;
        return this;
    }

    public RequestBuilder<T> withWriteTimeout(long j) {
        this.writeTimeout = j;
        return this;
    }

    public DownloadRequestBuilder(DownloadMessage<T> downloadMessage) {
        this.downloadMessage = downloadMessage;
    }

    public DownloadRequest<T> build() {
        return DownloadRequest.create(this);
    }

    public RequestBuilder<T> with(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (Objects.isNull(this.extraMap)) {
                this.extraMap = new HashMap();
            }
            this.extraMap.put(str, str2);
        }
        return this;
    }
}
