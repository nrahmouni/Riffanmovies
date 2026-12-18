package com.unity3d.services.core.api;

import android.content.pm.PackageManager;
import android.hardware.Sensor;
import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import com.squareup.picasso.Utils;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.DeviceError;
import com.unity3d.services.core.device.VolumeChangeMonitor;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DeviceInfo {
    private static final VolumeChangeMonitor volumeChangeMonitor = (VolumeChangeMonitor) Utilities.getService(VolumeChangeMonitor.class);

    public enum StorageType {
        EXTERNAL,
        INTERNAL
    }

    @WebViewExposed
    public static void getAdvertisingTrackingId(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getAdvertisingTrackingId()});
    }

    @WebViewExposed
    public static void getApiLevel(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getApiLevel())});
    }

    @WebViewExposed
    public static void getApkDigest(WebViewCallback webViewCallback) {
        try {
            webViewCallback.invoke(new Object[]{Device.getApkDigest()});
        } catch (Exception e2) {
            webViewCallback.error(DeviceError.COULDNT_GET_DIGEST, new Object[]{e2.toString()});
        }
    }

    @WebViewExposed
    public static void getBatteryLevel(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Float.valueOf(Device.getBatteryLevel())});
    }

    @WebViewExposed
    public static void getBatteryStatus(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getBatteryStatus())});
    }

    @WebViewExposed
    public static void getBoard(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getBoard()});
    }

    @WebViewExposed
    public static void getBootloader(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getBootloader()});
    }

    @WebViewExposed
    public static void getBrand(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getBrand()});
    }

    @WebViewExposed
    public static void getBuildId(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getBuildId()});
    }

    @WebViewExposed
    public static void getBuildVersionIncremental(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getBuildVersionIncremental()});
    }

    @WebViewExposed
    public static void getCPUCount(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Long.valueOf(Device.getCPUCount())});
    }

    @WebViewExposed
    public static void getConnectionType(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getConnectionType()});
    }

    @WebViewExposed
    public static void getDevice(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getDevice()});
    }

    @WebViewExposed
    public static void getDisplayMetricDensity(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Float.valueOf(Device.getDisplayMetricDensity())});
    }

    @WebViewExposed
    public static void getElapsedRealtime(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Long.valueOf(Device.getElapsedRealtime())});
    }

    @WebViewExposed
    public static void getExtensionVersion(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getExtensionVersion())});
    }

    @WebViewExposed
    public static void getFingerprint(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getFingerprint()});
    }

    @WebViewExposed
    public static void getFreeMemory(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Long.valueOf(Device.getFreeMemory())});
    }

    @WebViewExposed
    public static void getHardware(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getHardware()});
    }

    @WebViewExposed
    public static void getHeadset(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.isWiredHeadsetOn())});
    }

    @WebViewExposed
    public static void getHost(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getHost()});
    }

    @WebViewExposed
    public static void getLimitAdTrackingFlag(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.isLimitAdTrackingEnabled())});
    }

    @WebViewExposed
    public static void getLimitOpenAdTrackingFlag(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.isLimitOpenAdTrackingEnabled())});
    }

    @WebViewExposed
    public static void getManufacturer(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getManufacturer()});
    }

    @WebViewExposed
    public static void getModel(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getModel()});
    }

    @WebViewExposed
    public static void getNetworkCountryISO(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getNetworkCountryISO()});
    }

    @WebViewExposed
    public static void getNetworkMetered(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.getNetworkMetered())});
    }

    @WebViewExposed
    public static void getNetworkOperator(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getNetworkOperator()});
    }

    @WebViewExposed
    public static void getNetworkOperatorName(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getNetworkOperatorName()});
    }

    @WebViewExposed
    public static void getNetworkType(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getNetworkType())});
    }

    @WebViewExposed
    public static void getOpenAdvertisingTrackingId(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getOpenAdvertisingTrackingId()});
    }

    @WebViewExposed
    public static void getOsVersion(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getOsVersion()});
    }

    @WebViewExposed
    public static void getProduct(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getProduct()});
    }

    @WebViewExposed
    public static void getScreenDensity(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getScreenDensity())});
    }

    @WebViewExposed
    public static void getScreenHeight(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getScreenHeight())});
    }

    @WebViewExposed
    public static void getScreenLayout(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getScreenLayout())});
    }

    @WebViewExposed
    public static void getScreenWidth(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(Device.getScreenWidth())});
    }

    @WebViewExposed
    public static void getSystemLanguage(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Locale.getDefault().toString()});
    }

    @WebViewExposed
    public static void getSystemProperty(String str, String str2, WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getSystemProperty(str, str2)});
    }

    @WebViewExposed
    public static void getTimeZone(Boolean bool, WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{TimeZone.getDefault().getDisplayName(bool.booleanValue(), 0, Locale.US)});
    }

    @WebViewExposed
    public static void getTimeZoneOffset(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Integer.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / Utils.THREAD_LEAK_CLEANING_MS)});
    }

    @WebViewExposed
    public static void getTotalMemory(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Long.valueOf(Device.getTotalMemory())});
    }

    @WebViewExposed
    public static void getUniqueEventId(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Device.getUniqueEventId()});
    }

    @WebViewExposed
    public static void getUptime(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Long.valueOf(Device.getUptime())});
    }

    @WebViewExposed
    public static void hasAV1HWDecoder(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.hasAV1Decoder())});
    }

    @WebViewExposed
    public static void hasX264HWDecoder(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.hasX264Decoder())});
    }

    @WebViewExposed
    public static void hasX265HWDecoder(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.hasX265Decoder())});
    }

    @WebViewExposed
    public static void isRooted(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.isRooted())});
    }

    @WebViewExposed
    public static void isUSBConnected(WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[]{Boolean.valueOf(Device.isUSBConnected())});
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.api.DeviceInfo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$core$api$DeviceInfo$StorageType;

        static {
            int[] iArr = new int[StorageType.values().length];
            $SwitchMap$com$unity3d$services$core$api$DeviceInfo$StorageType = iArr;
            try {
                iArr[StorageType.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$unity3d$services$core$api$DeviceInfo$StorageType[StorageType.EXTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static File getFileForStorageType(StorageType storageType) {
        int i = AnonymousClass1.$SwitchMap$com$unity3d$services$core$api$DeviceInfo$StorageType[storageType.ordinal()];
        if (i == 1) {
            return ClientProperties.getApplicationContext().getCacheDir();
        }
        if (i == 2) {
            return ClientProperties.getApplicationContext().getExternalCacheDir();
        }
        DeviceLog.error("Unhandled storagetype: " + storageType);
        return null;
    }

    @WebViewExposed
    public static void getProcessInfo(WebViewCallback webViewCallback) {
        JSONObject jSONObject = new JSONObject();
        Map processInfo = Device.getProcessInfo();
        if (processInfo != null) {
            try {
                if (processInfo.containsKey("stat")) {
                    jSONObject.put("stat", processInfo.get("stat"));
                }
                if (processInfo.containsKey("uptime")) {
                    jSONObject.put("uptime", processInfo.get("uptime"));
                }
            } catch (Exception e2) {
                DeviceLog.exception("Error while constructing process info", e2);
            }
        }
        webViewCallback.invoke(new Object[]{jSONObject});
    }

    @WebViewExposed
    public static void getSensorList(WebViewCallback webViewCallback) {
        JSONArray jSONArray = new JSONArray();
        List<Sensor> sensorList = Device.getSensorList();
        if (sensorList != null) {
            for (Sensor sensor : sensorList) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(VideoStayTimeEntry.NAME, sensor.getName());
                    jSONObject.put(VastAttributes.TYPE, sensor.getType());
                    jSONObject.put(VastAttributes.VENDOR, sensor.getVendor());
                    jSONObject.put("maximumRange", sensor.getMaximumRange());
                    jSONObject.put("power", sensor.getPower());
                    jSONObject.put(VastAttributes.VERSION, sensor.getVersion());
                    jSONObject.put("resolution", sensor.getResolution());
                    jSONObject.put("minDelay", sensor.getMinDelay());
                    jSONArray.put(jSONObject);
                } catch (JSONException e2) {
                    webViewCallback.error(DeviceError.JSON_ERROR, new Object[]{e2.getMessage()});
                    return;
                }
            }
        }
        webViewCallback.invoke(new Object[]{jSONArray});
    }

    @WebViewExposed
    public static void getSupportedAbis(WebViewCallback webViewCallback) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = Device.getSupportedAbis().iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        webViewCallback.invoke(new Object[]{jSONArray});
    }

    @WebViewExposed
    public static void registerVolumeChangeListener(Integer num, WebViewCallback webViewCallback) {
        volumeChangeMonitor.registerVolumeChangeListener(num.intValue());
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void unregisterVolumeChangeListener(Integer num, WebViewCallback webViewCallback) {
        volumeChangeMonitor.unregisterVolumeChangeListener(num.intValue());
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void getCertificateFingerprint(WebViewCallback webViewCallback) {
        String certificateFingerprint = Device.getCertificateFingerprint();
        if (certificateFingerprint != null) {
            webViewCallback.invoke(new Object[]{certificateFingerprint});
        } else {
            webViewCallback.error(DeviceError.COULDNT_GET_FINGERPRINT, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getDeviceMaxVolume(Integer num, WebViewCallback webViewCallback) {
        int streamMaxVolume = Device.getStreamMaxVolume(num.intValue());
        if (streamMaxVolume > -1) {
            webViewCallback.invoke(new Object[]{Integer.valueOf(streamMaxVolume)});
            return;
        }
        if (streamMaxVolume != -2) {
            if (streamMaxVolume != -1) {
                DeviceLog.error("Unhandled deviceMaxVolume error: " + streamMaxVolume);
                return;
            }
            webViewCallback.error(DeviceError.APPLICATION_CONTEXT_NULL, new Object[]{Integer.valueOf(streamMaxVolume)});
            return;
        }
        webViewCallback.error(DeviceError.AUDIOMANAGER_NULL, new Object[]{Integer.valueOf(streamMaxVolume)});
    }

    @WebViewExposed
    public static void getDeviceVolume(Integer num, WebViewCallback webViewCallback) {
        int streamVolume = Device.getStreamVolume(num.intValue());
        if (streamVolume > -1) {
            webViewCallback.invoke(new Object[]{Integer.valueOf(streamVolume)});
            return;
        }
        if (streamVolume != -2) {
            if (streamVolume != -1) {
                DeviceLog.error("Unhandled deviceVolume error: " + streamVolume);
                return;
            }
            webViewCallback.error(DeviceError.APPLICATION_CONTEXT_NULL, new Object[]{Integer.valueOf(streamVolume)});
            return;
        }
        webViewCallback.error(DeviceError.AUDIOMANAGER_NULL, new Object[]{Integer.valueOf(streamVolume)});
    }

    @WebViewExposed
    public static void getFreeSpace(String str, WebViewCallback webViewCallback) {
        StorageType storageTypeFromString = getStorageTypeFromString(str);
        if (storageTypeFromString == null) {
            webViewCallback.error(DeviceError.INVALID_STORAGETYPE, new Object[]{str});
            return;
        }
        long freeSpace = Device.getFreeSpace(getFileForStorageType(storageTypeFromString));
        if (freeSpace > -1) {
            webViewCallback.invoke(new Object[]{Long.valueOf(freeSpace)});
        } else {
            webViewCallback.error(DeviceError.COULDNT_GET_STORAGE_LOCATION, new Object[]{Long.valueOf(freeSpace)});
        }
    }

    @WebViewExposed
    public static void getGLVersion(WebViewCallback webViewCallback) {
        String gLVersion = Device.getGLVersion();
        if (gLVersion != null) {
            webViewCallback.invoke(new Object[]{gLVersion});
        } else {
            webViewCallback.error(DeviceError.COULDNT_GET_GL_VERSION, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getPackageInfo(WebViewCallback webViewCallback) {
        if (ClientProperties.getApplicationContext() != null) {
            String appName = ClientProperties.getAppName();
            try {
                webViewCallback.invoke(new Object[]{Device.getPackageInfo(ClientProperties.getApplicationContext().getPackageManager())});
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                webViewCallback.error(DeviceError.APPLICATION_INFO_NOT_AVAILABLE, new Object[]{appName});
                return;
            } catch (JSONException e2) {
                webViewCallback.error(DeviceError.JSON_ERROR, new Object[]{e2.getMessage()});
                return;
            }
        }
        webViewCallback.error(DeviceError.APPLICATION_CONTEXT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getRingerMode(WebViewCallback webViewCallback) {
        int ringerMode = Device.getRingerMode();
        if (ringerMode > -1) {
            webViewCallback.invoke(new Object[]{Integer.valueOf(ringerMode)});
            return;
        }
        if (ringerMode != -2) {
            if (ringerMode != -1) {
                DeviceLog.error("Unhandled ringerMode error: " + ringerMode);
                return;
            }
            webViewCallback.error(DeviceError.APPLICATION_CONTEXT_NULL, new Object[]{Integer.valueOf(ringerMode)});
            return;
        }
        webViewCallback.error(DeviceError.AUDIOMANAGER_NULL, new Object[]{Integer.valueOf(ringerMode)});
    }

    @WebViewExposed
    public static void getScreenBrightness(WebViewCallback webViewCallback) {
        int screenBrightness = Device.getScreenBrightness();
        if (screenBrightness > -1) {
            webViewCallback.invoke(new Object[]{Integer.valueOf(screenBrightness)});
            return;
        }
        if (screenBrightness != -1) {
            DeviceLog.error("Unhandled screenBrightness error: " + screenBrightness);
            return;
        }
        webViewCallback.error(DeviceError.APPLICATION_CONTEXT_NULL, new Object[]{Integer.valueOf(screenBrightness)});
    }

    private static StorageType getStorageTypeFromString(String str) {
        try {
            return StorageType.valueOf(str);
        } catch (IllegalArgumentException e2) {
            DeviceLog.exception("Illegal argument: " + str, e2);
            return null;
        }
    }

    @WebViewExposed
    public static void getTotalSpace(String str, WebViewCallback webViewCallback) {
        StorageType storageTypeFromString = getStorageTypeFromString(str);
        if (storageTypeFromString == null) {
            webViewCallback.error(DeviceError.INVALID_STORAGETYPE, new Object[]{str});
            return;
        }
        long totalSpace = Device.getTotalSpace(getFileForStorageType(storageTypeFromString));
        if (totalSpace > -1) {
            webViewCallback.invoke(new Object[]{Long.valueOf(totalSpace)});
        } else {
            webViewCallback.error(DeviceError.COULDNT_GET_STORAGE_LOCATION, new Object[]{Long.valueOf(totalSpace)});
        }
    }

    @WebViewExposed
    public static void isAdbEnabled(WebViewCallback webViewCallback) {
        Boolean boolIsAdbEnabled = Device.isAdbEnabled();
        if (boolIsAdbEnabled != null) {
            webViewCallback.invoke(new Object[]{boolIsAdbEnabled});
        } else {
            webViewCallback.error(DeviceError.COULDNT_GET_ADB_STATUS, new Object[0]);
        }
    }
}
