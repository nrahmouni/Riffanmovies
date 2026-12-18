package com.yk.e.util;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.yk.e.net.TaskThreadPool;
import io.bidmachine.media3.exoplayer.DefaultLoadControl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class FileLoader {
    public Context context;
    public String filePath;
    public String fileUrl;
    public String packageName;
    public long startTime;
    public String strSpeed;
    public ArrayList<FileLoadCallBack> callBackList = new ArrayList<>();
    public long lastDownSize = 0L;
    public long lastTime = 0L;
    public long lastProgress = 0L;
    public long fileContentSize = 0L;
    public Handler handler = new Handler(new Handler.Callback() { // from class: com.yk.e.util.FileLoader.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == -1) {
                Intent intent = new Intent(Constant.ActionDownLoad);
                intent.putExtra("fileUrl", FileLoader.this.fileUrl);
                intent.putExtra("downLoadFail", true);
                FileLoader.this.context.sendBroadcast(intent);
            } else {
                FileLoader.this.sendPackageName();
            }
            if (new File(FileLoader.this.filePath).exists()) {
                double dRound = ((double) Math.round(((System.currentTimeMillis() - FileLoader.this.startTime) * 100) / 1000)) / 100.0d;
                LogUtil.i("zhazha", "文件花费的时间 = " + dRound + "秒");
                LogUtil.i("zhazha", "总下载平均速度 = " + FileLoader.this.initSpeedStr(((double) FileLoader.this.fileContentSize) / dRound));
            }
            FileLoader.this.callBack();
            Constant.removeFileLoader(FileLoader.this.fileUrl);
            return false;
        }
    });

    public interface FileLoadCallBack {
        void execute(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBack() {
        for (int i = 0; i < this.callBackList.size(); i++) {
            try {
                FileLoadCallBack fileLoadCallBack = this.callBackList.get(i);
                if (fileLoadCallBack != null) {
                    fileLoadCallBack.execute(this.filePath);
                }
            } catch (Exception e2) {
                AdLog.e("FileLoader callback error, msg = " + e2.getMessage(), e2);
                return;
            }
        }
    }

    public static String getPathByUrl(Context context, String str) {
        String fileNameFromUrl;
        String absolutePath = "";
        File file = new File(AppUtil.getCacheDirectory(context), Constant.fileLoaderPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            if (str.contains(".apk")) {
                fileNameFromUrl = StringUtil.getFileNameFromUrl(str, "apk");
                if (fileNameFromUrl.length() > 30) {
                    fileNameFromUrl = fileNameFromUrl.substring(fileNameFromUrl.length() - 30);
                }
            } else {
                fileNameFromUrl = str.contains(".mp4") ? StringUtil.getFileNameFromUrl(str, "mp4") : "";
            }
            absolutePath = new File(file.getAbsolutePath() + "/" + fileNameFromUrl).getAbsolutePath();
        } catch (Exception e2) {
            LogUtil.printException(e2);
        }
        LogUtil.i("zhazha", "filePath = " + absolutePath);
        return absolutePath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:59:0x017a */
    /* JADX WARN: Code duplicated, block: B:63:0x0182 */
    /* JADX WARN: Code duplicated, block: B:87:? */
    public void loadFileFromNet() throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e2;
        Throwable th2;
        this.startTime = System.currentTimeMillis();
        String trueUrl = getTrueUrl(this.fileUrl);
        this.filePath = getPathByUrl(this.context, trueUrl);
        if (new File(this.filePath).exists()) {
            this.handler.sendEmptyMessage(1);
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(trueUrl).openConnection();
                httpURLConnection.setReadTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestMethod("GET");
                LogUtil.i("zhazha", "con.getResponseCode() = " + httpURLConnection.getResponseCode());
                if (httpURLConnection.getResponseCode() == 200) {
                    String str = this.filePath + "_temp";
                    long contentLength = httpURLConnection.getContentLength();
                    this.fileContentSize = contentLength;
                    LogUtil.i("zhazha", "下载的文件的大小 = " + ((contentLength / 1024) / 1024) + "MB");
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        fileOutputStream = new FileOutputStream(str, false);
                        try {
                            byte[] bArr = new byte[1024];
                            int i = 0;
                            int i2 = -1;
                            while (true) {
                                long j = inputStream2.read(bArr);
                                if (j == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, (int) j);
                                i = (int) (((long) i) + j);
                                int i3 = (int) ((((double) i) * 100.0d) / contentLength);
                                if (i2 != i3) {
                                    Intent intent = new Intent(Constant.ActionDownLoad);
                                    intent.putExtra("progress", i3);
                                    intent.putExtra("fileUrl", this.fileUrl);
                                    intent.putExtra("speed", this.strSpeed);
                                    this.context.sendBroadcast(intent);
                                    i2 = i3;
                                }
                                showSpeed(i, i2);
                                if (i3 == 100) {
                                    Thread.sleep(100L);
                                    File file = new File(str);
                                    if (file.exists()) {
                                        file.renameTo(new File(this.filePath));
                                    }
                                }
                            }
                            AdLog.d("dl", "下载好的文件 = filePath = " + this.filePath);
                            this.handler.sendEmptyMessage(1);
                            inputStream = inputStream2;
                        } catch (Exception e3) {
                            e2 = e3;
                            inputStream = inputStream2;
                            try {
                                AdLog.e(e2.getMessage(), e2);
                                this.handler.sendEmptyMessage(-1);
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                th2 = th3;
                                th = th2;
                                try {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (fileOutputStream == null) {
                                        throw th;
                                    }
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Exception e4) {
                                    AdLog.e(e4.getMessage(), e4);
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            inputStream = inputStream2;
                            th = th2;
                            try {
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (fileOutputStream == null) {
                                    throw th;
                                }
                                fileOutputStream.close();
                                throw th;
                            } catch (Exception e5) {
                                AdLog.e(e5.getMessage(), e5);
                                throw th;
                            }
                        }
                    } catch (Exception e6) {
                        e2 = e6;
                        fileOutputStream = null;
                    } catch (Throwable th5) {
                        th2 = th5;
                        fileOutputStream = null;
                    }
                } else {
                    this.handler.sendEmptyMessage(-1);
                    fileOutputStream = null;
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Exception e7) {
                AdLog.e(e7.getMessage(), e7);
            }
        } catch (Exception e8) {
            e2 = e8;
            fileOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (fileOutputStream == null) {
                    throw th;
                }
                fileOutputStream.close();
                throw th;
            } catch (Exception e9) {
                AdLog.e(e9.getMessage(), e9);
                throw th;
            }
        }
    }

    private void showSpeed(int i, int i2) {
        if (this.lastTime == 0) {
            this.lastTime = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.lastTime;
        if (jCurrentTimeMillis - j == 0) {
            return;
        }
        if (jCurrentTimeMillis - j >= 1000 || i2 != this.lastProgress) {
            this.lastTime = jCurrentTimeMillis;
            this.lastDownSize = i;
            this.lastProgress = i2;
        }
    }

    public String getTrueUrl(String str) {
        String string;
        if (str.contains(".mp4") || str.contains(".apk")) {
            return str;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setReadTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
            httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestMethod("GET");
            LogUtil.i("zhazha", "获取真实url中 con.getResponseCode() = " + httpURLConnection.getResponseCode());
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                string = httpURLConnection.getURL().toString();
                LogUtil.i("zhazha", "200获取真实url中 realUrl = " + string);
            } else if (responseCode == 307 || responseCode == 301 || responseCode == 302) {
                string = httpURLConnection.getHeaderField("Location");
                LogUtil.i("zhazha", "非200获取真实url中 realUrl = " + string);
            } else {
                string = "";
            }
            return string.contains(".apk") ? string : getTrueUrl(string);
        } catch (Exception e2) {
            LogUtil.printException(e2);
            return "";
        }
    }

    public String initSpeedStr(double d) {
        this.strSpeed = "";
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (d > 1024.0d) {
            StringBuilder sb = new StringBuilder();
            double d2 = d / 1024.0d;
            sb.append(decimalFormat.format(d2));
            sb.append("KB/S");
            this.strSpeed = sb.toString();
            if (d > 1048576.0d) {
                this.strSpeed = decimalFormat.format(d2 / 1024.0d) + "MB/S";
            }
        } else {
            this.strSpeed = d + "B/S";
        }
        return this.strSpeed;
    }

    public void loadFile(Context context) {
        if (Constant.fileLoadRunning(this.fileUrl)) {
            AdLog.d("dl", "已经在下载中fileUrl = " + this.fileUrl);
            return;
        }
        this.context = context;
        AdLog.d("dl", "fileUrl = " + this.fileUrl);
        this.filePath = getPathByUrl(context, this.fileUrl);
        if (!new File(this.filePath).exists()) {
            Constant.downLoadMap.put(this.fileUrl, this);
            TaskThreadPool.executeRunnable(new Runnable() { // from class: com.yk.e.util.FileLoader.2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    FileLoader.this.loadFileFromNet();
                }
            });
        } else {
            AdLog.d("dl", "loadFile 文件已存在");
            callBack();
            Constant.removeFileLoader(this.fileUrl);
        }
    }

    public void sendPackageName() {
        if (this.filePath.lastIndexOf(".apk") != -1) {
            this.packageName = AppUtil.getPackageName(this.context, this.filePath);
            Intent intent = new Intent(Constant.ActionDownLoad);
            intent.putExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.packageName);
            this.context.sendBroadcast(intent);
        }
    }

    public void setCallBack(FileLoadCallBack fileLoadCallBack) {
        if (fileLoadCallBack != null) {
            this.callBackList.add(fileLoadCallBack);
        }
    }

    public FileLoader(String str) {
        this.fileUrl = str;
    }

    public static boolean isApkVaild(Context context, String str) {
        String pathByUrl = getPathByUrl(context, str);
        String packageName = AppUtil.getPackageName(context, pathByUrl);
        File file = new File(pathByUrl);
        if (!file.exists()) {
            return false;
        }
        if (TextUtils.isEmpty(packageName)) {
            file.delete();
            return false;
        }
        return true;
    }
}
