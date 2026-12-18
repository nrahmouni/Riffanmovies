package okhttp3.internal.http2;

import java.io.IOException;
import wh.p;

/* JADX INFO: compiled from: StreamResetException.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamResetException(ErrorCode errorCode) {
        super(p.p("stream was reset: ", errorCode));
        p.g(errorCode, "errorCode");
        this.errorCode = errorCode;
    }
}
