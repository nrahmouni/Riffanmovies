package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.PresenterAdOpenCallback;
import java.net.URISyntaxException;
import wh.p;

/* JADX INFO: compiled from: ExternalRouter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ExternalRouter {
    public static final ExternalRouter INSTANCE = new ExternalRouter();
    private static final String TAG = "ExternalRouter";

    private ExternalRouter() {
    }

    private final Intent getIntentFromUrl(String str, boolean z) {
        Intent uri = null;
        try {
            if (!(str == null || str.length() == 0)) {
                uri = Intent.parseUri(str, 0);
            }
            if (uri != null && z) {
                uri.setFlags(268435456);
            }
        } catch (URISyntaxException e2) {
            Logger.Companion.e(TAG, "url format is not correct " + e2.getLocalizedMessage());
        }
        return uri;
    }

    public static final boolean launch(String str, String str2, Context context, LogEntry logEntry, PresenterAdOpenCallback presenterAdOpenCallback) {
        p.g(context, "context");
        boolean z = true;
        if (str == null || str.length() == 0) {
            if (str2 == null || str2.length() == 0) {
                return false;
            }
        }
        boolean z2 = !(context instanceof Activity);
        try {
            ExternalRouter externalRouter = INSTANCE;
            return ActivityManager.Companion.startWhenForeground(context, externalRouter.getIntentFromUrl(str, z2), externalRouter.getIntentFromUrl(str2, z2), presenterAdOpenCallback);
        } catch (Exception e2) {
            if (str != null && str.length() != 0) {
                z = false;
            }
            if (z) {
                new LinkError(Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED, "Fail to open " + str2).setLogEntry$vungle_ads_release(logEntry).logErrorNoReturnValue$vungle_ads_release();
            } else {
                new LinkError(Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED, "Fail to open " + str).setLogEntry$vungle_ads_release(logEntry).logErrorNoReturnValue$vungle_ads_release();
            }
            Logger.Companion companion = Logger.Companion;
            companion.e(TAG, "Error while opening url" + e2.getLocalizedMessage());
            companion.d(TAG, "Cannot open url " + str2);
            return false;
        }
    }

    public static /* synthetic */ boolean launch$default(String str, String str2, Context context, LogEntry logEntry, PresenterAdOpenCallback presenterAdOpenCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            logEntry = null;
        }
        if ((i & 16) != 0) {
            presenterAdOpenCallback = null;
        }
        return launch(str, str2, context, logEntry, presenterAdOpenCallback);
    }
}
