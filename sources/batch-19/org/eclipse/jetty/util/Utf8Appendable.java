package org.eclipse.jetty.util;

import java.io.IOException;
import tk.p;
import vk.b;
import vk.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class Utf8Appendable {
    public static final c d = b.a(Utf8Appendable.class);
    public static final byte[] e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 10, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 3, 3, 11, 6, 6, 6, 5, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};
    public static final byte[] f = {0, 12, 24, 36, 60, 96, 84, 12, 12, 12, 48, 72, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 0, 12, 12, 12, 12, 12, 0, 12, 0, 12, 12, 12, 24, 12, 12, 12, 12, 12, 24, 12, 24, 12, 12, 12, 12, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 12, 12, 12, 12, 36, 12, 36, 12, 12, 12, 36, 12, 12, 12, 12, 12, 36, 12, 36, 12, 12, 12, 36, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};
    public final Appendable a;
    public int b = 0;
    public int c;

    public static class NotUtf8Exception extends IllegalArgumentException {
        public NotUtf8Exception(String str) {
            super("Not valid UTF8! " + str);
        }
    }

    public void b(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            try {
                c(bArr[i]);
                i++;
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public void f() {
        this.b = 0;
    }

    public void c(byte b) throws IOException {
        if (b > 0 && this.b == 0) {
            this.a.append((char) (b & 255));
            return;
        }
        int i = b & 255;
        byte b2 = e[i];
        int i2 = this.b;
        int i3 = i2 == 0 ? (255 >> b2) & i : (i & 63) | (this.c << 6);
        this.c = i3;
        byte b3 = f[i2 + b2];
        if (b3 == 0) {
            this.b = b3;
            if (i3 < 55296) {
                this.a.append((char) i3);
                return;
            }
            for (char c : Character.toChars(i3)) {
                this.a.append(c);
            }
            return;
        }
        if (b3 != 12) {
            this.b = b3;
            return;
        }
        String str = "byte " + p.h(b) + " in state " + (this.b / 12);
        this.c = 0;
        this.b = 0;
        this.a.append((char) 65533);
        throw new NotUtf8Exception(str);
    }

    public boolean e() {
        return this.b == 0;
    }

    public Utf8Appendable(Appendable appendable) {
        this.a = appendable;
    }

    public void a(byte b) {
        try {
            c(b);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void d() {
        if (e()) {
            return;
        }
        this.c = 0;
        this.b = 0;
        try {
            this.a.append((char) 65533);
            throw new NotUtf8Exception("incomplete UTF8 sequence");
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String g() {
        if (!e()) {
            this.c = 0;
            this.b = 0;
            try {
                this.a.append((char) 65533);
                NotUtf8Exception notUtf8Exception = new NotUtf8Exception("incomplete UTF8 sequence");
                c cVar = d;
                cVar.g(notUtf8Exception.toString(), new Object[0]);
                cVar.a(notUtf8Exception);
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
        return this.a.toString();
    }
}
