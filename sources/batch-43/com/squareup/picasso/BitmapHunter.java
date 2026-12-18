package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class BitmapHunter implements Runnable {
    public Action action;
    public List<Action> actions;
    public final Cache cache;
    public final Request data;
    public final Dispatcher dispatcher;
    public Exception exception;
    public int exifOrientation;
    public Future<?> future;
    public final String key;
    public Picasso.LoadedFrom loadedFrom;
    public final int memoryPolicy;
    public int networkPolicy;
    public final Picasso picasso;
    public Picasso.Priority priority;
    public final RequestHandler requestHandler;
    public Bitmap result;
    public int retryCount;
    public final int sequence = SEQUENCE_GENERATOR.incrementAndGet();
    public final Stats stats;
    private static final Object DECODE_LOCK = new Object();
    private static final ThreadLocal<StringBuilder> NAME_BUILDER = new ThreadLocal<StringBuilder>() { // from class: com.squareup.picasso.BitmapHunter.1
        @Override // java.lang.ThreadLocal
        public StringBuilder initialValue() {
            return new StringBuilder(Utils.THREAD_PREFIX);
        }
    };
    private static final AtomicInteger SEQUENCE_GENERATOR = new AtomicInteger();
    private static final RequestHandler ERRORING_HANDLER = new RequestHandler() { // from class: com.squareup.picasso.BitmapHunter.2
        public boolean canHandleRequest(Request request) {
            return true;
        }

        public RequestHandler.Result load(Request request, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + request);
        }
    };

    public static int getExifRotation(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public static int getExifTranslation(int i) {
        return (i == 2 || i == 7 || i == 4 || i == 5) ? -1 : 1;
    }

    private static boolean shouldResize(boolean z, int i, int i2, int i3, int i5) {
        return !z || (i3 != 0 && i > i3) || (i5 != 0 && i2 > i5);
    }

    private Picasso.Priority computeNewPriority() {
        Picasso.Priority priority = Picasso.Priority.LOW;
        List<Action> list = this.actions;
        boolean z = true;
        boolean z2 = (list == null || list.isEmpty()) ? false : true;
        Action action = this.action;
        if (action == null && !z2) {
            z = false;
        }
        if (!z) {
            return priority;
        }
        if (action != null) {
            priority = action.getPriority();
        }
        if (z2) {
            int size = this.actions.size();
            for (int i = 0; i < size; i++) {
                Picasso.Priority priority2 = this.actions.get(i).getPriority();
                if (priority2.ordinal() > priority.ordinal()) {
                    priority = priority2;
                }
            }
        }
        return priority;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x024b */
    /* JADX WARN: Code duplicated, block: B:92:0x024f */
    public static Bitmap transformResult(Request request, Bitmap bitmap, int i) {
        Matrix matrix;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i5;
        int i6;
        float f10;
        float f11;
        float f12;
        int i7;
        int i8;
        float f13;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Bitmap bitmapCreateBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z = request.onlyScaleDown;
        Matrix matrix2 = new Matrix();
        if (request.needsMatrixTransform() || i != 0) {
            int iFloor = request.targetWidth;
            int iFloor2 = request.targetHeight;
            float f14 = request.rotationDegrees;
            if (f14 != 0.0f) {
                double d2 = f14;
                double dCos = Math.cos(Math.toRadians(d2));
                double dSin = Math.sin(Math.toRadians(d2));
                if (request.hasRotationPivot) {
                    matrix2.setRotate(f14, request.rotationPivotX, request.rotationPivotY);
                    float f15 = request.rotationPivotX;
                    double d3 = 1.0d - dCos;
                    float f16 = request.rotationPivotY;
                    double d4 = (((double) f15) * d3) + (((double) f16) * dSin);
                    double d6 = (((double) f16) * d3) - (((double) f15) * dSin);
                    int i18 = request.targetWidth;
                    double d7 = (((double) i18) * dCos) + d4;
                    double d8 = (((double) i18) * dSin) + d6;
                    int i19 = request.targetHeight;
                    double d9 = (d4 + (((double) i18) * dCos)) - (((double) i19) * dSin);
                    double d10 = (((double) i18) * dSin) + d6 + (((double) i19) * dCos);
                    double d11 = d4 - (((double) i19) * dSin);
                    double d12 = (((double) i19) * dCos) + d6;
                    double dMax = Math.max(d11, Math.max(d9, Math.max(d4, d7)));
                    double dMin = Math.min(d11, Math.min(d9, Math.min(d4, d7)));
                    double dMax2 = Math.max(d12, Math.max(d10, Math.max(d6, d8)));
                    double dMin2 = Math.min(d12, Math.min(d10, Math.min(d6, d8)));
                    iFloor = (int) Math.floor(dMax - dMin);
                    iFloor2 = (int) Math.floor(dMax2 - dMin2);
                    matrix = matrix2;
                } else {
                    matrix = matrix2;
                    matrix.setRotate(f14);
                    int i20 = request.targetWidth;
                    double d13 = ((double) i20) * dCos;
                    double d14 = ((double) i20) * dSin;
                    int i21 = request.targetHeight;
                    double d15 = (((double) i20) * dCos) - (((double) i21) * dSin);
                    double d16 = (((double) i20) * dSin) + (((double) i21) * dCos);
                    double d17 = -(((double) i21) * dSin);
                    double d18 = ((double) i21) * dCos;
                    double dMax3 = Math.max(d17, Math.max(d15, Math.max(0.0d, d13)));
                    double dMin3 = Math.min(d17, Math.min(d15, Math.min(0.0d, d13)));
                    double dMax4 = Math.max(d18, Math.max(d16, Math.max(0.0d, d14)));
                    double dMin4 = Math.min(d18, Math.min(d16, Math.min(0.0d, d14)));
                    int iFloor3 = (int) Math.floor(dMax3 - dMin3);
                    iFloor2 = (int) Math.floor(dMax4 - dMin4);
                    iFloor = iFloor3;
                }
            } else {
                matrix = matrix2;
            }
            if (i != 0) {
                int exifRotation = getExifRotation(i);
                int exifTranslation = getExifTranslation(i);
                if (exifRotation != 0) {
                    matrix.preRotate(exifRotation);
                    if (exifRotation == 90 || exifRotation == 270) {
                        int i22 = iFloor2;
                        iFloor2 = iFloor;
                        iFloor = i22;
                    }
                }
                if (exifTranslation != 1) {
                    matrix.postScale(exifTranslation, 1.0f);
                }
            }
            if (request.centerCrop) {
                if (iFloor != 0) {
                    i5 = width;
                    f10 = iFloor / i5;
                    i6 = height;
                } else {
                    i5 = width;
                    i6 = height;
                    f10 = iFloor2 / i6;
                }
                if (iFloor2 != 0) {
                    f11 = iFloor2;
                    f12 = i6;
                } else {
                    f11 = iFloor;
                    f12 = i5;
                }
                float f17 = f11 / f12;
                if (f10 > f17) {
                    int iCeil = (int) Math.ceil(i6 * (f17 / f10));
                    int i23 = request.centerCropGravity;
                    if ((i23 & 48) == 48) {
                        i17 = 0;
                    } else {
                        i17 = (i23 & 80) == 80 ? i6 - iCeil : (i6 - iCeil) / 2;
                    }
                    f13 = iFloor2 / iCeil;
                    i8 = iCeil;
                    i11 = 0;
                    i10 = i17;
                    i7 = i5;
                } else if (f10 < f17) {
                    int iCeil2 = (int) Math.ceil(i5 * (f10 / f17));
                    int i24 = request.centerCropGravity;
                    if ((i24 & 3) == 3) {
                        i12 = 0;
                    } else {
                        i12 = (i24 & 5) == 5 ? i5 - iCeil2 : (i5 - iCeil2) / 2;
                    }
                    i11 = i12;
                    i7 = iCeil2;
                    i8 = i6;
                    f10 = iFloor / iCeil2;
                    f13 = f17;
                    i10 = 0;
                } else {
                    i7 = i5;
                    i8 = i6;
                    f10 = f17;
                    f13 = f10;
                    i10 = 0;
                    i11 = 0;
                }
                if (shouldResize(z, i5, i6, iFloor, iFloor2)) {
                    matrix.preScale(f10, f13);
                }
                i13 = i10;
                i14 = i8;
                i15 = i11;
                i16 = i7;
            } else {
                i2 = height;
                i3 = width;
                if (request.centerInside) {
                    if (iFloor != 0) {
                        f5 = iFloor;
                        f6 = i3;
                    } else {
                        f5 = iFloor2;
                        f6 = i2;
                    }
                    float f18 = f5 / f6;
                    if (iFloor2 != 0) {
                        f7 = iFloor2;
                        f8 = i2;
                    } else {
                        f7 = iFloor;
                        f8 = i3;
                    }
                    float f19 = f7 / f8;
                    if (f18 >= f19) {
                        f18 = f19;
                    }
                    if (shouldResize(z, i3, i2, iFloor, iFloor2)) {
                        matrix.preScale(f18, f18);
                    }
                } else if ((iFloor != 0 || iFloor2 != 0) && (iFloor != i3 || iFloor2 != i2)) {
                    if (iFloor != 0) {
                        f = iFloor;
                        f2 = i3;
                    } else {
                        f = iFloor2;
                        f2 = i2;
                    }
                    float f20 = f / f2;
                    if (iFloor2 != 0) {
                        f3 = iFloor2;
                        f4 = i2;
                    } else {
                        f3 = iFloor;
                        f4 = i3;
                    }
                    float f21 = f3 / f4;
                    if (shouldResize(z, i3, i2, iFloor, iFloor2)) {
                        matrix.preScale(f20, f21);
                    }
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i15, i13, i16, i14, matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                return bitmap;
            }
            bitmap.recycle();
            return bitmapCreateBitmap;
        }
        i3 = width;
        i2 = height;
        matrix = matrix2;
        i16 = i3;
        i14 = i2;
        i15 = 0;
        i13 = 0;
        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i15, i13, i16, i14, matrix, true);
        if (bitmapCreateBitmap != bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public void attach(Action action) {
        boolean z = this.picasso.loggingEnabled;
        Request request = action.request;
        if (this.action == null) {
            this.action = action;
            if (z) {
                List<Action> list = this.actions;
                if (list == null || list.isEmpty()) {
                    Utils.log(Utils.OWNER_HUNTER, Utils.VERB_JOINED, request.logId(), "to empty hunter");
                    return;
                } else {
                    Utils.log(Utils.OWNER_HUNTER, Utils.VERB_JOINED, request.logId(), Utils.getLogIdsForHunter(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.actions == null) {
            this.actions = new ArrayList(3);
        }
        this.actions.add(action);
        if (z) {
            Utils.log(Utils.OWNER_HUNTER, Utils.VERB_JOINED, request.logId(), Utils.getLogIdsForHunter(this, "to "));
        }
        Picasso.Priority priority = action.getPriority();
        if (priority.ordinal() > this.priority.ordinal()) {
            this.priority = priority;
        }
    }

    public boolean cancel() {
        Future<?> future;
        if (this.action != null) {
            return false;
        }
        List<Action> list = this.actions;
        return (list == null || list.isEmpty()) && (future = this.future) != null && future.cancel(false);
    }

    public void detach(Action action) {
        boolean zRemove;
        if (this.action == action) {
            this.action = null;
            zRemove = true;
        } else {
            List<Action> list = this.actions;
            zRemove = list != null ? list.remove(action) : false;
        }
        if (zRemove && action.getPriority() == this.priority) {
            this.priority = computeNewPriority();
        }
        if (this.picasso.loggingEnabled) {
            Utils.log(Utils.OWNER_HUNTER, Utils.VERB_REMOVED, action.request.logId(), Utils.getLogIdsForHunter(this, "from "));
        }
    }

    public Action getAction() {
        return this.action;
    }

    public List<Action> getActions() {
        return this.actions;
    }

    public Request getData() {
        return this.data;
    }

    public Exception getException() {
        return this.exception;
    }

    public String getKey() {
        return this.key;
    }

    public Picasso.LoadedFrom getLoadedFrom() {
        return this.loadedFrom;
    }

    public int getMemoryPolicy() {
        return this.memoryPolicy;
    }

    public Picasso getPicasso() {
        return this.picasso;
    }

    public Picasso.Priority getPriority() {
        return this.priority;
    }

    public Bitmap getResult() {
        return this.result;
    }

    public Bitmap hunt() throws IOException {
        Bitmap bitmapTransformResult;
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy)) {
            bitmapTransformResult = this.cache.get(this.key);
            if (bitmapTransformResult != null) {
                this.stats.dispatchCacheHit();
                this.loadedFrom = Picasso.LoadedFrom.MEMORY;
                if (this.picasso.loggingEnabled) {
                    Utils.log(Utils.OWNER_HUNTER, Utils.VERB_DECODED, this.data.logId(), "from cache");
                }
                return bitmapTransformResult;
            }
        } else {
            bitmapTransformResult = null;
        }
        int i = this.retryCount == 0 ? NetworkPolicy.OFFLINE.index : this.networkPolicy;
        this.networkPolicy = i;
        RequestHandler.Result resultLoad = this.requestHandler.load(this.data, i);
        if (resultLoad != null) {
            this.loadedFrom = resultLoad.getLoadedFrom();
            this.exifOrientation = resultLoad.getExifOrientation();
            bitmapTransformResult = resultLoad.getBitmap();
            if (bitmapTransformResult == null) {
                Source source = resultLoad.getSource();
                try {
                    Bitmap bitmapDecodeStream = decodeStream(source, this.data);
                    try {
                        source.close();
                    } catch (IOException unused) {
                    }
                    bitmapTransformResult = bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        source.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            }
        }
        if (bitmapTransformResult != null) {
            if (this.picasso.loggingEnabled) {
                Utils.log(Utils.OWNER_HUNTER, Utils.VERB_DECODED, this.data.logId());
            }
            this.stats.dispatchBitmapDecoded(bitmapTransformResult);
            if (this.data.needsTransformation() || this.exifOrientation != 0) {
                synchronized (DECODE_LOCK) {
                    if (this.data.needsMatrixTransform() || this.exifOrientation != 0) {
                        bitmapTransformResult = transformResult(this.data, bitmapTransformResult, this.exifOrientation);
                        if (this.picasso.loggingEnabled) {
                            Utils.log(Utils.OWNER_HUNTER, Utils.VERB_TRANSFORMED, this.data.logId());
                        }
                    }
                    if (this.data.hasCustomTransformations()) {
                        bitmapTransformResult = applyCustomTransformations(this.data.transformations, bitmapTransformResult);
                        if (this.picasso.loggingEnabled) {
                            Utils.log(Utils.OWNER_HUNTER, Utils.VERB_TRANSFORMED, this.data.logId(), "from custom transformations");
                        }
                    }
                }
                if (bitmapTransformResult != null) {
                    this.stats.dispatchBitmapTransformed(bitmapTransformResult);
                }
            }
        }
        return bitmapTransformResult;
    }

    public boolean isCancelled() {
        Future<?> future = this.future;
        return future != null && future.isCancelled();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    updateThreadName(this.data);
                    if (this.picasso.loggingEnabled) {
                        Utils.log(Utils.OWNER_HUNTER, Utils.VERB_EXECUTING, Utils.getLogIdsForHunter(this));
                    }
                    Bitmap bitmapHunt = hunt();
                    this.result = bitmapHunt;
                    if (bitmapHunt == null) {
                        this.dispatcher.dispatchFailed(this);
                    } else {
                        this.dispatcher.dispatchComplete(this);
                    }
                } catch (Exception e2) {
                    this.exception = e2;
                    this.dispatcher.dispatchFailed(this);
                } catch (OutOfMemoryError e4) {
                    StringWriter stringWriter = new StringWriter();
                    this.stats.createSnapshot().dump(new PrintWriter(stringWriter));
                    this.exception = new RuntimeException(stringWriter.toString(), e4);
                    this.dispatcher.dispatchFailed(this);
                }
            } catch (NetworkRequestHandler.ResponseException e6) {
                if (!NetworkPolicy.isOfflineOnly(e6.networkPolicy) || e6.code != 504) {
                    this.exception = e6;
                }
                this.dispatcher.dispatchFailed(this);
            } catch (IOException e7) {
                this.exception = e7;
                this.dispatcher.dispatchRetry(this);
            }
        } finally {
            Thread.currentThread().setName(Utils.THREAD_IDLE_NAME);
        }
    }

    public boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        int i = this.retryCount;
        if (!(i > 0)) {
            return false;
        }
        this.retryCount = i - 1;
        return this.requestHandler.shouldRetry(z, networkInfo);
    }

    public boolean supportsReplay() {
        return this.requestHandler.supportsReplay();
    }

    public BitmapHunter(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action, RequestHandler requestHandler) {
        this.picasso = picasso;
        this.dispatcher = dispatcher;
        this.cache = cache;
        this.stats = stats;
        this.action = action;
        this.key = action.getKey();
        this.data = action.getRequest();
        this.priority = action.getPriority();
        this.memoryPolicy = action.getMemoryPolicy();
        this.networkPolicy = action.getNetworkPolicy();
        this.requestHandler = requestHandler;
        this.retryCount = requestHandler.getRetryCount();
    }

    public static Bitmap applyCustomTransformations(List<Transformation> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            final Transformation transformation = list.get(i);
            try {
                Bitmap bitmapTransform = transformation.transform(bitmap);
                if (bitmapTransform == null) {
                    final StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(transformation.key());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<Transformation> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().key());
                        sb.append('\n');
                    }
                    Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.4
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                }
                if (bitmapTransform == bitmap && bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.5
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                }
                if (bitmapTransform != bitmap && !bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.6
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
                i++;
                bitmap = bitmapTransform;
            } catch (RuntimeException e2) {
                Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.3
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException("Transformation " + transformation.key() + " crashed with exception.", e2);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    public static Bitmap decodeStream(Source source, Request request) throws IOException {
        BufferedSource bufferedSourceBuffer = Okio.buffer(source);
        boolean zIsWebPFile = Utils.isWebPFile(bufferedSourceBuffer);
        boolean z = request.purgeable;
        BitmapFactory.Options optionsCreateBitmapOptions = RequestHandler.createBitmapOptions(request);
        boolean zRequiresInSampleSize = RequestHandler.requiresInSampleSize(optionsCreateBitmapOptions);
        if (!zIsWebPFile) {
            InputStream inputStream = bufferedSourceBuffer.inputStream();
            if (zRequiresInSampleSize) {
                MarkableInputStream markableInputStream = new MarkableInputStream(inputStream);
                markableInputStream.allowMarksToExpire(false);
                long jSavePosition = markableInputStream.savePosition(1024);
                BitmapFactory.decodeStream(markableInputStream, null, optionsCreateBitmapOptions);
                RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, optionsCreateBitmapOptions, request);
                markableInputStream.reset(jSavePosition);
                markableInputStream.allowMarksToExpire(true);
                inputStream = markableInputStream;
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, optionsCreateBitmapOptions);
            if (bitmapDecodeStream != null) {
                return bitmapDecodeStream;
            }
            throw new IOException("Failed to decode stream.");
        }
        byte[] byteArray = bufferedSourceBuffer.readByteArray();
        if (zRequiresInSampleSize) {
            BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, optionsCreateBitmapOptions);
            RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, optionsCreateBitmapOptions, request);
        }
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, optionsCreateBitmapOptions);
    }

    public static BitmapHunter forRequest(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action) {
        Request request = action.getRequest();
        List requestHandlers = picasso.getRequestHandlers();
        int size = requestHandlers.size();
        for (int i = 0; i < size; i++) {
            RequestHandler requestHandler = (RequestHandler) requestHandlers.get(i);
            if (requestHandler.canHandleRequest(request)) {
                return new BitmapHunter(picasso, dispatcher, cache, stats, action, requestHandler);
            }
        }
        return new BitmapHunter(picasso, dispatcher, cache, stats, action, ERRORING_HANDLER);
    }

    public static void updateThreadName(Request request) {
        String name = request.getName();
        StringBuilder sb = NAME_BUILDER.get();
        sb.ensureCapacity(name.length() + 8);
        sb.replace(8, sb.length(), name);
        Thread.currentThread().setName(sb.toString());
    }
}
