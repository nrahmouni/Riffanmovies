package tk;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: compiled from: IO.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j {
    public static final vk.c a = vk.b.a(j.class);
    public static final byte[] b = {13, 10};
    public static int c = 65536;
    public static c d;
    public static b e;
    public static d f;
    public static PrintWriter g;

    /* JADX INFO: compiled from: IO.java */
    public static class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            return -1;
        }
    }

    /* JADX INFO: compiled from: IO.java */
    public static class c extends OutputStream {
        public c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
        }
    }

    /* JADX INFO: compiled from: IO.java */
    public static class d extends Writer {
        public d() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i) {
        }

        @Override // java.io.Writer
        public void write(String str) {
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) {
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
        }
    }

    static {
        d = new c();
        e = new b();
        f = new d();
        g = new PrintWriter(f);
    }

    public static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                a.h(e2);
            }
        }
    }

    public static void b(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                a.h(e2);
            }
        }
    }

    public static void c(InputStream inputStream, OutputStream outputStream) throws IOException {
        d(inputStream, outputStream, -1L);
    }

    public static void d(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[c];
        if (j >= 0) {
            while (j > 0) {
                int i = c;
                if (j < i) {
                    i = (int) j;
                }
                int i2 = inputStream.read(bArr, 0, i);
                if (i2 == -1) {
                    return;
                }
                j -= (long) i2;
                outputStream.write(bArr, 0, i2);
            }
            return;
        }
        while (true) {
            int i3 = inputStream.read(bArr, 0, c);
            if (i3 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i3);
            }
        }
    }

    public static void e(Reader reader, Writer writer, long j) throws IOException {
        int i;
        char[] cArr = new char[c];
        if (j >= 0) {
            while (j > 0) {
                int i2 = c;
                int i3 = j < ((long) i2) ? reader.read(cArr, 0, (int) j) : reader.read(cArr, 0, i2);
                if (i3 == -1) {
                    return;
                }
                j -= (long) i3;
                writer.write(cArr, 0, i3);
            }
            return;
        }
        if (writer instanceof PrintWriter) {
            PrintWriter printWriter = (PrintWriter) writer;
            while (!printWriter.checkError() && (i = reader.read(cArr, 0, c)) != -1) {
                writer.write(cArr, 0, i);
            }
            return;
        }
        while (true) {
            int i4 = reader.read(cArr, 0, c);
            if (i4 == -1) {
                return;
            } else {
                writer.write(cArr, 0, i4);
            }
        }
    }

    public static InputStream f() {
        return e;
    }

    public static PrintWriter g() {
        return g;
    }

    public static boolean delete(File file) {
        if (!file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            for (int i = 0; fileArrListFiles != null && i < fileArrListFiles.length; i++) {
                delete(fileArrListFiles[i]);
            }
        }
        return file.delete();
    }
}
