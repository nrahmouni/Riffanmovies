package sg.bigo.ads.common;

import android.content.Context;
import android.os.Parcel;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class e implements f {

    @NonNull
    public final Context b;
    private final Runnable a = new Runnable() { // from class: sg.bigo.ads.common.e.1
        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            eVar.c(eVar.b);
        }
    };
    public boolean c = false;
    public boolean d = false;

    public e(@NonNull Context context) {
        this.b = context;
    }

    @CallSuper
    private void B() {
        this.c = true;
        sg.bigo.ads.common.t.a.a(0, 3, b(), "onDataSaved, ".concat(String.valueOf(this)));
    }

    public abstract String a();

    public final void a(long j2) {
        sg.bigo.ads.common.n.d.a(this.a);
        if (j2 <= 0) {
            sg.bigo.ads.common.n.d.a(1, this.a);
        } else {
            sg.bigo.ads.common.n.d.a(1, this.a, j2);
        }
    }

    @CallSuper
    public void a(Context context) {
        this.c = true;
        sg.bigo.ads.common.t.a.a(0, 3, b(), "onDataLoaded, ".concat(String.valueOf(this)));
    }

    public abstract String b();

    public final synchronized void b(Context context) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                File file = new File(o.a(context), a());
                this.d = file.exists();
                byte[] bArrB = sg.bigo.ads.common.utils.g.b(file);
                if (bArrB == null) {
                    sg.bigo.ads.common.t.a.a(0, 4, b(), "data file not exist");
                    a(context);
                    return;
                }
                byte[] bArrB2 = sg.bigo.ads.common.utils.o.b(bArrB);
                if (bArrB2 == null) {
                    sg.bigo.ads.common.t.a.a(0, b(), "data decrypt failed length=" + bArrB.length);
                    file.delete();
                    a(context);
                    return;
                }
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrB2);
                try {
                    int iAvailable = byteArrayInputStream2.available();
                    byte[] bArr = new byte[iAvailable];
                    byteArrayInputStream2.read(bArr);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArr, 0, iAvailable);
                    parcelObtain.setDataPosition(0);
                    b(parcelObtain);
                    try {
                        byteArrayInputStream2.close();
                    } catch (IOException unused) {
                        sg.bigo.ads.common.t.a.a(0, 5, b(), "close data input stream failed");
                    }
                    a(context);
                } catch (Exception unused2) {
                    byteArrayInputStream = byteArrayInputStream2;
                    sg.bigo.ads.common.t.a.a(0, 5, b(), "DataFile load failed");
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                            sg.bigo.ads.common.t.a.a(0, 5, b(), "close data input stream failed");
                        }
                    }
                    a(context);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused4) {
                            sg.bigo.ads.common.t.a.a(0, 5, b(), "close data input stream failed");
                        }
                    }
                    a(context);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused5) {
        }
    }

    public final synchronized void c(Context context) {
        Throwable th;
        Throwable th2;
        String str;
        String str2;
        sg.bigo.ads.common.n.d.a(this.a);
        ByteArrayOutputStream byteArrayOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream = null;
        byteArrayOutputStream = null;
        try {
            try {
                Parcel parcelObtain = Parcel.obtain();
                a(parcelObtain);
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream2.write(parcelObtain.marshall());
                    byteArrayOutputStream2.flush();
                    byte[] bArrA = sg.bigo.ads.common.utils.o.a(byteArrayOutputStream2.toByteArray());
                    if (bArrA == null) {
                        sg.bigo.ads.common.t.a.a(0, b(), "## data encrypt failed.");
                        try {
                            byteArrayOutputStream2.close();
                        } catch (IOException unused) {
                            sg.bigo.ads.common.t.a.a(0, 5, b(), "close output stream failed");
                        }
                        this.d = true;
                        B();
                        return;
                    }
                    File file = new File(o.a(context), a());
                    File fileA = sg.bigo.ads.common.utils.g.a(file);
                    if (file.exists()) {
                        if (fileA.exists()) {
                            if (!file.delete()) {
                                str = "IOUtils";
                                str2 = "delete locked file failed: " + file.getName();
                                sg.bigo.ads.common.t.a.a(0, str, str2);
                            }
                        } else if (!file.renameTo(fileA)) {
                            str = "IOUtils";
                            str2 = "rename locked file failed: " + file.getName();
                            sg.bigo.ads.common.t.a.a(0, str, str2);
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                    try {
                                        fileOutputStream2.write(bArrA);
                                        fileOutputStream2.getFD().sync();
                                        if (fileA.exists() && !fileA.delete()) {
                                            sg.bigo.ads.common.t.a.a(0, "IOUtils", "delete backup file failed: " + fileA.getName());
                                        }
                                        fileOutputStream2.close();
                                    } catch (Exception unused2) {
                                        fileOutputStream = fileOutputStream2;
                                        sg.bigo.ads.common.t.a.a(0, "IOUtils", "write file " + file.getPath() + " failed");
                                        if (file.exists() && !file.delete()) {
                                            sg.bigo.ads.common.t.a.a(0, "IOUtils", "delete locked file with exception failed: " + file.getName());
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        sg.bigo.ads.common.t.a.a(0, 4, b(), "data saved:".concat(String.valueOf(this)));
                                        try {
                                            byteArrayOutputStream2.close();
                                        } catch (IOException unused3) {
                                            sg.bigo.ads.common.t.a.a(0, 5, b(), "close output stream failed");
                                        }
                                        this.d = true;
                                        B();
                                        return;
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        fileOutputStream = fileOutputStream2;
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        throw th2;
                                    }
                                } catch (Exception unused5) {
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        } catch (IOException unused6) {
                        }
                        byteArrayOutputStream2.close();
                    } catch (IOException unused7) {
                        sg.bigo.ads.common.t.a.a(0, 5, b(), "close output stream failed");
                    }
                    sg.bigo.ads.common.t.a.a(0, 4, b(), "data saved:".concat(String.valueOf(this)));
                    this.d = true;
                    B();
                    return;
                } catch (Exception unused8) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    sg.bigo.ads.common.t.a.a(0, 5, b(), "data save failed");
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused9) {
                            sg.bigo.ads.common.t.a.a(0, 5, b(), "close output stream failed");
                        }
                    }
                    this.d = true;
                    B();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused10) {
                            sg.bigo.ads.common.t.a.a(0, 5, b(), "close output stream failed");
                        }
                    }
                    this.d = true;
                    B();
                    throw th;
                }
            } catch (Exception unused11) {
            }
        } catch (Throwable th6) {
            th = th6;
        }
        throw th;
    }
}
