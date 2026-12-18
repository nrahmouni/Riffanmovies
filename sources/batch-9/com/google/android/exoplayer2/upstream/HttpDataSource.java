package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import c5.f;
import c5.h;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface HttpDataSource extends f {

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, h hVar) {
            super("Invalid content type: " + str, hVar, 1);
            this.contentType = str;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;

        @Nullable
        public final String responseMessage;

        @Deprecated
        public InvalidResponseCodeException(int i, Map<String, List<String>> map, h hVar) {
            this(i, null, map, hVar);
        }

        public InvalidResponseCodeException(int i, @Nullable String str, Map<String, List<String>> map, h hVar) {
            super("Response code: " + i, hVar, 1);
            this.responseCode = i;
            this.responseMessage = str;
            this.headerFields = map;
        }
    }

    public static abstract class a implements f.a {
        public final b a = new b();

        public abstract HttpDataSource b(b bVar);

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final HttpDataSource createDataSource() {
            return b(this.a);
        }
    }

    public static final class b {
        public final Map<String, String> a = new HashMap();
        public Map<String, String> b;

        public synchronized Map<String, String> a() {
            if (this.b == null) {
                this.b = Collections.unmodifiableMap(new HashMap(this.a));
            }
            return this.b;
        }
    }

    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final h dataSpec;
        public final int type;

        public HttpDataSourceException(h hVar, int i) {
            this.dataSpec = hVar;
            this.type = i;
        }

        public HttpDataSourceException(String str, h hVar, int i) {
            super(str);
            this.dataSpec = hVar;
            this.type = i;
        }

        public HttpDataSourceException(IOException iOException, h hVar, int i) {
            super(iOException);
            this.dataSpec = hVar;
            this.type = i;
        }

        public HttpDataSourceException(String str, IOException iOException, h hVar, int i) {
            super(str, iOException);
            this.dataSpec = hVar;
            this.type = i;
        }
    }
}
