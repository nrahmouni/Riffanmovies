package th;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import wh.p;

/* JADX INFO: compiled from: ReadWrite.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j implements ei.g<String> {
    public final BufferedReader a;

    /* JADX INFO: compiled from: ReadWrite.kt */
    public static final class a implements Iterator<String>, xh.a {
        public String a;
        public boolean b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.a == null && !this.b) {
                String line = j.this.a.readLine();
                this.a = line;
                if (line == null) {
                    this.b = true;
                }
            }
            return this.a != null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public String next() {
            if (hasNext()) {
                String str = this.a;
                this.a = null;
                p.d(str);
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public j(BufferedReader bufferedReader) {
        p.g(bufferedReader, "reader");
        this.a = bufferedReader;
    }

    public Iterator<String> iterator() {
        return new a();
    }
}
