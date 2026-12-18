package aj;

import android.content.Context;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: BdUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile d0 f2c;
    public HashMap a = new HashMap();
    public HashMap b = null;

    public final boolean c(String str) {
        try {
            HashMap map = this.b;
            boolean zEquals = (map == null || map.get(str) == null) ? false : Objects.equals(this.b.get(str), this.a.get(str));
            AdLog.i("BdUtils", "getDbConfig, key = " + str + ", state = " + zEquals);
            return zEquals;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return false;
        }
    }

    public static d0 a() {
        if (f2c == null) {
            synchronized (d0.class) {
                if (f2c == null) {
                    f2c = new d0();
                }
            }
        }
        return f2c;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x007b */
    /* JADX WARN: Code duplicated, block: B:47:0x0083 */
    public static HashMap d(String str) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        BufferedReader bufferedReader2;
        File file = new File(str);
        HashMap map = new HashMap();
        if (file.exists() && file.isFile()) {
            FileReader fileReader = null;
            try {
                try {
                    FileReader fileReader2 = new FileReader(file);
                    try {
                        bufferedReader = new BufferedReader(fileReader2);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                String[] strArrSplit = line.trim().split("=");
                                if (strArrSplit.length > 1) {
                                    map.put(strArrSplit[0], strArrSplit[1]);
                                }
                            } catch (Exception e2) {
                                bufferedReader2 = bufferedReader;
                                e = e2;
                                fileReader = fileReader2;
                                try {
                                    AdLog.e(e.getMessage(), e);
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader = bufferedReader2;
                                    try {
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                    } catch (IOException e3) {
                                        AdLog.e(e3.getMessage(), e3);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileReader = fileReader2;
                                try {
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (IOException e4) {
                                    AdLog.e(e4.getMessage(), e4);
                                }
                                throw th;
                            }
                        }
                        fileReader2.close();
                        bufferedReader.close();
                    } catch (Exception e5) {
                        e = e5;
                        bufferedReader2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                    }
                } catch (IOException e6) {
                    AdLog.e(e6.getMessage(), e6);
                }
            } catch (Exception e7) {
                e = e7;
                bufferedReader2 = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
            }
        }
        return map;
    }

    public final void b(Context context) {
        AdLog.i("BdUtils", "init");
        this.a.put("max_mediation_debug", "1111");
        this.a.put("max_user_geography", "1111");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getExternalFilesDir(""));
        String str = File.separator;
        sb.append(str);
        sb.append(Constant.PATH_BD_CONFIG);
        if (new File(sb.toString()).exists()) {
            if (this.b == null) {
                try {
                    this.b = d(new File(context.getExternalFilesDir("") + str + Constant.PATH_BD_CONFIG, Constant.fileBdConfig).toString());
                    AdLog.i("BdUtils", "readDbConfig");
                    return;
                } catch (Exception e) {
                    AdLog.e(e.getMessage(), e);
                    return;
                }
            }
            return;
        }
        HashMap map = this.a;
        try {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                sb2.append((String) ((Map.Entry) it.next()).getKey());
                sb2.append("\n");
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            v.a(sb2.toString(), context.getExternalFilesDir("") + File.separator + Constant.PATH_BD_CONFIG, Constant.fileBdConfig);
            AdLog.i("BdUtils", "createDbFile");
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }
}
