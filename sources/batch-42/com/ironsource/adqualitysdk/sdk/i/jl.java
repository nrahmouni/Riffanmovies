package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static jl f37;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Map<String, b> f38;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, b> f39 = new HashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Handler f40 = new Handler(Looper.getMainLooper());

    public enum b {
        f49,
        f52,
        f51;


        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f44 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static char f45 = 0;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f46 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f47;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f48;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public static void m56() {
            f48 = 0L;
            f47 = -539447659;
            f45 = (char) 0;
        }

        public static b valueOf(String str) {
            int i = f46 + 7;
            f44 = i % 128;
            if ((i % 2 != 0 ? '8' : '_') == '8') {
                Enum.valueOf(b.class, str);
                throw null;
            }
            b bVar = (b) Enum.valueOf(b.class, str);
            int i2 = f44 + 99;
            f46 = i2 % 128;
            if ((i2 % 2 == 0 ? '@' : '0') == '0') {
                return bVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() throws CloneNotSupportedException {
            int i = f44 + 59;
            f46 = i % 128;
            if (i % 2 != 0) {
                return (b[]) values().clone();
            }
            values().clone();
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00a1 */
        /* JADX WARN: Code duplicated, block: B:39:0x00cb */
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public static b m54(String str) {
            int i = f44 + 61;
            f46 = i % 128;
            byte b = 0;
            if (i % 2 == 0) {
                int i2 = 6 / 0;
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
            } else if (TextUtils.isEmpty(str)) {
                return null;
            }
            int i3 = f44 + 89;
            f46 = i3 % 128;
            int i4 = i3 % 2;
            int iHashCode = str.hashCode();
            if (iHashCode == 3642) {
                if ((str.equals(m55(ViewConfiguration.getEdgeSlop() >> 16, (char) (50547 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "⥏턘獇Ⓟ", "ﳟ\u0af7", "\u0000\u0000\u0000\u0000").intern()) ? (byte) 1 : (byte) 0) != 0) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (iHashCode == 96921) {
                if ((str.equals(m55(1737404966 - (Process.myPid() >> 22), (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 21012), "⛳躲ᑧꝒ", "㦑ዣ暗", "\u0000\u0000\u0000\u0000").intern()) ? 'N' : 'G') != 'N') {
                    b = -1;
                } else {
                    b = 1;
                }
            } else if (iHashCode == 109261 && str.equals(m55(705611823 - TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 22770), "⾒່\uf22a㭘", "ᷳ\uef08우", "\u0000\u0000\u0000\u0000").intern())) {
                int i5 = f44 + 101;
                f46 = i5 % 128;
                if (i5 % 2 == 0) {
                    b = 1;
                }
            } else {
                b = -1;
            }
            if (b != 0) {
                if (b == 1) {
                    return f52;
                }
                if (b != 2) {
                    return null;
                }
                return f51;
            }
            b bVar = f49;
            int i6 = f46 + 77;
            f44 = i6 % 128;
            int i7 = i6 % 2;
            return bVar;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m55(int i, char c, String str, String str2, String str3) {
            String str4;
            Object charArray = str3;
            if (str3 != null) {
                charArray = str3.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            Object charArray2 = str2;
            if (str2 != null) {
                charArray2 = str2.toCharArray();
            }
            char[] cArr2 = (char[]) charArray2;
            Object charArray3 = str;
            if (str != null) {
                charArray3 = str.toCharArray();
            }
            char[] cArr3 = (char[]) charArray3;
            synchronized (j.ﾒ) {
                char[] cArr4 = (char[]) cArr3.clone();
                char[] cArr5 = (char[]) cArr.clone();
                cArr4[0] = (char) (c ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                j.ﻐ = 0;
                while (true) {
                    int i2 = j.ﻐ;
                    if (i2 < length) {
                        int i3 = (i2 + 2) % 4;
                        int i4 = (i2 + 3) % 4;
                        int i5 = cArr4[i2 % 4] * 32718;
                        char c2 = cArr5[i3];
                        char c3 = (char) ((i5 + c2) % 65535);
                        j.ｋ = c3;
                        cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                        cArr4[i4] = c3;
                        int i6 = j.ﻐ;
                        cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f48) ^ ((long) f47)) ^ ((long) f45));
                        j.ﻐ = i6 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            }
            return str4;
        }

        static {
            char c;
            m56();
            int i = f44 + 111;
            f46 = i % 128;
            if (i % 2 == 0) {
                c = 'N';
            } else {
                c = 'V';
            }
            if (c != 'V') {
                int i2 = 87 / 0;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized Map<String, b> m47() {
        if (this.f38 == null) {
            this.f38 = new HashMap();
            JSONObject jSONObject = as.ﻐ().ףּ();
            if (jSONObject != null) {
                this.f38 = kc.ｋ(jSONObject, new kc.c<b>() { // from class: com.ironsource.adqualitysdk.sdk.i.jl.4
                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    public final /* synthetic */ Object m53(JSONObject jSONObject2, String str) {
                        return b.m54(jSONObject2.optString(str));
                    }
                });
            }
        }
        return this.f38;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized jl m48() {
        if (f37 == null) {
            f37 = new jl();
        }
        return f37;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m49(Activity activity) {
        return b.f52 == m44(activity);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized b m44(Activity activity) {
        if (activity != null) {
            String name = activity.getClass().getName();
            if (m46().containsKey(name)) {
                return m46().get(name);
            }
            if (m47().containsKey(name)) {
                return m47().get(name);
            }
        }
        return b.m54(as.ﻐ().ﬤ());
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized Map<String, b> m46() {
        return new HashMap(this.f39);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m50(final String str, final b bVar) {
        this.f40.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jl.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m52() {
                synchronized (jl.this) {
                    jl.this.f39.put(str, bVar);
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized boolean m51(Activity activity) {
        return b.f51 == m44(activity);
    }
}
