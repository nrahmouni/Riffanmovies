package okio;

import wh.p;

/* JADX INFO: renamed from: okio.-GzipSinkExtensions, reason: invalid class name */
/* JADX INFO: compiled from: GzipSink.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class GzipSinkExtensions {
    public static final GzipSink gzip(Sink sink) {
        p.g(sink, "<this>");
        return new GzipSink(sink);
    }
}
