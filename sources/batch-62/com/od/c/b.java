package com.od.c;

import com.jiagu.sdk.OSETSDKProtected;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.LinkedList;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b extends SSLSocketFactory {
    public static String[] b;
    public static String[] c;
    private SSLSocketFactory a;

    static {
        try {
            OSETSDKProtected.interface11(347);
            SSLSocket sSLSocket = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
            if (sSLSocket != null) {
                LinkedList linkedList = new LinkedList();
                for (String str : sSLSocket.getSupportedProtocols()) {
                    if (!str.toUpperCase().contains(OSETSDKProtected.getString2("824"))) {
                        linkedList.add(str);
                    }
                }
                b = (String[]) linkedList.toArray(new String[linkedList.size()]);
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    public b(X509TrustManager x509TrustManager) {
        X509TrustManager[] x509TrustManagerArr;
        try {
            SSLContext sSLContext = SSLContext.getInstance(OSETSDKProtected.getString2("839"));
            if (x509TrustManager != null) {
                x509TrustManagerArr = new X509TrustManager[1];
                x509TrustManagerArr[0] = x509TrustManager;
            } else {
                x509TrustManagerArr = null;
            }
            sSLContext.init(null, x509TrustManagerArr, null);
            this.a = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }

    private native void a(SSLSocket sSLSocket);

    @Override // javax.net.SocketFactory
    public native Socket createSocket(String str, int i2) throws IOException;

    @Override // javax.net.SocketFactory
    public native Socket createSocket(String str, int i2, InetAddress inetAddress, int i4) throws IOException;

    @Override // javax.net.SocketFactory
    public native Socket createSocket(InetAddress inetAddress, int i2) throws IOException;

    @Override // javax.net.SocketFactory
    public native Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i4) throws IOException;

    @Override // javax.net.ssl.SSLSocketFactory
    public native Socket createSocket(Socket socket, String str, int i2, boolean z) throws IOException;

    @Override // javax.net.ssl.SSLSocketFactory
    public native String[] getDefaultCipherSuites();

    @Override // javax.net.ssl.SSLSocketFactory
    public native String[] getSupportedCipherSuites();
}
