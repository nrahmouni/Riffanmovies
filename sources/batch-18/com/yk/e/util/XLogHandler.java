package com.yk.e.util;

import android.content.Context;
import j1.b;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import w0.a;
import w0.c;
import w0.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class XLogHandler {
    private static XLogHandler instance;
    private String logFilePath = "";

    private void deleteOldLogFile(Context context) {
        File file = new File(getLogPath(context));
        final long jCurrentTimeMillis = System.currentTimeMillis() - ((long) 432000000);
        file.listFiles(new FileFilter() { // from class: com.yk.e.util.XLogHandler.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2.lastModified() < jCurrentTimeMillis) {
                    e.b("删除旧日志文件: " + file2.toString() + " " + file2.delete());
                    return false;
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence getCustomFlattener(int i, String str, String str2) {
        return getLogTagDetailsData() + " /" + c.a(i) + "/" + str + ": " + str2;
    }

    public static XLogHandler getInstance() {
        if (instance == null) {
            instance = new XLogHandler();
        }
        return instance;
    }

    private String getLogPath(Context context) {
        return context.getExternalFilesDir("") + File.separator + this.logFilePath;
    }

    private String getLogTagDetailsData() {
        return new SimpleDateFormat("MM-dd HH:mm:ss.SSS").format(new Date());
    }

    public void init(Context context, String str, String str2) {
        this.logFilePath = str2;
        a aVarP = new a.a().r(str).p();
        new j1.a();
        e.g(aVarP, new b[]{new k1.a.b(getLogPath(context)).d(new x0.b() { // from class: com.yk.e.util.XLogHandler.1
            public CharSequence flatten(long j, int i, String str3, String str4) {
                return XLogHandler.this.getCustomFlattener(i, str3, str4);
            }
        }).b(new n1.b() { // from class: com.yk.e.util.XLogHandler.2
            public ThreadLocal<SimpleDateFormat> mLocalDateFormat = new ThreadLocal<SimpleDateFormat>() { // from class: com.yk.e.util.XLogHandler.2.1
                @Override // java.lang.ThreadLocal
                public SimpleDateFormat initialValue() {
                    return new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                }
            };

            public boolean isFileNameChangeable() {
                return true;
            }

            public String generateFileName(int i, long j) {
                SimpleDateFormat simpleDateFormat = this.mLocalDateFormat.get();
                simpleDateFormat.setTimeZone(TimeZone.getDefault());
                return simpleDateFormat.format(new Date(j)) + ".log";
            }
        }).a()});
        e.b("========================================================================\n");
        deleteOldLogFile(context);
    }

    private XLogHandler() {
    }
}
