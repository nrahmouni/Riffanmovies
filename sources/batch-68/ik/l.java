package ik;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintWriter;
import java.io.Writer;
import org.eclipse.jetty.io.RuntimeIOException;

/* JADX INFO: compiled from: UncheckedPrintWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class l extends PrintWriter {
    public static final vk.c e = vk.b.a(l.class);
    public boolean a;
    public IOException b;
    public boolean c;
    public String d;

    public l(Writer writer) {
        this(writer, false);
    }

    @Override // java.io.PrintWriter
    public void print(boolean z) {
        write(z ? "true" : "false");
    }

    @Override // java.io.PrintWriter
    public void println() {
        h();
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(int i) {
        try {
            synchronized (((PrintWriter) this).lock) {
                try {
                    d();
                    ((PrintWriter) this).out.write(i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e2) {
            i(e2);
        }
    }

    public l(Writer writer, boolean z) {
        super(writer, z);
        this.c = false;
        this.a = z;
        this.d = System.getProperty("line.separator");
    }

    @Override // java.io.PrintWriter
    public boolean checkError() {
        return this.b != null || super.checkError();
    }

    @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            synchronized (((PrintWriter) this).lock) {
                ((PrintWriter) this).out.close();
                this.c = true;
            }
        } catch (IOException e2) {
            i(e2);
        }
    }

    public final void d() throws IOException {
        if (this.b != null) {
            throw new RuntimeIOException(this.b);
        }
        if (this.c) {
            throw new IOException("Stream closed");
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        try {
            synchronized (((PrintWriter) this).lock) {
                d();
                ((PrintWriter) this).out.flush();
            }
        } catch (IOException e2) {
            i(e2);
        }
    }

    public final void h() {
        try {
            synchronized (((PrintWriter) this).lock) {
                try {
                    d();
                    ((PrintWriter) this).out.write(this.d);
                    if (this.a) {
                        ((PrintWriter) this).out.flush();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e2) {
            i(e2);
        }
    }

    @Override // java.io.PrintWriter
    public void print(char c) {
        write(c);
    }

    @Override // java.io.PrintWriter
    public void println(boolean z) {
        synchronized (((PrintWriter) this).lock) {
            print(z);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void setError() {
        i(new IOException());
    }

    public final void i(Throwable th) {
        super.setError();
        if (th instanceof IOException) {
            this.b = (IOException) th;
        } else {
            IOException iOException = new IOException(String.valueOf(th));
            this.b = iOException;
            iOException.initCause(th);
        }
        e.a(th);
    }

    @Override // java.io.PrintWriter
    public void print(int i) {
        write(String.valueOf(i));
    }

    @Override // java.io.PrintWriter
    public void print(long j2) {
        write(String.valueOf(j2));
    }

    @Override // java.io.PrintWriter
    public void print(float f) {
        write(String.valueOf(f));
    }

    @Override // java.io.PrintWriter
    public void print(double d) {
        write(String.valueOf(d));
    }

    @Override // java.io.PrintWriter
    public void println(char c) {
        synchronized (((PrintWriter) this).lock) {
            print(c);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void print(char[] cArr) {
        write(cArr);
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr, int i, int i3) {
        try {
            synchronized (((PrintWriter) this).lock) {
                try {
                    d();
                    ((PrintWriter) this).out.write(cArr, i, i3);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e2) {
            i(e2);
        }
    }

    @Override // java.io.PrintWriter
    public void print(String str) {
        if (str == null) {
            str = "null";
        }
        write(str);
    }

    @Override // java.io.PrintWriter
    public void print(Object obj) {
        write(String.valueOf(obj));
    }

    @Override // java.io.PrintWriter
    public void println(int i) {
        synchronized (((PrintWriter) this).lock) {
            print(i);
            println();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr) {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.PrintWriter
    public void println(long j2) {
        synchronized (((PrintWriter) this).lock) {
            print(j2);
            println();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str, int i, int i3) {
        try {
            synchronized (((PrintWriter) this).lock) {
                try {
                    d();
                    ((PrintWriter) this).out.write(str, i, i3);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e2) {
            i(e2);
        }
    }

    @Override // java.io.PrintWriter
    public void println(float f) {
        synchronized (((PrintWriter) this).lock) {
            print(f);
            println();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str) {
        write(str, 0, str.length());
    }

    @Override // java.io.PrintWriter
    public void println(double d) {
        synchronized (((PrintWriter) this).lock) {
            print(d);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(char[] cArr) {
        synchronized (((PrintWriter) this).lock) {
            print(cArr);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(String str) {
        synchronized (((PrintWriter) this).lock) {
            print(str);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(Object obj) {
        synchronized (((PrintWriter) this).lock) {
            print(obj);
            println();
        }
    }
}
