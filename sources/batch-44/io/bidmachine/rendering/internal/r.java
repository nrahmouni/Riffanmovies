package io.bidmachine.rendering.internal;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Executable;
import io.bidmachine.util.Utils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r {

    public static final class a extends BroadcastReceiver {
        public final /* synthetic */ Executable a;

        public a(Executable executable) {
            this.a = executable;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            wh.p.g(context, "context");
            wh.p.g(intent, "intent");
            context.unregisterReceiver(this);
            UiUtils.onUiThreadWithArgSafely(Boolean.TRUE, this.a);
        }
    }

    public final void a(Context context, Uri uri, Executable executable) {
        long jA;
        wh.p.g(context, "context");
        wh.p.g(uri, "uri");
        Context applicationContext = context.getApplicationContext();
        try {
            wh.p.f(applicationContext, "applicationContext");
            jA = a(applicationContext, uri);
        } catch (Exception e) {
            o.b(e);
            jA = -1;
        }
        if (jA == -1) {
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
            return;
        }
        a aVar = new a(executable);
        wh.p.f(applicationContext, "applicationContext");
        Utils.registerBroadcastReceiver(aVar, applicationContext, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
    }

    private final long a(Context context, Uri uri) {
        DownloadManager downloadManager = Utils.getDownloadManager(context);
        if (downloadManager != null) {
            return downloadManager.enqueue(new DownloadManager.Request(uri).setNotificationVisibility(1));
        }
        return -1L;
    }
}
