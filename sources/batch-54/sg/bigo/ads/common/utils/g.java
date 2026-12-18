package sg.bigo.ads.common.utils;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g {
    public static File a(File file) {
        return new File(file.getPath() + ".bak");
    }

    @NonNull
    public static String a(InputStream inputStream) throws Throwable {
        Throwable th;
        String string = "";
        if (inputStream == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i);
                }
                string = byteArrayOutputStream2.toString();
                a((Closeable) inputStream);
                a(byteArrayOutputStream2);
            } catch (IOException unused) {
                byteArrayOutputStream = byteArrayOutputStream2;
                a((Closeable) inputStream);
                if (byteArrayOutputStream != null) {
                    a(byteArrayOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                a((Closeable) inputStream);
                if (byteArrayOutputStream != null) {
                    a(byteArrayOutputStream);
                }
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
        return string;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] b(File file) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        File fileA = a(file);
        if (fileA.exists()) {
            file.delete();
            fileA.renameTo(file);
        }
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            try {
                int length = (int) file.length();
                try {
                    if (length != 0) {
                        fileInputStream = new FileInputStream(file);
                        byte[] bArr = new byte[length];
                        if (fileInputStream.read(bArr) == length) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                                sg.bigo.ads.common.t.a.b("IOUtils", "close file " + file.getPath() + " failed");
                            }
                            return bArr;
                        }
                    } else {
                        fileInputStream = null;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "IOUtils", "readFileLocked length=" + length + ", fileName=" + file.getName());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    FileInputStream fileInputStream3 = new FileInputStream(file);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i = fileInputStream3.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        sg.bigo.ads.common.t.a.a(0, 3, "IOUtils", "readFileLocked data=" + byteArray.length + ", fileName=" + file.getName());
                        if (byteArray.length != 0) {
                            try {
                                fileInputStream3.close();
                            } catch (IOException unused2) {
                                sg.bigo.ads.common.t.a.b("IOUtils", "close file " + file.getPath() + " failed");
                            }
                            return byteArray;
                        }
                        sg.bigo.ads.common.t.a.a(0, "IOUtils", "read " + file.getName() + " failed, data's length is 0.");
                        throw new Exception("read " + file.getName() + " failed, data's length is 0.");
                    } catch (Exception unused3) {
                        fileInputStream = fileInputStream3;
                        sg.bigo.ads.common.t.a.a(0, "IOUtils", "read file " + file.getPath() + " failed");
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                                sg.bigo.ads.common.t.a.b("IOUtils", "close file " + file.getPath() + " failed");
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream3;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused5) {
                                sg.bigo.ads.common.t.a.b("IOUtils", "close file " + file.getPath() + " failed");
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused6) {
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
            }
        } catch (Exception unused7) {
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
