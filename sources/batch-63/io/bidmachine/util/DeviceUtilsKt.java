package io.bidmachine.util;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Point;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import sg.bigo.ads.api.AdTag;
import wh.p;

/* JADX INFO: compiled from: DeviceUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class DeviceUtilsKt {
    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_NETWORK_STATE")
    @RequiresApi(api = AdTag.DOUBLE_CHECK_CLICK_DIALOG)
    public static final NetworkCapabilities getActiveNetworkCapabilities(Context context) {
        ConnectivityManager connectivityManager;
        p.g(context, "<this>");
        if (!UtilsKt.isPermissionGranted(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = UtilsKt.getConnectivityManager(context)) == null) {
            return null;
        }
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return null;
            }
            p.f(activeNetwork, "it.activeNetwork ?: return null");
            return connectivityManager.getNetworkCapabilities(activeNetwork);
        } catch (Throwable unused) {
            return null;
        }
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_NETWORK_STATE")
    public static final NetworkInfo getActiveNetworkInfo(Context context) {
        ConnectivityManager connectivityManager;
        p.g(context, "<this>");
        if (!UtilsKt.isPermissionGranted(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = UtilsKt.getConnectivityManager(context)) == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Double getBatteryLevel(Context context) {
        p.g(context, "<this>");
        try {
            Intent intentRegisterSystemReceiver = UtilsKt.registerSystemReceiver(context, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterSystemReceiver == null) {
                return null;
            }
            int intExtra = intentRegisterSystemReceiver.getIntExtra("level", -1);
            int intExtra2 = intentRegisterSystemReceiver.getIntExtra("scale", -1);
            if (intExtra < 0 || intExtra2 <= 0) {
                return null;
            }
            return Double.valueOf(UtilsKt.toRatio(Integer.valueOf(intExtra), intExtra2));
        } catch (Exception unused) {
            return null;
        }
    }

    @RequiresPermission(conditional = true, value = "android.permission.BLUETOOTH_CONNECT")
    public static final BluetoothAdapter getBluetoothAdapter(Context context) {
        BluetoothAdapter defaultAdapter;
        p.g(context, "<this>");
        if (!UtilsKt.isPermissionGranted(context, "android.permission.BLUETOOTH_CONNECT")) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                BluetoothManager bluetoothManager = UtilsKt.getBluetoothManager(context);
                if (bluetoothManager == null) {
                    return null;
                }
                defaultAdapter = bluetoothManager.getAdapter();
            } else {
                defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            }
            return defaultAdapter;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Configuration getConfiguration(Context context) {
        p.g(context, "<this>");
        Configuration configuration = context.getResources().getConfiguration();
        p.f(configuration, "resources.configuration");
        return configuration;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 */
    /* JADX WARN: Code duplicated, block: B:22:0x003e */
    /* JADX WARN: Code duplicated, block: B:36:0x005c */
    @RequiresPermission(conditional = true, value = "android.permission.BLUETOOTH_CONNECT")
    public static final String getDeviceName(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        p.g(context, "<this>");
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "device_name");
            if (string == null) {
                z = false;
            } else {
                if (string.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                return string;
            }
            String string2 = Settings.Secure.getString(context.getContentResolver(), "bluetooth_name");
            if (string2 == null) {
                z2 = false;
            } else {
                if (string2.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                return string2;
            }
            BluetoothAdapter bluetoothAdapter = getBluetoothAdapter(context);
            String name = bluetoothAdapter != null ? bluetoothAdapter.getName() : null;
            if (name != null) {
                z3 = name.length() > 0;
            }
            if (z3) {
                return name;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final DisplayMetrics getDisplayMetrics(Context context) {
        p.g(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        p.f(displayMetrics, "resources.displayMetrics");
        return displayMetrics;
    }

    public static final int getOrientation(Context context) {
        p.g(context, "<this>");
        return getConfiguration(context).orientation;
    }

    public static final String getPhoneMCCMNC(Context context) {
        p.g(context, "<this>");
        try {
            TelephonyManager telephonyManager = UtilsKt.getTelephonyManager(context);
            String networkOperator = telephonyManager != null ? telephonyManager.getNetworkOperator() : null;
            if (networkOperator != null && networkOperator.length() >= 3) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = networkOperator.substring(0, 3);
                p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('-');
                String strSubstring2 = networkOperator.substring(3);
                p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final String getPhoneOperatorName(Context context) {
        p.g(context, "<this>");
        TelephonyManager telephonyManager = UtilsKt.getTelephonyManager(context);
        if (telephonyManager != null) {
            return telephonyManager.getNetworkOperatorName();
        }
        return null;
    }

    public static final Integer getScreenBrightness(Context context) {
        p.g(context, "<this>");
        try {
            return Integer.valueOf(Settings.System.getInt(context.getContentResolver(), "screen_brightness"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Double getScreenBrightnessRatio(Context context) {
        p.g(context, "<this>");
        Integer screenBrightness = getScreenBrightness(context);
        if (screenBrightness != null) {
            return Double.valueOf(UtilsKt.toRatio(screenBrightness, 255.0d));
        }
        return null;
    }

    public static final float getScreenDensity(Context context) {
        p.g(context, "<this>");
        return getDisplayMetrics(context).density;
    }

    public static final int getScreenOrientation(Context context) {
        Display defaultDisplay;
        p.g(context, "<this>");
        WindowManager windowManager = UtilsKt.getWindowManager(context);
        Integer numValueOf = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? null : Integer.valueOf(defaultDisplay.getRotation());
        int orientation = getOrientation(context);
        boolean z = false;
        if (orientation != 1) {
            if (orientation != 2) {
                return 9;
            }
            if ((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) {
                return 8;
            }
            if ((numValueOf == null || numValueOf.intValue() != 0) && numValueOf != null) {
                numValueOf.intValue();
            }
            return 0;
        }
        if ((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) {
            z = true;
        }
        if (z) {
            return 9;
        }
        if ((numValueOf == null || numValueOf.intValue() != 0) && numValueOf != null) {
            numValueOf.intValue();
        }
        return 1;
    }

    public static final Point getScreenSize(Context context) {
        p.g(context, "<this>");
        DisplayMetrics displayMetrics = getDisplayMetrics(context);
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static final Boolean isAirplaneModeOn(Context context) {
        p.g(context, "<this>");
        try {
            return Boolean.valueOf(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on") != 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Boolean isBatterySaverEnabled(Context context) {
        p.g(context, "<this>");
        PowerManager powerManager = UtilsKt.getPowerManager(context);
        if (powerManager != null) {
            return Boolean.valueOf(powerManager.isPowerSaveMode());
        }
        return null;
    }

    public static final Boolean isCharging(Context context) {
        p.g(context, "<this>");
        try {
            Intent intentRegisterSystemReceiver = UtilsKt.registerSystemReceiver(context, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterSystemReceiver == null) {
                return null;
            }
            int intExtra = intentRegisterSystemReceiver.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2 && intExtra != 4) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean isDarkModeEnabled(Context context) {
        p.g(context, "<this>");
        return (getConfiguration(context).uiMode & 48) == 32;
    }

    public static final Boolean isDoNotDisturbOn(Context context) {
        p.g(context, "<this>");
        try {
            return Boolean.valueOf(Settings.Global.getInt(context.getContentResolver(), "zen_mode") != 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean isLandscapeOrientation(Context context) {
        p.g(context, "<this>");
        int screenOrientation = getScreenOrientation(context);
        return screenOrientation == 0 || screenOrientation == 8 || screenOrientation == 6 || screenOrientation == 11;
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_NETWORK_STATE")
    public static final boolean isNetworkAvailable(Context context) {
        p.g(context, "<this>");
        int i = Build.VERSION.SDK_INT;
        NetworkCapabilities activeNetworkCapabilities = getActiveNetworkCapabilities(context);
        boolean z = false;
        if (activeNetworkCapabilities == null) {
            return false;
        }
        boolean z2 = activeNetworkCapabilities.hasCapability(12) && activeNetworkCapabilities.hasCapability(16);
        if (i < 28) {
            return z2;
        }
        if (z2 && activeNetworkCapabilities.hasCapability(21) && activeNetworkCapabilities.hasCapability(19)) {
            z = true;
        }
        return z;
    }

    public static final Boolean isRingMuted(Context context) {
        p.g(context, "<this>");
        AudioManager audioManager = UtilsKt.getAudioManager(context);
        if (audioManager == null) {
            return null;
        }
        int ringerMode = audioManager.getRingerMode();
        boolean z = true;
        if (ringerMode != 0 && ringerMode != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final boolean isTablet(Context context) {
        p.g(context, "<this>");
        return DeviceUtils.isTablet(context);
    }
}
