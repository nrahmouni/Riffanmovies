package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.Nullable;
import c5.h;
import e5.h0;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ContentDataSource extends c5.d {
    public final ContentResolver e;

    @Nullable
    public Uri f;

    @Nullable
    public AssetFileDescriptor g;

    @Nullable
    public FileInputStream h;
    public long i;
    public boolean j;

    public ContentDataSource(Context context) {
        super(false);
        this.e = context.getContentResolver();
    }

    public void close() throws ContentDataSourceException {
        this.f = null;
        try {
            try {
                FileInputStream fileInputStream = this.h;
                if (fileInputStream != null) {
                    fileInputStream.close();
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
                    throw new ContentDataSourceException(e);
                }
            } catch (IOException e2) {
                throw new ContentDataSourceException(e2);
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
                    throw new ContentDataSourceException(e3);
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

    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public long b(h hVar) throws ContentDataSourceException {
        try {
            Uri uri = hVar.a;
            this.f = uri;
            e(hVar);
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.e.openAssetFileDescriptor(uri, "r");
            this.g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + uri);
            }
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.h = fileInputStream;
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(hVar.f + startOffset) - startOffset;
            if (jSkip != hVar.f) {
                throw new EOFException();
            }
            long j = hVar.g;
            long jPosition = -1;
            if (j != -1) {
                this.i = j;
            } else {
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size != 0) {
                        jPosition = size - channel.position();
                    }
                    this.i = jPosition;
                } else {
                    this.i = length - jSkip;
                }
            }
            this.j = true;
            f(hVar);
            return this.i;
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Nullable
    public Uri getUri() {
        return this.f;
    }

    public int read(byte[] bArr, int i, int i2) throws ContentDataSourceException {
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
            int i3 = ((FileInputStream) h0.i(this.h)).read(bArr, i, i2);
            if (i3 == -1) {
                if (this.i == -1) {
                    return -1;
                }
                throw new ContentDataSourceException(new EOFException());
            }
            long j2 = this.i;
            if (j2 != -1) {
                this.i = j2 - ((long) i3);
            }
            c(i3);
            return i3;
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }
}
