package d0;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: IgnoreHostProxySelector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class i extends ProxySelector {
    public static final List<Proxy> d = Arrays.asList(Proxy.NO_PROXY);
    public final ProxySelector a;
    public final String b;
    public final int c;

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.b.equals(uri.getHost()) && this.c == uri.getPort() ? d : this.a.select(uri);
    }

    public i(ProxySelector proxySelector, String str, int i) {
        this.a = (ProxySelector) k.c(proxySelector);
        this.b = (String) k.c(str);
        this.c = i;
    }

    public static void a(String str, int i) {
        ProxySelector.setDefault(new i(ProxySelector.getDefault(), str, i));
    }
}
