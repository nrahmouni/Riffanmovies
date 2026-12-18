package jm;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.logging.Logger;
import sun.net.www.protocol.http.Handler;

/* JADX INFO: compiled from: FixedSunURLStreamHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f implements URLStreamHandlerFactory {
    public static final Logger a = Logger.getLogger(f.class.getName());

    /* JADX INFO: compiled from: FixedSunURLStreamHandler.java */
    public class a extends Handler {
        public a() {
        }
    }

    @Override // java.net.URLStreamHandlerFactory
    public URLStreamHandler createURLStreamHandler(String str) {
        a.fine("Creating new URLStreamHandler for protocol: " + str);
        if ("http".equals(str)) {
            return new a();
        }
        return null;
    }
}
