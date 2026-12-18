package io.bidmachine.util;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import io.bidmachine.media3.exoplayer.upstream.CmcdConfiguration;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import wh.p;

/* JADX INFO: compiled from: DeviceUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DeviceUtils {
    public static final DeviceUtils INSTANCE = new DeviceUtils();
    private static final int MIN_TABLET_DP = 600;
    private static String hwv;
    private static Boolean isDeviceRooted;

    private DeviceUtils() {
    }

    private final String getKernelVersionThroughProcVersion() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th;
        try {
            randomAccessFile = new RandomAccessFile("/proc/version", "r");
            try {
                String line = randomAccessFile.readLine();
                UtilsKt.closeSafely(randomAccessFile);
                return line;
            } catch (Exception unused) {
                UtilsKt.closeSafely(randomAccessFile);
                return null;
            } catch (Throwable th2) {
                th = th2;
                UtilsKt.closeSafely(randomAccessFile);
                throw th;
            }
        } catch (Exception unused2) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            randomAccessFile = null;
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0053 */
    private final String getKernelVersionThroughUName() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        InputStreamReader inputStreamReader = null;
        try {
            processExec = Runtime.getRuntime().exec("uname -a");
            try {
                inputStreamReader = new InputStreamReader(processExec.getInputStream());
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String line = bufferedReader.readLine();
                        UtilsKt.closeSafely(bufferedReader);
                        UtilsKt.closeSafely(inputStreamReader);
                        processExec.destroy();
                        return line;
                    } catch (Exception unused) {
                        UtilsKt.closeSafely(bufferedReader);
                        UtilsKt.closeSafely(inputStreamReader);
                        if (processExec != null) {
                            processExec.destroy();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        UtilsKt.closeSafely(bufferedReader);
                        UtilsKt.closeSafely(inputStreamReader);
                        if (processExec != null) {
                            processExec.destroy();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    bufferedReader = null;
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (Exception unused3) {
                bufferedReader = null;
                UtilsKt.closeSafely(bufferedReader);
                UtilsKt.closeSafely(inputStreamReader);
                if (processExec != null) {
                    processExec.destroy();
                }
                return null;
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                inputStreamReader = null;
            }
        } catch (Exception unused4) {
            processExec = null;
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            processExec = null;
        }
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_NETWORK_STATE")
    @RequiresApi(api = 23)
    public static final NetworkCapabilities getActiveNetworkCapabilities(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getActiveNetworkCapabilities(context);
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_NETWORK_STATE")
    public static final NetworkInfo getActiveNetworkInfo(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getActiveNetworkInfo(context);
    }

    public static final Double getBatteryLevel(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getBatteryLevel(context);
    }

    @RequiresPermission(conditional = true, value = "android.permission.BLUETOOTH_CONNECT")
    public static final BluetoothAdapter getBluetoothAdapter(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getBluetoothAdapter(context);
    }

    public static final String getBuildId() {
        String str = Build.ID;
        p.f(str, "ID");
        return str;
    }

    public static final Configuration getConfiguration(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getConfiguration(context);
    }

    @RequiresPermission(conditional = true, value = "android.permission.BLUETOOTH_CONNECT")
    public static final String getDeviceName(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getDeviceName(context);
    }

    public static final DisplayMetrics getDisplayMetrics(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getDisplayMetrics(context);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b */
    public static final String getHWV() throws Throwable {
        boolean z;
        String str = hwv;
        if (str != null) {
            return str;
        }
        DeviceUtils deviceUtils = INSTANCE;
        String kernelVersionThroughProcVersion = deviceUtils.getKernelVersionThroughProcVersion();
        if (kernelVersionThroughProcVersion != null) {
            z = kernelVersionThroughProcVersion.length() > 0;
        }
        if (!z) {
            kernelVersionThroughProcVersion = deviceUtils.getKernelVersionThroughUName();
        }
        hwv = kernelVersionThroughProcVersion;
        return kernelVersionThroughProcVersion;
    }

    public static final String getManufacturer() {
        String str = Build.MANUFACTURER;
        p.f(str, "MANUFACTURER");
        return str;
    }

    public static final String getModel() {
        String str = Build.MODEL;
        p.f(str, "MODEL");
        return str;
    }

    public static final int getOrientation(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getOrientation(context);
    }

    public static final String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        p.f(str, "RELEASE");
        return str;
    }

    public static final String getPhoneMCCMNC(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getPhoneMCCMNC(context);
    }

    public static final String getPhoneOperatorName(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getPhoneOperatorName(context);
    }

    public static final Integer getScreenBrightness(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getScreenBrightness(context);
    }

    public static final Double getScreenBrightnessRatio(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getScreenBrightnessRatio(context);
    }

    public static final float getScreenDensity(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getScreenDensity(context);
    }

    public static final int getScreenOrientation(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getScreenOrientation(context);
    }

    public static final Point getScreenSize(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getScreenSize(context);
    }

    public static final Boolean isAirplaneModeOn(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isAirplaneModeOn(context);
    }

    public static final Boolean isBatterySaverEnabled(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isBatterySaverEnabled(context);
    }

    public static final Boolean isCharging(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isCharging(context);
    }

    public static final boolean isDarkModeEnabled(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isDarkModeEnabled(context);
    }

    public static final boolean isDeviceRooted() {
        Boolean bool = isDeviceRooted;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = true;
        try {
            String[] strArr = {"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
            for (int i = 0; i < 8; i++) {
                if (FileUtilsKt.existsSafely(new File(strArr[i]))) {
                    isDeviceRooted = Boolean.TRUE;
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", CmcdConfiguration.KEY_STARTUP});
            if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() == null) {
                z = false;
            }
            isDeviceRooted = Boolean.valueOf(z);
            processExec.destroy();
            return z;
        } catch (Exception unused2) {
            if (processExec != null) {
                processExec.destroy();
            }
            isDeviceRooted = Boolean.FALSE;
            return false;
        } catch (Throwable th) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th;
        }
    }

    public static final Boolean isDoNotDisturbOn(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isDoNotDisturbOn(context);
    }

    public static final boolean isLandscapeOrientation(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isLandscapeOrientation(context);
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_NETWORK_STATE")
    public static final boolean isNetworkAvailable(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isNetworkAvailable(context);
    }

    public static final Boolean isRingMuted(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.isRingMuted(context);
    }

    public static final boolean isTablet(Context context) {
        p.g(context, "context");
        return DeviceUtilsKt.getConfiguration(context).smallestScreenWidthDp >= MIN_TABLET_DP;
    }
}
