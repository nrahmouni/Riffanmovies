package xk;

import java.io.InputStream;
import java.security.KeyStore;
import java.security.cert.CRL;
import java.security.cert.CertificateFactory;
import java.util.Collection;
import wk.e;

/* JADX INFO: compiled from: CertificateUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public static KeyStore a(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        char[] charArray = null;
        if (inputStream == null && str == null) {
            return null;
        }
        try {
            if (inputStream == null) {
                inputStream = e.e(str).c();
            }
            KeyStore keyStore = str3 != null ? KeyStore.getInstance(str2, str3) : KeyStore.getInstance(str2);
            if (str4 != null) {
                charArray = str4.toCharArray();
            }
            keyStore.load(inputStream, charArray);
            return keyStore;
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    public static Collection<? extends CRL> b(String str) throws Exception {
        InputStream inputStreamC = null;
        if (str == null) {
            return null;
        }
        try {
            inputStreamC = e.e(str).c();
            return CertificateFactory.getInstance("X.509").generateCRLs(inputStreamC);
        } finally {
            if (inputStreamC != null) {
                inputStreamC.close();
            }
        }
    }
}
