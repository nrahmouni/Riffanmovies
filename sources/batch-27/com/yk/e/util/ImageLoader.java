package com.yk.e.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.yk.e.net.TaskThreadPool;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import pl.droidsonroids.gif.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ImageLoader {
    public Bitmap bitmap;
    public ImageLoadCallBack callBack;
    public Context context;
    private c gifDrawable;
    public String imageUrl;
    public long startTime;
    private final int REQ_TIMES = 3;
    public Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.yk.e.util.ImageLoader.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ImageLoader.this.callBack();
                return false;
            }
            ImageLoader.this.callback4Gif();
            return false;
        }
    });

    public static abstract class ImageLoadCallBack {
        public abstract void execute(Bitmap bitmap);

        public void execute(c cVar) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0107 */
    private String getImageFromNet() throws Throwable {
        Throwable th;
        Exception e2;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(this.imageUrl).openConnection();
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(5000);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        if (responseCode != 307 && responseCode != 301 && responseCode != 302) {
                            httpURLConnection.disconnect();
                            return null;
                        }
                        this.imageUrl = httpURLConnection.getHeaderField("Location");
                        LogUtil.i("zhazha", "非200获取真实url中 realUrl = " + this.imageUrl);
                        String imageFromNet = getImageFromNet();
                        httpURLConnection.disconnect();
                        return imageFromNet;
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    File filesDir = this.context.getFilesDir();
                    if (!filesDir.exists()) {
                        filesDir.mkdirs();
                    }
                    int headerFieldInt = httpURLConnection.getHeaderFieldInt("Content-Length", 0);
                    StringBuilder sb = new StringBuilder();
                    sb.append("imageUrl : ");
                    sb.append(this.imageUrl);
                    sb.append(", imgSize ");
                    long j = headerFieldInt;
                    sb.append(convertBytesToSize(j));
                    AdLog.d(sb.toString());
                    String str = filesDir.getAbsolutePath() + "/" + StringUtil.encryptToMD5(this.imageUrl);
                    byte[] inputStream2 = readInputStream(inputStream);
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    fileOutputStream.write(inputStream2);
                    fileOutputStream.close();
                    File file = new File(str);
                    if (file.length() == j) {
                        httpURLConnection.disconnect();
                        return str;
                    }
                    file.delete();
                    httpURLConnection.disconnect();
                    return null;
                } catch (Exception e3) {
                    e2 = e3;
                    AdLog.e("getImageFromNet error, " + e2.getMessage(), e2);
                    if (httpURLConnection != null) {
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap loadImageFromUrl() throws Throwable {
        for (int i = 0; i < 3; i++) {
            try {
                String imageFromNet = getImageFromNet();
                if (!TextUtils.isEmpty(imageFromNet)) {
                    return BitmapFactory.decodeStream(new FileInputStream(imageFromNet));
                }
            } catch (Exception e2) {
                LogUtil.printException(e2);
                return null;
            }
        }
        return null;
    }

    public Bitmap getBitmapFromLocal() {
        try {
            if (!isFileExists(this.context, this.imageUrl)) {
                return null;
            }
            return BitmapFactory.decodeStream(this.context.openFileInput(StringUtil.encryptToMD5(this.imageUrl)));
        } catch (Exception e2) {
            LogUtil.printException(e2);
            return null;
        }
    }

    public c getGifDrawable4Local(Context context, String str) {
        try {
            if (!isFileExists(context, str)) {
                return null;
            }
            String strEncryptToMD5 = StringUtil.encryptToMD5(str);
            AdLog.d("fileName " + strEncryptToMD5);
            return new c(new BufferedInputStream(context.openFileInput(strEncryptToMD5)));
        } catch (Exception e2) {
            LogUtil.e("getGifDrawable4Local error, msg = " + e2.getMessage(), e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBack() {
        ImageLoadCallBack imageLoadCallBack = this.callBack;
        if (imageLoadCallBack != null) {
            imageLoadCallBack.execute(this.bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callback4Gif() {
        ImageLoadCallBack imageLoadCallBack = this.callBack;
        if (imageLoadCallBack != null) {
            imageLoadCallBack.execute(this.gifDrawable);
        }
    }

    @SuppressLint({"DefaultLocale"})
    private static String convertBytesToSize(long j) {
        try {
            if (j < 1024) {
                return j + " B";
            }
            double d = j;
            double d2 = 1024;
            int iLog = (int) (Math.log(d) / Math.log(d2));
            return String.format("%.1f %sB", Double.valueOf(d / Math.pow(d2, iLog)), Character.valueOf("KMGTPE".charAt(iLog - 1)));
        } catch (Exception e2) {
            AdLog.e("convertBytesToSize error, msg = " + e2.getMessage(), e2);
            return "";
        }
    }

    private String getFileFormat(String str) {
        return str.substring(str.lastIndexOf("."));
    }

    private byte[] readInputStream(InputStream inputStream) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[10240];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public void loadImg(final Context context, String str, ImageLoadCallBack imageLoadCallBack) {
        AdLog.d("imageUrl = " + str);
        this.callBack = imageLoadCallBack;
        if (TextUtils.isEmpty(str)) {
            callBack();
            return;
        }
        this.context = context;
        this.imageUrl = str;
        if (".gif".equals(getFileFormat(str).toLowerCase(Locale.ROOT))) {
            c gifDrawable4Local = getGifDrawable4Local(context, str);
            this.gifDrawable = gifDrawable4Local;
            if (gifDrawable4Local != null) {
                AdLog.i("加载本地gif缓存图片");
                callback4Gif();
                return;
            } else {
                AdLog.i("没有本地图片");
                TaskThreadPool.executeRunnable(new Runnable() { // from class: com.yk.e.util.ImageLoader.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ImageLoader imageLoader = ImageLoader.this;
                        imageLoader.gifDrawable = imageLoader.loadGif4Url(context);
                        ImageLoader.this.handler.sendEmptyMessage(2);
                    }
                });
                return;
            }
        }
        Bitmap bitmapFromLocal = getBitmapFromLocal();
        this.bitmap = bitmapFromLocal;
        if (bitmapFromLocal != null) {
            AdLog.i("加载本地缓存图片");
            callBack();
        } else {
            AdLog.i("没有本地图片");
            this.startTime = System.currentTimeMillis();
            TaskThreadPool.executeRunnable(new Runnable() { // from class: com.yk.e.util.ImageLoader.2
                @Override // java.lang.Runnable
                public void run() {
                    ImageLoader imageLoader = ImageLoader.this;
                    imageLoader.bitmap = imageLoader.loadImageFromUrl();
                    ImageLoader.this.handler.sendEmptyMessage(1);
                }
            });
        }
    }

    public static boolean isFileExists(Context context, String str) {
        try {
            if (context.getFileStreamPath(StringUtil.encryptToMD5(str)).exists()) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            LogUtil.printException(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c loadGif4Url(Context context) {
        try {
            return new c(new BufferedInputStream(new FileInputStream(getImageFromNet())));
        } catch (Exception e2) {
            LogUtil.printException(e2);
            return null;
        }
    }

    public Bitmap getBitmapFromLocal(Context context, String str) {
        try {
            if (isFileExists(context, str)) {
                return BitmapFactory.decodeStream(context.openFileInput(StringUtil.encryptToMD5(str)));
            }
            return null;
        } catch (Exception e2) {
            LogUtil.printException(e2);
            return null;
        }
    }
}
