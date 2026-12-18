package ik;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface d extends Cloneable {

    /* JADX INFO: compiled from: Buffer.java */
    public interface a {
    }

    byte[] D();

    void E(int i, byte b);

    int F(int i, byte[] bArr, int i2, int i3);

    int G(InputStream inputStream, int i) throws IOException;

    int H();

    boolean I(d dVar);

    int J(int i, byte[] bArr, int i2, int i3);

    d K(int i, int i2);

    String L();

    String M(Charset charset);

    byte N(int i);

    void O();

    int P();

    void Q(int i);

    int R(d dVar);

    byte[] S();

    void T(int i);

    int U(byte[] bArr);

    boolean V();

    int X(byte[] bArr, int i, int i2);

    void Y();

    d Z();

    int a0(int i, d dVar);

    int b0();

    d buffer();

    int c0();

    void clear();

    boolean d0();

    void e0(int i);

    d f0();

    byte get();

    d get(int i);

    int getIndex();

    boolean hasContent();

    boolean isReadOnly();

    int length();

    byte peek();

    void put(byte b);

    int skip(int i);

    String toString(String str);

    void writeTo(OutputStream outputStream) throws IOException;
}
