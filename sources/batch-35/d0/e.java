package d0;

import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheException;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: compiled from: HttpProxyCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends l {
    public final h i;
    public final e0.b j;
    public b k;

    @Override // d0.l
    public void g(int i) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(this.j.b, this.i.e(), i);
        }
    }

    public final String p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public final boolean q(d dVar) throws ProxyCacheException {
        long length = this.i.length();
        return (((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) && dVar.c && ((float) dVar.b) > ((float) this.j.available()) + (((float) length) * 0.2f)) ? false : true;
    }

    public final String r(d dVar) throws IOException, ProxyCacheException {
        String strD = this.i.d();
        boolean z = !TextUtils.isEmpty(strD);
        long jAvailable = this.j.d() ? this.j.available() : this.i.length();
        boolean z2 = jAvailable >= 0;
        boolean z3 = dVar.c;
        long j = z3 ? jAvailable - dVar.b : jAvailable;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? p("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z4 ? p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.b), Long.valueOf(jAvailable - 1), Long.valueOf(jAvailable)) : "");
        sb.append(z ? p("Content-Type: %s\n", strD) : "");
        sb.append("\n");
        return sb.toString();
    }

    public void s(d dVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(r(dVar).getBytes("UTF-8"));
        long j = dVar.b;
        if (q(dVar)) {
            u(bufferedOutputStream, j);
        } else {
            v(bufferedOutputStream, j);
        }
    }

    public void t(b bVar) {
        this.k = bVar;
    }

    public final void u(OutputStream outputStream, long j) throws IOException, ProxyCacheException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iJ = j(bArr, j, 8192);
            if (iJ == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, iJ);
                j += (long) iJ;
            }
        }
    }

    public final void v(OutputStream outputStream, long j) throws IOException, ProxyCacheException {
        h hVar = new h(this.i);
        try {
            hVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = hVar.read(bArr);
                if (i == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } finally {
            hVar.close();
        }
    }

    public e(h hVar, e0.b bVar) {
        super(hVar, bVar);
        this.j = bVar;
        this.i = hVar;
    }
}
