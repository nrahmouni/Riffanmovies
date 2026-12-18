package com.safedk.android.utils;

import android.os.SystemClock;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f {
    private static final String aN = "(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)<TAG_NAME>[\\s\\S]*?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)([\\s\\S]*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)<TAG_NAME>(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f35e = "RegexFactory";
    private static final String f = "(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)";
    private static final String g = "(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f36h = "(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)";
    private static final String i = "(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)";
    private static final String j = "(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?";
    private static final String k = "(?:\\\\+x3D|%3d|=)";
    private static final String l = "(?:\\\\+x2B|%2b|\\+)";
    private static final String m = "[\\s\\S]*?";
    private static final String n = "(?:%26|\\\\+x26|&)";
    private static final String o = "(?:%24|\\\\+x24|$)";
    private static final String p = "(?:%21|\\\\+x21|!)";
    private static final String q = "(?:%5B|\\\\+x5B|\\[|\\\\n)";
    private static final String r = "(?:%5D|\\\\+x5D|\\])";
    private static final String s = "\\)";
    private static Pattern t = null;
    private static Pattern u = null;
    private static Pattern v = null;
    private static Pattern w = null;
    private static Pattern x = null;
    private static Pattern y = null;
    private static Pattern z = null;
    private static Pattern A = null;
    private static Pattern B = null;
    private static Pattern C = null;
    private static Pattern D = null;
    private static Pattern E = null;
    private static Pattern F = null;
    private static Pattern G = null;
    private static Pattern H = null;
    private static Pattern I = null;
    private static Pattern J = null;
    private static Pattern K = null;
    private static Pattern L = null;
    private static Pattern M = null;
    private static Pattern N = null;
    private static Pattern O = null;
    private static Pattern P = null;
    private static Pattern Q = null;
    private static Pattern R = null;
    private static Pattern S = null;
    private static Pattern T = null;
    private static Pattern U = null;
    private static Pattern V = null;
    private static Pattern W = null;
    private static Pattern X = null;
    private static Pattern Y = null;
    private static Pattern Z = null;
    private static Pattern aa = null;
    private static Pattern ab = null;
    private static Pattern ac = null;
    private static Pattern ad = null;
    private static Pattern ae = null;
    private static Pattern af = null;
    private static Pattern ag = null;
    private static Pattern ah = null;
    private static Pattern ai = null;
    private static Pattern aj = null;
    private static Pattern ak = null;
    private static Pattern al = null;
    private static Pattern am = null;
    private static Pattern an = null;
    private static Pattern ao = null;
    private static Pattern ap = null;
    private static Pattern aq = null;
    private static Pattern ar = null;
    private static Pattern as = null;
    private static Pattern at = null;
    private static Pattern au = null;
    private static Pattern av = null;
    private static Pattern aw = null;
    private static Pattern ax = null;
    private static Pattern ay = null;
    private static Pattern az = null;
    private static Pattern aA = null;
    private static Pattern aB = null;
    private static Pattern aC = null;
    private static Pattern aD = null;
    private static Pattern aE = null;
    private static Pattern aF = null;
    private static Pattern aG = null;
    private static Pattern aH = null;
    private static Pattern aI = null;
    private static Pattern aJ = null;
    private static Pattern aK = null;
    private static Pattern aL = null;
    private static Pattern aM = null;
    private static Pattern aO = null;
    private static Pattern aP = null;
    private static Pattern aQ = null;
    private static Pattern aR = null;
    private static Pattern aS = null;
    private static Pattern aT = null;
    private static Pattern aU = null;
    private static Pattern aV = null;
    private static Pattern aW = null;
    private static Pattern aX = null;
    private static Pattern aY = null;
    private static Pattern aZ = null;
    private static Pattern ba = null;
    private static Pattern bb = null;
    private static Pattern bc = null;
    public static Pattern a = null;
    public static Pattern b = null;
    public static Pattern c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Pattern f34d = null;
    private static Pattern bd = null;
    private static Pattern be = null;
    private static Pattern bf = null;
    private static f bg = null;

    public static f a() {
        return bg;
    }

    public static Pattern b() {
        if (b == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            b = Pattern.compile("VAST.*/VAST", 2);
            Logger.d(f35e, "Regex VAST_FAST_VAST_BLOCK_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return b;
    }

    public static Pattern c() {
        if (a == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a = Pattern.compile(a("VAST"), 2);
            Logger.d(f35e, "Regex VAST_BLOCK_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return a;
    }

    public static Pattern d() {
        if (bc == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            bc = Pattern.compile(a("Impression"), 2);
            Logger.d(f35e, "Regex VAST_IMPRESSION_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return bc;
    }

    public static Pattern e() {
        if (bb == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            bb = Pattern.compile(a("CompanionClickTracking"), 2);
            Logger.d(f35e, "Regex VAST_COMPANION_CLICK_TRACKING_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return bb;
    }

    public static Pattern f() {
        if (ba == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ba = Pattern.compile(a("ClickTracking"), 2);
            Logger.d(f35e, "Regex VAST_CLICK_TRACKING_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ba;
    }

    public static Pattern g() {
        if (aZ == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aZ = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Tracking(?:[\\s]|%20)event(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)([\\s\\S]*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Tracking(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 2);
            Logger.d(f35e, "Regex VAST_VIDEO_TRACKING_EVENT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aZ;
    }

    public static Pattern h() {
        if (aY == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aY = Pattern.compile(a("AdParameters"), 2);
            Logger.d(f35e, "Regex VAST_AD_PARAMETERS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aY;
    }

    public static Pattern i() {
        if (aX == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aX = Pattern.compile(a("HTMLResource"), 2);
            Logger.d(f35e, "Regex VAST_HTML_RESOURCE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aX;
    }

    public static Pattern j() {
        if (aW == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aW = Pattern.compile(a("IFrameResource"), 2);
            Logger.d(f35e, "Regex VAST_IFRAME_RESOURCE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aW;
    }

    public static Pattern k() {
        if (aV == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aV = Pattern.compile(a("StaticResource"), 2);
            Logger.d(f35e, "Regex VAST_STATIC_RESOURCE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aV;
    }

    public static Pattern l() {
        if (aU == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aU = Pattern.compile(a("YouTubeVideoId"), 2);
            Logger.d(f35e, "Regex VAST_YOUTUBE_VIDEO initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aU;
    }

    public static Pattern m() {
        if (aT == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aT = Pattern.compile(a("VASTAdTagURI"), 2);
            Logger.d(f35e, "Regex VAST_VAST_AD_TAG_URI_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aT;
    }

    public static Pattern n() {
        if (aS == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aS = Pattern.compile(a("CompanionClickThrough"), 2);
            Logger.d(f35e, "Regex VAST_COMPANION_CLICK_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aS;
    }

    public static Pattern o() {
        if (aR == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aR = Pattern.compile("(apiFramework(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)VPAID(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)|type(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)application/javascript(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2);
            Logger.d(f35e, "Regex VAST_MEDIA_FILE_PATTERN_JS_APP_ATTRIBUTE initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aR;
    }

    public static Pattern p() {
        if (aQ == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aQ = Pattern.compile(aN.replaceFirst("<TAG_NAME>", "MediaFile[^s]").replace("<TAG_NAME>", "MediaFile"), 2);
            Logger.d(f35e, "Regex VAST_MEDIA_FILE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aQ;
    }

    public static Pattern q() {
        if (aP == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aP = Pattern.compile(a("ClickThrough"), 2);
            Logger.d(f35e, "Regex VAST_CLICK_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms, value = " + aP.toString());
        }
        return aP;
    }

    public static Pattern r() {
        if (aO == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aO = Pattern.compile(a("AdSystem"), 2);
            Logger.d(f35e, "Regex VAST_AD_SYSTEM_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aO;
    }

    public static Pattern s() {
        if (aM == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aM = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Creative[^s]?(?:id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([0-9]+)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))?.*?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)[\\s\\S]*?(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Creative(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 2);
            Logger.d(f35e, "Regex VAST_CREATIVE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aM;
    }

    public static Pattern t() {
        if (aL == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aL = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)((.*?)(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34);
            Logger.d(f35e, "Regex VAST_AD_ID_OPTIONAL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aL;
    }

    public static Pattern u() {
        if (aK == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aK = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Ad(?:(?: +|%20)id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34);
            Logger.d(f35e, "Regex VAST_AD_ID_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aK;
    }

    public static Pattern v() {
        if (aJ == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aJ = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Ad(?:(?: +|%20)id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)[\\s\\S]*?(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Ad(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34);
            Logger.d(f35e, "Regex VAST_AD_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aJ;
    }

    public static Pattern w() {
        if (aI == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aI = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:%21|\\\\+x21|!)(?:%5B|\\\\+x5B|\\[|\\\\n)CDATA(?:%5B|\\\\+x5B|\\[|\\\\n)([\\s\\S]*?)(?:%5D|\\\\+x5D|\\])(?:%5D|\\\\+x5D|\\])(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)");
            Logger.d(f35e, "Regex CDATA_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aI;
    }

    public static Pattern x() {
        if (aH == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aH = Pattern.compile("\\\\+u([0-9a-f]{4})");
            Logger.d(f35e, "Regex UNICODE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aH;
    }

    public static Pattern y() {
        if (aF == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aF = Pattern.compile("data:([a-zA-Z]*\\/[a-zA-Z1-9]*);?([\\s\\S]*?;)base64,([^\\\"\\')]*)");
            Logger.d(f35e, "Regex HTML_DATA_RESOURCES_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aF;
    }

    public static Pattern z() {
        if (aE == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aE = Pattern.compile("(https?:\\/\\/.*?).googlevideo.com\\/videoplayback");
            Logger.d(f35e, "Regex GOOGLE_VIDEO_DOMAIN_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aE;
    }

    public static Pattern A() {
        if (aD == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aD = Pattern.compile("(https?:\\\\*\\/\\\\*\\/.*?)(?:;frame-src|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)|(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)|(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)|\\s?(?:%5D|\\\\+x5D|\\]){2})");
            Logger.d(f35e, "Regex URL_RESOURCES_WITH_SPECIAL_CHARS initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aD;
    }

    public static Pattern B() {
        if (aB == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aB = Pattern.compile("\\\\x3c(?:!DOCTYPE(?:.?))html\\\\x3e(.*?)(\\\\x3c/html\\\\x3e)");
            Logger.d(f35e, "Regex UNICODE_ENCODED_HTML initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aB;
    }

    public static Pattern C() {
        if (aC == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aC = Pattern.compile("(?s)(<html>.+?</html>)|(%3Chtml%3E.+?%3C/html%3E)");
            Logger.d(f35e, "Regex HTML_CONTENT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aC;
    }

    public static Pattern D() {
        if (aA == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aA = Pattern.compile("((http|https|gmsg)(:|%3A)\\\\*(/|%2F)\\\\*(/|%2F).*?)(?:;frame-src| alt|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)|(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)|(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)|(?:%5B|\\\\+x5B|\\[|\\\\n)|(?:%5D|\\\\+x5D|\\])|\\)|[\n\r\t\\x{0001}-\\x{001f}\\x{fffd}])");
            Logger.d(f35e, "Regex URL_RESOURCES initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aA;
    }

    public static Pattern E() {
        if (ay == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ay = Pattern.compile("video_id(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;):[\\s]*(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2);
            Logger.d(f35e, "Regex ADMOB_VIDEOID_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ay;
    }

    public static Pattern F() {
        if (ax == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ax = Pattern.compile("creative_id(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;):[\\s]*(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2);
            Logger.d(f35e, "Regex ADMOB_CREATIVEID_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ax;
    }

    public static Pattern G() {
        if (aw == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aw = Pattern.compile("destination_url(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;):[\\s]*(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2);
            Logger.d(f35e, "Regex ADMOB_VIDEO_CLICKURL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aw;
    }

    public static Pattern H() {
        if (av == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            av = Pattern.compile("........VAST .*?AdSystem", 32);
            Logger.d(f35e, "Regex MULTI_VAST_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return av;
    }

    public static Pattern I() {
        if (au == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            au = Pattern.compile("pod.vast", 16);
            Logger.d(f35e, "Regex POD_VAST_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return au;
    }

    public static Pattern J() {
        if (at == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            at = Pattern.compile("VAST ", 16);
            Logger.d(f35e, "Regex VAST_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return at;
    }

    public static Pattern K() {
        if (as == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            as = Pattern.compile("ad_click_dest[\\s].*?=[\\s].*?\\\"([\\S].*?)\\\"");
            Logger.d(f35e, "Regex MRAID_URL_CLICK_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return as;
    }

    public static Pattern L() {
        if (ar == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ar = Pattern.compile("adUnitId='(.*?)'", 2);
            Logger.d(f35e, "Regex MAX_AD_VIEW_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ar;
    }

    public static Pattern M() {
        if (aq == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aq = Pattern.compile("[0-9]{2,3}\\.[0-9]{2,3}\\.[0-9]{2,3}\\.[0-9]{2,3}");
            Logger.d(f35e, "Regex IP_ADDRESS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aq;
    }

    public static Pattern N() {
        if (ap == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ap = Pattern.compile("publisher-app-icon\\s?\\{(.*?)background(-image)?:.*?url\\(\"\\s*(?<url>.*?)\"\\s*\\)(.*?)\\}", 34);
            Logger.d(f35e, "Regex PUBLISHER_APP_ICON_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ap;
    }

    public static Pattern O() {
        if (ao == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ao = Pattern.compile("<canvas\\sclass=\\\\?\\\"(\\S+?)\\send-frame");
            Logger.d(f35e, "Regex IMAGE_URL_CLASS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ao;
    }

    public static Pattern P() {
        if (an == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            an = Pattern.compile("description[^>]+>\\s*<span[^>]+>([^<]+)");
            Logger.d(f35e, "Regex DESCRIPTION_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return an;
    }

    public static Pattern Q() {
        if (am == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            am = Pattern.compile("headline[^>]+>\\s*<span[^>]+>([^<]+)");
            Logger.d(f35e, "Regex HEADLINE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return am;
    }

    public static Pattern R() {
        if (al == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            al = Pattern.compile("short-app-name[^>]+truncated[^>]+>\\s*<span[^>]+>([^<]+)");
            Logger.d(f35e, "Regex SHORT_APP_NAME_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return al;
    }

    public static Pattern S() {
        if (ak == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ak = Pattern.compile("<(?:canvas|svg)\\sclass=\\\\?\\\"(\\S+?)\\sendcard-app-icon");
            Logger.d(f35e, "Regex APP_ICON_CLASS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ak;
    }

    public static Pattern T() {
        if (aj == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aj = Pattern.compile("<div[^>]+podding-card[^>]*>");
            Logger.d(f35e, "Regex PODDING_CARD_DIV_CLASS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aj;
    }

    public static Pattern U() {
        if (ai == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ai = Pattern.compile("<div[^>]+\\sendcard[\\s>][^>]*>");
            Logger.d(f35e, "Regex ENDCARD_DIV_CLASS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ai;
    }

    public static Pattern V() {
        if (ah == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ah = Pattern.compile("\\/VAST(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos).+ytimg[^\"]+?\\/([^\\\"\\\\/]{11})\\/[^\"]+(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)");
            Logger.d(f35e, "Regex YOUTUBE_VIDEO_ID_PATTERN_2 initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ah;
    }

    public static Pattern W() {
        if (ag == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ag = Pattern.compile("\\/VAST(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)(?:[^,]+,){6}(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([^\\\"]{11})(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)");
            Logger.d(f35e, "Regex YOUTUBE_VIDEO_ID_PATTERN_1 initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ag;
    }

    public static Pattern X() {
        if (af == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            af = Pattern.compile("<meta([^>]+)\\sindex=\\\\?\\\"(\\d)\\\\?\\\"\\sname=\\\\?\\\"video_fields\\\\?\\\">");
            Logger.d(f35e, "Regex META_VIDEO_FIELDS_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return af;
    }

    public static Pattern Y() {
        if (ae == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ae = Pattern.compile("https://www\\.youtube\\.com/watch\\?v(\\\\x3d)(.*?)(\\\\x26)");
            Logger.d(f35e, "Regex YOUTUBE_VIDEO_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ae;
    }

    public static Pattern Z() {
        if (ad == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ad = Pattern.compile("Clickstring\\+([0-9])=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2);
            Logger.d(f35e, "Regex CLICK_STRING_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ad;
    }

    public static Pattern aa() {
        if (ac == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ac = Pattern.compile("<img[^>]*src=[\\\"']([^\\\"^']*)(.*)\\/>|image:url((.*))");
            Logger.d(f35e, "Regex AD_IMAGE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ac;
    }

    public static Pattern ab() {
        if (ab == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ab = Pattern.compile("is_rewarded_html5_playable[^}]*?true");
            Logger.d(f35e, "Regex PLAYABLE_FLAG_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return ab;
    }

    public static Pattern ac() {
        if (aa == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aa = Pattern.compile("survey_payload[\\'\\\"]\\s*:\\s*[\\'\\\"](.*?)[\\'\\\"]");
            Logger.d(f35e, "Regex SURVEY_TEXT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aa;
    }

    public static Pattern ad() {
        if (Z == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Z = Pattern.compile("<(?!script|head|link|meta)([a-zA-Z0-9]+)(?:\\s*[^>]*)>([^=\\/\\{\\+]+?)<\\/\\1>");
            Logger.d(f35e, "Regex INNER_TEXT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return Z;
    }

    public static Pattern ae() {
        if (Y == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Y = Pattern.compile("(?<!AdGroup\\+)Creative\\+ID\\+([0-9])=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2);
            Logger.d(f35e, "Regex CREATIVE_ID_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return Y;
    }

    public static Pattern af() {
        if (X == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            X = Pattern.compile("AdGroup\\+Creative\\+ID\\+([0-9])=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2);
            Logger.d(f35e, "Regex ADGROUP_CREATIVE_ID_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return X;
    }

    public static Pattern ag() {
        if (V == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            V = Pattern.compile("Landing\\+Page\\+([0-9])=(.*?)&", 2);
            Logger.d(f35e, "Regex LANDING_PAGE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return V;
    }

    public static Pattern ah() {
        if (W == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            W = Pattern.compile("destinationUrl: (?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2);
            Logger.d(f35e, "Regex DESTINATION_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms, value : " + W);
        }
        return W;
    }

    public static Pattern ai() {
        if (U == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            U = Pattern.compile("Creative\\+ID\\+([0-9])", 2);
            Logger.d(f35e, "Regex MULTIPLE_ADS_COUNT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return U;
    }

    public static Pattern aj() {
        if (Q == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Q = Pattern.compile("(src\\s*=\\s*['\\\"].*?\\/)([A-Za-z0-9]{8}_)(.*?['\\\"\\?])|(url\\(.*?\\/)([A-Za-z0-9]{8}_)(.*?[)\\?])", 2);
            Logger.d(f35e, "Regex DIRECTSOLD_CONTENT_SRC_REGEX_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return Q;
    }

    public static Pattern ak() {
        if (R == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            R = Pattern.compile("var[ ]+trackingUrl[ =]*['\"]([^'\"]*)['\"]", 2);
            Logger.d(f35e, "Regex TRACKING_URL_VAR_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return R;
    }

    public static Pattern al() {
        if (S == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            S = Pattern.compile("\"URL over\"[ ]href=\"(.*?)\"", 2);
            Logger.d(f35e, "Regex URL_OVER_HREF_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return S;
    }

    public static Pattern am() {
        if (T == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            T = Pattern.compile("href=\"(.*?)\"", 2);
            Logger.d(f35e, "Regex BANNER_HREF_CLICK_URL_PATTER initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return T;
    }

    public static Pattern an() {
        if (O == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            O = Pattern.compile("<video .*src=\"(\\S*?)\".*</video>");
            Logger.d(f35e, "Regex VIDEO_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return O;
    }

    public static Pattern ao() {
        if (P == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            P = Pattern.compile("<script .*id=\"ad-context\">(.*?)</script>");
            Logger.d(f35e, "Regex AD_CONTEXT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return P;
    }

    public static Pattern ap() {
        if (N == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            N = Pattern.compile("<span class=\"banner-description\">(.*?)</span>");
            Logger.d(f35e, "Regex BANNER_DESCRIPTION initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return N;
    }

    public static Pattern aq() {
        if (M == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            M = Pattern.compile("<span class=\"banner-title\">(.*?)</span>");
            Logger.d(f35e, "Regex BANNER_TITLE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return M;
    }

    public static Pattern ar() {
        if (L == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            L = Pattern.compile("!--(.*?)--");
            Logger.d(f35e, "Regex HTML_COMMENT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return L;
    }

    public static Pattern as() {
        if (J == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            J = Pattern.compile("clickUrl: '([^']+)'");
            Logger.d(f35e, "Regex PLAYABLE_CLICK_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return J;
    }

    public static Pattern at() {
        if (K == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            K = Pattern.compile("(market:[^'\"]+)['\"]");
            Logger.d(f35e, "Regex MARKET_APP_ID initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return K;
    }

    public static Pattern au() {
        if (t == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            t = Pattern.compile("<tns:Ad>([\\s\\S]*?)</tns:Ad>", 2);
            Logger.d(f35e, "Regex PATTERN_FYBER_VAST_CONTENT initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return t;
    }

    public static Pattern av() {
        if (u == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            u = Pattern.compile("<tns:AdNetwork Value=\"(.*?)\" />", 2);
            Logger.d(f35e, "Regex PATTERN_FYBER_VAST_CONTENT initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return u;
    }

    public static Pattern aw() {
        if (v == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            v = Pattern.compile("<meta name=\"inneractive-session\" content=\"([\\s\\S]*?)\" \\/>", 2);
            Logger.d(f35e, "Regex PATTERN_FYBER_HTML_AD_META_SESSION initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return v;
    }

    public static Pattern ax() {
        if (w == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            w = Pattern.compile("<meta name=\"inneractive-session\" content=\"([\\s\\S]*?)\" \\/>", 2);
            Logger.d(f35e, "Regex PATTERN_FYBER_HTML_AD_CONTENT_JS_CSS initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return w;
    }

    public static Pattern ay() {
        if (x == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            x = Pattern.compile("<a.*?id=\"liftoff-link\".*a>", 2);
            Logger.d(f35e, "Regex LIFTOFF_CLICK_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return x;
    }

    public static Pattern az() {
        if (y == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            y = Pattern.compile("videoSrc:%20%22(.*?)%22", 2);
            Logger.d(f35e, "Regex VIDEO_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return y;
    }

    public static Pattern aA() {
        if (z == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            z = Pattern.compile("<meta name=\"inneractive-session\" content=\"([\\s\\S]*?)\" \\/>", 2);
            Logger.d(f35e, "Regex HREF_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return z;
    }

    public static Pattern aB() {
        if (B == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            B = Pattern.compile("^[0-9a-f]*$");
            Logger.d(f35e, "Regex HASH_FILENAME_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return B;
    }

    public static Pattern aC() {
        if (A == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            A = Pattern.compile("event_payload\".*\"event_pl\":\"(.*?)\"", 34);
            Logger.d(f35e, "Regex EVENT_PAYLOAD_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return A;
    }

    public static Pattern aD() {
        if (C == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C = Pattern.compile("src=\\\\?\"([^\\\\\"]+)");
            Logger.d(f35e, "Regex SRC_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return C;
    }

    public static Pattern aE() {
        if (D == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            D = Pattern.compile("&lt;(img|IMG) (src|SRC)=&quot;(.*?)&quot;?(.*?)( style| STYLE|&gt;)");
            Logger.d(f35e, "Regex MRAID_IMG initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return D;
    }

    public static Pattern aF() {
        if (E == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            E = Pattern.compile("&lt;(a|A) (href|HREF)=&quot;(.*?)&quot;(&gt;| )");
            Logger.d(f35e, "Regex MRAID_ANCHOR_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return E;
    }

    public static Pattern aG() {
        if (F == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            F = Pattern.compile("pinpoint_url\\\":\\\"([^\\\"]+)\"");
            Logger.d(f35e, "Regex LIFTOFF_PINPOINT_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return F;
    }

    public static Pattern aH() {
        if (G == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            G = Pattern.compile("click_config\\\":\\{\\\"clickthrough_url\\\":\\{\\\"url\\\":\\\"([^\\\"]+)\\\"");
            Logger.d(f35e, "Regex LIFTOFF_CLICKTHROUGH_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return G;
    }

    public static Pattern aI() {
        if (I == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            I = Pattern.compile("\\{\\\"clickURLs\\\":\\{\\\"clickthroughURL\\\":\\{\\\"url\\\":\\\"([^\\\"]+)\\\"");
            Logger.d(f35e, "Regex LIFTOFF_PINPOINT_OUTER_ENV_CLICK_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return I;
    }

    public static Pattern aJ() {
        if (H == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            H = Pattern.compile("bidBundle\\\":\\\"([^\\\"]+)\\\"");
            Logger.d(f35e, "Regex LIFTOFF_BIDBUNDLE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return H;
    }

    public static String a(String str) {
        return aN.replace("<TAG_NAME>", str);
    }

    public static Pattern aK() {
        if (c == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c = Pattern.compile("trackingUrl = (\\'|\\\\\\\"|\\\")(.*?)(\\'|\\\\\\\"|\\\")(;| \\+)", 2);
            Logger.d(f35e, "Regex APPLOVIN_MRAID_CLICK_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return c;
    }

    public static Pattern aL() {
        if (bd == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            bd = Pattern.compile("OMG\\s+=\\s+.+\"clickUrl\".+?\"(.+?)\"");
            Logger.d(f35e, "Regex MINTEGRAL_DSP_MULTI_CLICK_URL initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return bd;
    }

    public static Pattern aM() {
        if (be == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            be = Pattern.compile("OMG\\s+=.*config\\\\\".?\\\\\"(.*?)\\\\\"");
            Logger.d(f35e, "Regex MINTEGRAL_MOREOFFER_CONFIG initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return be;
    }

    public static Pattern aN() {
        if (bf == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            bf = Pattern.compile("\"(<.*>)");
            Logger.d(f35e, "Regex HTML_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return bf;
    }

    public static Pattern aO() {
        if (aG == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aG = Pattern.compile("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)a .*?href(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)");
            Logger.d(f35e, "Regex HTML_ANCHOR_REF_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return aG;
    }

    public static Pattern aP() {
        if (az == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            az = Pattern.compile("encrypted-tbn\\d*\\.gstatic.com/shopping\\?q");
            Logger.d(f35e, "Regex ADMOB_SHOPPING_COLLAGE_URL_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return az;
    }

    public static Pattern aQ() {
        if (f34d == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            f34d = Pattern.compile("\\\"clcode\\\":\\\"(\\S*?)\\\"");
            Logger.d(f35e, "Regex APPLOVIN_CLCODE_PATTERN initialized, operation took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        }
        return f34d;
    }
}
