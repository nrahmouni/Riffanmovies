package k2;

import android.util.Base64;
import android.util.Log;
import fi.y;
import ih.s;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Ref;
import o1.t;
import org.json.JSONObject;
import th.k;
import wh.p;

/* JADX INFO: compiled from: OidcSecurityUtil.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public static final c a = new c();
    public static final String b = "/.well-known/oauth/openid/keys/";

    public static final PublicKey b(String str) throws InvalidKeySpecException {
        p.g(str, "key");
        byte[] bArrDecode = Base64.decode(y.K(y.K(y.K(str, "\n", "", false, 4, null), "-----BEGIN PUBLIC KEY-----", "", false, 4, null), "-----END PUBLIC KEY-----", "", false, 4, null), 0);
        p.f(bArrDecode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArrDecode));
        p.f(publicKeyGeneratePublic, "kf.generatePublic(x509publicKey)");
        return publicKeyGeneratePublic;
    }

    public static final String c(final String str) {
        p.g(str, "kid");
        final URL url = new URL("https", p.p("www.", t.u()), b);
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        t.t().execute(new Runnable() { // from class: k2.b
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                c.d(url, objectRef, str, reentrantLock, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        try {
            conditionNewCondition.await(5000L, TimeUnit.MILLISECONDS);
            return (String) objectRef.element;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void d(URL url, Ref.ObjectRef objectRef, String str, ReentrantLock reentrantLock, Condition condition) throws IOException {
        p.g(url, "$openIdKeyUrl");
        p.g(objectRef, "$result");
        p.g(str, "$kid");
        p.g(reentrantLock, "$lock");
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (uRLConnectionOpenConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                p.f(inputStream, "connection.inputStream");
                Reader inputStreamReader = new InputStreamReader(inputStream, fi.c.b);
                String strE = k.e(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                httpURLConnection.getInputStream().close();
                objectRef.element = new JSONObject(strE).optString(str);
                httpURLConnection.disconnect();
                reentrantLock.lock();
                try {
                    condition.signal();
                    s sVar = s.a;
                } finally {
                    reentrantLock.unlock();
                }
            } catch (Exception e) {
                String name = a.getClass().getName();
                String message = e.getMessage();
                if (message == null) {
                    message = "Error getting public key";
                }
                Log.d(name, message);
                httpURLConnection.disconnect();
                reentrantLock.lock();
                try {
                    condition.signal();
                    s sVar2 = s.a;
                } finally {
                    reentrantLock.unlock();
                }
            }
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            reentrantLock.lock();
            try {
                condition.signal();
                s sVar3 = s.a;
                throw th;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public static final boolean e(PublicKey publicKey, String str, String str2) {
        p.g(publicKey, "publicKey");
        p.g(str, "data");
        p.g(str2, "signature");
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            byte[] bytes = str.getBytes(fi.c.b);
            p.f(bytes, "(this as java.lang.String).getBytes(charset)");
            signature.update(bytes);
            byte[] bArrDecode = Base64.decode(str2, 8);
            p.f(bArrDecode, "decode(signature, Base64.URL_SAFE)");
            return signature.verify(bArrDecode);
        } catch (Exception unused) {
            return false;
        }
    }
}
