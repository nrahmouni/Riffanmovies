package pf;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.Logger;
import io.bidmachine.nativead.utils.NoSSLv3SocketFactory;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: ConnectionUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b {
    public static InputStream getInputStream(@NonNull String str, int i) throws Exception {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(i);
            uRLConnectionOpenConnection.setReadTimeout(i);
            setupNoSSLv3(uRLConnectionOpenConnection);
            uRLConnectionOpenConnection.connect();
            return uRLConnectionOpenConnection.getInputStream();
        } catch (Exception unused) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.scheme("http");
            URLConnection uRLConnectionOpenConnection2 = new URL(builderBuildUpon.build().toString()).openConnection();
            uRLConnectionOpenConnection2.setConnectTimeout(i);
            uRLConnectionOpenConnection2.setReadTimeout(i);
            uRLConnectionOpenConnection2.connect();
            return uRLConnectionOpenConnection2.getInputStream();
        }
    }

    private static void setupNoSSLv3(@Nullable URLConnection uRLConnection) {
        try {
            if (uRLConnection instanceof HttpsURLConnection) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
                httpsURLConnection.setSSLSocketFactory(new NoSSLv3SocketFactory(httpsURLConnection.getSSLSocketFactory()));
            }
        } catch (Exception e) {
            Logger.w(e);
        }
    }
}
