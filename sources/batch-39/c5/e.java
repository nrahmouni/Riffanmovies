package c5;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import e5.h0;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: DataSchemeDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e extends d {

    @Nullable
    public h e;

    @Nullable
    public byte[] f;
    public int g;
    public int h;

    public e() {
        super(false);
    }

    @Override // c5.f
    public void close() {
        if (this.f != null) {
            this.f = null;
            d();
        }
        this.e = null;
    }

    @Override // c5.f
    @Nullable
    public Uri getUri() {
        h hVar = this.e;
        if (hVar != null) {
            return hVar.a;
        }
        return null;
    }

    @Override // c5.f
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.g - this.h;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(h0.i(this.f), this.h, bArr, i, iMin);
        this.h += iMin;
        c(iMin);
        return iMin;
    }

    @Override // c5.f
    public long b(h hVar) throws IOException {
        int length;
        e(hVar);
        this.e = hVar;
        this.h = (int) hVar.f;
        Uri uri = hVar.a;
        String scheme = uri.getScheme();
        if ("data".equals(scheme)) {
            String[] strArrU0 = h0.u0(uri.getSchemeSpecificPart(), ",");
            if (strArrU0.length == 2) {
                String str = strArrU0[1];
                if (strArrU0[0].contains(";base64")) {
                    try {
                        this.f = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.f = h0.W(URLDecoder.decode(str, "US-ASCII"));
                }
                long j2 = hVar.g;
                if (j2 != -1) {
                    length = ((int) j2) + this.h;
                } else {
                    length = this.f.length;
                }
                this.g = length;
                if (length <= this.f.length && this.h <= length) {
                    f(hVar);
                    return ((long) this.g) - ((long) this.h);
                }
                this.f = null;
                throw new DataSourceException(0);
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }
}
