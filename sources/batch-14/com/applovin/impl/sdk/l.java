package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Range;
import androidx.core.os.EnvironmentCompat;
import com.applovin.impl.a7;
import com.applovin.impl.a8;
import com.applovin.impl.c5;
import com.applovin.impl.e4;
import com.applovin.impl.f6;
import com.applovin.impl.i4;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.x6;
import com.applovin.impl.z6;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class l {
    private static String j;
    private static String k;
    private static final AtomicReference l = new AtomicReference();
    private static final AtomicReference m = new AtomicReference();
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f219c;
    private final Map d;
    private final Map f;
    private boolean g;
    private Long h;
    private final Object e = new Object();
    private final AtomicReference i = new AtomicReference();

    public class a implements c5.a {
        public a() {
        }

        public void a(com.applovin.impl.u.a aVar) {
            l.l.set(aVar);
        }
    }

    public static class c {
        public int a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f221b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f222c = null;
    }

    private Map J() {
        return a7.a(a((Map) null, true, false));
    }

    private boolean N() {
        try {
            return b() || c();
        } catch (Throwable unused) {
            return false;
        }
    }

    private String a(int i) {
        if (i == 0) {
            return "landscape_right";
        }
        if (i == 1) {
            return "portrait_upside_down";
        }
        if (i != 2) {
            return i != 3 ? EnvironmentCompat.MEDIA_UNKNOWN : "portrait";
        }
        return "landscape_left";
    }

    private String b(int i) {
        if (i == 0) {
            return "portrait";
        }
        if (i == 1) {
            return "landscape_right";
        }
        if (i != 2) {
            return i != 3 ? EnvironmentCompat.MEDIA_UNKNOWN : "landscape_left";
        }
        return "portrait_upside_down";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        try {
            String strF = F();
            if (StringUtils.isValidString(strF)) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("DataCollector", "Successfully retrieved bid token");
                }
                l2.a(appLovinBidTokenCollectionListener, strF);
                return;
            }
            this.a.O();
            if (o.a()) {
                this.a.O().b("DataCollector", "Empty bid token");
            }
            l2.b(appLovinBidTokenCollectionListener, "Empty bid token");
        } catch (Throwable th) {
            if (o.a()) {
                this.f218b.a("DataCollector", "Failed to collect bid token", th);
            }
            this.a.E().a("DataCollector", "collectBidToken", th);
            l2.b(appLovinBidTokenCollectionListener, "Failed to collect bid token");
        }
    }

    private boolean c() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i = 0; i < 9; i++) {
            if (new File(c(strArr[i])).exists()) {
                return true;
            }
        }
        return false;
    }

    public Map n() {
        return a(false);
    }

    public static class b {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f220b;

        public b(String str, int i) {
            this.a = str;
            this.f220b = i;
        }
    }

    private Map A() {
        HashMap map = new HashMap(35);
        map.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("brand", Build.MANUFACTURER);
        map.put("brand_name", Build.BRAND);
        map.put("hardware", Build.HARDWARE);
        map.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        map.put("aida", Boolean.valueOf(com.applovin.impl.u.a()));
        map.put("locale", Locale.getDefault().toString());
        map.put("model", Build.MODEL);
        map.put("os", Build.VERSION.RELEASE);
        map.put("platform", x());
        map.put("revision", Build.DEVICE);
        map.put("tz_offset", Double.valueOf(B()));
        map.put("gy", Boolean.valueOf(r()));
        map.put("country_code", k());
        map.put("mcc", v());
        map.put("mnc", w());
        map.put("carrier", i());
        map.put("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.f219c)));
        map.put("pc", Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        map.put("hdr", Q());
        map.put("supported_abis", M());
        DisplayMetrics displayMetrics = this.f219c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map.put("adns", Float.valueOf(displayMetrics.density));
            map.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            map.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            map.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            com.applovin.impl.k0.a aVarA = com.applovin.impl.k0.a(this.f219c, this.a);
            if (aVarA != null) {
                map.put("tl_cr", Integer.valueOf(aVarA.c()));
                map.put("tr_cr", Integer.valueOf(aVarA.d()));
                map.put("bl_cr", Integer.valueOf(aVarA.a()));
                map.put("br_cr", Integer.valueOf(aVarA.b()));
            }
        }
        map.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        map.put("tbalsi_ms", Long.valueOf(this.a.L() - k.n()));
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(e4.e(this.f219c)), map);
        CollectionUtils.putStringIfValid("process_name", a7.b(this.f219c), map);
        CollectionUtils.putBooleanIfValid("is_main_process", a7.g(this.f219c), map);
        try {
            PackageInfo packageInfo = this.f219c.getPackageManager().getPackageInfo("com.android.vending", 0);
            map.put("ps_version", packageInfo.versionName);
            map.put("ps_version_code", Integer.valueOf(packageInfo.versionCode));
        } catch (Throwable unused) {
            map.put("ps_version", "");
            map.put("ps_version_code", -1);
        }
        CollectionUtils.putBooleanIfValid("play_store_disabled", x6.a(this.f219c), map);
        a(map);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0234 */
    /* JADX WARN: Code duplicated, block: B:63:0x0186 */
    /* JADX WARN: Code duplicated, block: B:98:0x0205 */
    /* JADX WARN: Code duplicated, block: B:99:0x0226 */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x0205, please report this as an issue */
    private JSONArray C() {
        MediaCodecInfo[] mediaCodecInfoArr;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        String[] strArr;
        int i4;
        Throwable th;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Throwable th2;
        int i5;
        if (!com.applovin.impl.k0.d()) {
            return new JSONArray();
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            int length = codecInfos.length;
            int i6 = 0;
            while (i6 < length) {
                MediaCodecInfo mediaCodecInfo = codecInfos[i6];
                if (mediaCodecInfo.isEncoder()) {
                    arrayList = arrayList2;
                    mediaCodecInfoArr = codecInfos;
                    i = length;
                    i2 = i6;
                } else {
                    HashMap map = new HashMap();
                    map.put("name", mediaCodecInfo.getName());
                    if (com.applovin.impl.k0.i()) {
                        map.put("is_hardware_accelerated", Boolean.valueOf(t0.a(mediaCodecInfo)));
                        map.put("is_software_only", Boolean.valueOf(u0.a(mediaCodecInfo)));
                    }
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    ArrayList arrayList3 = new ArrayList();
                    HashMap map2 = new HashMap();
                    int length2 = supportedTypes.length;
                    int i7 = 0;
                    while (i7 < length2) {
                        String str = supportedTypes[i7];
                        MediaCodecInfo[] mediaCodecInfoArr2 = codecInfos;
                        if (str.toLowerCase(Locale.ROOT).startsWith("video/")) {
                            arrayList3.add(str);
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                if (capabilitiesForType == null || (videoCapabilities = capabilitiesForType.getVideoCapabilities()) == null) {
                                    arrayList2 = arrayList2;
                                    i3 = length;
                                    i6 = i6;
                                    map = map;
                                    strArr = supportedTypes;
                                    i4 = length2;
                                } else {
                                    i3 = length;
                                    try {
                                        HashMap map3 = new HashMap();
                                        strArr = supportedTypes;
                                        try {
                                            i4 = length2;
                                            try {
                                                map3.put("max_width", videoCapabilities.getSupportedWidths().getUpper());
                                                map3.put("max_height", videoCapabilities.getSupportedHeights().getUpper());
                                                Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
                                                Integer num = (Integer) bitrateRange.getLower();
                                                Integer num2 = (Integer) bitrateRange.getUpper();
                                                i6 = i6;
                                                arrayList2 = arrayList2;
                                                try {
                                                    Integer[] numArr = new Integer[2];
                                                    try {
                                                        numArr[0] = num;
                                                        numArr[1] = num2;
                                                        map3.put("bitrate_range_bps", Arrays.asList(numArr));
                                                        Range<Integer> supportedFrameRates = videoCapabilities.getSupportedFrameRates();
                                                        Integer num3 = (Integer) supportedFrameRates.getLower();
                                                        Integer num4 = (Integer) supportedFrameRates.getUpper();
                                                        map = map;
                                                        try {
                                                            Integer[] numArr2 = new Integer[2];
                                                            try {
                                                                numArr2[0] = num3;
                                                                numArr2[1] = num4;
                                                                map3.put("overall_frame_rate_range", Arrays.asList(numArr2));
                                                                int iIntValue = ((Integer) videoCapabilities.getSupportedWidths().getUpper()).intValue();
                                                                int iIntValue2 = ((Integer) videoCapabilities.getSupportedHeights().getUpper()).intValue();
                                                                if (videoCapabilities.isSizeSupported(iIntValue, iIntValue2)) {
                                                                    try {
                                                                        Range<Double> supportedFrameRatesFor = videoCapabilities.getSupportedFrameRatesFor(iIntValue, iIntValue2);
                                                                        if (supportedFrameRatesFor != null) {
                                                                            Double d = (Double) supportedFrameRatesFor.getLower();
                                                                            Double d2 = (Double) supportedFrameRatesFor.getUpper();
                                                                            Double[] dArr = new Double[2];
                                                                            i5 = 0;
                                                                            try {
                                                                                dArr[0] = d;
                                                                                try {
                                                                                    dArr[1] = d2;
                                                                                    map3.put("frame_rate_range_for_max_res", Arrays.asList(dArr));
                                                                                } catch (Throwable th3) {
                                                                                    th2 = th3;
                                                                                    if (o.a()) {
                                                                                        this.f218b.a("DataCollector", "Could not get frame rates for max resolution for codec: " + mediaCodecInfo.getName() + ", MIME type: " + str, th2);
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th2 = th4;
                                                                            }
                                                                        } else {
                                                                            i5 = 0;
                                                                        }
                                                                    } catch (Throwable th5) {
                                                                        th2 = th5;
                                                                        i5 = 0;
                                                                    }
                                                                } else {
                                                                    i5 = 0;
                                                                }
                                                                ArrayList arrayList4 = new ArrayList();
                                                                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                                                                if (codecProfileLevelArr != null && codecProfileLevelArr.length > 0) {
                                                                    int length3 = codecProfileLevelArr.length;
                                                                    int i8 = i5;
                                                                    while (i8 < length3) {
                                                                        MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i8];
                                                                        HashMap map4 = new HashMap();
                                                                        map4.put("profile", Integer.valueOf(codecProfileLevel.profile));
                                                                        map4.put("level", Integer.valueOf(codecProfileLevel.level));
                                                                        arrayList4.add(map4);
                                                                        i8++;
                                                                        codecProfileLevelArr = codecProfileLevelArr;
                                                                    }
                                                                    map3.put("profile_levels", arrayList4);
                                                                }
                                                                if (!map3.isEmpty()) {
                                                                    map2.put(str, map3);
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                if (o.a()) {
                                                                    this.f218b.a("DataCollector", "Failed to get capabilities for codec: " + mediaCodecInfo.getName() + ", MIME type: " + str, th);
                                                                }
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            if (o.a()) {
                                                                this.f218b.a("DataCollector", "Failed to get capabilities for codec: " + mediaCodecInfo.getName() + ", MIME type: " + str, th);
                                                            }
                                                            i7++;
                                                            codecInfos = mediaCodecInfoArr2;
                                                            length = i3;
                                                            supportedTypes = strArr;
                                                            map = map;
                                                            length2 = i4;
                                                            i6 = i6;
                                                            arrayList2 = arrayList2;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        map = map;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    map = map;
                                                    if (o.a()) {
                                                        this.f218b.a("DataCollector", "Failed to get capabilities for codec: " + mediaCodecInfo.getName() + ", MIME type: " + str, th);
                                                    }
                                                    i7++;
                                                    codecInfos = mediaCodecInfoArr2;
                                                    length = i3;
                                                    supportedTypes = strArr;
                                                    map = map;
                                                    length2 = i4;
                                                    i6 = i6;
                                                    arrayList2 = arrayList2;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                arrayList2 = arrayList2;
                                                i6 = i6;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            arrayList2 = arrayList2;
                                            i4 = length2;
                                            if (o.a()) {
                                                this.f218b.a("DataCollector", "Failed to get capabilities for codec: " + mediaCodecInfo.getName() + ", MIME type: " + str, th);
                                            }
                                            i7++;
                                            codecInfos = mediaCodecInfoArr2;
                                            length = i3;
                                            supportedTypes = strArr;
                                            map = map;
                                            length2 = i4;
                                            i6 = i6;
                                            arrayList2 = arrayList2;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        strArr = supportedTypes;
                                        i4 = length2;
                                        if (o.a()) {
                                            this.f218b.a("DataCollector", "Failed to get capabilities for codec: " + mediaCodecInfo.getName() + ", MIME type: " + str, th);
                                        }
                                        i7++;
                                        codecInfos = mediaCodecInfoArr2;
                                        length = i3;
                                        supportedTypes = strArr;
                                        map = map;
                                        length2 = i4;
                                        i6 = i6;
                                        arrayList2 = arrayList2;
                                    }
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                i3 = length;
                            }
                        } else {
                            arrayList2 = arrayList2;
                            i3 = length;
                            i6 = i6;
                            map = map;
                            strArr = supportedTypes;
                            i4 = length2;
                        }
                        i7++;
                        codecInfos = mediaCodecInfoArr2;
                        length = i3;
                        supportedTypes = strArr;
                        map = map;
                        length2 = i4;
                        i6 = i6;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList5 = arrayList2;
                    mediaCodecInfoArr = codecInfos;
                    i = length;
                    i2 = i6;
                    HashMap map5 = map;
                    if (arrayList3.isEmpty()) {
                        arrayList = arrayList5;
                    } else {
                        map5.put("supported_mime_types", arrayList3);
                        if (!map2.isEmpty()) {
                            map5.put("capabilities_by_type", map2);
                        }
                        arrayList = arrayList5;
                        arrayList.add(map5);
                    }
                }
                i6 = i2 + 1;
                arrayList2 = arrayList;
                codecInfos = mediaCodecInfoArr;
                length = i;
            }
            return new JSONArray((Collection) arrayList2);
        } catch (Throwable th14) {
            if (o.a()) {
                this.f218b.a("DataCollector", "Failed to get MediaCodecList", th14);
            }
            return new JSONArray();
        }
    }

    public static String G() {
        return k;
    }

    private boolean P() {
        boolean z = this.f219c.getResources().getConfiguration().keyboard == 2;
        PackageManager packageManager = this.f219c.getPackageManager();
        return z && (packageManager.hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE") || packageManager.hasSystemFeature("android.hardware.type.pc"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.i.set(p());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:108:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa */
    /* JADX WARN: Code duplicated, block: B:112:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:114:0x01bf */
    /* JADX WARN: Code duplicated, block: B:115:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:118:0x01cf */
    /* JADX WARN: Code duplicated, block: B:120:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:121:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:123:? */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x01a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x01b8, please report this as an issue */
    private long d() {
        long j2;
        int iB;
        int iB2;
        int iB3;
        long j3;
        long j4;
        long j5;
        String strEmptyIfNull = StringUtils.emptyIfNull(Settings.Secure.getString(this.f219c.getContentResolver(), "enabled_accessibility_services"));
        long j6 = strEmptyIfNull.contains("AccessibilityMenuService") ? 256L : 0L;
        if (strEmptyIfNull.contains("SelectToSpeakService")) {
            j6 |= 512;
        }
        if (strEmptyIfNull.contains("SoundAmplifierService")) {
            j6 |= 2;
        }
        if (strEmptyIfNull.contains("SpeechToTextAccessibilityService")) {
            j6 |= 128;
        }
        if (strEmptyIfNull.contains("SwitchAccessService")) {
            j6 |= 4;
        }
        if ((this.f219c.getResources().getConfiguration().uiMode & 48) == 32) {
            j6 |= 1024;
        }
        if (a("accessibility_enabled")) {
            j6 |= 8;
        }
        if (a("touch_exploration_enabled")) {
            j6 |= 16;
        }
        if (com.applovin.impl.k0.d()) {
            if (a("accessibility_display_inversion_enabled")) {
                j6 |= 32;
            }
            if (a("skip_first_use_hints")) {
                j6 |= 64;
            }
        }
        if (a("lock_screen_allow_remote_input")) {
            j6 |= 2048;
        }
        if (a("enabled_accessibility_audio_description_by_default")) {
            j6 |= 4096;
        }
        if (a("accessibility_shortcut_on_lock_screen")) {
            j6 |= 8192;
        }
        if (a("wear_talkback_enabled")) {
            j6 |= 16384;
        }
        if (a("hush_gesture_used")) {
            j6 |= 32768;
        }
        if (a("high_text_contrast_enabled")) {
            j6 |= 65536;
        }
        if (a("accessibility_display_magnification_enabled")) {
            j6 |= 131072;
        }
        if (a("accessibility_display_magnification_navbar_enabled")) {
            j6 |= 262144;
        }
        if (a("accessibility_captioning_enabled")) {
            j6 |= 524288;
        }
        if (a("accessibility_display_daltonizer_enabled")) {
            j6 |= 1048576;
        }
        if (a("accessibility_autoclick_enabled")) {
            j6 |= 2097152;
        }
        if (a("accessibility_large_pointer_icon")) {
            j6 |= 4194304;
        }
        if (a("reduce_bright_colors_activated")) {
            j6 |= 8388608;
        }
        if (a("reduce_bright_colors_persist_across_reboots")) {
            j6 |= 16777216;
        }
        if (a("tty_mode_enabled")) {
            j6 |= 33554432;
        }
        if (a("rtt_calling_mode")) {
            j6 |= 67108864;
        }
        if (a("accessibility_floating_menu_fade_enabled")) {
            j6 |= 134217728;
        }
        if (a("accessibility_show_window_magnification_prompt")) {
            j6 |= 268435456;
        }
        if (a("accessibility_floating_menu_migration_tooltip_prompt")) {
            j6 |= 536870912;
        }
        int iB4 = b("accessibility_magnification_mode");
        if (iB4 == 0) {
            j2 = 1073741824;
        } else if (iB4 == 1) {
            j2 = 2147483648L;
        } else {
            if (iB4 != 2) {
                if (iB4 == 3) {
                    j2 = 8589934592L;
                }
                iB = b("accessibility_button_mode");
                if (iB == 0) {
                    j5 = iB == 1 ? 34359738368L : 17179869184L;
                    iB2 = b("accessibility_floating_menu_size");
                    if (iB2 == 0) {
                        j4 = iB2 == 1 ? 137438953472L : 68719476736L;
                        iB3 = b("accessibility_floating_menu_icon_type");
                        if (iB3 == 0) {
                            j3 = 274877906944L;
                        } else {
                            if (iB3 == 1) {
                                return j6;
                            }
                            j3 = 549755813888L;
                        }
                        return j6 | j3;
                    }
                    j6 |= j4;
                    iB3 = b("accessibility_floating_menu_icon_type");
                    if (iB3 == 0) {
                        j3 = 274877906944L;
                    } else {
                        if (iB3 == 1) {
                            return j6;
                        }
                        j3 = 549755813888L;
                    }
                    return j6 | j3;
                }
                j6 |= j5;
                iB2 = b("accessibility_floating_menu_size");
                if (iB2 == 0) {
                    if (iB2 == 1) {
                    }
                    iB3 = b("accessibility_floating_menu_icon_type");
                    if (iB3 == 0) {
                        j3 = 274877906944L;
                    } else {
                        if (iB3 == 1) {
                            return j6;
                        }
                        j3 = 549755813888L;
                    }
                    return j6 | j3;
                }
                j6 |= j4;
                iB3 = b("accessibility_floating_menu_icon_type");
                if (iB3 == 0) {
                    j3 = 274877906944L;
                } else {
                    if (iB3 == 1) {
                        return j6;
                    }
                    j3 = 549755813888L;
                }
                return j6 | j3;
            }
            j2 = 4294967296L;
        }
        j6 |= j2;
        iB = b("accessibility_button_mode");
        if (iB == 0) {
            if (iB == 1) {
            }
            iB2 = b("accessibility_floating_menu_size");
            if (iB2 == 0) {
                if (iB2 == 1) {
                }
                iB3 = b("accessibility_floating_menu_icon_type");
                if (iB3 == 0) {
                    j3 = 274877906944L;
                } else {
                    if (iB3 == 1) {
                        return j6;
                    }
                    j3 = 549755813888L;
                }
                return j6 | j3;
            }
            j6 |= j4;
            iB3 = b("accessibility_floating_menu_icon_type");
            if (iB3 == 0) {
                j3 = 274877906944L;
            } else {
                if (iB3 == 1) {
                    return j6;
                }
                j3 = 549755813888L;
            }
            return j6 | j3;
        }
        j6 |= j5;
        iB2 = b("accessibility_floating_menu_size");
        if (iB2 == 0) {
            if (iB2 == 1) {
            }
            iB3 = b("accessibility_floating_menu_icon_type");
            if (iB3 == 0) {
                j3 = 274877906944L;
            } else {
                if (iB3 == 1) {
                    return j6;
                }
                j3 = 549755813888L;
            }
            return j6 | j3;
        }
        j6 |= j4;
        iB3 = b("accessibility_floating_menu_icon_type");
        if (iB3 == 0) {
            j3 = 274877906944L;
        } else {
            if (iB3 == 1) {
                return j6;
            }
            j3 = 549755813888L;
        }
        return j6 | j3;
    }

    private String g() {
        int orientation = AppLovinSdkUtils.getOrientation(this.f219c);
        if (orientation == 1) {
            return "portrait";
        }
        return orientation == 2 ? "landscape" : "none";
    }

    private c h() {
        c cVar = new c();
        Intent intentRegisterReceiver = this.f219c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1;
        int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra <= 0 || intExtra2 <= 0) {
            cVar.f221b = -1;
        } else {
            cVar.f221b = (int) ((intExtra / intExtra2) * 100.0f);
        }
        cVar.a = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
        cVar.f222c = Boolean.valueOf(Settings.Global.getInt(this.f219c.getContentResolver(), "stay_on_while_plugged_in", -1) > 0);
        return cVar;
    }

    private String i() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f219c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f218b.a("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    private String k() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f219c.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    private String l() {
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://"));
        ResolveInfo resolveInfoResolveActivity = this.f219c.getPackageManager().resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            k = activityInfo.packageName;
        }
        return k;
    }

    private String m() {
        Point pointB = com.applovin.impl.k0.b(this.f219c);
        int i = pointB.x;
        int i2 = pointB.y;
        int iC = a7.c(this.f219c);
        return ((i <= i2 || !(iC == 0 || iC == 2)) && (i2 <= i || !(iC == 1 || iC == 3))) ? b(iC) : a(iC);
    }

    private Float p() {
        Float f = (Float) this.a.a(l4.Q3);
        Float fB = this.a.q().b();
        if (fB != null) {
            return Float.valueOf(fB.floatValue() * f.floatValue());
        }
        return null;
    }

    private float q() {
        try {
            return Settings.System.getFloat(this.f219c.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e) {
            if (!o.a()) {
                return -1.0f;
            }
            this.f218b.a("DataCollector", "Error collecting font scale", e);
            return -1.0f;
        }
    }

    private boolean r() {
        SensorManager sensorManager = (SensorManager) this.f219c.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    private Map s() {
        HashMap map = new HashMap();
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.a.r0().g(), map);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.a.r0().j(), map);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.a.r0().c(), map);
        return map;
    }

    private Boolean t() {
        AudioManager audioManager = (AudioManager) this.f219c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isMusicActive());
    }

    private Boolean u() {
        AudioManager audioManager = (AudioManager) this.f219c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    private String v() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f219c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(0, Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f218b.a("DataCollector", "Unable to collect mobile country code", th);
            return "";
        }
    }

    private String w() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f219c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f218b.a("DataCollector", "Unable to collect mobile network code", th);
            return "";
        }
    }

    private String y() {
        AudioManager audioManager = (AudioManager) this.f219c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (com.applovin.impl.k0.e()) {
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                sb.append(audioDeviceInfo.getType());
                sb.append(",");
            }
        } else {
            if (audioManager.isWiredHeadsetOn()) {
                sb.append(3);
                sb.append(",");
            }
            if (audioManager.isBluetoothScoOn()) {
                sb.append(7);
                sb.append(",");
            }
            if (audioManager.isBluetoothA2dpOn()) {
                sb.append(8);
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string) && o.a()) {
            this.f218b.a("DataCollector", "No sound outputs detected");
        }
        return string;
    }

    private Map z() {
        PackageInfo packageInfo;
        HashMap map = new HashMap();
        PackageManager packageManager = this.f219c.getPackageManager();
        ApplicationInfo applicationInfo = this.f219c.getApplicationInfo();
        long jLastModified = new File(applicationInfo.sourceDir).lastModified();
        try {
            packageInfo = packageManager.getPackageInfo(this.f219c.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        String strA = a(applicationInfo.packageName, packageManager, this.a);
        map.put("app_name", packageManager.getApplicationLabel(applicationInfo));
        map.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        map.put("app_version_code", Integer.valueOf(packageInfo != null ? packageInfo.versionCode : -1));
        if (strA == null) {
            strA = "";
        }
        map.put("installer_name", strA);
        map.put("tg", z6.a(this.a));
        map.put("debug", Boolean.valueOf(a7.c(this.a)));
        map.put("ia", Long.valueOf(jLastModified));
        map.put("alts_ms", Long.valueOf(k.n()));
        map.put("session_id", this.a.m0().getSessionId());
        map.put("j8", Boolean.valueOf(k.F0()));
        map.put("ps_tpg", Boolean.valueOf(e4.d(this.f219c)));
        map.put("ps_apg", Boolean.valueOf(e4.b(this.f219c)));
        map.put("ps_capg", Boolean.valueOf(e4.c(this.f219c)));
        map.put("ps_aipg", Boolean.valueOf(e4.a(this.f219c)));
        k kVar = this.a;
        n4 n4Var = n4.h;
        Long l2 = (Long) kVar.a(n4Var);
        if (l2 != null) {
            map.put("ia_v2", l2);
        } else {
            this.a.b(n4Var, Long.valueOf(jLastModified));
        }
        map.put("sdk_version", AppLovinSdk.VERSION);
        map.put("omid_sdk_version", this.a.d0().c());
        CollectionUtils.putStringIfValid("ad_review_sdk_version", com.applovin.impl.i.b(), map);
        map.put("api_did", this.a.a(l4.f));
        map.put("first_install_v3_ms", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : "");
        CollectionUtils.putLongIfValid("last_launch_ms", this.a.M(), map);
        CollectionUtils.putLongIfValid("app_launch_count", Long.valueOf(this.a.N()), map);
        map.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        if (com.applovin.impl.k0.f()) {
            map.put("min_sdk", Integer.valueOf(applicationInfo.minSdkVersion));
        }
        if (this.a.H0()) {
            map.put("unity_version", a7.a(this.a.n0()));
        }
        return map;
    }

    public Map D() {
        Map map = CollectionUtils.map(this.f);
        String str = StringUtils.isValidString(j) ? j : this.f219c.getApplicationInfo().packageName;
        map.put("package_name", str);
        map.put("vz", StringUtils.toShortSHA1Hash(str));
        map.put("first_install", Boolean.valueOf(this.a.C0()));
        map.put("first_install_v2", Boolean.valueOf(!this.a.z0()));
        map.put("test_ads", Boolean.valueOf(this.g));
        map.put("test_mode", Integer.valueOf(this.a.s0().c() ? 1 : 0));
        map.put("muted", Boolean.valueOf(this.a.n0().isMuted()));
        if (((Boolean) this.a.a(l4.q3)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.a.w0().e(), map);
        }
        if (((Boolean) this.a.a(l4.t3)).booleanValue()) {
            map.put("compass_random_token", this.a.v());
        }
        if (((Boolean) this.a.a(l4.v3)).booleanValue()) {
            map.put("applovin_random_token", this.a.h0());
        }
        if (((Boolean) this.a.a(l4.z3)).booleanValue()) {
            map.put("art", this.a.s());
        }
        map.putAll(s());
        if (this.a.g0() != null) {
            CollectionUtils.putJsonArrayIfValid("ps_topics", this.a.g0().a(), map);
        }
        CollectionUtils.putStringIfValid("template_browser_package_name", (String) this.a.p0().a(n4.N, null), map);
        return map;
    }

    public b E() {
        return (b) m.get();
    }

    public String F() {
        String strEncodeToString = Base64.encodeToString(new JSONObject(J()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.a.a(l4.N4)).booleanValue() ? i4.b(strEncodeToString, a7.a(this.a), i4.a.a(((Integer) this.a.a(l4.O4)).intValue()), this.a.i0(), this.a) : strEncodeToString;
    }

    public Long H() {
        return this.h;
    }

    public String I() {
        ActivityManager activityManager = (ActivityManager) this.f219c.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        return activityManager.getDeviceConfigurationInfo().getGlEsVersion();
    }

    public Map K() {
        return CollectionUtils.map(this.f);
    }

    public Map L() {
        return CollectionUtils.map(this.d);
    }

    public boolean R() {
        return this.g;
    }

    public void T() {
        r5 r5VarQ0 = this.a.q0();
        c5 c5Var = new c5(this.a, new a());
        r5.b bVar = r5.b.OTHER;
        r5VarQ0.a((w4) c5Var, bVar);
        this.a.q0().a((w4) new f6(this.a, true, "setDeviceVolume", new w0(this)), bVar);
    }

    public void U() {
        synchronized (this.e) {
            a(this.d);
        }
    }

    public void a(Long l2) {
        this.h = l2;
    }

    public Map e() {
        HashMap map = new HashMap();
        map.put("sc", this.a.a(l4.l));
        map.put("sc2", this.a.a(l4.m));
        map.put("sc3", this.a.a(l4.n));
        map.put("server_installed_at", this.a.a(l4.o));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.a.a(n4.F), map);
        return map;
    }

    public com.applovin.impl.u.a f() {
        com.applovin.impl.u.a aVarB = com.applovin.impl.u.b(this.f219c);
        if (aVarB == null) {
            return new com.applovin.impl.u.a();
        }
        if (((Boolean) this.a.a(l4.o3)).booleanValue()) {
            if (aVarB.c() && !((Boolean) this.a.a(l4.n3)).booleanValue()) {
                aVarB.a("");
            }
            l.set(aVarB);
        } else {
            aVarB = new com.applovin.impl.u.a();
        }
        List testDeviceAdvertisingIds = this.a.K() != null ? this.a.K().getTestDeviceAdvertisingIds() : null;
        if (testDeviceAdvertisingIds != null) {
            String strA = aVarB.a();
            if (StringUtils.isValidString(strA)) {
                this.g = testDeviceAdvertisingIds.contains(strA);
            }
            b bVarE = E();
            String str = bVarE != null ? bVarE.a : null;
            if (StringUtils.isValidString(str)) {
                this.g = testDeviceAdvertisingIds.contains(str) | this.g;
            }
        } else {
            this.g = false;
        }
        return aVarB;
    }

    public Map j() {
        HashMap map = new HashMap();
        CollectionUtils.putLongIfValid("network_throughput_kbps", H(), map);
        com.applovin.impl.m0.d dVarA = this.a.x().a();
        if (dVarA != null) {
            map.put("lrm_ts_ms", String.valueOf(dVarA.c()));
            map.put("lrm_url", dVarA.d());
            map.put("lrm_ct_ms", String.valueOf(dVarA.a()));
            map.put("lrm_rs", String.valueOf(dVarA.b()));
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public String x() {
        return AppLovinSdkUtils.isFireOS(this.f219c) ? "fireos" : "android";
    }

    public l(k kVar) {
        if (kVar != null) {
            this.a = kVar;
            this.f218b = kVar.O();
            this.f219c = k.o();
            this.d = A();
            this.f = z();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private double B() {
        return Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d) / 10.0d;
    }

    private JSONArray M() {
        if (com.applovin.impl.k0.d()) {
            return CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS);
        }
        JSONArray jSONArray = new JSONArray();
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI);
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI2);
        return jSONArray;
    }

    private boolean O() {
        ConnectivityManager connectivityManager;
        if (com.applovin.impl.k0.f() && (connectivityManager = (ConnectivityManager) this.f219c.getSystemService("connectivity")) != null) {
            try {
                if (connectivityManager.getRestrictBackgroundStatus() != 3) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("DataCollector", "Unable to collect constrained network info.", th);
                }
            }
        }
        return false;
    }

    private Boolean Q() {
        if (!com.applovin.impl.k0.g()) {
            return null;
        }
        return Boolean.valueOf(v0.a(this.f219c.getResources().getConfiguration()));
    }

    private String o() {
        if (!com.applovin.impl.k0.f()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            LocaleList locales = this.f219c.getResources().getConfiguration().getLocales();
            for (int i = 0; i < locales.size(); i++) {
                sb.append(locales.get(i));
                sb.append(",");
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        this.a.q0().a((w4) new f6(this.a, ((Boolean) this.a.a(l4.D3)).booleanValue(), "DataCollector", new x0(this, appLovinBidTokenCollectionListener)), r5.b.CORE);
    }

    private String c(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
            for (int i2 = 9; i2 >= 0; i2--) {
                cArr[i] = (char) (cArr[i] ^ iArr[i2]);
            }
        }
        return new String(cArr);
    }

    public Map a(Map map, boolean z, boolean z2) {
        HashMap map2 = new HashMap(64);
        Map mapA = a(z);
        Map mapD = D();
        Map mapJ = j();
        Map mapK0 = this.a.k0();
        if (z2) {
            map2.put("device_info", mapA);
            map2.put("app_info", mapD);
            if (mapJ != null) {
                map2.put("connection_info", mapJ);
            }
            if (map != null) {
                map2.put("ad_info", map);
            }
            if (!CollectionUtils.isEmpty(mapK0)) {
                map2.put("segments", mapK0);
            }
        } else {
            map2.putAll(mapA);
            map2.putAll(mapD);
            if (mapJ != null) {
                map2.putAll(mapJ);
            }
            if (map != null) {
                map2.putAll(map);
            }
            if (!CollectionUtils.isEmpty(mapK0)) {
                map2.putAll(mapK0);
            }
        }
        map2.put("accept", "custom_size,launch_app,video");
        map2.put("format", "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.a.V(), map2);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.a.D(), map2);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.a.a(l4.B3), map2);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.a.t0()), map2);
        if (!((Boolean) this.a.a(l4.L4)).booleanValue()) {
            map2.put("sdk_key", this.a.i0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.a.r(), map2);
        map2.putAll(e());
        map2.put("rid", UUID.randomUUID().toString());
        return map2;
    }

    private int b(String str) {
        try {
            return Settings.Secure.getInt(this.f219c.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private boolean b() {
        String str = Build.TAGS;
        return str != null && str.contains(c("lz}$blpz"));
    }

    public Map a(boolean z) {
        Map map;
        synchronized (this.e) {
            map = CollectionUtils.map(this.d);
        }
        return a(map, z);
    }

    private void a(Map map) {
        JSONArray jSONArrayC;
        if (((Boolean) this.a.a(l4.K3)).booleanValue() && !map.containsKey("af")) {
            map.put("af", Long.valueOf(d()));
        }
        if (((Boolean) this.a.a(l4.L3)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(q()));
        }
        if (((Boolean) this.a.a(l4.S3)).booleanValue() && a7.d(this.a)) {
            a8.a(this.a);
        }
        if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
            a8.b(this.a);
        }
        if (((Boolean) this.a.a(l4.R3)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.a.a(l4.N3)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(O()));
        }
        map.put("is_pc", Boolean.valueOf(P()));
        if (((Boolean) this.a.a(l4.f4)).booleanValue()) {
            CollectionUtils.putStringIfValid("oglv", I(), map);
        }
        if (((Boolean) this.a.a(l4.g6)).booleanValue()) {
            CollectionUtils.putStringIfValid("dbpn", l(), map);
        }
        if (!((Boolean) this.a.a(l4.h6)).booleanValue() || map.containsKey("video_decoders") || (jSONArrayC = C()) == null || jSONArrayC.length() <= 0) {
            return;
        }
        map.put("video_decoders", jSONArrayC);
    }

    private Map a(Map map, boolean z) {
        com.applovin.impl.u.a aVarF;
        PowerManager powerManager;
        Map map2 = CollectionUtils.map(map);
        Point pointB = com.applovin.impl.k0.b(this.f219c);
        map2.put("dx", Integer.valueOf(pointB.x));
        map2.put("dy", Integer.valueOf(pointB.y));
        DisplayMetrics displayMetrics = this.f219c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map2.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow(pointB.x, 2.0d) + Math.pow(pointB.y, 2.0d)) / ((double) displayMetrics.xdpi)));
        }
        map2.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.f219c)));
        if (z) {
            aVarF = (com.applovin.impl.u.a) l.get();
            if (aVarF != null) {
                T();
            } else if (a7.h()) {
                aVarF = new com.applovin.impl.u.a();
                map2.put("inc", Boolean.TRUE);
            } else {
                aVarF = f();
            }
        } else {
            aVarF = f();
        }
        String strA = aVarF.a();
        if (StringUtils.isValidString(strA)) {
            map2.put("idfa", strA);
        }
        map2.put("dnt", Boolean.valueOf(aVarF.c()));
        map2.put("dnt_code", aVarF.b().b());
        b bVar = (b) m.get();
        if (((Boolean) this.a.a(l4.p3)).booleanValue() && bVar != null) {
            map2.put("idfv", bVar.a);
            map2.put("idfv_scope", Integer.valueOf(bVar.f220b));
        }
        Boolean boolB = com.applovin.impl.l0.b().b(this.f219c);
        if (boolB != null) {
            map2.put("huc", boolB);
        }
        Boolean boolB2 = com.applovin.impl.l0.c().b(this.f219c);
        if (boolB2 != null) {
            map2.put("aru", boolB2);
        }
        Boolean boolB3 = com.applovin.impl.l0.a().b(this.f219c);
        if (boolB3 != null) {
            map2.put("dns", boolB3);
        }
        if (((Boolean) this.a.a(l4.E3)).booleanValue()) {
            c cVarH = h();
            CollectionUtils.putIntegerIfValid("act", Integer.valueOf(cVarH.a), map2);
            CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(cVarH.f221b), map2);
            CollectionUtils.putBooleanIfValid("sowpie", cVarH.f222c, map2);
        }
        if (((Boolean) this.a.a(l4.M3)).booleanValue()) {
            map2.put("mtl", Integer.valueOf(this.a.m0().getLastTrimMemoryLevel()));
        }
        if (((Boolean) this.a.a(l4.P3)).booleanValue()) {
            map2.put("adr", Boolean.valueOf(N()));
        }
        Float fP = z ? (Float) this.i.get() : p();
        if (fP != null) {
            map2.put("volume", fP);
        }
        CollectionUtils.putBooleanIfValid("ma", t(), map2);
        CollectionUtils.putBooleanIfValid("spo", u(), map2);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.a.m0().isApplicationPaused()), map2);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.a.m0().getAppEnteredForegroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.a.m0().getAppEnteredBackgroundTimeMillis()), map2);
        try {
            map2.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.f219c.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e) {
            if (o.a()) {
                this.f218b.a("DataCollector", "Unable to collect screen brightness", e);
            }
        }
        if (((Boolean) this.a.a(l4.S3)).booleanValue() && a7.d(this.a)) {
            a8.a(this.a);
            String strA2 = a8.a();
            if (StringUtils.isValidString(strA2)) {
                map2.put("ua", strA2);
            }
        }
        if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
            a8.b(this.a);
            CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(a8.d()), map2);
            CollectionUtils.putStringIfValid("wvv", a8.c(), map2);
            CollectionUtils.putStringIfValid("wvpn", a8.b(), map2);
        }
        if (((Boolean) this.a.a(l4.G3)).booleanValue()) {
            try {
                map2.put("fs", Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put("fs", -1);
                map2.put("tds", -1);
                if (o.a()) {
                    this.f218b.a("DataCollector", "Unable to collect total & free space.", th);
                }
            }
        }
        if (((Boolean) this.a.a(l4.H3)).booleanValue()) {
            ActivityManager.MemoryInfo memoryInfoA = a7.a((ActivityManager) this.f219c.getSystemService("activity"));
            if (memoryInfoA != null) {
                map2.put("fm", Long.valueOf(memoryInfoA.availMem));
                map2.put("tm", Long.valueOf(memoryInfoA.totalMem));
                map2.put("lmt", Long.valueOf(memoryInfoA.threshold));
                map2.put("lm", Boolean.valueOf(memoryInfoA.lowMemory));
            } else {
                map2.put("fm", -1);
                map2.put("tm", -1);
                map2.put("lmt", -1);
            }
        }
        if (((Boolean) this.a.a(l4.I3)).booleanValue() && com.applovin.impl.k0.a("android.permission.READ_PHONE_STATE", this.f219c) && com.applovin.impl.k0.f()) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.f219c.getSystemService("phone")).getDataNetworkType()));
        }
        if (((Boolean) this.a.a(l4.F3)).booleanValue()) {
            String strY = y();
            if (!TextUtils.isEmpty(strY)) {
                map2.put("so", strY);
            }
        }
        map2.put("device_orientation", m());
        map2.put("orientation_lock", g());
        if (((Boolean) this.a.a(l4.J3)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(a7.j()));
        }
        if (com.applovin.impl.k0.d() && (powerManager = (PowerManager) this.f219c.getSystemService("power")) != null) {
            map2.put("lpm", Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.a.a(l4.U3)).booleanValue() && this.a.l0() != null) {
            map2.put("da", Float.valueOf(this.a.l0().a()));
        }
        if (((Boolean) this.a.a(l4.V3)).booleanValue() && this.a.l0() != null) {
            map2.put("dm", Float.valueOf(this.a.l0().b()));
        }
        map2.put("mute_switch", Integer.valueOf(this.a.q().c()));
        map2.put("network", com.applovin.impl.n0.g(this.a));
        String strO = o();
        if (StringUtils.isValidString(strO)) {
            map2.put("kb", strO);
        }
        ArrayService arrayServiceP = this.a.p();
        if (arrayServiceP.isAppHubInstalled()) {
            if (arrayServiceP.getIsDirectDownloadEnabled() != null) {
                map2.put("ah_dd_enabled", arrayServiceP.getIsDirectDownloadEnabled());
            }
            map2.put("ah_sdk_version_code", Long.valueOf(arrayServiceP.getAppHubVersionCode()));
            map2.put("ah_random_user_token", StringUtils.emptyIfNull(arrayServiceP.getRandomUserToken()));
            map2.put("ah_sdk_package_name", StringUtils.emptyIfNull(arrayServiceP.getAppHubPackageName()));
        }
        return map2;
    }

    public static void a(com.applovin.impl.u.a aVar) {
        l.set(aVar);
    }

    public static void a(b bVar) {
        m.set(bVar);
    }

    public static void a(String str, k kVar) {
        String strA = a(k.o().getApplicationInfo().packageName, k.o().getPackageManager(), kVar);
        List listC = kVar.c(l4.q6);
        if (!StringUtils.isValidString(strA) || listC.contains(strA)) {
            j = str;
        }
    }

    private boolean a(String str) {
        return b(str) == 1;
    }

    private static String a(String str, PackageManager packageManager, k kVar) {
        try {
            if (((Boolean) kVar.a(l4.l4)).booleanValue() && com.applovin.impl.k0.b()) {
                return s0.a(packageManager, str).getInstallingPackageName();
            }
            return packageManager.getInstallerPackageName(str);
        } catch (Throwable th) {
            kVar.E().a("DataCollector", "getInstallerName", th);
            return null;
        }
    }
}
