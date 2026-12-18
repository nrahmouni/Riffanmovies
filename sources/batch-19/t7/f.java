package t7;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: FileDownloadUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class f {
    public static int a = 65536;
    public static long b = 2000;
    public static String c;
    public static Boolean d;
    public static final Pattern e = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");
    public static final Pattern f = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    public static String B(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return q(str, str2);
    }

    public static String C(String str) {
        return o("%s.temp", str);
    }

    public static boolean E(int i, k7.b bVar) {
        if (i == 206 || i == 1) {
            return true;
        }
        return "bytes".equals(bVar.g("Accept-Ranges"));
    }

    public static boolean G(int i, FileDownloadModel fileDownloadModel) {
        return H(i, fileDownloadModel, null);
    }

    public static boolean K(String str) {
        return true;
    }

    public static String Q(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = e.matcher(str);
            if (matcher.find()) {
                return URLDecoder.decode(matcher.group(2), matcher.group(1));
            }
            Matcher matcher2 = f.matcher(str);
            if (matcher2.find()) {
                return matcher2.group(1);
            }
            return null;
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
    }

    public static String d() {
        return o("FileDownloader/%s", "");
    }

    public static String k(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                String path = new URL(str).getPath();
                String strSubstring = path.substring(path.lastIndexOf(47) + 1);
                if (strSubstring.isEmpty()) {
                    return null;
                }
                return strSubstring;
            } catch (MalformedURLException unused) {
            }
        }
        return null;
    }

    public static String D(String str) {
        return "FileDownloader-" + str;
    }

    public static boolean H(int i, FileDownloadModel fileDownloadModel, Boolean bool) {
        if (fileDownloadModel == null) {
            if (d.a) {
                d.a(f.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        }
        if (fileDownloadModel.j() != null) {
            return I(i, fileDownloadModel, fileDownloadModel.j(), bool);
        }
        if (d.a) {
            d.a(f.class, "can't continue %d temp path == null", Integer.valueOf(i));
        }
        return false;
    }

    public static boolean I(int i, FileDownloadModel fileDownloadModel, String str, Boolean bool) {
        if (str == null) {
            if (!d.a) {
                return false;
            }
            d.a(f.class, "can't continue %d path = null", Integer.valueOf(i));
            return false;
        }
        File file = new File(str);
        boolean zExists = file.exists();
        boolean zIsDirectory = file.isDirectory();
        if (!zExists || zIsDirectory) {
            if (!d.a) {
                return false;
            }
            d.a(f.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(zExists), Boolean.valueOf(zIsDirectory));
            return false;
        }
        long length = file.length();
        long jG = fileDownloadModel.g();
        if (fileDownloadModel.a() <= 1 && jG == 0) {
            if (!d.a) {
                return false;
            }
            d.a(f.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
            return false;
        }
        long jK = fileDownloadModel.k();
        if (length < jG || (jK != -1 && (length > jK || jG >= jK))) {
            if (!d.a) {
                return false;
            }
            d.a(f.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(jG), Long.valueOf(jK));
            return false;
        }
        if (bool == null || bool.booleanValue() || jK != length) {
            return true;
        }
        if (!d.a) {
            return false;
        }
        d.a(f.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
        return false;
    }

    public static boolean J(Context context) {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEndsWith = false;
        if (!e.a().d) {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                d.i(f.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.isEmpty()) {
                d.i(f.class, "The running app process info list from ActivityManager is null or empty, maybe current App is not running.", new Object[0]);
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    zEndsWith = runningAppProcessInfo.processName.endsWith(":filedownloader");
                    break;
                }
            }
        } else {
            zEndsWith = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zEndsWith);
        d = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static String O(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("Huh, MD5 should be supported?", e3);
        }
    }

    public static boolean P(Context context) {
        return Build.VERSION.SDK_INT >= 26 && !F(context);
    }

    public static long R(String str) {
        if (str != null && str.length() != 0) {
            try {
                Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
                if (matcher.find()) {
                    return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                }
            } catch (Exception e2) {
                d.c(f.class, e2, "parse content length from content range error", new Object[0]);
            }
        }
        return -1L;
    }

    public static long S(String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                d.i(f.class, "parse instance length failed with %s", str);
            }
        }
        return -1L;
    }

    public static long b(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static void e(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void g(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static long h(int i, k7.b bVar) {
        long jB = b(bVar.g("Content-Length"));
        String strG = bVar.g("Transfer-Encoding");
        if (jB >= 0) {
            return jB;
        }
        if (!(strG != null && strG.equals("chunked"))) {
            if (!e.a().c) {
                throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
            }
            if (d.a) {
                d.a(f.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
            }
        }
        return -1L;
    }

    public static String j(int i, k7.b bVar) {
        if (bVar == null) {
            throw new RuntimeException("connection is null when findEtag");
        }
        String strG = bVar.g("Etag");
        if (d.a) {
            d.a(f.class, "etag find %s for task(%d)", strG, Integer.valueOf(i));
        }
        return strG;
    }

    public static String l(k7.b bVar, String str) throws FileDownloadSecurityException {
        String strQ = Q(bVar.g("Content-Disposition"));
        if (TextUtils.isEmpty(strQ)) {
            strQ = k(str);
        }
        if (TextUtils.isEmpty(strQ)) {
            return p(str);
        }
        if (strQ.contains("../")) {
            throw new FileDownloadSecurityException(o("The filename [%s] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability", strQ));
        }
        return strQ;
    }

    public static String o(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static String q(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        }
        if (str != null) {
            return o("%s%s%s", str, File.separator, str2);
        }
        throw new IllegalStateException("can't generate real path, the directory is null");
    }

    public static String t(k7.b bVar) {
        return bVar.g("Content-Range");
    }

    public static File u(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", ".old_file_converted");
    }

    public static String w() {
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        boolean z = false;
        if (c.a().getExternalCacheDir() != null && Environment.getExternalStorageState().equals("mounted") && Environment.getExternalStorageDirectory().getFreeSpace() > 0) {
            z = true;
        }
        return z ? c.a().getExternalCacheDir().getAbsolutePath() : c.a().getCacheDir().getAbsolutePath();
    }

    public static long x(String str) {
        return new StatFs(str).getAvailableBytes();
    }

    public static int y() {
        return a;
    }

    public static long z() {
        return b;
    }

    public static String A(String str) {
        int i;
        int length = str.length();
        int i2 = 2;
        if (File.separatorChar == '\\' && length > 2 && str.charAt(1) == ':') {
            i = 2;
        } else {
            i = 0;
        }
        int iLastIndexOf = str.lastIndexOf(File.separatorChar);
        if (iLastIndexOf != -1 || i <= 0) {
            i2 = iLastIndexOf;
        }
        if (i2 != -1) {
            char cCharAt = str.charAt(length - 1);
            char c2 = File.separatorChar;
            if (cCharAt != c2) {
                if (str.indexOf(c2) == i2 && str.charAt(i) == File.separatorChar) {
                    return str.substring(0, i2 + 1);
                }
                return str.substring(0, i2);
            }
            return null;
        }
        return null;
    }

    public static boolean F(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isInteractive()) {
            return false;
        }
        String packageName = context.getApplicationContext().getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(long j2, long j4) {
        if (j2 > y() && j4 > z()) {
            return true;
        }
        return false;
    }

    public static boolean M() {
        ConnectivityManager connectivityManager = (ConnectivityManager) c.a().getSystemService("connectivity");
        if (connectivityManager == null) {
            d.i(f.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
            return false;
        }
        return true;
    }

    public static void N(Context context) {
        File fileU = u(context);
        try {
            fileU.getParentFile().mkdirs();
            fileU.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void T(int i) throws IllegalAccessException {
        if (J(c.a())) {
            a = i;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
    }

    public static void U(long j2) throws IllegalAccessException {
        if (J(c.a())) {
            b = j2;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
    }

    public static boolean a(String str) {
        if (c.a().checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static s7.a c(String str) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            if (K(str)) {
                File file = new File(str);
                if (file.exists() && file.isDirectory()) {
                    throw new RuntimeException(o("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
                }
                if (!file.exists() && !file.createNewFile()) {
                    throw new IOException(o("create new file error  %s", file.getAbsolutePath()));
                }
                return m7.a.j().b(file);
            }
            throw new RuntimeException(o("found invalid internal destination filename %s", str));
        }
        throw new RuntimeException("found invalid internal destination path, empty");
    }

    public static void f(String str, String str2) {
        g(str2);
        e(str);
    }

    public static long i(k7.b bVar) {
        long jR = R(t(bVar));
        if (jR < 0) {
            return -1L;
        }
        return jR;
    }

    public static long m(k7.b bVar) {
        long jN = n(bVar);
        if (jN < 0) {
            d.i(f.class, "don't get instance length fromContent-Range header", new Object[0]);
            jN = -1;
        }
        if (jN == 0 && e.a().h) {
            return -1L;
        }
        return jN;
    }

    public static long n(k7.b bVar) {
        return S(t(bVar));
    }

    public static String p(String str) {
        return O(str);
    }

    public static int r(String str, String str2) {
        return m7.a.j().i().a(str, str2, false);
    }

    public static int s(String str, String str2, boolean z) {
        return m7.a.j().i().a(str, str2, z);
    }

    public static String v(String str) {
        return q(w(), p(str));
    }
}
