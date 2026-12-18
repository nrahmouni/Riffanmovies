package t7;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: compiled from: FileDownloadProperties.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class e {
    public final int a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* JADX INFO: compiled from: FileDownloadProperties.java */
    public static class b {
        public static final e a = new e();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:104:0x01bd */
    /* JADX WARN: Code duplicated, block: B:106:0x01c3 */
    /* JADX WARN: Code duplicated, block: B:112:0x01e4 */
    /* JADX WARN: Code duplicated, block: B:114:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:116:0x01ee */
    /* JADX WARN: Code duplicated, block: B:122:0x020f */
    /* JADX WARN: Code duplicated, block: B:125:0x0215 */
    /* JADX WARN: Code duplicated, block: B:139:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:158:0x0298 */
    /* JADX WARN: Code duplicated, block: B:161:? */
    /* JADX WARN: Code duplicated, block: B:162:? */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:73:0x0117 */
    /* JADX WARN: Code duplicated, block: B:75:0x011e */
    /* JADX WARN: Code duplicated, block: B:77:0x0124 */
    /* JADX WARN: Code duplicated, block: B:83:0x0145 */
    /* JADX WARN: Code duplicated, block: B:85:0x0149 */
    /* JADX WARN: Code duplicated, block: B:86:0x0158 */
    /* JADX WARN: Code duplicated, block: B:88:0x015e */
    /* JADX WARN: Code duplicated, block: B:89:0x0172 */
    /* JADX WARN: Code duplicated, block: B:91:0x017b */
    /* JADX WARN: Code duplicated, block: B:92:0x018b */
    /* JADX WARN: Code duplicated, block: B:94:0x0190 */
    /* JADX WARN: Code duplicated, block: B:96:0x0196 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public e() throws Throwable {
        Throwable th;
        InputStream inputStream;
        IOException e;
        InputStream inputStreamOpen;
        String property;
        String property2;
        String property3;
        String property4;
        String property5;
        String property6;
        String property7;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r10;
        int i;
        ?? r9;
        String str5;
        String property8;
        if (c.a() == null) {
            throw new IllegalStateException("Please invoke the 'FileDownloader#setup' before using FileDownloader. If you want to register some components on FileDownloader please invoke the 'FileDownloader#setupOnApplicationOnCreate' on the 'Application#onCreate' first.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Properties properties = new Properties();
        try {
            try {
                inputStreamOpen = c.a().getAssets().open("filedownloader.properties");
                if (inputStreamOpen != null) {
                    try {
                        properties.load(inputStreamOpen);
                        property = properties.getProperty("http.lenient");
                        try {
                            property2 = properties.getProperty("process.non-separate");
                            try {
                                property3 = properties.getProperty("download.min-progress-step");
                                try {
                                    property4 = properties.getProperty("download.min-progress-time");
                                    try {
                                        property5 = properties.getProperty("download.max-network-thread-count");
                                        try {
                                            property6 = properties.getProperty("file.non-pre-allocation");
                                            try {
                                                property7 = properties.getProperty("broadcast.completed");
                                                try {
                                                    str5 = property2;
                                                    property8 = properties.getProperty("download.trial-connection-head-method");
                                                } catch (IOException e2) {
                                                    e = e2;
                                                    if (e instanceof FileNotFoundException) {
                                                        e.printStackTrace();
                                                    } else if (d.a) {
                                                        d.a(e.class, "not found filedownloader.properties", new Object[0]);
                                                    }
                                                    if (inputStreamOpen != null) {
                                                        try {
                                                            inputStreamOpen.close();
                                                        } catch (IOException e3) {
                                                            e3.printStackTrace();
                                                        }
                                                    }
                                                    str = property2;
                                                    str2 = property6;
                                                    str3 = property7;
                                                    property = property;
                                                    str4 = null;
                                                }
                                            } catch (IOException e4) {
                                                e = e4;
                                                property7 = null;
                                                if (e instanceof FileNotFoundException) {
                                                    e.printStackTrace();
                                                } else if (d.a) {
                                                    d.a(e.class, "not found filedownloader.properties", new Object[0]);
                                                }
                                                if (inputStreamOpen != null) {
                                                    try {
                                                        inputStreamOpen.close();
                                                    } catch (IOException e5) {
                                                        e5.printStackTrace();
                                                    }
                                                }
                                                str = property2;
                                                str2 = property6;
                                                str3 = property7;
                                                property = property;
                                                str4 = null;
                                                if (property == null) {
                                                    if (property.equals("true")) {
                                                    }
                                                    r10 = 0;
                                                    this.c = property.equals("true");
                                                } else {
                                                    r10 = 0;
                                                    this.c = false;
                                                }
                                                if (str == null) {
                                                    if (str.equals("true")) {
                                                    }
                                                    this.d = str.equals("true");
                                                } else {
                                                    this.d = r10;
                                                }
                                                if (property3 != null) {
                                                    this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                                                } else {
                                                    this.a = 65536;
                                                }
                                                if (property4 != null) {
                                                    this.b = Math.max(0L, Long.valueOf(property4).longValue());
                                                } else {
                                                    this.b = 2000L;
                                                }
                                                if (property5 != null) {
                                                    this.e = b(Integer.valueOf(property5).intValue());
                                                    i = 3;
                                                } else {
                                                    i = 3;
                                                    this.e = 3;
                                                }
                                                if (str2 == null) {
                                                    if (str2.equals("true")) {
                                                    }
                                                    r9 = 0;
                                                    this.f = str2.equals("true");
                                                } else {
                                                    r9 = 0;
                                                    this.f = false;
                                                }
                                                if (str3 == null) {
                                                    if (str3.equals("true")) {
                                                    }
                                                    this.g = str3.equals("true");
                                                } else {
                                                    this.g = r9;
                                                }
                                                if (str4 == null) {
                                                    if (str4.equals("true")) {
                                                    }
                                                    this.h = str4.equals("true");
                                                } else {
                                                    this.h = r9;
                                                }
                                                if (d.a) {
                                                    Object[] objArr = new Object[17];
                                                    objArr[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    objArr[1] = "http.lenient";
                                                    objArr[2] = Boolean.valueOf(this.c);
                                                    objArr[3] = "process.non-separate";
                                                    objArr[4] = Boolean.valueOf(this.d);
                                                    objArr[5] = "download.min-progress-step";
                                                    objArr[6] = Integer.valueOf(this.a);
                                                    objArr[7] = "download.min-progress-time";
                                                    objArr[8] = Long.valueOf(this.b);
                                                    objArr[9] = "download.max-network-thread-count";
                                                    objArr[10] = Integer.valueOf(this.e);
                                                    objArr[11] = "file.non-pre-allocation";
                                                    objArr[12] = Boolean.valueOf(this.f);
                                                    objArr[13] = "broadcast.completed";
                                                    objArr[14] = Boolean.valueOf(this.g);
                                                    objArr[15] = "download.trial-connection-head-method";
                                                    objArr[16] = Boolean.valueOf(this.h);
                                                    d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr);
                                                }
                                            }
                                        } catch (IOException e6) {
                                            e = e6;
                                            property6 = null;
                                            property7 = null;
                                            if (e instanceof FileNotFoundException) {
                                                e.printStackTrace();
                                            } else if (d.a) {
                                                d.a(e.class, "not found filedownloader.properties", new Object[0]);
                                            }
                                            if (inputStreamOpen != null) {
                                                try {
                                                    inputStreamOpen.close();
                                                } catch (IOException e7) {
                                                    e7.printStackTrace();
                                                }
                                            }
                                            str = property2;
                                            str2 = property6;
                                            str3 = property7;
                                            property = property;
                                            str4 = null;
                                            if (property == null) {
                                                if (property.equals("true")) {
                                                }
                                                r10 = 0;
                                                this.c = property.equals("true");
                                            } else {
                                                r10 = 0;
                                                this.c = false;
                                            }
                                            if (str == null) {
                                                if (str.equals("true")) {
                                                }
                                                this.d = str.equals("true");
                                            } else {
                                                this.d = r10;
                                            }
                                            if (property3 != null) {
                                                this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                                            } else {
                                                this.a = 65536;
                                            }
                                            if (property4 != null) {
                                                this.b = Math.max(0L, Long.valueOf(property4).longValue());
                                            } else {
                                                this.b = 2000L;
                                            }
                                            if (property5 != null) {
                                                this.e = b(Integer.valueOf(property5).intValue());
                                                i = 3;
                                            } else {
                                                i = 3;
                                                this.e = 3;
                                            }
                                            if (str2 == null) {
                                                if (str2.equals("true")) {
                                                }
                                                r9 = 0;
                                                this.f = str2.equals("true");
                                            } else {
                                                r9 = 0;
                                                this.f = false;
                                            }
                                            if (str3 == null) {
                                                if (str3.equals("true")) {
                                                }
                                                this.g = str3.equals("true");
                                            } else {
                                                this.g = r9;
                                            }
                                            if (str4 == null) {
                                                if (str4.equals("true")) {
                                                }
                                                this.h = str4.equals("true");
                                            } else {
                                                this.h = r9;
                                            }
                                            if (d.a) {
                                                Object[] objArr2 = new Object[17];
                                                objArr2[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                                objArr2[1] = "http.lenient";
                                                objArr2[2] = Boolean.valueOf(this.c);
                                                objArr2[3] = "process.non-separate";
                                                objArr2[4] = Boolean.valueOf(this.d);
                                                objArr2[5] = "download.min-progress-step";
                                                objArr2[6] = Integer.valueOf(this.a);
                                                objArr2[7] = "download.min-progress-time";
                                                objArr2[8] = Long.valueOf(this.b);
                                                objArr2[9] = "download.max-network-thread-count";
                                                objArr2[10] = Integer.valueOf(this.e);
                                                objArr2[11] = "file.non-pre-allocation";
                                                objArr2[12] = Boolean.valueOf(this.f);
                                                objArr2[13] = "broadcast.completed";
                                                objArr2[14] = Boolean.valueOf(this.g);
                                                objArr2[15] = "download.trial-connection-head-method";
                                                objArr2[16] = Boolean.valueOf(this.h);
                                                d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr2);
                                            }
                                        }
                                    } catch (IOException e8) {
                                        e = e8;
                                        property5 = null;
                                        property6 = null;
                                        property7 = null;
                                        if (e instanceof FileNotFoundException) {
                                            e.printStackTrace();
                                        } else if (d.a) {
                                            d.a(e.class, "not found filedownloader.properties", new Object[0]);
                                        }
                                        if (inputStreamOpen != null) {
                                            try {
                                                inputStreamOpen.close();
                                            } catch (IOException e9) {
                                                e9.printStackTrace();
                                            }
                                        }
                                        str = property2;
                                        str2 = property6;
                                        str3 = property7;
                                        property = property;
                                        str4 = null;
                                        if (property == null) {
                                            if (property.equals("true")) {
                                            }
                                            r10 = 0;
                                            this.c = property.equals("true");
                                        } else {
                                            r10 = 0;
                                            this.c = false;
                                        }
                                        if (str == null) {
                                            if (str.equals("true")) {
                                            }
                                            this.d = str.equals("true");
                                        } else {
                                            this.d = r10;
                                        }
                                        if (property3 != null) {
                                            this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                                        } else {
                                            this.a = 65536;
                                        }
                                        if (property4 != null) {
                                            this.b = Math.max(0L, Long.valueOf(property4).longValue());
                                        } else {
                                            this.b = 2000L;
                                        }
                                        if (property5 != null) {
                                            this.e = b(Integer.valueOf(property5).intValue());
                                            i = 3;
                                        } else {
                                            i = 3;
                                            this.e = 3;
                                        }
                                        if (str2 == null) {
                                            if (str2.equals("true")) {
                                            }
                                            r9 = 0;
                                            this.f = str2.equals("true");
                                        } else {
                                            r9 = 0;
                                            this.f = false;
                                        }
                                        if (str3 == null) {
                                            if (str3.equals("true")) {
                                            }
                                            this.g = str3.equals("true");
                                        } else {
                                            this.g = r9;
                                        }
                                        if (str4 == null) {
                                            if (str4.equals("true")) {
                                            }
                                            this.h = str4.equals("true");
                                        } else {
                                            this.h = r9;
                                        }
                                        if (d.a) {
                                            Object[] objArr3 = new Object[17];
                                            objArr3[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                            objArr3[1] = "http.lenient";
                                            objArr3[2] = Boolean.valueOf(this.c);
                                            objArr3[3] = "process.non-separate";
                                            objArr3[4] = Boolean.valueOf(this.d);
                                            objArr3[5] = "download.min-progress-step";
                                            objArr3[6] = Integer.valueOf(this.a);
                                            objArr3[7] = "download.min-progress-time";
                                            objArr3[8] = Long.valueOf(this.b);
                                            objArr3[9] = "download.max-network-thread-count";
                                            objArr3[10] = Integer.valueOf(this.e);
                                            objArr3[11] = "file.non-pre-allocation";
                                            objArr3[12] = Boolean.valueOf(this.f);
                                            objArr3[13] = "broadcast.completed";
                                            objArr3[14] = Boolean.valueOf(this.g);
                                            objArr3[15] = "download.trial-connection-head-method";
                                            objArr3[16] = Boolean.valueOf(this.h);
                                            d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr3);
                                        }
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    property4 = null;
                                    property5 = null;
                                    property6 = null;
                                    property7 = null;
                                    if (e instanceof FileNotFoundException) {
                                        e.printStackTrace();
                                    } else if (d.a) {
                                        d.a(e.class, "not found filedownloader.properties", new Object[0]);
                                    }
                                    if (inputStreamOpen != null) {
                                        try {
                                            inputStreamOpen.close();
                                        } catch (IOException e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                    str = property2;
                                    str2 = property6;
                                    str3 = property7;
                                    property = property;
                                    str4 = null;
                                    if (property == null) {
                                        if (property.equals("true")) {
                                        }
                                        r10 = 0;
                                        this.c = property.equals("true");
                                    } else {
                                        r10 = 0;
                                        this.c = false;
                                    }
                                    if (str == null) {
                                        if (str.equals("true")) {
                                        }
                                        this.d = str.equals("true");
                                    } else {
                                        this.d = r10;
                                    }
                                    if (property3 != null) {
                                        this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                                    } else {
                                        this.a = 65536;
                                    }
                                    if (property4 != null) {
                                        this.b = Math.max(0L, Long.valueOf(property4).longValue());
                                    } else {
                                        this.b = 2000L;
                                    }
                                    if (property5 != null) {
                                        this.e = b(Integer.valueOf(property5).intValue());
                                        i = 3;
                                    } else {
                                        i = 3;
                                        this.e = 3;
                                    }
                                    if (str2 == null) {
                                        if (str2.equals("true")) {
                                        }
                                        r9 = 0;
                                        this.f = str2.equals("true");
                                    } else {
                                        r9 = 0;
                                        this.f = false;
                                    }
                                    if (str3 == null) {
                                        if (str3.equals("true")) {
                                        }
                                        this.g = str3.equals("true");
                                    } else {
                                        this.g = r9;
                                    }
                                    if (str4 == null) {
                                        if (str4.equals("true")) {
                                        }
                                        this.h = str4.equals("true");
                                    } else {
                                        this.h = r9;
                                    }
                                    if (d.a) {
                                        Object[] objArr4 = new Object[17];
                                        objArr4[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                        objArr4[1] = "http.lenient";
                                        objArr4[2] = Boolean.valueOf(this.c);
                                        objArr4[3] = "process.non-separate";
                                        objArr4[4] = Boolean.valueOf(this.d);
                                        objArr4[5] = "download.min-progress-step";
                                        objArr4[6] = Integer.valueOf(this.a);
                                        objArr4[7] = "download.min-progress-time";
                                        objArr4[8] = Long.valueOf(this.b);
                                        objArr4[9] = "download.max-network-thread-count";
                                        objArr4[10] = Integer.valueOf(this.e);
                                        objArr4[11] = "file.non-pre-allocation";
                                        objArr4[12] = Boolean.valueOf(this.f);
                                        objArr4[13] = "broadcast.completed";
                                        objArr4[14] = Boolean.valueOf(this.g);
                                        objArr4[15] = "download.trial-connection-head-method";
                                        objArr4[16] = Boolean.valueOf(this.h);
                                        d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr4);
                                    }
                                }
                            } catch (IOException e12) {
                                e = e12;
                                property3 = null;
                                property4 = null;
                                property5 = null;
                                property6 = null;
                                property7 = null;
                                if (e instanceof FileNotFoundException) {
                                    e.printStackTrace();
                                } else if (d.a) {
                                    d.a(e.class, "not found filedownloader.properties", new Object[0]);
                                }
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                str = property2;
                                str2 = property6;
                                str3 = property7;
                                property = property;
                                str4 = null;
                                if (property == null) {
                                    if (property.equals("true")) {
                                    }
                                    r10 = 0;
                                    this.c = property.equals("true");
                                } else {
                                    r10 = 0;
                                    this.c = false;
                                }
                                if (str == null) {
                                    if (str.equals("true")) {
                                    }
                                    this.d = str.equals("true");
                                } else {
                                    this.d = r10;
                                }
                                if (property3 != null) {
                                    this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                                } else {
                                    this.a = 65536;
                                }
                                if (property4 != null) {
                                    this.b = Math.max(0L, Long.valueOf(property4).longValue());
                                } else {
                                    this.b = 2000L;
                                }
                                if (property5 != null) {
                                    this.e = b(Integer.valueOf(property5).intValue());
                                    i = 3;
                                } else {
                                    i = 3;
                                    this.e = 3;
                                }
                                if (str2 == null) {
                                    if (str2.equals("true")) {
                                    }
                                    r9 = 0;
                                    this.f = str2.equals("true");
                                } else {
                                    r9 = 0;
                                    this.f = false;
                                }
                                if (str3 == null) {
                                    if (str3.equals("true")) {
                                    }
                                    this.g = str3.equals("true");
                                } else {
                                    this.g = r9;
                                }
                                if (str4 == null) {
                                    if (str4.equals("true")) {
                                    }
                                    this.h = str4.equals("true");
                                } else {
                                    this.h = r9;
                                }
                                if (d.a) {
                                    Object[] objArr5 = new Object[17];
                                    objArr5[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                    objArr5[1] = "http.lenient";
                                    objArr5[2] = Boolean.valueOf(this.c);
                                    objArr5[3] = "process.non-separate";
                                    objArr5[4] = Boolean.valueOf(this.d);
                                    objArr5[5] = "download.min-progress-step";
                                    objArr5[6] = Integer.valueOf(this.a);
                                    objArr5[7] = "download.min-progress-time";
                                    objArr5[8] = Long.valueOf(this.b);
                                    objArr5[9] = "download.max-network-thread-count";
                                    objArr5[10] = Integer.valueOf(this.e);
                                    objArr5[11] = "file.non-pre-allocation";
                                    objArr5[12] = Boolean.valueOf(this.f);
                                    objArr5[13] = "broadcast.completed";
                                    objArr5[14] = Boolean.valueOf(this.g);
                                    objArr5[15] = "download.trial-connection-head-method";
                                    objArr5[16] = Boolean.valueOf(this.h);
                                    d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr5);
                                }
                            }
                        } catch (IOException e14) {
                            e = e14;
                            property2 = null;
                            property3 = null;
                            property4 = null;
                            property5 = null;
                            property6 = null;
                            property7 = null;
                            if (e instanceof FileNotFoundException) {
                                e.printStackTrace();
                            } else if (d.a) {
                                d.a(e.class, "not found filedownloader.properties", new Object[0]);
                            }
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                }
                            }
                            str = property2;
                            str2 = property6;
                            str3 = property7;
                            property = property;
                            str4 = null;
                            if (property == null) {
                                if (property.equals("true")) {
                                }
                                r10 = 0;
                                this.c = property.equals("true");
                            } else {
                                r10 = 0;
                                this.c = false;
                            }
                            if (str == null) {
                                if (str.equals("true")) {
                                }
                                this.d = str.equals("true");
                            } else {
                                this.d = r10;
                            }
                            if (property3 != null) {
                                this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                            } else {
                                this.a = 65536;
                            }
                            if (property4 != null) {
                                this.b = Math.max(0L, Long.valueOf(property4).longValue());
                            } else {
                                this.b = 2000L;
                            }
                            if (property5 != null) {
                                this.e = b(Integer.valueOf(property5).intValue());
                                i = 3;
                            } else {
                                i = 3;
                                this.e = 3;
                            }
                            if (str2 == null) {
                                if (str2.equals("true")) {
                                }
                                r9 = 0;
                                this.f = str2.equals("true");
                            } else {
                                r9 = 0;
                                this.f = false;
                            }
                            if (str3 == null) {
                                if (str3.equals("true")) {
                                }
                                this.g = str3.equals("true");
                            } else {
                                this.g = r9;
                            }
                            if (str4 == null) {
                                if (str4.equals("true")) {
                                }
                                this.h = str4.equals("true");
                            } else {
                                this.h = r9;
                            }
                            if (d.a) {
                                Object[] objArr6 = new Object[17];
                                objArr6[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                objArr6[1] = "http.lenient";
                                objArr6[2] = Boolean.valueOf(this.c);
                                objArr6[3] = "process.non-separate";
                                objArr6[4] = Boolean.valueOf(this.d);
                                objArr6[5] = "download.min-progress-step";
                                objArr6[6] = Integer.valueOf(this.a);
                                objArr6[7] = "download.min-progress-time";
                                objArr6[8] = Long.valueOf(this.b);
                                objArr6[9] = "download.max-network-thread-count";
                                objArr6[10] = Integer.valueOf(this.e);
                                objArr6[11] = "file.non-pre-allocation";
                                objArr6[12] = Boolean.valueOf(this.f);
                                objArr6[13] = "broadcast.completed";
                                objArr6[14] = Boolean.valueOf(this.g);
                                objArr6[15] = "download.trial-connection-head-method";
                                objArr6[16] = Boolean.valueOf(this.h);
                                d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr6);
                            }
                        }
                    } catch (IOException e16) {
                        e = e16;
                        property = null;
                        property2 = null;
                        property3 = null;
                        property4 = null;
                        property5 = null;
                        property6 = null;
                        property7 = null;
                        if (e instanceof FileNotFoundException) {
                            e.printStackTrace();
                        } else if (d.a) {
                            d.a(e.class, "not found filedownloader.properties", new Object[0]);
                        }
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                        }
                        str = property2;
                        str2 = property6;
                        str3 = property7;
                        property = property;
                        str4 = null;
                        if (property == null) {
                            if (property.equals("true")) {
                            }
                            r10 = 0;
                            this.c = property.equals("true");
                        } else {
                            r10 = 0;
                            this.c = false;
                        }
                        if (str == null) {
                            if (str.equals("true")) {
                            }
                            this.d = str.equals("true");
                        } else {
                            this.d = r10;
                        }
                        if (property3 != null) {
                            this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
                        } else {
                            this.a = 65536;
                        }
                        if (property4 != null) {
                            this.b = Math.max(0L, Long.valueOf(property4).longValue());
                        } else {
                            this.b = 2000L;
                        }
                        if (property5 != null) {
                            this.e = b(Integer.valueOf(property5).intValue());
                            i = 3;
                        } else {
                            i = 3;
                            this.e = 3;
                        }
                        if (str2 == null) {
                            if (str2.equals("true")) {
                            }
                            r9 = 0;
                            this.f = str2.equals("true");
                        } else {
                            r9 = 0;
                            this.f = false;
                        }
                        if (str3 == null) {
                            if (str3.equals("true")) {
                            }
                            this.g = str3.equals("true");
                        } else {
                            this.g = r9;
                        }
                        if (str4 == null) {
                            if (str4.equals("true")) {
                            }
                            this.h = str4.equals("true");
                        } else {
                            this.h = r9;
                        }
                        if (d.a) {
                            Object[] objArr7 = new Object[17];
                            objArr7[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                            objArr7[1] = "http.lenient";
                            objArr7[2] = Boolean.valueOf(this.c);
                            objArr7[3] = "process.non-separate";
                            objArr7[4] = Boolean.valueOf(this.d);
                            objArr7[5] = "download.min-progress-step";
                            objArr7[6] = Integer.valueOf(this.a);
                            objArr7[7] = "download.min-progress-time";
                            objArr7[8] = Long.valueOf(this.b);
                            objArr7[9] = "download.max-network-thread-count";
                            objArr7[10] = Integer.valueOf(this.e);
                            objArr7[11] = "file.non-pre-allocation";
                            objArr7[12] = Boolean.valueOf(this.f);
                            objArr7[13] = "broadcast.completed";
                            objArr7[14] = Boolean.valueOf(this.g);
                            objArr7[15] = "download.trial-connection-head-method";
                            objArr7[16] = Boolean.valueOf(this.h);
                            d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr7);
                        }
                    }
                } else {
                    property = null;
                    str5 = null;
                    property8 = null;
                    property3 = null;
                    property4 = null;
                    property5 = null;
                    property6 = null;
                    property7 = null;
                }
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e18) {
                        e18.printStackTrace();
                    }
                }
                str = str5;
                str4 = property8;
                str2 = property6;
                str3 = property7;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException e19) {
                    e19.printStackTrace();
                    throw th;
                }
            }
        } catch (IOException e20) {
            e = e20;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            if (0 != 0) {
                throw th;
            }
            try {
                inputStream.close();
                throw th;
            } catch (IOException e110) {
                e110.printStackTrace();
                throw th;
            }
        }
        if (property == null) {
            r10 = 0;
            this.c = false;
        } else {
            if (property.equals("true") && !property.equals("false")) {
                throw new IllegalStateException(f.o("the value of '%s' must be '%s' or '%s'", "http.lenient", "true", "false"));
            }
            r10 = 0;
            this.c = property.equals("true");
        }
        if (str == null) {
            this.d = r10;
        } else {
            if (str.equals("true") && !str.equals("false")) {
                Object[] objArr8 = new Object[3];
                objArr8[r10] = "process.non-separate";
                objArr8[1] = "true";
                objArr8[2] = "false";
                throw new IllegalStateException(f.o("the value of '%s' must be '%s' or '%s'", objArr8));
            }
            this.d = str.equals("true");
        }
        if (property3 != null) {
            this.a = Math.max((int) r10, Integer.valueOf(property3).intValue());
        } else {
            this.a = 65536;
        }
        if (property4 != null) {
            this.b = Math.max(0L, Long.valueOf(property4).longValue());
        } else {
            this.b = 2000L;
        }
        if (property5 != null) {
            this.e = b(Integer.valueOf(property5).intValue());
            i = 3;
        } else {
            i = 3;
            this.e = 3;
        }
        if (str2 == null) {
            r9 = 0;
            this.f = false;
        } else {
            if (str2.equals("true") && !str2.equals("false")) {
                Object[] objArr9 = new Object[i];
                objArr9[0] = "file.non-pre-allocation";
                objArr9[1] = "true";
                objArr9[2] = "false";
                throw new IllegalStateException(f.o("the value of '%s' must be '%s' or '%s'", objArr9));
            }
            r9 = 0;
            this.f = str2.equals("true");
        }
        if (str3 == null) {
            this.g = r9;
        } else {
            if (str3.equals("true") && !str3.equals("false")) {
                Object[] objArr10 = new Object[3];
                objArr10[r9] = "broadcast.completed";
                objArr10[1] = "true";
                objArr10[2] = "false";
                throw new IllegalStateException(f.o("the value of '%s' must be '%s' or '%s'", objArr10));
            }
            this.g = str3.equals("true");
        }
        if (str4 == null) {
            this.h = r9;
        } else {
            if (str4.equals("true") && !str4.equals("false")) {
                Object[] objArr11 = new Object[3];
                objArr11[r9] = "download.trial-connection-head-method";
                objArr11[1] = "true";
                objArr11[2] = "false";
                throw new IllegalStateException(f.o("the value of '%s' must be '%s' or '%s'", objArr11));
            }
            this.h = str4.equals("true");
        }
        if (d.a) {
            Object[] objArr12 = new Object[17];
            objArr12[r9] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            objArr12[1] = "http.lenient";
            objArr12[2] = Boolean.valueOf(this.c);
            objArr12[3] = "process.non-separate";
            objArr12[4] = Boolean.valueOf(this.d);
            objArr12[5] = "download.min-progress-step";
            objArr12[6] = Integer.valueOf(this.a);
            objArr12[7] = "download.min-progress-time";
            objArr12[8] = Long.valueOf(this.b);
            objArr12[9] = "download.max-network-thread-count";
            objArr12[10] = Integer.valueOf(this.e);
            objArr12[11] = "file.non-pre-allocation";
            objArr12[12] = Boolean.valueOf(this.f);
            objArr12[13] = "broadcast.completed";
            objArr12[14] = Boolean.valueOf(this.g);
            objArr12[15] = "download.trial-connection-head-method";
            objArr12[16] = Boolean.valueOf(this.h);
            d.e(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", objArr12);
        }
    }

    public static int b(int i) {
        if (i > 12) {
            d.i(e.class, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", Integer.valueOf(i), 12, 12);
            return 12;
        }
        if (i >= 1) {
            return i;
        }
        d.i(e.class, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", Integer.valueOf(i), 1, 1);
        return 1;
    }

    public static e a() {
        return b.a;
    }
}
