package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: EventListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class EventListener {
    public static final Companion Companion = new Companion(null);
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    /* JADX INFO: compiled from: EventListener.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: EventListener.kt */
    public interface Factory {
        EventListener create(Call call);
    }

    public void cacheConditionalHit(Call call, Response response) {
        p.g(call, "call");
        p.g(response, "cachedResponse");
    }

    public void cacheHit(Call call, Response response) {
        p.g(call, "call");
        p.g(response, "response");
    }

    public void cacheMiss(Call call) {
        p.g(call, "call");
    }

    public void callEnd(Call call) {
        p.g(call, "call");
    }

    public void callFailed(Call call, IOException iOException) {
        p.g(call, "call");
        p.g(iOException, "ioe");
    }

    public void callStart(Call call) {
        p.g(call, "call");
    }

    public void canceled(Call call) {
        p.g(call, "call");
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        p.g(call, "call");
        p.g(inetSocketAddress, "inetSocketAddress");
        p.g(proxy, "proxy");
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        p.g(call, "call");
        p.g(inetSocketAddress, "inetSocketAddress");
        p.g(proxy, "proxy");
        p.g(iOException, "ioe");
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        p.g(call, "call");
        p.g(inetSocketAddress, "inetSocketAddress");
        p.g(proxy, "proxy");
    }

    public void connectionAcquired(Call call, Connection connection) {
        p.g(call, "call");
        p.g(connection, "connection");
    }

    public void connectionReleased(Call call, Connection connection) {
        p.g(call, "call");
        p.g(connection, "connection");
    }

    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        p.g(call, "call");
        p.g(str, "domainName");
        p.g(list, "inetAddressList");
    }

    public void dnsStart(Call call, String str) {
        p.g(call, "call");
        p.g(str, "domainName");
    }

    public void proxySelectEnd(Call call, HttpUrl httpUrl, List<Proxy> list) {
        p.g(call, "call");
        p.g(httpUrl, "url");
        p.g(list, "proxies");
    }

    public void proxySelectStart(Call call, HttpUrl httpUrl) {
        p.g(call, "call");
        p.g(httpUrl, "url");
    }

    public void requestBodyEnd(Call call, long j) {
        p.g(call, "call");
    }

    public void requestBodyStart(Call call) {
        p.g(call, "call");
    }

    public void requestFailed(Call call, IOException iOException) {
        p.g(call, "call");
        p.g(iOException, "ioe");
    }

    public void requestHeadersEnd(Call call, Request request) {
        p.g(call, "call");
        p.g(request, "request");
    }

    public void requestHeadersStart(Call call) {
        p.g(call, "call");
    }

    public void responseBodyEnd(Call call, long j) {
        p.g(call, "call");
    }

    public void responseBodyStart(Call call) {
        p.g(call, "call");
    }

    public void responseFailed(Call call, IOException iOException) {
        p.g(call, "call");
        p.g(iOException, "ioe");
    }

    public void responseHeadersEnd(Call call, Response response) {
        p.g(call, "call");
        p.g(response, "response");
    }

    public void responseHeadersStart(Call call) {
        p.g(call, "call");
    }

    public void satisfactionFailure(Call call, Response response) {
        p.g(call, "call");
        p.g(response, "response");
    }

    public void secureConnectEnd(Call call, Handshake handshake) {
        p.g(call, "call");
    }

    public void secureConnectStart(Call call) {
        p.g(call, "call");
    }
}
