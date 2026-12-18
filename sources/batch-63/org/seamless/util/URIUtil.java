package org.seamless.util;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class URIUtil {
    public static final BitSet a = new BitSet() { // from class: org.seamless.util.URIUtil.1
        {
            for (int i = 97; i <= 122; i++) {
                set(i);
            }
            for (int i2 = 65; i2 <= 90; i2++) {
                set(i2);
            }
            for (int i3 = 48; i3 <= 57; i3++) {
                set(i3);
            }
            set(33);
            set(36);
            set(38);
            set(39);
            set(40);
            set(41);
            set(42);
            set(43);
            set(44);
            set(59);
            set(61);
            set(45);
            set(46);
            set(95);
            set(WebSocketProtocol.PAYLOAD_SHORT);
            set(58);
            set(64);
        }
    };
    public static final BitSet b = new BitSet() { // from class: org.seamless.util.URIUtil.2
        {
            or(URIUtil.a);
            clear(59);
        }
    };
    public static final BitSet c = new BitSet() { // from class: org.seamless.util.URIUtil.3
        {
            or(URIUtil.a);
            clear(59);
            clear(61);
        }
    };
    public static final BitSet d = new BitSet() { // from class: org.seamless.util.URIUtil.4
        {
            or(URIUtil.a);
            clear(59);
        }
    };
    public static final BitSet e = new BitSet() { // from class: org.seamless.util.URIUtil.5
        {
            or(URIUtil.a);
            set(47);
            set(63);
            clear(61);
            clear(38);
            clear(43);
        }
    };
    public static final BitSet f = new BitSet() { // from class: org.seamless.util.URIUtil.6
        {
            or(URIUtil.a);
            set(47);
            set(63);
        }
    };

    public static URI a(URI uri, URI uri2) throws IllegalArgumentException {
        if (uri == null && !uri2.isAbsolute()) {
            throw new IllegalArgumentException("Base URI is null and given URI is not absolute");
        }
        if (uri == null && uri2.isAbsolute()) {
            return uri2;
        }
        if (uri.getPath().length() == 0) {
            try {
                uri = new URI(uri.getScheme(), uri.getAuthority(), "/", uri.getQuery(), uri.getFragment());
            } catch (Exception e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        return uri.resolve(uri2);
    }

    public static URL b(URL url, URI uri) throws IllegalArgumentException {
        if (url == null && !uri.isAbsolute()) {
            throw new IllegalArgumentException("Base URL is null and given URI is not absolute");
        }
        if (url == null && uri.isAbsolute()) {
            try {
                return uri.toURL();
            } catch (Exception unused) {
                throw new IllegalArgumentException("Base URL was null and given URI can't be converted to URL");
            }
        }
        try {
            return a(url.toURI(), uri).toURL();
        } catch (Exception e2) {
            throw new IllegalArgumentException("Base URL is not an URI, or can't create absolute URI (null?), or absolute URI can not be converted to URL", e2);
        }
    }

    public static String c(BitSet bitSet, String str, String str2) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length() * 3);
        try {
            for (char c2 : str.toCharArray()) {
                if (bitSet.get(c2)) {
                    sb.append(c2);
                } else {
                    for (byte b2 : String.valueOf(c2).getBytes(str2)) {
                        sb.append(String.format("%%%1$02X", Integer.valueOf(b2 & 255)));
                    }
                }
            }
            return sb.toString();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static String d(String str) {
        return c(b, str, "UTF-8");
    }

    public static URL e(URI uri) {
        if (uri == null) {
            return null;
        }
        try {
            return uri.toURL();
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }
}
