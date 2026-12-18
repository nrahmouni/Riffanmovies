package th;

import ih.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: FileReadWrite.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g extends e {
    public static final ByteBuffer d(int i, CharsetEncoder charsetEncoder) {
        p.g(charsetEncoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i * ((int) Math.ceil(charsetEncoder.maxBytesPerChar())));
        p.f(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    public static final void e(File file, Charset charset, l<? super String, s> lVar) throws IOException {
        p.g(file, "<this>");
        p.g(charset, "charset");
        p.g(lVar, "action");
        k.c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), lVar);
    }

    public static final CharsetEncoder f(Charset charset) {
        p.g(charset, "<this>");
        return charset.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
    }

    public static final List<String> g(File file, Charset charset) throws IOException {
        p.g(file, "<this>");
        p.g(charset, "charset");
        final ArrayList arrayList = new ArrayList();
        e(file, charset, new l() { // from class: th.f
            public final Object invoke(Object obj) {
                return g.i(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ List h(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = fi.c.b;
        }
        return g(file, charset);
    }

    public static final s i(ArrayList arrayList, String str) {
        p.g(str, "it");
        arrayList.add(str);
        return s.a;
    }

    public static final String j(File file, Charset charset) throws IOException {
        p.g(file, "<this>");
        p.g(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strE = k.e(inputStreamReader);
            b.a(inputStreamReader, null);
            return strE;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b.a(inputStreamReader, th2);
                throw th3;
            }
        }
    }

    public static /* synthetic */ String k(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = fi.c.b;
        }
        return j(file, charset);
    }

    public static final void l(File file, byte[] bArr) throws IOException {
        p.g(file, "<this>");
        p.g(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            s sVar = s.a;
            b.a(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b.a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static final void m(File file, String str, Charset charset) throws IOException {
        p.g(file, "<this>");
        p.g(str, "text");
        p.g(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            o(fileOutputStream, str, charset);
            s sVar = s.a;
            b.a(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b.a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static /* synthetic */ void n(File file, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = fi.c.b;
        }
        m(file, str, charset);
    }

    public static final void o(OutputStream outputStream, String str, Charset charset) throws IOException {
        p.g(outputStream, "<this>");
        p.g(str, "text");
        p.g(charset, "charset");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            p.f(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderF = f(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        p.d(charsetEncoderF);
        ByteBuffer byteBufferD = d(8192, charsetEncoderF);
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            char[] cArrArray = charBufferAllocate.array();
            p.f(cArrArray, "array(...)");
            str.getChars(i, i3, cArrArray, i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderF.encode(charBufferAllocate, byteBufferD, i3 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferD.array(), 0, byteBufferD.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferD.clear();
            i = i3;
        }
    }
}
