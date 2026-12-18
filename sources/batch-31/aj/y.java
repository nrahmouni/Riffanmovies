package aj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.profileinstaller.ProfileInstaller;
import com.yk.e.util.LocalSaveUtil;
import com.yk.e.util.LogUtil;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: compiled from: DeviceUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class y {
    public static String a() {
        try {
            String property = System.getProperty("http.agent");
            if (property == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            int length = property.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                } else {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String b(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        return context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getSimOperator() : "46009";
    }

    public static String d(Context context) {
        String string = LocalSaveUtil.getString(context, "DeviceUUID", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strF = f();
        LocalSaveUtil.put(context, "DeviceUUID", strF);
        return strF;
    }

    public static void e(Context context, j.b bVar) {
        String string = LocalSaveUtil.getString(context, "DeviceGPADID", "");
        if (TextUtils.isEmpty(string)) {
            b.a().c(context, new m(context, bVar));
        } else {
            bVar.a(string);
        }
    }

    public static String f() {
        if (!TextUtils.isEmpty("")) {
            LogUtil.info("能获取到的androidId = ");
            return "";
        }
        LogUtil.info("随机生成androidId");
        Random random = new Random();
        return new UUID((Integer.toHexString(random.nextInt()) + Integer.toHexString(random.nextInt()) + Integer.toHexString(random.nextInt())).hashCode(), (Build.BRAND + "/" + Build.PRODUCT + "/" + Build.DEVICE + "/" + Build.ID + "/" + Build.VERSION.INCREMENTAL).hashCode()).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @SuppressLint({"MissingPermission"})
    public static String g(Context context) {
        String str;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return "UNKNOWN";
            }
            if (activeNetworkInfo.getType() == 1) {
                str = "WIFI";
            } else {
                if (activeNetworkInfo.getType() != 0) {
                    return "UNKNOWN";
                }
                String subtypeName = activeNetworkInfo.getSubtypeName();
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        str = "2G";
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case ProfileInstaller.RESULT_SAVE_PROFILE_SIGNALLED /* 12 */:
                    case ProfileInstaller.RESULT_BENCHMARK_OPERATION_SUCCESS /* 14 */:
                    case 15:
                        return "3G";
                    case ProfileInstaller.RESULT_SAVE_PROFILE_SKIPPED /* 13 */:
                        str = "4G";
                        break;
                    default:
                        if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA") && !subtypeName.equalsIgnoreCase("CDMA2000")) {
                            return subtypeName;
                        }
                        return "3G";
                }
            }
            return str;
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c9 */
    public static int h(Context context) {
        boolean z;
        Boolean boolValueOf;
        try {
            Intent intent = new Intent();
            intent.setData(Uri.parse("tel:123456"));
            intent.setAction("android.intent.action.DIAL");
            boolean z2 = intent.resolveActivity(context.getPackageManager()) != null;
            String str = Build.FINGERPRINT;
            if (str.startsWith("generic") || str.toLowerCase().contains("vbox") || str.toLowerCase().contains("test-keys")) {
                z = true;
            } else {
                String str2 = Build.MODEL;
                if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("MuMu") || str2.contains("virtual") || Build.SERIAL.equalsIgnoreCase("android") || Build.MANUFACTURER.contains("Genymotion") || ((Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT) || ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName().toLowerCase().equals("android") || !z2)) {
                    z = true;
                } else {
                    try {
                        boolValueOf = Boolean.valueOf(((SensorManager) context.getSystemService("sensor")).getDefaultSensor(5) == null);
                    } catch (Exception unused) {
                        boolValueOf = Boolean.FALSE;
                    }
                    if (boolValueOf.booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return z ? 1 : 0;
    }
}
