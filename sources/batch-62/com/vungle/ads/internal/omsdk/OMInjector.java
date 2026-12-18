package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.iab.omid.library.vungle.Omid;
import com.vungle.ads.R;
import com.vungle.ads.internal.util.Logger;
import fi.c;
import ih.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import th.b;
import th.k;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: OMInjector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class OMInjector {
    public static final Companion Companion = new Companion(null);
    private static final String OM_SDK_JS = "omsdk.js";
    private static final String OM_SESSION_JS = "omsdk-session.js";
    private AtomicReference<String> cachedOMSDKJS;
    private AtomicReference<String> cachedOMSessionJS;
    private final Context context;
    private final Handler uiHandler;

    /* JADX INFO: compiled from: OMInjector.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    private final String loadJsFromRaw(@RawRes int i2) {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(i2);
            p.f(inputStreamOpenRawResource, "context.resources.openRawResource(resId)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, c.b);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String strE = k.e(bufferedReader);
                b.a(bufferedReader, null);
                obj = Result.constructor-impl(strE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th3));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    public OMInjector(Context context) {
        p.g(context, "context");
        this.context = context;
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.cachedOMSDKJS = new AtomicReference<>(null);
        this.cachedOMSessionJS = new AtomicReference<>(null);
    }

    private final String getOMSessionJS() {
        String str = this.cachedOMSessionJS.get();
        if (str != null) {
            return str;
        }
        String strLoadJsFromRaw = loadJsFromRaw(R.raw.omid_session_client_v1_5_3);
        this.cachedOMSessionJS.set(strLoadJsFromRaw);
        return strLoadJsFromRaw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-2, reason: not valid java name */
    public static final void m14init$lambda2(OMInjector oMInjector) {
        Object obj;
        p.g(oMInjector, "this$0");
        try {
            Result.a aVar = Result.Companion;
            if (!Omid.isActive()) {
                Omid.activate(oMInjector.context);
            }
            obj = Result.constructor-impl(s.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            Logger.Companion.e("OMSDK", "error: " + th2.getLocalizedMessage());
        }
    }

    private final File writeToFile(String str, File file) throws IOException {
        if (str == null) {
            throw new IOException("omsdk js must not be null");
        }
        FileWriter fileWriter = new FileWriter(file);
        try {
            fileWriter.write(str);
            fileWriter.flush();
            b.a(fileWriter, null);
            return file;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(fileWriter, th);
                throw th2;
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getOMSDKJS$vungle_ads_release() {
        String str = this.cachedOMSDKJS.get();
        if (str != null) {
            return str;
        }
        String strLoadJsFromRaw = loadJsFromRaw(R.raw.omsdk_v1_5_3);
        this.cachedOMSDKJS.set(strLoadJsFromRaw);
        return strLoadJsFromRaw;
    }

    public final void init() {
        this.uiHandler.post(new a(this));
    }

    @WorkerThread
    public final List<File> injectJsFiles$vungle_ads_release(File file) {
        p.g(file, "dir");
        File[] fileArr = new File[2];
        String oMSDKJS$vungle_ads_release = getOMSDKJS$vungle_ads_release();
        fileArr[0] = oMSDKJS$vungle_ads_release != null ? writeToFile(oMSDKJS$vungle_ads_release, new File(file, OM_SDK_JS)) : null;
        String oMSessionJS = getOMSessionJS();
        fileArr[1] = oMSessionJS != null ? writeToFile(oMSessionJS, new File(file, OM_SESSION_JS)) : null;
        return jh.s.l(fileArr);
    }
}
