package e5;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MimeTypes.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class n {
    public static final ArrayList<a> a = new ArrayList<>();

    /* JADX INFO: compiled from: MimeTypes.java */
    public static final class a {
        public final String a;
        public final String b;
        public final int c;
    }

    public static boolean a(@Nullable String str) {
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/opus":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            default:
                return false;
        }
    }

    @Nullable
    public static String b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : h0.w0(str)) {
            String strE = e(str2);
            if (strE != null && l(strE)) {
                return strE;
            }
        }
        return null;
    }

    @Nullable
    public static String e(@Nullable String str) {
        String strF = null;
        if (str == null) {
            return null;
        }
        String strB0 = h0.B0(str.trim());
        if (strB0.startsWith("avc1") || strB0.startsWith("avc3")) {
            return "video/avc";
        }
        if (strB0.startsWith("hev1") || strB0.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strB0.startsWith("dvav") || strB0.startsWith("dva1") || strB0.startsWith("dvhe") || strB0.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strB0.startsWith("av01")) {
            return "video/av01";
        }
        if (strB0.startsWith("vp9") || strB0.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strB0.startsWith("vp8") || strB0.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strB0.startsWith("mp4a")) {
            if (strB0.startsWith("mp4a.")) {
                String strSubstring = strB0.substring(5);
                if (strSubstring.length() >= 2) {
                    try {
                        strF = f(Integer.parseInt(h0.D0(strSubstring.substring(0, 2)), 16));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return strF == null ? "audio/mp4a-latm" : strF;
        }
        if (strB0.startsWith("ac-3") || strB0.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strB0.startsWith("ec-3") || strB0.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strB0.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strB0.startsWith("ac-4") || strB0.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strB0.startsWith("dtsc") || strB0.startsWith("dtse")) {
            return "audio/vnd.dts";
        }
        if (strB0.startsWith("dtsh") || strB0.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strB0.startsWith("opus")) {
            return "audio/opus";
        }
        if (strB0.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strB0.startsWith("flac")) {
            return "audio/flac";
        }
        if (strB0.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        return strB0.startsWith("wvtt") ? "text/vtt" : c(strB0);
    }

    @Nullable
    public static String f(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case ERROR_REASON_NO_CONNECTION_VALUE:
            case ERROR_REASON_BAD_CONTENT_VALUE:
                return "video/mpeg2";
            case ERROR_REASON_TIMEOUT_VALUE:
            case ERROR_REASON_NO_CONTENT_VALUE:
            case ERROR_REASON_HANDLED_EXCEPTION_VALUE:
                return "audio/mp4a-latm";
            case ERROR_REASON_WAS_CLOSED_VALUE:
            case ERROR_REASON_WAS_EXPIRED_VALUE:
                return "audio/mpeg";
            case ERROR_REASON_WAS_DESTROYED_VALUE:
                return "video/mpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    @Nullable
    public static String g(@Nullable String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    @Nullable
    public static String k(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : h0.w0(str)) {
            String strE = e(str2);
            if (strE != null && n(strE)) {
                return strE;
            }
        }
        return null;
    }

    @Nullable
    public static String c(String str) {
        int size = a.size();
        for (int i = 0; i < size; i++) {
            a aVar = a.get(i);
            if (str.startsWith(aVar.b)) {
                return aVar.a;
            }
        }
        return null;
    }

    public static int i(String str) {
        int size = a.size();
        for (int i = 0; i < size; i++) {
            a aVar = a.get(i);
            if (str.equals(aVar.a)) {
                return aVar.c;
            }
        }
        return -1;
    }

    public static int d(String str) {
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static int h(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (l(str)) {
            return 1;
        }
        if (n(str)) {
            return 2;
        }
        if (!m(str) && !"application/cea-608".equals(str) && !"application/cea-708".equals(str) && !"application/x-mp4-cea-608".equals(str) && !"application/x-subrip".equals(str) && !"application/ttml+xml".equals(str) && !"application/x-quicktime-tx3g".equals(str) && !"application/x-mp4-vtt".equals(str) && !"application/x-rawcc".equals(str) && !"application/vobsub".equals(str) && !"application/pgs".equals(str) && !"application/dvbsubs".equals(str)) {
            if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str)) {
                if ("application/x-camera-motion".equals(str)) {
                    return 5;
                }
                return i(str);
            }
            return 4;
        }
        return 3;
    }

    public static int j(String str) {
        return h(e(str));
    }

    public static boolean l(@Nullable String str) {
        return "audio".equals(g(str));
    }

    public static boolean m(@Nullable String str) {
        return "text".equals(g(str));
    }

    public static boolean n(@Nullable String str) {
        return "video".equals(g(str));
    }
}
