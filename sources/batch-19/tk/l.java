package tk;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import javax.servlet.ServletException;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.MultiMap;

/* JADX INFO: compiled from: MultiPartInputStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class l {
    public static final vk.c h = vk.b.a(l.class);
    public static final gh.g i = new gh.g(System.getProperty("java.io.tmpdir"));
    public InputStream a;
    public gh.g b;
    public String c;
    public MultiMap<String> d;
    public File e;
    public File f;
    public boolean g;

    /* JADX INFO: compiled from: MultiPartInputStream.java */
    public class a extends FilterInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = ((FilterInputStream) this).in.read();
            if (i < 0 || i != 61) {
                return i;
            }
            int i2 = ((FilterInputStream) this).in.read();
            int i3 = ((FilterInputStream) this).in.read();
            if (i2 < 0 || i3 < 0) {
                throw new IOException("Unexpected end to quoted-printable byte");
            }
            return Integer.parseInt(new String(new char[]{(char) i2, (char) i3}), 16);
        }
    }

    /* JADX INFO: compiled from: MultiPartInputStream.java */
    public static class b extends InputStream {
        public n a;
        public String b;
        public byte[] c;
        public int d;

        @Override // java.io.InputStream
        public int read() throws IOException {
            byte[] bArr = this.c;
            if (bArr == null || this.d >= bArr.length) {
                String strD = this.a.d();
                this.b = strD;
                if (strD == null) {
                    return -1;
                }
                if (strD.startsWith("--")) {
                    this.c = (this.b + "\r\n").getBytes();
                } else if (this.b.length() == 0) {
                    this.c = "\r\n".getBytes();
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((this.b.length() * 4) / 3) + 2);
                    d.b(this.b, byteArrayOutputStream);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    this.c = byteArrayOutputStream.toByteArray();
                }
                this.d = 0;
            }
            byte[] bArr2 = this.c;
            int i = this.d;
            this.d = i + 1;
            return bArr2[i];
        }

        public b(n nVar) {
            this.a = nVar;
        }
    }

    /* JADX INFO: compiled from: MultiPartInputStream.java */
    public class c implements hh.m {
        public String a;
        public String b;
        public File c;
        public OutputStream d;
        public g e;
        public String f;
        public MultiMap<String> g;
        public long h = 0L;
        public boolean i = true;

        public c(String str, String str2) throws IOException {
            this.a = str;
            this.b = str2;
        }

        public void a() throws IOException {
            File file;
            if (this.i && (file = this.c) != null && file.exists()) {
                this.c.delete();
            }
        }

        public void b() throws IOException {
            this.d.close();
        }

        public void c() throws IOException {
            OutputStream outputStream;
            File fileCreateTempFile = File.createTempFile("MultiPart", "", l.this.e);
            this.c = fileCreateTempFile;
            fileCreateTempFile.setReadable(false, false);
            this.c.setReadable(true, true);
            if (l.this.g) {
                this.c.deleteOnExit();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.c));
            if (this.h > 0 && (outputStream = this.d) != null) {
                outputStream.flush();
                this.e.writeTo(bufferedOutputStream);
                this.d.close();
                this.e = null;
            }
            this.d = bufferedOutputStream;
        }

        public String d() {
            return this.b;
        }

        public void delete() throws IOException {
            File file = this.c;
            if (file == null || !file.exists()) {
                return;
            }
            this.c.delete();
        }

        public String e() {
            return this.f;
        }

        public InputStream f() throws IOException {
            return this.c != null ? new BufferedInputStream(new FileInputStream(this.c)) : new ByteArrayInputStream(this.e.d(), 0, this.e.size());
        }

        public String g() {
            return this.a;
        }

        public void h() throws IOException {
            String str = this.b;
            if (str != null && str.trim().length() > 0) {
                c();
                return;
            }
            g gVar = new g();
            this.e = gVar;
            this.d = gVar;
        }

        public void i(String str) {
            this.f = str;
        }

        public void j(MultiMap<String> multiMap) {
            this.g = multiMap;
        }

        public void k(int i) throws IOException {
            if (l.this.b.c() > 0 && this.h + 1 > l.this.b.c()) {
                throw new IllegalStateException("Multipart Mime part " + this.a + " exceeds max filesize");
            }
            if (l.this.b.a() > 0 && this.h + 1 > l.this.b.a() && this.c == null) {
                c();
            }
            this.d.write(i);
            this.h++;
        }

        public void l(byte[] bArr, int i, int i2) throws IOException {
            if (l.this.b.c() > 0 && this.h + ((long) i2) > l.this.b.c()) {
                throw new IllegalStateException("Multipart Mime part " + this.a + " exceeds max filesize");
            }
            if (l.this.b.a() > 0 && this.h + ((long) i2) > l.this.b.a() && this.c == null) {
                c();
            }
            this.d.write(bArr, i, i2);
            this.h += (long) i2;
        }
    }

    public final String b(String str) {
        String strTrim = str.substring(str.indexOf(61) + 1).trim();
        if (!strTrim.matches(".??[a-z,A-Z]\\:\\\\[^\\\\].*")) {
            return m.h(strTrim, true);
        }
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '\"' || cCharAt == '\'') {
            strTrim = strTrim.substring(1);
        }
        char cCharAt2 = strTrim.charAt(strTrim.length() - 1);
        return (cCharAt2 == '\"' || cCharAt2 == '\'') ? strTrim.substring(0, strTrim.length() - 1) : strTrim;
    }

    public Collection<hh.m> c() {
        MultiMap<String> multiMap = this.d;
        if (multiMap == null) {
            return Collections.emptyList();
        }
        Collection collectionValues = multiMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.addAll(LazyList.getList(it.next(), false));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x025a */
    /* JADX WARN: Code duplicated, block: B:127:0x0261 */
    public void e() throws ServletException, IOException {
        String strE;
        InputStream aVar;
        int i2;
        boolean z;
        if (this.d != null) {
            return;
        }
        this.d = new MultiMap<>();
        String str = this.c;
        if (str == null || !str.startsWith("multipart/form-data")) {
            return;
        }
        String str2 = "";
        if (this.b.b() == null || "".equals(this.b.b())) {
            this.e = this.f;
        } else {
            File file = new File(this.b.b());
            if (file.isAbsolute()) {
                this.e = file;
            } else {
                this.e = new File(this.f, this.b.b());
            }
        }
        if (!this.e.exists()) {
            this.e.mkdirs();
        }
        int iIndexOf = this.c.indexOf("boundary=");
        String str3 = ";";
        boolean z2 = true;
        if (iIndexOf >= 0) {
            int iIndexOf2 = this.c.indexOf(";", iIndexOf);
            if (iIndexOf2 < 0) {
                iIndexOf2 = this.c.length();
            }
            strE = m.e(f(this.c.substring(iIndexOf, iIndexOf2), true).trim());
        } else {
            strE = "";
        }
        String str4 = "--" + strE;
        byte[] bytes = (str4 + "--").getBytes("ISO-8859-1");
        boolean z3 = false;
        try {
            String strD = ((n) this.a).d();
            if (strD == null) {
                throw new IOException("Missing content for multipart request");
            }
            String strTrim = strD.trim();
            boolean z4 = false;
            while (strTrim != null && !strTrim.equals(str4)) {
                if (!z4) {
                    h.g("Badly formatted multipart request", new Object[0]);
                    z4 = true;
                }
                strTrim = ((n) this.a).d();
                if (strTrim != null) {
                    strTrim = strTrim.trim();
                }
            }
            if (strTrim == null || strTrim.length() == 0) {
                throw new IOException("Missing initial multi part boundary");
            }
            boolean z5 = false;
            long length = 0;
            loop1: while (!z5) {
                MultiMap<String> multiMap = new MultiMap<>();
                String str5 = null;
                String str6 = null;
                String str7 = null;
                while (true) {
                    String strD2 = ((n) this.a).d();
                    if (strD2 == null) {
                        break loop1;
                    }
                    if (str2.equals(strD2)) {
                        break;
                    }
                    String str8 = str2;
                    String str9 = str3;
                    boolean z6 = z2;
                    length += (long) strD2.length();
                    if (this.b.d() > 0 && length > this.b.d()) {
                        throw new IllegalStateException("Request exceeds maxRequestSize (" + this.b.d() + ")");
                    }
                    int iIndexOf3 = strD2.indexOf(58, 0);
                    if (iIndexOf3 > 0) {
                        String lowerCase = strD2.substring(0, iIndexOf3).trim().toLowerCase(Locale.ENGLISH);
                        String strTrim2 = strD2.substring(iIndexOf3 + 1, strD2.length()).trim();
                        multiMap.put(lowerCase, strTrim2);
                        if (lowerCase.equalsIgnoreCase("content-disposition")) {
                            str5 = strTrim2;
                        }
                        if (lowerCase.equalsIgnoreCase("content-type")) {
                            str6 = strTrim2;
                        }
                        if (lowerCase.equals("content-transfer-encoding")) {
                            str7 = strTrim2;
                        }
                    }
                    str2 = str8;
                    z2 = z6;
                    str3 = str9;
                    z3 = false;
                }
                if (str5 == null) {
                    throw new IOException("Missing content-disposition");
                }
                m mVar = new m(str5, str3, z3, z2);
                boolean z7 = z3;
                String strB = null;
                String strF = null;
                while (mVar.hasMoreTokens()) {
                    String strTrim3 = mVar.nextToken().trim();
                    String str10 = str2;
                    String lowerCase2 = strTrim3.toLowerCase(Locale.ENGLISH);
                    String str11 = str3;
                    if (strTrim3.startsWith("form-data")) {
                        z7 = true;
                    } else if (lowerCase2.startsWith("name=")) {
                        strF = f(strTrim3, true);
                    } else if (lowerCase2.startsWith("filename=")) {
                        strB = b(strTrim3);
                    }
                    str2 = str10;
                    str3 = str11;
                }
                if (z7 && strF != null) {
                    c cVar = new c(strF, strB);
                    cVar.j(multiMap);
                    cVar.i(str6);
                    this.d.add(strF, cVar);
                    cVar.h();
                    if ("base64".equalsIgnoreCase(str7)) {
                        aVar = new b((n) this.a);
                    } else {
                        aVar = "quoted-printable".equalsIgnoreCase(str7) ? new a(this.a) : this.a;
                    }
                    int i3 = -2;
                    int i4 = -2;
                    boolean z8 = false;
                    boolean z9 = false;
                    while (true) {
                        boolean z10 = z9;
                        boolean z11 = z8;
                        i2 = 0;
                        while (true) {
                            try {
                                int i5 = i4 != i3 ? i4 : aVar.read();
                                if (i5 != -1) {
                                    length++;
                                    if (this.b.d() > 0 && length > this.b.d()) {
                                        throw new IllegalStateException("Request exceeds maxRequestSize (" + this.b.d() + ")");
                                    }
                                    int i6 = 13;
                                    if (i5 != 13) {
                                        if (i5 == 10) {
                                            i6 = 13;
                                        } else if (i2 < 0 || i2 >= bytes.length || i5 != bytes[i2]) {
                                            if (z11) {
                                                cVar.k(13);
                                            }
                                            if (z10) {
                                                cVar.k(10);
                                            }
                                            if (i2 > 0) {
                                                cVar.l(bytes, 0, i2);
                                            }
                                            cVar.k(i5);
                                            i2 = -1;
                                            i3 = -2;
                                            z11 = false;
                                            i4 = -2;
                                            z10 = false;
                                        } else {
                                            i2++;
                                            i3 = -2;
                                            i4 = -2;
                                        }
                                    }
                                    if (i5 == i6) {
                                        aVar.mark(1);
                                        i4 = aVar.read();
                                        if (i4 != 10) {
                                            aVar.reset();
                                            i4 = -2;
                                        }
                                    } else {
                                        i4 = -2;
                                    }
                                }
                                if (i2 <= 0 || i2 >= bytes.length - 2) {
                                    z = true;
                                    if (i2 == bytes.length - 1) {
                                        if (z11) {
                                            cVar.k(13);
                                        }
                                        if (z10) {
                                            cVar.k(10);
                                        }
                                        cVar.l(bytes, 0, i2);
                                        i2 = -1;
                                        z11 = false;
                                        z10 = false;
                                    }
                                } else {
                                    z = true;
                                    if (z11) {
                                        cVar.k(13);
                                    }
                                    if (z10) {
                                        cVar.k(10);
                                    }
                                    cVar.l(bytes, 0, i2);
                                    i2 = -1;
                                    z11 = false;
                                    z10 = false;
                                }
                                if (i2 > 0 || i5 == -1) {
                                    break;
                                    break;
                                }
                                if (z11) {
                                    cVar.k(13);
                                }
                                if (z10) {
                                    cVar.k(10);
                                }
                                z8 = i5 == 13 ? z : false;
                                z9 = (i5 == 10 || i4 == 10) ? z : false;
                                if (i4 == 10) {
                                    i4 = -2;
                                }
                                i3 = -2;
                            } catch (Throwable th) {
                                cVar.b();
                                throw th;
                            }
                        }
                    }
                    if (i2 == bytes.length) {
                        z5 = z;
                    }
                    cVar.b();
                    z2 = z;
                } else {
                    z2 = true;
                }
                z3 = false;
            }
            if (!z5) {
                throw new IOException("Incomplete parts");
            }
        } catch (IOException e) {
            h.g("Badly formatted multipart request", new Object[0]);
            throw e;
        }
    }

    public final String f(String str, boolean z) {
        return m.g(str.substring(str.indexOf(61) + 1).trim());
    }

    public l(InputStream inputStream, String str, gh.g gVar, File file) {
        this.a = new n(inputStream);
        this.c = str;
        this.b = gVar;
        this.f = file;
        if (file == null) {
            this.f = new File(System.getProperty("java.io.tmpdir"));
        }
        if (this.b == null) {
            this.b = new gh.g(this.f.getAbsolutePath());
        }
    }

    public void a() throws MultiException {
        Collection<hh.m> collectionC = c();
        MultiException multiException = new MultiException();
        Iterator<hh.m> it = collectionC.iterator();
        while (it.hasNext()) {
            try {
                ((c) it.next()).a();
            } catch (Exception e) {
                multiException.add(e);
            }
        }
        this.d.clear();
        multiException.ifExceptionThrowMulti();
    }

    public Collection<hh.m> d() throws ServletException, IOException {
        e();
        Collection collectionValues = this.d.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.addAll(LazyList.getList(it.next(), false));
        }
        return arrayList;
    }
}
