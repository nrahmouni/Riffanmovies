package io.bidmachine.util;

import android.app.DownloadManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Rect;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorRes;
import androidx.annotation.RequiresPermission;
import fi.y;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Utils {
    private static final char[] HEX_ARRAY;
    public static final Utils INSTANCE = new Utils();
    private static final char[] UPPER_HEX_ARRAY;

    private Utils() {
    }

    public static final byte[] decodeBase64(String str) {
        p.g(str, "base64");
        return decodeBase64$default(str, 0, 2, (Object) null);
    }

    public static final byte[] decodeBase64(String str, int i) {
        p.g(str, "base64");
        return UtilsKt.decodeBase64(str, i);
    }

    public static final byte[] decodeBase64(byte[] bArr) {
        p.g(bArr, "bytes");
        return decodeBase64$default(bArr, 0, 2, (Object) null);
    }

    public static /* synthetic */ byte[] decodeBase64$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return decodeBase64(str, i);
    }

    public static final String decodeBase64ToString(String str) {
        p.g(str, "data");
        return decodeBase64ToString$default(str, 0, 2, (Object) null);
    }

    public static final String decodeBase64ToString(byte[] bArr) {
        p.g(bArr, "bytes");
        return decodeBase64ToString$default(bArr, 0, 2, (Object) null);
    }

    public static final String decodeBase64ToString(byte[] bArr, int i) {
        p.g(bArr, "bytes");
        return UtilsKt.decodeBase64ToString(bArr, i);
    }

    public static /* synthetic */ String decodeBase64ToString$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return decodeBase64ToString(bArr, i);
    }

    public static final String encodeToStringBase64(byte[] bArr) {
        p.g(bArr, "bytes");
        return encodeToStringBase64$default(bArr, 0, 2, null);
    }

    public static /* synthetic */ String encodeToStringBase64$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return encodeToStringBase64(bArr, i);
    }

    public static final Object fromJsonElementToObjectOrNull(Object obj) {
        if (obj != null && !p.b(obj, JSONObject.NULL)) {
            if (obj instanceof JSONObject) {
                return UtilsKt.toMap((JSONObject) obj);
            }
            return obj instanceof JSONArray ? UtilsKt.toList((JSONArray) obj) : obj;
        }
        return null;
    }

    public static final boolean isUrlValid(String str) {
        Boolean bool;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            new URL(str);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return p.b(bool, Boolean.TRUE);
    }

    public static final int pxToDp(float f, float f2) {
        return (int) ((f2 / f) + 0.5f);
    }

    public static final <T> void set(Collection<T> collection, Collection<? extends T> collection2) {
        p.g(collection, "to");
        UtilsKt.setSafely(collection, collection2);
    }

    public static final Boolean toBooleanOrNull(Object obj) {
        return toBooleanOrDefault(obj, null);
    }

    public static final Double toDoubleOrNull(Object obj) {
        return toDoubleOrDefault(obj, null);
    }

    public static final Float toFloatOrNull(Object obj) {
        return toFloatOrDefault(obj, null);
    }

    public static final Integer toIntOrNull(Object obj) {
        return toIntOrDefault(obj, null);
    }

    public static final Long toLongOrNull(Object obj) {
        return toLongOrDefault(obj, null);
    }

    public static final String toStringOrNull(Object obj) {
        return toStringOrDefault(obj, null);
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        p.f(charArray, "this as java.lang.String).toCharArray()");
        HEX_ARRAY = charArray;
        char[] charArray2 = "0123456789ABCDEF".toCharArray();
        p.f(charArray2, "this as java.lang.String).toCharArray()");
        UPPER_HEX_ARRAY = charArray2;
    }

    public static final <T> void addAll(Collection<T> collection, Collection<? extends T> collection2) {
        p.g(collection, "to");
        UtilsKt.addAllSafely(collection, collection2);
    }

    public static final byte[] applyMD5(byte[] bArr) {
        p.g(bArr, "bytes");
        return UtilsKt.applyMD5(bArr);
    }

    public static final String capitalize(String str) {
        p.g(str, "value");
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        Locale locale = Locale.getDefault();
        p.f(locale, "getDefault()");
        String upperCase = strSubstring.toUpperCase(locale);
        p.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        sb.append(upperCase);
        String strSubstring2 = str.substring(1);
        p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
        Locale locale2 = Locale.getDefault();
        p.f(locale2, "getDefault()");
        String lowerCase = strSubstring2.toLowerCase(locale2);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        sb.append(lowerCase);
        return sb.toString();
    }

    public static final Handler createHandlerWithMyOrMainLooper() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return new Handler(looperMyLooper);
    }

    public static final String createHexHashCode(Object obj) {
        p.g(obj, "value");
        return UtilsKt.createHexHashCode(obj);
    }

    public static final byte[] decodeBase64(byte[] bArr, int i) {
        p.g(bArr, "bytes");
        return UtilsKt.decodeBase64(bArr, i);
    }

    public static /* synthetic */ byte[] decodeBase64$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return decodeBase64(bArr, i);
    }

    public static final String decodeBase64ToString(String str, int i) {
        p.g(str, "data");
        return UtilsKt.decodeBase64ToString(str, i);
    }

    public static /* synthetic */ String decodeBase64ToString$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return decodeBase64ToString(str, i);
    }

    public static final int dpToPx(Context context, float f) {
        p.g(context, "context");
        return UtilsKt.dpToPx(context, f);
    }

    public static final String encodeToStringBase64(byte[] bArr, int i) {
        p.g(bArr, "bytes");
        return UtilsKt.encodeToStringBase64(bArr, i);
    }

    public static final <T extends KeyHolder> T find(String str, T[] tArr) {
        p.g(tArr, "from");
        return (T) UtilsKt.find(tArr, str);
    }

    public static final Object fromObjectToJsonElementOrNull(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            return UtilsKt.toJsonArray((List) obj);
        }
        return obj instanceof Map ? UtilsKt.toJsonObject((Map) obj) : obj;
    }

    public static final AudioManager getAudioManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getAudioManager(context);
    }

    public static final BluetoothManager getBluetoothManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getBluetoothManager(context);
    }

    public static final ClipboardManager getClipboardManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getClipboardManager(context);
    }

    public static final int getColorCompat(Context context, @ColorRes int i) {
        p.g(context, "context");
        return UtilsKt.getColorCompat(context, i);
    }

    public static final ConnectivityManager getConnectivityManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getConnectivityManager(context);
    }

    public static final DownloadManager getDownloadManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getDownloadManager(context);
    }

    public static final InputMethodManager getInputMethodManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getInputMethodManager(context);
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_COARSE_LOCATION")
    public static final Location getLocation(Context context) {
        p.g(context, "context");
        return UtilsKt.getLocation(context);
    }

    public static final LocationManager getLocationManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getLocationManager(context);
    }

    public static final float getNotOverlappedAreaPercent(Rect rect, Rect rect2) {
        p.g(rect, "mainRect");
        p.g(rect2, "coverRect");
        int iWidth = rect.width() * rect.height();
        if (iWidth == 0) {
            return 0.0f;
        }
        return (iWidth - (((int) Math.max(0.0d, ((int) Math.min(rect.right, rect2.right)) - ((int) Math.max(rect.left, rect2.left)))) * ((int) Math.max(0.0d, ((int) Math.min(rect.bottom, rect2.bottom)) - ((int) Math.max(rect.top, rect2.top)))))) / iWidth;
    }

    public static final PowerManager getPowerManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getPowerManager(context);
    }

    public static final SensorManager getSensorManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getSensorManager(context);
    }

    public static final TelephonyManager getTelephonyManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getTelephonyManager(context);
    }

    public static final String getValidUrl(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (isUrlValid(str)) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
            return str;
        }
    }

    public static final WindowManager getWindowManager(Context context) {
        p.g(context, "context");
        return UtilsKt.getWindowManager(context);
    }

    public static final <T> void ifNotNull(T t, Executable<T> executable) {
        p.g(executable, "action");
        if (t != null) {
            executable.execute(t);
        }
    }

    public static final boolean isHttpUri(Uri uri) {
        if (uri != null) {
            String string = uri.toString();
            p.f(string, "uri.toString()");
            if (isHttpUrl(string)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isHttpUrl(String str) {
        p.g(str, "url");
        return y.O(str, "http://", false, 2, null) || y.O(str, "https://", false, 2, null);
    }

    public static final boolean isPermissionGranted(Context context, String str) {
        p.g(context, "context");
        return UtilsKt.isPermissionGranted(context, str);
    }

    public static final String notEmptyOrDefault(String str, String str2) {
        p.g(str2, "defaultValue");
        return UtilsKt.notEmptyOrDefault(str, str2);
    }

    public static final Integer parseColorSafely(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return Integer.valueOf(Color.parseColor(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <K, V> void putAll(Map<K, V> map, Map<K, ? extends V> map2) {
        p.g(map, "to");
        UtilsKt.putAllSafely(map, map2);
    }

    public static final int pxToDp(Context context, float f) {
        p.g(context, "context");
        return UtilsKt.pxToDp(context, f);
    }

    public static final String readAssetFile(AssetManager assetManager, String str) {
        p.g(assetManager, "assetManager");
        p.g(str, "fileName");
        return UtilsKt.readAssetFile(assetManager, str);
    }

    public static final long readIntoFile(InputStream inputStream, File file) {
        p.g(inputStream, "inputStream");
        p.g(file, "file");
        return UtilsKt.readIntoFile(inputStream, file);
    }

    public static final String readSafely(InputStream inputStream) {
        p.g(inputStream, "inputStream");
        return UtilsKt.readSafely(inputStream);
    }

    public static final Intent registerBroadcastReceiver(BroadcastReceiver broadcastReceiver, Context context, IntentFilter intentFilter) {
        p.g(broadcastReceiver, "receiver");
        p.g(context, "context");
        p.g(intentFilter, "intentFilter");
        return UtilsKt.registerBroadcastReceiver(context, broadcastReceiver, intentFilter);
    }

    public static final Intent registerSystemReceiver(Context context, IntentFilter intentFilter) {
        p.g(context, "context");
        p.g(intentFilter, "intentFilter");
        return UtilsKt.registerSystemReceiver(context, intentFilter);
    }

    public static final <K, V> void set(Map<K, V> map, Map<K, ? extends V> map2) {
        p.g(map, "to");
        UtilsKt.setSafely(map, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T> void sort(CopyOnWriteArrayList<T> copyOnWriteArrayList, Comparator<T> comparator) {
        p.g(copyOnWriteArrayList, "list");
        p.m(0, "T?");
        Object[] array = copyOnWriteArrayList.toArray(new Object[0]);
        Arrays.sort(array, comparator);
        int length = array.length;
        for (int i = 0; i < length; i++) {
            copyOnWriteArrayList.set(i, array[i]);
        }
    }

    public static final int spToPx(Context context, float f) {
        p.g(context, "context");
        return UtilsKt.spToPx(context, f);
    }

    public static /* synthetic */ Boolean toBooleanOrDefault$default(Object obj, Boolean bool, int i, Object obj2) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return toBooleanOrDefault(obj, bool);
    }

    public static final String toCamelCase(String str) {
        p.g(str, "value");
        return UtilsKt.toCamelCase(str);
    }

    public static /* synthetic */ Double toDoubleOrDefault$default(Object obj, Double d, int i, Object obj2) {
        if ((i & 2) != 0) {
            d = null;
        }
        return toDoubleOrDefault(obj, d);
    }

    public static /* synthetic */ Float toFloatOrDefault$default(Object obj, Float f, int i, Object obj2) {
        if ((i & 2) != 0) {
            f = null;
        }
        return toFloatOrDefault(obj, f);
    }

    public static final String toHexString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public static /* synthetic */ Integer toIntOrDefault$default(Object obj, Integer num, int i, Object obj2) {
        if ((i & 2) != 0) {
            num = null;
        }
        return toIntOrDefault(obj, num);
    }

    public static final JSONArray toJsonArray(List<?> list) {
        p.g(list, "list");
        return UtilsKt.toJsonArray(list);
    }

    public static final JSONObject toJsonObject(Map<?, ?> map) {
        p.g(map, "map");
        return UtilsKt.toJsonObject(map);
    }

    public static final List<Object> toList(JSONArray jSONArray) {
        p.g(jSONArray, "jsonArray");
        return UtilsKt.toList(jSONArray);
    }

    public static /* synthetic */ Long toLongOrDefault$default(Object obj, Long l2, int i, Object obj2) {
        if ((i & 2) != 0) {
            l2 = null;
        }
        return toLongOrDefault(obj, l2);
    }

    public static final Map<String, Object> toMap(JSONObject jSONObject) {
        p.g(jSONObject, "jsonObject");
        return UtilsKt.toMap(jSONObject);
    }

    public static final String toSignatureHexString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[(bArr.length * 3) - 1];
        int length = bArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = bArr[i2] & 255;
            int i4 = i + 1;
            char[] cArr2 = UPPER_HEX_ARRAY;
            cArr[i] = cArr2[i3 >>> 4];
            i = i4 + 1;
            cArr[i4] = cArr2[i3 & 15];
            if (i2 < bArr.length - 1) {
                cArr[i] = ':';
                i++;
            }
        }
        return new String(cArr);
    }

    public static /* synthetic */ String toStringOrDefault$default(Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = null;
        }
        return toStringOrDefault(obj, str);
    }

    public static final String toUnderScore(String str) {
        p.g(str, "value");
        return UtilsKt.toUnderScore(str);
    }

    public static final int unitToPx(Context context, int i, float f) {
        p.g(context, "context");
        return UtilsKt.unitToPx(context, i, f);
    }

    public static final long write(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        p.g(inputStream, "inputStream");
        p.g(outputStream, "outputStream");
        byte[] bArr = new byte[i];
        long j4 = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                return j4;
            }
            outputStream.write(bArr, 0, i2);
            j4 += (long) i2;
        }
    }

    public static /* synthetic */ long write$default(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) throws IOException {
        if ((i2 & 4) != 0) {
            i = 1024;
        }
        return write(inputStream, outputStream, i);
    }

    public static final float blueToRatio(int i) {
        return UtilsKt.toRatio(Integer.valueOf(Color.blue(i)), 255.0f);
    }

    public static final void closeSafely(Closeable closeable) {
        UtilsKt.closeSafely(closeable);
    }

    public static final void finalize(OutputStream outputStream) {
        UtilsKt.finalize(outputStream);
    }

    public static final void flushSafely(Flushable flushable) {
        UtilsKt.flushSafely(flushable);
    }

    public static final Uri getValidUri(String str) {
        try {
            return Uri.parse(getValidUrl(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final float greenToRatio(int i) {
        return UtilsKt.toRatio(Integer.valueOf(Color.green(i)), 255.0f);
    }

    public static final boolean isExternalMemoryAvailable() {
        return p.b(Environment.getExternalStorageState(), "mounted");
    }

    public static final float redToRatio(int i) {
        return UtilsKt.toRatio(Integer.valueOf(Color.red(i)), 255.0f);
    }

    public static final Boolean toBooleanOrDefault(Object obj, Boolean bool) {
        return UtilsKt.toBooleanOrDefault(obj, bool);
    }

    public static final Double toDoubleOrDefault(Object obj, Double d) {
        return UtilsKt.toDoubleOrDefault(obj, d);
    }

    public static final Float toFloatOrDefault(Object obj, Float f) {
        return UtilsKt.toFloatOrDefault(obj, f);
    }

    public static final Integer toIntOrDefault(Object obj, Integer num) {
        return UtilsKt.toIntOrDefault(obj, num);
    }

    public static final Long toLongOrDefault(Object obj, Long l2) {
        return UtilsKt.toLongOrDefault(obj, l2);
    }

    public static final String toStringOrDefault(Object obj, String str) {
        return UtilsKt.toStringOrDefault(obj, str);
    }
}
