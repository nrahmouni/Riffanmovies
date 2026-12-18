package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import io.bidmachine.core.Logger;
import io.bidmachine.utils.SharedPreferenceUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class AdvertisingDataManager {

    @NonNull
    private static final String GENERATED_ADVERTISING_ID = UUID.randomUUID().toString();

    @NonNull
    private static final List<b> PERSONAL_DATA_RETRIEVER_LIST;

    @NonNull
    private static final String SHARED_PREFERENCES_NAME = "ad_core_preferences";

    @NonNull
    private static final String UUID_ID = "uuid";

    @NonNull
    private static final String ZERO_ADVERTISING_ID = "00000000-0000-0000-0000-000000000000";

    @Nullable
    private static AdvertisingData advertisingData;

    @Nullable
    private static String storedAdvertisingId;

    @Nullable
    private static b successfulAdvertisingDataRetriever;

    public static class AdvertisingData {

        @Nullable
        private final String id;
        private final boolean limitAdTrackingEnabled;

        @Nullable
        public String getId() {
            return this.id;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.limitAdTrackingEnabled;
        }

        public AdvertisingData(@Nullable String str, boolean z) {
            this.id = str;
            this.limitAdTrackingEnabled = z;
        }
    }

    public static abstract class b {

        @NonNull
        private final AtomicBoolean isRetrieverAvailable = new AtomicBoolean(true);

        @Nullable
        public abstract AdvertisingData createAdvertisingData(@NonNull Context context) throws Throwable;

        private boolean isRetrieverAvailable() {
            return this.isRetrieverAvailable.get();
        }

        public void setIsRetrieverAvailable(boolean z) {
            this.isRetrieverAvailable.set(z);
        }

        @Nullable
        public AdvertisingData retrieve(@NonNull Context context) {
            if (!isRetrieverAvailable()) {
                return null;
            }
            try {
                return createAdvertisingData(context);
            } catch (NoClassDefFoundError e2) {
                setIsRetrieverAvailable(false);
                Logger.w(e2);
                return null;
            } catch (Throwable th) {
                Logger.w(th);
                return null;
            }
        }
    }

    public static class c extends b {
        private c() {
        }

        @Override // io.bidmachine.AdvertisingDataManager.b
        @Nullable
        public AdvertisingData createAdvertisingData(@NonNull Context context) throws Throwable {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                if (advertisingIdInfo != null) {
                    return new AdvertisingData(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
                }
                return null;
            } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException unused) {
                setIsRetrieverAvailable(false);
                return null;
            }
        }
    }

    public static class d extends b {
        private d() {
        }

        @Override // io.bidmachine.AdvertisingDataManager.b
        @Nullable
        public AdvertisingData createAdvertisingData(@NonNull Context context) throws Throwable {
            com.huawei.hms.ads.identifier.AdvertisingIdClient.Info advertisingIdInfo = com.huawei.hms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(context);
            if (advertisingIdInfo != null) {
                return new AdvertisingData(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
            }
            return null;
        }
    }

    @NonNull
    public static String getAdvertisingId(@NonNull Context context, boolean z) {
        if (z) {
            return ZERO_ADVERTISING_ID;
        }
        AdvertisingData advertisingData2 = advertisingData;
        String id = advertisingData2 != null ? advertisingData2.getId() : null;
        return (TextUtils.isEmpty(id) || ZERO_ADVERTISING_ID.equals(id)) ? obtainStoredAdvertisingId(context) : id;
    }

    public static boolean isLimitAdTrackingEnabled() {
        AdvertisingData advertisingData2 = advertisingData;
        return advertisingData2 != null && advertisingData2.isLimitAdTrackingEnabled();
    }

    @NonNull
    private static String obtainStoredAdvertisingId(@NonNull Context context) {
        if (!TextUtils.isEmpty(storedAdvertisingId)) {
            return storedAdvertisingId;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0);
        String strOptString = SharedPreferenceUtils.optString(sharedPreferences, UUID_ID, null);
        storedAdvertisingId = strOptString;
        if (!TextUtils.isEmpty(strOptString)) {
            return storedAdvertisingId;
        }
        storedAdvertisingId = GENERATED_ADVERTISING_ID;
        sharedPreferences.edit().putString(UUID_ID, storedAdvertisingId).apply();
        return storedAdvertisingId;
    }

    @WorkerThread
    public static void updateInfo(@NonNull Context context) {
        b bVar = successfulAdvertisingDataRetriever;
        if (bVar != null) {
            AdvertisingData advertisingDataRetrieve = bVar.retrieve(context);
            if (advertisingDataRetrieve != null) {
                advertisingData = advertisingDataRetrieve;
                return;
            }
            return;
        }
        for (b bVar2 : PERSONAL_DATA_RETRIEVER_LIST) {
            AdvertisingData advertisingDataRetrieve2 = bVar2.retrieve(context);
            if (advertisingDataRetrieve2 != null) {
                successfulAdvertisingDataRetriever = bVar2;
                advertisingData = advertisingDataRetrieve2;
                return;
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        PERSONAL_DATA_RETRIEVER_LIST = arrayList;
        arrayList.add(new c());
        arrayList.add(new d());
    }
}
