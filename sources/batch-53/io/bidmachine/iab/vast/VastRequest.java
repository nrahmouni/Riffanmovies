package io.bidmachine.iab.vast;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.iab.vast.activity.VastActivity;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.iab.vast.processor.DefaultMediaPicker;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.processor.VastMediaPicker;
import io.bidmachine.iab.vast.processor.VastProcessor;
import io.bidmachine.iab.vast.processor.VastProcessorResult;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VastRequest {

    @NonNull
    public static final String PARAMS_ERROR_CODE = "params_error_code";
    private Uri c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VastAd f172d;
    private Bundle f;
    private VastMediaPicker g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private VastVideoLoadedListener f174h;
    private VastAdMeasurer i;
    private Float k;
    private float l;
    private boolean m;
    private int n;
    private boolean p;
    private static final VastUrlProcessorRegistry.OnUrlReadyCallback z = new k();
    private static int A = 5;
    private CacheControl b = CacheControl.FullLoad;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoType f173e = VideoType.NonRewarded;
    private float j = 3.0f;
    private int o = 0;
    private boolean q = false;
    private boolean r = true;
    private boolean s = true;
    private boolean t = false;
    private boolean u = false;
    private int v = -1;
    private float w = 5.0f;
    private final AtomicBoolean x = new AtomicBoolean(false);
    private final AtomicBoolean y = new AtomicBoolean(false);
    private final String a = UUID.randomUUID().toString();

    public class Builder {
        public Builder() {
        }

        public Builder addExtra(@NonNull String str, @Nullable String str2) {
            VastRequest.this.addExtra(str, str2);
            return this;
        }

        @NonNull
        public VastRequest build() {
            return VastRequest.this;
        }

        public Builder forceUseNativeCloseTime(boolean z) {
            VastRequest.this.m = z;
            return this;
        }

        public Builder setAdMeasurer(@Nullable VastAdMeasurer vastAdMeasurer) {
            VastRequest.this.i = vastAdMeasurer;
            return this;
        }

        public Builder setAutoClose(boolean z) {
            VastRequest.this.p = z;
            return this;
        }

        public Builder setCacheControl(@NonNull CacheControl cacheControl) {
            VastRequest.this.b = cacheControl;
            return this;
        }

        public Builder setCompanionCloseTime(int i) {
            VastRequest.this.l = i;
            return this;
        }

        public Builder setMaxDuration(int i) {
            VastRequest.this.n = i;
            return this;
        }

        public Builder setMediaFilePicker(@Nullable VastMediaPicker<MediaFileTag> vastMediaPicker) {
            VastRequest.this.g = vastMediaPicker;
            return this;
        }

        public Builder setPlaceholderTimeoutSec(float f) {
            VastRequest.this.j = f;
            return this;
        }

        public Builder setPreloadCompanion(boolean z) {
            VastRequest.this.s = z;
            return this;
        }

        public Builder setUseScreenSizeForCompanionOrientation(boolean z) {
            VastRequest.this.r = z;
            return this;
        }

        public Builder setUseScreenSizeForVideoOrientation(boolean z) {
            VastRequest.this.q = z;
            return this;
        }

        public Builder setVideoCloseTime(int i) {
            VastRequest.this.k = Float.valueOf(i);
            return this;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CacheControl.values().length];
            a = iArr;
            try {
                iArr[CacheControl.FullLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CacheControl.Stream.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CacheControl.PartialLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class b extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ VastRequestListener b;
        public final /* synthetic */ Context c;

        public b(String str, VastRequestListener vastRequestListener, Context context) {
            this.a = str;
            this.b = vastRequestListener;
            this.c = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            Throwable th;
            Exception e2;
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new URL(this.a).openStream()));
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                stringBuffer.append(line);
                                stringBuffer.append(System.getProperty("line.separator"));
                            } else {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            }
                        }
                        bufferedReader2.close();
                        VastRequest.this.loadVideoWithData(this.c, stringBuffer.toString(), this.b);
                    } catch (Exception e4) {
                        e2 = e4;
                        bufferedReader = bufferedReader2;
                        VastLog.e("VastRequest", e2);
                        VastRequest.this.sendVastSpecError(VastSpecError.XML_PARSING);
                        VastRequest.this.a(IabError.throwable("Exception during loading xml by url", e2), this.b);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e2 = e6;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public class c extends Thread {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ VastRequestListener c;

        public c(Context context, String str, VastRequestListener vastRequestListener) {
            this.a = context;
            this.b = str;
            this.c = vastRequestListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VastRequest.this.loadVideoWithDataSync(this.a, this.b, this.c);
        }
    }

    public class d extends Thread {
        public final /* synthetic */ Context a;
        public final /* synthetic */ VastRequestListener b;

        public d(Context context, VastRequestListener vastRequestListener) {
            this.a = context;
            this.b = vastRequestListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VastRequest vastRequest = VastRequest.this;
            vastRequest.a(this.a, vastRequest.f172d, this.b);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ VastRequestListener a;

        public e(VastRequestListener vastRequestListener) {
            this.a = vastRequestListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onVastLoaded(VastRequest.this);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ IabError a;
        public final /* synthetic */ VastRequestListener b;

        public f(IabError iabError, VastRequestListener vastRequestListener) {
            this.a = iabError;
            this.b = vastRequestListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            VastRequestListener vastRequestListener;
            VastRequest vastRequest;
            IabError iabErrorExpired;
            if (VastRequest.this.i != null) {
                VastRequest.this.i.onError(this.a);
            }
            if (this.b != null) {
                if (VastRequest.this.b == CacheControl.PartialLoad && VastRequest.this.x.get() && !VastRequest.this.y.get()) {
                    vastRequestListener = this.b;
                    vastRequest = VastRequest.this;
                    iabErrorExpired = IabError.expired(String.format("%s load failed after display - %s", vastRequest.b, this.a));
                } else {
                    vastRequestListener = this.b;
                    vastRequest = VastRequest.this;
                    iabErrorExpired = this.a;
                }
                vastRequestListener.onVastLoadFailed(vastRequest, iabErrorExpired);
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ VastActivityListener a;
        public final /* synthetic */ IabError b;

        public g(VastActivityListener vastActivityListener, IabError iabError) {
            this.a = vastActivityListener;
            this.b = iabError;
        }

        @Override // java.lang.Runnable
        public void run() {
            VastActivityListener vastActivityListener = this.a;
            if (vastActivityListener != null) {
                vastActivityListener.onVastShowFailed(VastRequest.this, this.b);
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ VastViewListener a;
        public final /* synthetic */ VastView b;
        public final /* synthetic */ IabError c;

        public h(VastViewListener vastViewListener, VastView vastView, IabError iabError) {
            this.a = vastViewListener;
            this.b = vastView;
            this.c = iabError;
        }

        @Override // java.lang.Runnable
        public void run() {
            VastViewListener vastViewListener = this.a;
            if (vastViewListener != null) {
                vastViewListener.onShowFailed(this.b, VastRequest.this, this.c);
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ VastAd a;

        public i(VastAd vastAd) {
            this.a = vastAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VastRequest.this.f174h != null) {
                VastRequest.this.f174h.onSuccess(VastRequest.this, this.a);
            }
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ IabError a;

        public j(IabError iabError) {
            this.a = iabError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VastRequest.this.f174h != null) {
                VastRequest.this.f174h.onError(VastRequest.this, this.a);
            }
        }
    }

    public static class k implements VastUrlProcessorRegistry.OnUrlReadyCallback {
        public void onUrlReady(String str) {
            VastLog.d("VastRequest", "Fire url: %s", new Object[]{str});
            Utils.simpleTrackUrl(str);
        }
    }

    public static class l implements Comparable {
        public long a;
        public File b;

        public l(File file) {
            this.b = file;
            this.a = file.lastModified();
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            long j = this.a;
            long j2 = ((l) obj).a;
            if (j > j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
    }

    private VastRequest() {
    }

    public static Builder newBuilder() {
        return new VastRequest().new Builder();
    }

    public static void setCacheSize(int i2) {
        if (i2 > 0) {
            A = i2;
        }
    }

    public void addExtra(String str, String str2) {
        if (this.f == null) {
            this.f = new Bundle();
        }
        this.f.putString(str, str2);
    }

    public boolean canDisplay() {
        return this.x.get() && (this.b != CacheControl.FullLoad || checkFile());
    }

    public boolean checkFile() {
        try {
            Uri uri = this.c;
            return (uri == null || TextUtils.isEmpty(uri.getPath()) || !new File(this.c.getPath()).exists()) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void destroy() {
        this.f174h = null;
        VastRequestManager.a(this);
    }

    public void display(@NonNull Context context, @NonNull VideoType videoType, @Nullable VastActivityListener vastActivityListener) {
        display(context, videoType, vastActivityListener, null, null, null);
    }

    public void fireErrorUrls(@Nullable List<String> list, @Nullable Bundle bundle) {
        fireUrls(list, bundle);
    }

    public void fireUrls(@Nullable List<String> list, @Nullable Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        if (list != null) {
            VastUrlProcessorRegistry.processUrls(list, bundle2, z);
        } else {
            VastLog.d("VastRequest", "Url list is null", new Object[0]);
        }
    }

    @NonNull
    public CacheControl getCacheControl() {
        return this.b;
    }

    public float getCompanionCloseTime() {
        return this.l;
    }

    @Nullable
    public Uri getFileUri() {
        return this.c;
    }

    public int getForceOrientation() {
        return this.v;
    }

    public float getFusedVideoCloseTimeSec() {
        return this.w;
    }

    @NonNull
    public String getId() {
        return this.a;
    }

    public int getMaxDurationMillis() {
        return this.n;
    }

    public float getPlaceholderTimeoutSec() {
        return this.j;
    }

    public int getPreferredVideoOrientation() {
        if (!shouldUseScreenSizeForVideoOrientation()) {
            return 0;
        }
        VastAd vastAd = this.f172d;
        if (vastAd == null) {
            return 2;
        }
        MediaFileTag pickedMediaFileTag = vastAd.getPickedMediaFileTag();
        return Utils.orientationBySize(pickedMediaFileTag.getWidth(), pickedMediaFileTag.getHeight());
    }

    public int getRequestedOrientation() {
        return this.o;
    }

    @Nullable
    public VastAd getVastAd() {
        return this.f172d;
    }

    @Nullable
    public Float getVideoCloseTime() {
        return this.k;
    }

    @NonNull
    public VideoType getVideoType() {
        return this.f173e;
    }

    public boolean isAutoClose() {
        return this.p;
    }

    public boolean isForceUseNativeCloseTime() {
        return this.m;
    }

    public boolean isR1() {
        return this.t;
    }

    public boolean isR2() {
        return this.u;
    }

    public void loadVideoWithData(@NonNull Context context, @NonNull String str, @Nullable VastRequestListener vastRequestListener) {
        IabError iabErrorThrowable;
        VastLog.d("VastRequest", "loadVideoWithData\n%s", new Object[]{str});
        this.f172d = null;
        if (Utils.isNetworkAvailable(context)) {
            try {
                new c(context, str, vastRequestListener).start();
                return;
            } catch (Exception e2) {
                VastLog.e("VastRequest", e2);
                iabErrorThrowable = IabError.throwable("Exception during creating background thread", e2);
            }
        } else {
            iabErrorThrowable = IabError.NO_NETWORK;
        }
        a(iabErrorThrowable, vastRequestListener);
    }

    public void loadVideoWithDataSync(@NonNull Context context, @NonNull String str, @Nullable VastRequestListener vastRequestListener) {
        String str2;
        VastMediaPicker defaultMediaPicker = this.g;
        if (defaultMediaPicker == null) {
            defaultMediaPicker = new DefaultMediaPicker(context);
        }
        VastProcessorResult vastProcessorResultProcess = new VastProcessor(this, defaultMediaPicker).process(str);
        VastAd vastAd = vastProcessorResultProcess.getVastAd();
        this.f172d = vastAd;
        if (vastAd == null) {
            VastSpecError vastSpecError = vastProcessorResultProcess.getVastSpecError();
            if (vastSpecError != null) {
                sendVastSpecError(vastSpecError);
                str2 = String.format("VastAd is null during loadVideoWithDataSync with VastSpecCode - %s", Integer.valueOf(vastSpecError.getCode()));
            } else {
                str2 = "VastAd is null during loadVideoWithDataSync without VastSpecCode";
            }
            a(IabError.badContent(str2), vastRequestListener);
            return;
        }
        vastAd.setVastRequest(this);
        AppodealExtensionTag appodealExtension = this.f172d.getAppodealExtension();
        if (appodealExtension != null) {
            Boolean boolIsAutoRotate = appodealExtension.isAutoRotate();
            if (boolIsAutoRotate != null) {
                if (boolIsAutoRotate.booleanValue()) {
                    this.q = false;
                    this.r = false;
                } else {
                    this.q = true;
                    this.r = true;
                }
            }
            if (appodealExtension.getPostBannerTag().getCloseTimeSec() > 0.0f) {
                this.l = appodealExtension.getPostBannerTag().getCloseTimeSec();
            }
            this.t = appodealExtension.isR1();
            this.u = appodealExtension.isR2();
            Integer forceOrientation = appodealExtension.getForceOrientation();
            if (forceOrientation != null) {
                this.v = forceOrientation.intValue();
            }
        }
        this.w = a(this.f172d, appodealExtension).floatValue();
        VastAdMeasurer vastAdMeasurer = this.i;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.onVastModelLoaded(this);
        }
        int i2 = a.a[this.b.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                a(vastRequestListener);
                return;
            } else if (i2 != 3) {
                return;
            } else {
                a(vastRequestListener);
            }
        }
        a(context, this.f172d, vastRequestListener);
    }

    public void loadVideoWithUrl(@NonNull Context context, @NonNull String str, @Nullable VastRequestListener vastRequestListener) {
        IabError iabErrorThrowable;
        VastLog.d("VastRequest", "loadVideoWithUrl - %s", new Object[]{str});
        this.f172d = null;
        if (Utils.isNetworkAvailable(context)) {
            try {
                new b(str, vastRequestListener, context).start();
                return;
            } catch (Exception e2) {
                VastLog.e("VastRequest", e2);
                iabErrorThrowable = IabError.throwable("Exception during creating background thread", e2);
            }
        } else {
            iabErrorThrowable = IabError.NO_NETWORK;
        }
        a(iabErrorThrowable, vastRequestListener);
    }

    public void performCache(@NonNull Context context, @Nullable VastRequestListener vastRequestListener) {
        if (this.f172d == null) {
            a(IabError.internal("VastAd is null during performCache"), vastRequestListener);
            return;
        }
        try {
            new d(context, vastRequestListener).start();
        } catch (Exception e2) {
            VastLog.e("VastRequest", e2);
            a(IabError.throwable("Exception during creating background thread", e2), vastRequestListener);
        }
    }

    public void sendVastSpecError(@NonNull VastSpecError vastSpecError) {
        VastLog.d("VastRequest", "sendVastSpecError - %s", new Object[]{vastSpecError});
        try {
            if (this.f172d != null) {
                Bundle bundle = new Bundle();
                bundle.putInt(PARAMS_ERROR_CODE, vastSpecError.getCode());
                fireErrorUrls(this.f172d.getErrorUrlList(), bundle);
            }
        } catch (Exception e2) {
            VastLog.e("VastRequest", e2);
        }
    }

    public synchronized void setVastVideoLoadedListener(@Nullable VastVideoLoadedListener vastVideoLoadedListener) {
        this.f174h = vastVideoLoadedListener;
    }

    public boolean shouldPreloadCompanion() {
        return this.s;
    }

    public boolean shouldUseScreenSizeForCompanionOrientation() {
        return this.r;
    }

    public boolean shouldUseScreenSizeForVideoOrientation() {
        return this.q;
    }

    public void display(@NonNull Context context, @NonNull VideoType videoType, @Nullable VastActivityListener vastActivityListener, @Nullable VastView vastView, @Nullable VastPlaybackListener vastPlaybackListener, @Nullable MraidAdMeasurer mraidAdMeasurer) {
        VastLog.d("VastRequest", "display", new Object[0]);
        this.y.set(true);
        if (this.f172d == null) {
            a(IabError.internal("VastAd is null during display VastActivity"), vastActivityListener);
            return;
        }
        this.f173e = videoType;
        this.o = context.getResources().getConfiguration().orientation;
        IabError iabErrorDisplay = new VastActivity.Builder().setRequest(this).setListener(vastActivityListener).setVastView(vastView).setPlaybackListener(vastPlaybackListener).setAdMeasurer(this.i).setPostBannerAdMeasurer(mraidAdMeasurer).display(context);
        if (iabErrorDisplay != null) {
            a(iabErrorDisplay, vastActivityListener);
        }
    }

    public void display(@NonNull VastView vastView) {
        this.y.set(true);
        if (this.f172d == null) {
            a(IabError.internal("VastAd is null during display VastView"), vastView, vastView.getListener());
            return;
        }
        this.f173e = VideoType.NonRewarded;
        VastRequestManager.store(this);
        vastView.display(this, Boolean.FALSE);
    }

    private String b(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        return externalFilesDir.getPath() + "/vast_rtb_cache/";
    }

    private Uri a(Context context, String str) throws IOException {
        String strB = b(context);
        if (strB == null) {
            throw new FileNotFoundException("No dir for caching file");
        }
        File file = new File(strB);
        if (!file.exists()) {
            file.mkdirs();
        }
        int length = 230 - file.getPath().length();
        String str2 = "temp" + System.currentTimeMillis();
        String strReplace = str.substring(0, Math.min(length, str.length())).replace("/", "").replace(":", "");
        File file2 = new File(file, strReplace);
        if (file2.exists()) {
            return Uri.fromFile(file2);
        }
        File file3 = new File(file, str2);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        InputStream inputStream = httpURLConnection.getInputStream();
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        long contentLength = httpURLConnection.getContentLength();
        long j2 = 0;
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                break;
            }
            fileOutputStream.write(bArr, 0, i2);
            j2 += (long) i2;
        }
        fileOutputStream.close();
        if (contentLength != j2) {
            throw new IllegalStateException("The downloaded file size does not match the stated size");
        }
        file3.renameTo(new File(file, strReplace));
        return Uri.fromFile(new File(file, strReplace));
    }

    private void a(Context context) {
        File[] fileArrListFiles;
        try {
            String strB = b(context);
            if (strB == null || (fileArrListFiles = new File(strB).listFiles()) == null || fileArrListFiles.length <= A) {
                return;
            }
            l[] lVarArr = new l[fileArrListFiles.length];
            for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
                lVarArr[i2] = new l(fileArrListFiles[i2]);
            }
            Arrays.sort(lVarArr);
            for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                fileArrListFiles[i3] = lVarArr[i3].b;
            }
            for (int i4 = A; i4 < fileArrListFiles.length; i4++) {
                if (!Uri.fromFile(fileArrListFiles[i4]).equals(this.c)) {
                    fileArrListFiles[i4].delete();
                }
            }
        } catch (Exception e2) {
            VastLog.e("VastRequest", e2);
        }
    }

    private Float a(VastAd vastAd, VastExtension vastExtension) {
        Float closeTimeSec = vastExtension != null ? vastExtension.getCloseTimeSec() : null;
        if (isForceUseNativeCloseTime()) {
            closeTimeSec = Utils.max(closeTimeSec, getVideoCloseTime());
        }
        Float fMin = Utils.min(closeTimeSec, vastAd.getDurationSec());
        return fMin == null ? Float.valueOf(5.0f) : fMin;
    }

    private synchronized void a(IabError iabError) {
        if (this.f174h == null) {
            return;
        }
        Utils.onUiThread(new j(iabError));
    }

    private synchronized void a(VastAd vastAd) {
        if (this.f174h == null) {
            return;
        }
        Utils.onUiThread(new i(vastAd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, VastAd vastAd, VastRequestListener vastRequestListener) {
        String str;
        IabError iabErrorBadContent;
        try {
            Uri uriA = a(context, vastAd.getPickedMediaFileTag().getText());
            if (uriA != null && !TextUtils.isEmpty(uriA.getPath()) && new File(uriA.getPath()).exists()) {
                Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(uriA.getPath(), 1);
                if (bitmapCreateVideoThumbnail == null) {
                    VastLog.d("VastRequest", "Video file not supported", new Object[0]);
                    sendVastSpecError(VastSpecError.BAD_FILE);
                    str = "Failed to get thumbnail by file URI";
                    iabErrorBadContent = IabError.badContent(str);
                    a(iabErrorBadContent, vastRequestListener);
                } else if (bitmapCreateVideoThumbnail.equals(Bitmap.createBitmap(bitmapCreateVideoThumbnail.getWidth(), bitmapCreateVideoThumbnail.getHeight(), bitmapCreateVideoThumbnail.getConfig()))) {
                    VastLog.d("VastRequest", "Empty thumbnail", new Object[0]);
                    sendVastSpecError(VastSpecError.BAD_FILE);
                    str = "Thumbnail is empty";
                    iabErrorBadContent = IabError.badContent(str);
                    a(iabErrorBadContent, vastRequestListener);
                } else {
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        mediaMetadataRetriever.setDataSource(context, uriA);
                        long j2 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                        int i2 = this.n;
                        if (i2 == 0 || j2 <= i2) {
                            this.c = uriA;
                            a(vastAd);
                            a(vastRequestListener);
                        } else {
                            sendVastSpecError(VastSpecError.DURATION);
                            a(IabError.badContent("Estimated duration does not match actual duration"), vastRequestListener);
                        }
                    } catch (Exception e2) {
                        VastLog.e("VastRequest", e2);
                        sendVastSpecError(VastSpecError.BAD_FILE);
                        iabErrorBadContent = IabError.throwable("Exception during metadata retrieval", e2);
                        a(iabErrorBadContent, vastRequestListener);
                    }
                }
                a(context);
                return;
            }
            VastLog.d("VastRequest", "fileUri is null", new Object[0]);
            sendVastSpecError(VastSpecError.BAD_URI);
            a(IabError.badContent("Can't find video by local URI"), vastRequestListener);
        } catch (Exception e4) {
            VastLog.e("VastRequest", e4);
            sendVastSpecError(VastSpecError.BAD_URI);
            a(IabError.throwable("Exception during caching media file", e4), vastRequestListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IabError iabError, VastRequestListener vastRequestListener) {
        VastLog.d("VastRequest", "sendLoadFailed - %s", new Object[]{iabError});
        a(iabError);
        Utils.onUiThread(new f(iabError, vastRequestListener));
    }

    private void a(VastRequestListener vastRequestListener) {
        if (this.x.getAndSet(true)) {
            return;
        }
        VastLog.d("VastRequest", "sendLoaded", new Object[0]);
        if (vastRequestListener != null) {
            Utils.onUiThread(new e(vastRequestListener));
        }
    }

    private void a(IabError iabError, VastActivityListener vastActivityListener) {
        VastLog.d("VastRequest", "sendShowFailed - %s", new Object[]{iabError});
        Utils.onUiThread(new g(vastActivityListener, iabError));
    }

    private void a(IabError iabError, VastView vastView, VastViewListener vastViewListener) {
        VastLog.d("VastRequest", "sendShowFailed - %s", new Object[]{iabError});
        Utils.onUiThread(new h(vastViewListener, vastView, iabError));
    }
}
