package com.unity3d.ads.network.model;

import wh.p;

/* JADX INFO: compiled from: HttpBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface HttpBody {

    /* JADX INFO: compiled from: HttpBody.kt */
    public static final class ByteArrayBody implements HttpBody {
        private final byte[] content;

        public ByteArrayBody(byte[] bArr) {
            p.g(bArr, "content");
            this.content = bArr;
        }

        public final byte[] getContent() {
            return this.content;
        }
    }

    /* JADX INFO: compiled from: HttpBody.kt */
    public static final class EmptyBody implements HttpBody {
        public static final EmptyBody INSTANCE = new EmptyBody();

        private EmptyBody() {
        }
    }

    /* JADX INFO: compiled from: HttpBody.kt */
    public static final class StringBody implements HttpBody {
        private final String content;

        public StringBody(String str) {
            p.g(str, "content");
            this.content = str;
        }

        public final String getContent() {
            return this.content;
        }
    }
}
