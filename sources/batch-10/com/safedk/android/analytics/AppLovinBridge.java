package com.safedk.android.analytics;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AppLovinBridge {
    private static Context L = null;
    public static final String a = "SafeDK";
    public static final String b = "v1/events";
    public static final String c = "v1/image_uploaded";
    public static final String d = "v1/resolved";
    public static final String f = "package";
    public static final String g = "android";
    public static final String h = "body";
    private static final String j = "AppLovinBridge";
    private static final String k = "max_ad_events";
    private static final String l = "safedk_init";
    private static final String m = "user_info";
    private static final String n = "send_http_request";
    private static final String o = "receive_http_response";
    private static final String p = "safedk_ad_info";
    private static final String q = "max_revenue_events";
    private static final String r = "url";
    private static final String s = "backup_url";
    private static final String t = "post_body";
    private static final String u = "report";
    private static final String v = "metadata";
    private static final String w = "events";
    private static final String x = "public";
    private static final String y = "private";
    private static final String z = "ad_review_creative_id";
    private static String A = "https://edge.safedk.com/v1/events";
    private static String B = "https://edge.safedk.com/v1/events";
    private static String C = "https://edge.safedk.com/v1/image_uploaded";
    private static String D = "https://edge.safedk.com/v1/image_uploaded";
    private static String E = "https://edge.safedk.com/v1/resolved";
    private static String F = "https://edge.safedk.com/v1/resolved";
    public static final String e = "platform";
    private static final String[] G = {e};
    private static final String[] H = {"sdk_uuid", "impression_id", "ad_format_type", "timestamp"};
    private static final String[] I = {"fingerprint"};
    private static final String[] J = {"resolved_url"};
    private static HashMap<String, ArrayList<b>> K = new HashMap<>();
    static AppLovinCommunicatorSubscriber i = new AppLovinCommunicatorSubscriber() { // from class: com.safedk.android.analytics.AppLovinBridge.1
        public void onMessageReceived(AppLovinCommunicatorMessage message) {
            Logger.d(AppLovinBridge.j, "Response received " + message.getMessageData() + ", topic=" + message.getTopic() + ", url=" + message.getMessageData().getString(AppLovinBridge.r));
            Bundle messageData = message.getMessageData();
            String string = message.getMessageData().getString(AppLovinBridge.r);
            if (string.endsWith(AppLovinBridge.b)) {
                AppLovinBridge.b(AppLovinBridge.b, messageData.getBundle(AppLovinBridge.h));
            } else if (string.endsWith(AppLovinBridge.c)) {
                AppLovinBridge.b(AppLovinBridge.c, messageData.getBundle(AppLovinBridge.h));
            } else if (string.endsWith(AppLovinBridge.d)) {
                AppLovinBridge.b(AppLovinBridge.d, messageData.getBundle(AppLovinBridge.h));
            }
        }

        public String getCommunicatorId() {
            return AppLovinBridge.a;
        }
    };

    public static void init(Context context) {
        L = context;
        registerToReceiveResponse(i);
    }

    public static void receiveEdgeUrls(String url, String backupUrl) {
        Logger.d(j, "receive edge urls, url=" + url + ", backupUrl=" + backupUrl);
        if (!TextUtils.isEmpty(url)) {
            A = url + "/" + b;
            Logger.d(j, "receive edge urls, edgeBrandSafetyReportUrl updated to " + A);
            C = url + "/" + c;
            Logger.d(j, "receive edge urls, ImageUploadedUrl updated to " + C);
            E = url + "/" + d;
            Logger.d(j, "receive edge urls, resolvedUrl updated to " + E);
        }
        if (!TextUtils.isEmpty(backupUrl)) {
            B = backupUrl + "/" + b;
            Logger.d(j, "Backup edgeBackupBrandSafetyReportUrl updated to " + B);
            D = backupUrl + "/" + c;
            Logger.d(j, "Backup ImageUploadedUrl updated to " + D);
            F = backupUrl + "/" + d;
            Logger.d(j, "Backup resolvedUrl updated to " + F);
        }
    }

    static void a(ArrayList<Bundle> arrayList, AppLovinCommunicatorPublisher appLovinCommunicatorPublisher) {
        k.b(j, "report stats events start " + arrayList.size() + " events. edgeUrl=" + A + ", events : " + arrayList.toString());
        Bundle bundle = new Bundle();
        bundle.putString(r, A);
        bundle.putString(s, B);
        Bundle bundle2 = new Bundle();
        Bundle bundleC = SafeDK.getInstance().w().c();
        synchronized (arrayList) {
            Iterator<Bundle> it = arrayList.iterator();
            while (it.hasNext()) {
                Bundle next = it.next();
                if ("impression".equals(next.getString("event_type")) && (a(next, H, "stats event") || !a(next))) {
                    Logger.d(j, "report stats events not completed. removing event with missing fields.");
                    it.remove();
                }
            }
        }
        if (arrayList.isEmpty() || a(bundleC, G, v)) {
            Logger.d(j, "report stats events not completed. there are missing fields.");
            return;
        }
        bundle2.putBundle(v, bundleC);
        bundle2.putParcelableArrayList(w, arrayList);
        Bundle bundle3 = new Bundle();
        bundle3.putBundle(u, bundle2);
        bundle.putBundle(t, bundle3);
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(bundle, n, appLovinCommunicatorPublisher);
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(L);
        Logger.d(j, "publishing message with " + arrayList.size() + " events");
        appLovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
    }

    public static void reportImageUploadEvent(Bundle data, AppLovinCommunicatorPublisher callback) {
        Logger.d(j, "report image upload event start. Data=" + data.toString());
        Bundle bundle = new Bundle();
        bundle.putString(r, C);
        bundle.putString(s, D);
        Bundle bundleC = SafeDK.getInstance().w().c();
        data.putBundle(v, bundleC);
        bundle.putBundle(t, data);
        if (a(data, I, "image uploaded") || a(bundleC, G, v)) {
            Logger.d(j, "report image upload event not completed. there are missing fields.");
            return;
        }
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(bundle, n, callback);
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(L);
        Logger.d(j, "publishing message. body=" + data.toString());
        appLovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
    }

    public static void reportClickUrlResolvedEvent(Bundle data, AppLovinCommunicatorPublisher callback) {
        Logger.d(j, "report click url resolved event start");
        Bundle bundle = new Bundle();
        bundle.putString(r, E);
        bundle.putString(s, F);
        Bundle bundleC = SafeDK.getInstance().w().c();
        data.putBundle(v, bundleC);
        bundle.putBundle(t, data);
        if (a(data, J, "resolved") || a(bundleC, G, v)) {
            Logger.d(j, "report image upload event not completed. there are missing fields.");
            return;
        }
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(bundle, n, callback);
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(L);
        Logger.d(j, "publishing message. body=" + data.toString());
        appLovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
    }

    public static void reportMaxCreativeId(Bundle appLovinMaxBundle, String creativeId, AppLovinCommunicatorPublisher callback) {
        Logger.d(j, "report max creative ID start, creative ID=" + creativeId + ", appLovin max bundle=" + appLovinMaxBundle.toString());
        Bundle bundle = new Bundle();
        bundle.putString(z, creativeId);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(x, bundle);
        bundle2.putBundle(y, appLovinMaxBundle);
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(bundle2, p, callback);
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(L);
        Logger.d(j, "report max creative ID, publishing message. body=" + bundle2.toString());
        appLovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
    }

    private static boolean a(Bundle bundle) {
        return SdksMapping.getSdkPackageByPackageUUID(bundle.getString("sdk_uuid")) != null;
    }

    private static boolean a(Bundle bundle, String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            if (!bundle.containsKey(str2)) {
                hashSet.add(str2);
            }
        }
        if (hashSet.isEmpty()) {
            return false;
        }
        Logger.d(j, "missing fields in " + str + " data: " + hashSet);
        return true;
    }

    public static void registerToReceiveMaxEvents(AppLovinCommunicatorSubscriber subscriber) {
        a(subscriber, k);
    }

    public static void registerToReceiveResponse(AppLovinCommunicatorSubscriber subscriber) {
        a(subscriber, o);
    }

    public static void registerToReceiveSafeDKSettings(AppLovinCommunicatorSubscriber subscriber) {
        a(subscriber, l);
    }

    public static void registerToReceiveMaxRevenueEvents(AppLovinCommunicatorSubscriber subscriber) {
        a(subscriber, q);
    }

    public static void registerToReceiveUserInfo(AppLovinCommunicatorSubscriber subscriber) {
        a(subscriber, m);
    }

    private static void a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        AppLovinCommunicator.getInstance(L).subscribe(appLovinCommunicatorSubscriber, Arrays.asList(str));
    }

    public static void registerListener(String requestName, b listener) {
        try {
            Logger.d(j, "register listener started, request name=" + requestName);
            if (!K.containsKey(requestName)) {
                Logger.d(j, "register listener, listener list created for request name=" + requestName);
                K.put(requestName, new ArrayList<>());
            }
            ArrayList<b> arrayList = K.get(requestName);
            Logger.d(j, "register listener, listener added for request name=" + requestName + "," + listener);
            arrayList.add(listener);
        } catch (Throwable th) {
            Logger.e(j, "register listener failed. request name:" + requestName + ", listener: " + listener, th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, Bundle bundle) {
        try {
            Logger.d(j, "notify listeners started, request name=" + str + ", data=" + bundle.toString());
            ArrayList<b> arrayList = K.get(str);
            if (arrayList != null) {
                for (b bVar : arrayList) {
                    Logger.d(j, "Invoking handler for request name '" + str + "', Bundle : " + bundle.toString());
                    bVar.a(str, bundle);
                }
            }
        } catch (Throwable th) {
            Logger.e(j, "Failed to read response", th);
        }
    }
}
