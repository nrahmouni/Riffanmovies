package w1;

import android.os.AsyncTask;
import androidx.annotation.VisibleForTesting;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import wh.p;

/* JADX INFO: compiled from: FileDownloadTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j extends AsyncTask<String, Void, Boolean> {
    public final String a;
    public final File b;
    public final a c;

    /* JADX INFO: compiled from: FileDownloadTask.kt */
    public interface a {
        void a(File file);
    }

    public j(String str, File file, a aVar) {
        p.g(str, "uriStr");
        p.g(file, "destFile");
        p.g(aVar, "onSuccess");
        this.a = str;
        this.b = file;
        this.c = aVar;
    }

    @VisibleForTesting(otherwise = 4)
    public Boolean a(String... strArr) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                p.g(strArr, "args");
                try {
                    URL url = new URL(this.a);
                    int contentLength = url.openConnection().getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(url.openStream());
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.b));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public void b(boolean z) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (!g2.a.d(this) && z) {
                try {
                    this.c.a(this.b);
                } catch (Throwable th) {
                    g2.a.b(th, this);
                }
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] strArr) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                return a(strArr);
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Boolean bool) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                b(bool.booleanValue());
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
