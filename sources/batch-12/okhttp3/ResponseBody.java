package okhttp3;

import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import fi.c;
import ih.s;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import th.b;
import vh.l;
import wh.i;
import wh.n;
import wh.p;

/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ResponseBody implements Closeable {
    public static final Companion Companion = new Companion(null);
    private Reader reader;

    /* JADX INFO: compiled from: ResponseBody.kt */
    public static final class BomAwareReader extends Reader {
        private final Charset charset;
        private boolean closed;
        private Reader delegate;
        private final BufferedSource source;

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            s sVar;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader == null) {
                sVar = null;
            } else {
                reader.close();
                sVar = s.a;
            }
            if (sVar == null) {
                this.source.close();
            }
        }

        public BomAwareReader(BufferedSource bufferedSource, Charset charset) {
            p.g(bufferedSource, "source");
            p.g(charset, "charset");
            this.source = bufferedSource;
            this.charset = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            p.g(cArr, "cbuf");
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.inputStream(), Util.readBomAsCharset(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: ResponseBody.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, String str, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        public final ResponseBody create(String str, MediaType mediaType) {
            p.g(str, "<this>");
            Charset charset = c.b;
            if (mediaType != null) {
                Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
                if (charsetCharset$default == null) {
                    mediaType = MediaType.Companion.parse(mediaType + "; charset=utf-8");
                } else {
                    charset = charsetCharset$default;
                }
            }
            Buffer bufferWriteString = new Buffer().writeString(str, charset);
            return create(bufferWriteString, mediaType, bufferWriteString.size());
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(bArr, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(byteString, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, BufferedSource bufferedSource, MediaType mediaType, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            if ((i & 2) != 0) {
                j2 = -1;
            }
            return companion.create(bufferedSource, mediaType, j2);
        }

        public final ResponseBody create(byte[] bArr, MediaType mediaType) {
            p.g(bArr, "<this>");
            return create(new Buffer().write(bArr), mediaType, bArr.length);
        }

        public final ResponseBody create(ByteString byteString, MediaType mediaType) {
            p.g(byteString, "<this>");
            return create(new Buffer().write(byteString), mediaType, byteString.size());
        }

        public final ResponseBody create(final BufferedSource bufferedSource, final MediaType mediaType, final long j2) {
            p.g(bufferedSource, "<this>");
            return new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
                @Override // okhttp3.ResponseBody
                public long contentLength() {
                    return j2;
                }

                @Override // okhttp3.ResponseBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.ResponseBody
                public BufferedSource source() {
                    return bufferedSource;
                }
            };
        }

        public final ResponseBody create(MediaType mediaType, String str) {
            p.g(str, "content");
            return create(str, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, byte[] bArr) {
            p.g(bArr, "content");
            return create(bArr, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, ByteString byteString) {
            p.g(byteString, "content");
            return create(byteString, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, long j2, BufferedSource bufferedSource) {
            p.g(bufferedSource, "content");
            return create(bufferedSource, mediaType, j2);
        }
    }

    public static final ResponseBody create(String str, MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    public static final ResponseBody create(MediaType mediaType, long j2, BufferedSource bufferedSource) {
        return Companion.create(mediaType, j2, bufferedSource);
    }

    public static final ResponseBody create(MediaType mediaType, String str) {
        return Companion.create(mediaType, str);
    }

    public static final ResponseBody create(MediaType mediaType, ByteString byteString) {
        return Companion.create(mediaType, byteString);
    }

    public static final ResponseBody create(MediaType mediaType, byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    public static final ResponseBody create(BufferedSource bufferedSource, MediaType mediaType, long j2) {
        return Companion.create(bufferedSource, mediaType, j2);
    }

    public static final ResponseBody create(ByteString byteString, MediaType mediaType) {
        return Companion.create(byteString, mediaType);
    }

    public static final ResponseBody create(byte[] bArr, MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract BufferedSource source();

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this), charset());
        this.reader = bomAwareReader;
        return bomAwareReader;
    }

    private final Charset charset() {
        Charset charset;
        MediaType mediaTypeContentType = contentType();
        if (mediaTypeContentType == null) {
            charset = null;
        } else {
            charset = mediaTypeContentType.charset(c.b);
        }
        if (charset == null) {
            return c.b;
        }
        return charset;
    }

    private final <T> T consumeSource(l<? super BufferedSource, ? extends T> lVar, l<? super T, Integer> lVar2) throws IOException {
        long jContentLength = contentLength();
        if (jContentLength <= 2147483647L) {
            BufferedSource bufferedSourceRetrofitExceptionCatchingRequestBody_source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this);
            try {
                T t = (T) lVar.invoke(bufferedSourceRetrofitExceptionCatchingRequestBody_source);
                n.b(1);
                b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, null);
                n.a(1);
                int iIntValue = ((Number) lVar2.invoke(t)).intValue();
                if (jContentLength != -1 && jContentLength != iIntValue) {
                    throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iIntValue + ") disagree");
                }
                return t;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    n.b(1);
                    b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, th);
                    n.a(1);
                    throw th2;
                }
            }
        }
        throw new IOException(p.p("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
    }

    public final InputStream byteStream() {
        return OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this).inputStream();
    }

    public final ByteString byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength <= 2147483647L) {
            BufferedSource bufferedSourceRetrofitExceptionCatchingRequestBody_source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this);
            try {
                ByteString byteString = bufferedSourceRetrofitExceptionCatchingRequestBody_source.readByteString();
                b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, null);
                int size = byteString.size();
                if (jContentLength != -1 && jContentLength != size) {
                    throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + size + ") disagree");
                }
                return byteString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, th);
                    throw th2;
                }
            }
        }
        throw new IOException(p.p("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength <= 2147483647L) {
            BufferedSource bufferedSourceRetrofitExceptionCatchingRequestBody_source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this);
            try {
                byte[] byteArray = bufferedSourceRetrofitExceptionCatchingRequestBody_source.readByteArray();
                b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, null);
                int length = byteArray.length;
                if (jContentLength != -1 && jContentLength != length) {
                    throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
                }
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, th);
                    throw th2;
                }
            }
        }
        throw new IOException(p.p("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this));
    }

    public final String string() throws IOException {
        BufferedSource bufferedSourceRetrofitExceptionCatchingRequestBody_source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this);
        try {
            String string = bufferedSourceRetrofitExceptionCatchingRequestBody_source.readString(Util.readBomAsCharset(bufferedSourceRetrofitExceptionCatchingRequestBody_source, charset()));
            b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(bufferedSourceRetrofitExceptionCatchingRequestBody_source, th);
                throw th2;
            }
        }
    }
}
