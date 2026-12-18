package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import io.bidmachine.core.Logger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: InstallInfoProvider.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k4 {

    @NonNull
    private static final AtomicLong INSTALL_TIME_MS = new AtomicLong(0L);

    /* JADX INFO: compiled from: InstallInfoProvider.java */
    public static class b {

        @NonNull
        private final InstallReferrerClient client;

        /* JADX INFO: compiled from: InstallInfoProvider.java */
        public class a implements InstallReferrerStateListener {
            private a() {
            }

            public void onInstallReferrerServiceDisconnected() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onInstallReferrerSetupFinishedSync, reason: merged with bridge method [inline-methods] */
            public void lambda$onInstallReferrerSetupFinished$0(int i2) {
                if (i2 == 0) {
                    AtomicLong atomicLong = k4.INSTALL_TIME_MS;
                    b bVar = b.this;
                    atomicLong.set(bVar.getInstallTimeMs(bVar.client));
                }
                b.this.client.endConnection();
            }

            public void onInstallReferrerSetupFinished(int i2) {
                new Thread(new l4(this, i2)).start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getInstallTimeMs(@NonNull InstallReferrerClient installReferrerClient) {
            try {
                long installBeginTimestampSeconds = installReferrerClient.getInstallReferrer().getInstallBeginTimestampSeconds();
                if (installBeginTimestampSeconds != 0) {
                    return installBeginTimestampSeconds * 1000;
                }
            } catch (Exception e3) {
                Logger.w(e3);
            }
            return 0L;
        }

        public void retrieve() {
            try {
                this.client.startConnection(new a());
            } catch (Throwable th) {
                Logger.w(th);
            }
        }

        public b(@NonNull Context context) {
            this.client = InstallReferrerClient.newBuilder(context).build();
        }
    }

    public static long getInstallTimeMs() {
        return INSTALL_TIME_MS.get();
    }

    @WorkerThread
    public static void initialize(@NonNull Context context) {
        new Thread(new j4(context)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initialize$0(Context context) throws Throwable {
        new b(context).retrieve();
    }
}
