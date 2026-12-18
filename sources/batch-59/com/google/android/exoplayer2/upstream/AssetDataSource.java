package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import c5.h;
import e5.h0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AssetDataSource extends c5.d {
    public final AssetManager e;

    @Nullable
    public Uri f;

    @Nullable
    public InputStream g;
    public long h;
    public boolean i;

    public AssetDataSource(Context context) {
        super(false);
        this.e = context.getAssets();
    }

    public void close() throws AssetDataSourceException {
        this.f = null;
        try {
            try {
                InputStream inputStream = this.g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.g = null;
                if (this.i) {
                    this.i = false;
                    d();
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } catch (Throwable th) {
            this.g = null;
            if (this.i) {
                this.i = false;
                d();
            }
            throw th;
        }
    }

    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public long b(h hVar) throws AssetDataSourceException {
        try {
            Uri uri = hVar.a;
            this.f = uri;
            String strSubstring = (String) e5.a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            e(hVar);
            InputStream inputStreamOpen = this.e.open(strSubstring, 1);
            this.g = inputStreamOpen;
            if (inputStreamOpen.skip(hVar.f) < hVar.f) {
                throw new EOFException();
            }
            long j = hVar.g;
            if (j != -1) {
                this.h = j;
            } else {
                long jAvailable = this.g.available();
                this.h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.h = -1L;
                }
            }
            this.i = true;
            f(hVar);
            return this.h;
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Nullable
    public Uri getUri() {
        return this.f;
    }

    public int read(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.h;
        if (j == 0) {
            return -1;
        }
        try {
            if (j != -1) {
                i2 = (int) Math.min(j, i2);
            }
            int i3 = ((InputStream) h0.i(this.g)).read(bArr, i, i2);
            if (i3 == -1) {
                if (this.h == -1) {
                    return -1;
                }
                throw new AssetDataSourceException(new EOFException());
            }
            long j2 = this.h;
            if (j2 != -1) {
                this.h = j2 - ((long) i3);
            }
            c(i3);
            return i3;
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }
}
