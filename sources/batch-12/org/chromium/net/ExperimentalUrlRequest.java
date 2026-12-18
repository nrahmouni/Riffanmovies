package org.chromium.net;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ExperimentalUrlRequest extends UrlRequest {

    public static abstract class Builder extends UrlRequest.Builder {
        /* JADX INFO: renamed from: addHeader, reason: from bridge method before code generation */
        public abstract Builder m816addHeader(String str, String str2);

        public Builder addRequestAnnotation(Object obj) {
            return this;
        }

        /* JADX INFO: renamed from: allowDirectExecutor, reason: from bridge method before code generation */
        public abstract Builder m817allowDirectExecutor();

        /* JADX INFO: renamed from: build, reason: from bridge method before code generation */
        public abstract ExperimentalUrlRequest m818build();

        /* JADX INFO: renamed from: disableCache, reason: from bridge method before code generation */
        public abstract Builder m819disableCache();

        public Builder disableConnectionMigration() {
            return this;
        }

        /* JADX INFO: renamed from: setHttpMethod, reason: from bridge method before code generation */
        public abstract Builder m820setHttpMethod(String str);

        /* JADX INFO: renamed from: setPriority, reason: from bridge method before code generation */
        public abstract Builder m821setPriority(int i);

        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener listener) {
            return this;
        }

        public Builder setTrafficStatsTag(int i) {
            return this;
        }

        public Builder setTrafficStatsUid(int i) {
            return this;
        }

        /* JADX INFO: renamed from: setUploadDataProvider, reason: from bridge method before code generation */
        public abstract Builder m822setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor);
    }
}
