package da;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.format.Formatter;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: SystemInfoUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g0 {
    public static final g0 a = new g0();

    public static final String a(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (j == 0) {
            return "0B";
        }
        if (j < 1024) {
            return decimalFormat.format(j) + 'B';
        }
        if (j < 1048576) {
            return decimalFormat.format(j / ((double) 1024)) + "KB";
        }
        if (j < 1073741824) {
            return decimalFormat.format(j / ((double) 1048576)) + "MB";
        }
        return decimalFormat.format(j / ((double) 1073741824)) + "GB";
    }

    public static final String b(Context context) {
        if (wh.p.b(Environment.getExternalStorageState(), "mounted")) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            String fileSize = Formatter.formatFileSize(context, ((long) (statFs.getBlockCount() - statFs.getAvailableBlocks())) * ((long) statFs.getBlockSize()));
            wh.p.d(fileSize);
            return fileSize;
        }
        return "sdcard unable!";
    }

    public static final String c(Context context) {
        if (wh.p.b(Environment.getExternalStorageState(), "mounted")) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            String fileSize = Formatter.formatFileSize(context, statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
            wh.p.d(fileSize);
            return fileSize;
        }
        return "sdcard unable!";
    }
}
