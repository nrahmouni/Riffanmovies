package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import c5.h;
import e5.h0;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class RawResourceDataSource extends c5.d {
    public final Resources e;

    @Nullable
    public Uri f;

    @Nullable
    public AssetFileDescriptor g;

    @Nullable
    public InputStream h;
    public long i;
    public boolean j;

    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String str) {
            super(str);
        }

        public RawResourceDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.e = context.getResources();
    }

    public void close() throws RawResourceDataSourceException {
        this.f = null;
        try {
            try {
                InputStream inputStream = this.h;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.g = null;
                        if (this.j) {
                            this.j = false;
                            d();
                        }
                    } catch (Throwable th) {
                        this.g = null;
                        if (this.j) {
                            this.j = false;
                            d();
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    throw new RawResourceDataSourceException(e);
                }
            } catch (IOException e2) {
                throw new RawResourceDataSourceException(e2);
            }
        } catch (Throwable th2) {
            this.h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.g = null;
                    if (this.j) {
                        this.j = false;
                        d();
                    }
                    throw th2;
                } catch (IOException e3) {
                    throw new RawResourceDataSourceException(e3);
                }
            } catch (Throwable th3) {
                this.g = null;
                if (this.j) {
                    this.j = false;
                    d();
                }
                throw th3;
            }
        }
    }

    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public long b(h hVar) throws RawResourceDataSourceException {
        try {
            Uri uri = hVar.a;
            this.f = uri;
            if (!TextUtils.equals("rawresource", uri.getScheme())) {
                throw new RawResourceDataSourceException("URI must use scheme rawresource");
            }
            try {
                int i = Integer.parseInt((String) e5.a.e(uri.getLastPathSegment()));
                e(hVar);
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.e.openRawResourceFd(i);
                this.g = assetFileDescriptorOpenRawResourceFd;
                if (assetFileDescriptorOpenRawResourceFd == null) {
                    throw new RawResourceDataSourceException("Resource is compressed: " + uri);
                }
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
                this.h = fileInputStream;
                fileInputStream.skip(assetFileDescriptorOpenRawResourceFd.getStartOffset());
                if (fileInputStream.skip(hVar.f) < hVar.f) {
                    throw new EOFException();
                }
                long j = hVar.g;
                long j2 = -1;
                if (j != -1) {
                    this.i = j;
                } else {
                    long length = assetFileDescriptorOpenRawResourceFd.getLength();
                    if (length != -1) {
                        j2 = length - hVar.f;
                    }
                    this.i = j2;
                }
                this.j = true;
                f(hVar);
                return this.i;
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.");
            }
        } catch (IOException e) {
            throw new RawResourceDataSourceException(e);
        }
    }

    @Nullable
    public Uri getUri() {
        return this.f;
    }

    public int read(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.i;
        if (j == 0) {
            return -1;
        }
        try {
            if (j != -1) {
                i2 = (int) Math.min(j, i2);
            }
            int i3 = ((InputStream) h0.i(this.h)).read(bArr, i, i2);
            if (i3 == -1) {
                if (this.i == -1) {
                    return -1;
                }
                throw new RawResourceDataSourceException(new EOFException());
            }
            long j2 = this.i;
            if (j2 != -1) {
                this.i = j2 - ((long) i3);
            }
            c(i3);
            return i3;
        } catch (IOException e) {
            throw new RawResourceDataSourceException(e);
        }
    }
}
