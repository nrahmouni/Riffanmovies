package io.bidmachine.util.network;

import java.net.URLConnection;

/* JADX INFO: compiled from: ResponseProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface ResponseProcessor<ResponseType> {
    ResponseType process(URLConnection uRLConnection) throws Throwable;
}
