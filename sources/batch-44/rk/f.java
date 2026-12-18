package rk;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import tk.j;

/* JADX INFO: compiled from: HashedSession.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f extends a {
    public static final vk.c s = vk.b.a(f.class);
    public final e p;
    public transient boolean q;
    public transient boolean r;

    public f(e eVar, hh.a aVar) {
        super(eVar, aVar);
        this.q = false;
        this.r = false;
        this.p = eVar;
    }

    public synchronized void C() {
        FileInputStream fileInputStream;
        Exception e;
        if (E()) {
            c(System.currentTimeMillis());
            vk.c cVar = s;
            if (cVar.f()) {
                cVar.i("De-idling " + super.getId(), new Object[0]);
            }
            try {
                File file = new File(this.p.U, super.getId());
                if (!file.exists() || !file.canRead()) {
                    throw new FileNotFoundException(file.getName());
                }
                fileInputStream = new FileInputStream(file);
                try {
                    this.q = false;
                    this.p.F0(fileInputStream, this);
                    j.a(fileInputStream);
                    i();
                    if (this.p.R == 0) {
                        file.delete();
                    }
                } catch (Exception e2) {
                    e = e2;
                    s.c("Problem de-idling session " + super.getId(), e);
                    if (fileInputStream != null) {
                        j.a(fileInputStream);
                    }
                    invalidate();
                }
            } catch (Exception e3) {
                fileInputStream = null;
                e = e3;
            }
        }
    }

    public synchronized void D() throws Exception {
        G(false);
        this.q = true;
    }

    public synchronized boolean E() {
        return this.q;
    }

    public synchronized void F(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(o());
        dataOutputStream.writeUTF(s());
        dataOutputStream.writeLong(q());
        dataOutputStream.writeLong(m());
        dataOutputStream.writeInt(t());
        dataOutputStream.writeInt(n());
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(dataOutputStream);
        Enumeration<String> enumerationB = b();
        while (enumerationB.hasMoreElements()) {
            String strNextElement = enumerationB.nextElement();
            objectOutputStream.writeUTF(strNextElement);
            objectOutputStream.writeObject(j(strNextElement));
        }
        objectOutputStream.close();
    }

    public synchronized void G(boolean z) throws Exception {
        Exception e;
        File file;
        if (!E() && !this.r) {
            vk.c cVar = s;
            if (cVar.f()) {
                cVar.i("Saving {} {}", new Object[]{super.getId(), Boolean.valueOf(z)});
            }
            FileOutputStream fileOutputStream = null;
            try {
                file = new File(this.p.U, super.getId());
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        B();
                        F(fileOutputStream2);
                        j.b(fileOutputStream2);
                        if (z) {
                            i();
                        } else {
                            f();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        H();
                        if (fileOutputStream != null) {
                            j.b(fileOutputStream);
                        }
                        if (file != null) {
                            file.delete();
                        }
                        throw e;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
                file = null;
            }
        }
    }

    public synchronized void H() {
        this.r = true;
    }

    @Override // rk.a
    public void e() {
        if (this.p.S != 0) {
            C();
        }
        super.e();
    }

    @Override // rk.a
    public void k() throws IllegalStateException {
        super.k();
        if (this.p.U != null && getId() != null) {
            new File(this.p.U, getId()).delete();
        }
    }

    @Override // rk.a
    public void x(int i) {
        super.x(i);
        if (r() > 0) {
            long jR = (((long) r()) * 1000) / 10;
            e eVar = this.p;
            if (jR < eVar.Q) {
                eVar.L0((i + 9) / 10);
            }
        }
    }

    public f(e eVar, long j2, long j5, String str) {
        super(eVar, j2, j5, str);
        this.q = false;
        this.r = false;
        this.p = eVar;
    }
}
