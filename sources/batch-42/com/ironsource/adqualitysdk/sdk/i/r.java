package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class r extends IronSourceAdQuality {

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    private static int f53 = 0;

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    private static char[] f54 = null;

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    private static long f55 = 0;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    private static int f56 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static r f57;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private ix f58;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private je f60;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private ak f61;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private al f62;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private ISAdQualityAdListener f63;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private ax f64;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private ai f66;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private iw f67;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private Context f71;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ISAdQualityConfig f75;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final ao f76 = new ao();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f73 = false;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f74 = false;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f72 = false;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private boolean f70 = false;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private boolean f69 = false;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private ISAdQualityLogLevel f68 = ISAdQualityLogLevel.INFO;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private final Set<ISAdQualityInitListener> f59 = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private final aj f65 = new aj();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$2, reason: invalid class name */
    public class AnonymousClass2 extends it {

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static long f77 = -9020098904204469274L;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private /* synthetic */ String f79;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ Activity f80;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private /* synthetic */ Application f81;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private /* synthetic */ ISAdQualityConfig f82;

        public AnonymousClass2(ISAdQualityConfig iSAdQualityConfig, String str, Application application, Activity activity) {
            this.f82 = iSAdQualityConfig;
            this.f79 = str;
            this.f81 = application;
            this.f80 = activity;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m117(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.ﾇ) {
                g.ﾒ = i;
                char[] cArr2 = new char[cArr.length];
                g.ｋ = 0;
                while (true) {
                    int i2 = g.ｋ;
                    if (i2 < cArr.length) {
                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f77);
                        g.ｋ++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m118() {
            try {
                String userId = this.f82.getUserId();
                r.m110(r.this, this.f82.getLogLevel());
                String strIntern = m117("鮧\uf7f1䍑\udeca⩋薵ᄽ沷\uf807䮾Ƛ㍜", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 27762).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m117("鮯\uaac3酪ࡳ庣淰뱈슂ᇄ\u202c睦薸푂᭞⦕磷輾\ude3d\uecc1㌇䉊郡ꟿ\uf63eҗ䮕", View.MeasureSpec.getSize(0) + 12619).intern());
                sb.append(this.f79);
                n.ﻛ(strIntern, sb.toString());
                ih.ﻛ(this.f81.getApplicationContext()).ﻐ();
                r.m100(r.this, this.f82.isTestMode());
                if (this.f82.isTestMode()) {
                    n.ﻐ(m117("鮧\uf7f1䍑\udeca⩋薵ᄽ沷\uf807䮾Ƛ㍜", 27763 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), m117("鮱\ue1f8漊\uf4b5狓\uf873䖛썞䤿횐屰\ud9b7⟽괕⪺뀘㹢뮉į躄ᒪ鉁ᾥ攙\ue36b梁\uf637玊臨䝍쳤䨓큣嶪\udb0c⅖껕㐹놙㾢蕊ʣ蠅ᙶ鎓ᥴ曕\uecb7橳\uf7bf納ﭥ䃞츾䯌퇸彇꒵∈ꠣ㗖댠㢗蛳౫視\u17fc鵞᫧怉\uee6e毊\uf13b绑쓧䉚쾾唙팴壕\ua633⏉ꧬ㝂벹㨎聭ෝ謪ႄ黤\ue402懣\uef44", 31327 - KeyEvent.getDeadChar(0, 0)).intern());
                }
                try {
                    Class.forName(m117("鮇홱p牿걭Ṓ䡔먇\uf441♔遲숔㰹渺\ud816\u0a12䐢똎\ue017勶", (KeyEvent.getMaxKeyCode() >> 16) + 19961).intern());
                } catch (Throwable unused) {
                }
                Activity activity = this.f80;
                if (activity != null) {
                    jy.ﻛ(activity);
                } else {
                    jy.ｋ(this.f81);
                }
                r.m76(r.this).ﻐ(this.f79);
                r.m76(r.this).ｋ(this.f82.getInitializationSource());
                r.m76(r.this).ｋ(this.f82.getCoppa());
                r.m76(r.this).ﾇ(this.f82.getDeviceIdType());
                r.m76(r.this).ｋ(this.f82.getMetaData());
                Context applicationContext = this.f81.getApplicationContext();
                r.m107(r.this, applicationContext);
                r.m92(r.this, new iw(applicationContext));
                r rVar = r.this;
                r.m108(r.this);
                r.m103(rVar, new je(applicationContext, aj.ﾒ(), "B0r1sW@sH3re"));
                as.ﻐ().ﾒ(applicationContext, r.m102(r.this), r.m108(r.this), new as.b() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.4

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f102 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f103 = 1;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static long f104 = -6575137435121282771L;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static String m124(String str, int i) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (g.ﾇ) {
                            g.ﾒ = i;
                            char[] cArr2 = new char[cArr.length];
                            g.ｋ = 0;
                            while (true) {
                                int i2 = g.ｋ;
                                if (i2 < cArr.length) {
                                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f104);
                                    g.ｋ++;
                                } else {
                                    str2 = new String(cArr2);
                                }
                            }
                        }
                        return str2;
                    }

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    public final void m125() {
                        int i = f103 + 81;
                        f102 = i % 128;
                        int i2 = i % 2;
                        r.m105(r.this, ISAdQualityInitError.CONFIG_LOAD_TIMEOUT, m124("ᅤ┫秆趶쀨ᓱ⢲缒돬잤ᨆ⺪抂뤸췀Ƕ吞棧벹\uf304ߠ害湃ꋢ\uf6baഁ䇫闺ꠕﳥザ䜃鯢꾭\ue213", 13398 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
                        int i3 = f103 + 103;
                        f102 = i3 % 128;
                        if ((i3 % 2 != 0 ? '&' : (char) 2) == 2) {
                        } else {
                            throw null;
                        }
                    }

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    public final void m126() {
                        r rVar2;
                        ISAdQualityInitError iSAdQualityInitError;
                        int iResolveSizeAndState;
                        int i = f102 + 101;
                        f103 = i % 128;
                        if ((i % 2 == 0 ? '\'' : 'F') != 'F') {
                            rVar2 = r.this;
                            iSAdQualityInitError = ISAdQualityInitError.NO_NETWORK_CONNECTION;
                            iResolveSizeAndState = 6011 - View.resolveSizeAndState(0, 1, 1);
                        } else {
                            rVar2 = r.this;
                            iSAdQualityInitError = ISAdQualityInitError.NO_NETWORK_CONNECTION;
                            iResolveSizeAndState = 5923 - View.resolveSizeAndState(0, 0, 0);
                        }
                        r.m105(rVar2, iSAdQualityInitError, m124("ᅣ١㽋吪䷄拶鮈낷ꡇ셽\uf653\uefcfӦ㶄助䩅捾頊넲ꛛ\udfff", iResolveSizeAndState).intern());
                        int i2 = f102 + 9;
                        f103 = i2 % 128;
                        int i3 = i2 % 2;
                    }
                }, r.m89(r.this));
                r.m93(r.this, new ix(applicationContext, r.m102(r.this), r.m108(r.this).ﾇ()));
                final String str = jw.ｋ(applicationContext);
                as.ﻐ().ﻛ(new at() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.1

                    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                    private static int f83 = 1;

                    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                    private static int f84 = 0;

                    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                    private static char f85 = 24228;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f86 = 6553;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static char f87 = 8168;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static char f88 = 14949;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m119(String str2, int i) {
                        String str3;
                        Object charArray = str2;
                        if (str2 != null) {
                            charArray = str2.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (m.ﾒ) {
                            char[] cArr2 = new char[cArr.length];
                            m.ﾇ = 0;
                            char[] cArr3 = new char[2];
                            while (true) {
                                int i2 = m.ﾇ;
                                if (i2 < cArr.length) {
                                    cArr3[0] = cArr[i2];
                                    cArr3[1] = cArr[i2 + 1];
                                    int i3 = 58224;
                                    for (int i4 = 0; i4 < 16; i4++) {
                                        char c = cArr3[1];
                                        char c2 = cArr3[0];
                                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f87)) ^ ((c2 >>> 5) + f85)));
                                        cArr3[1] = c3;
                                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f86) ^ ((c3 + i3) ^ ((c3 << 4) + f88))));
                                        i3 -= 40503;
                                    }
                                    int i5 = m.ﾇ;
                                    cArr2[i5] = cArr3[0];
                                    cArr2[i5 + 1] = cArr3[1];
                                    m.ﾇ = i5 + 2;
                                } else {
                                    str3 = new String(cArr2, 0, i);
                                }
                            }
                        }
                        return str3;
                    }

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m120() {
                        int i = f84 + 115;
                        f83 = i % 128;
                        if (!(i % 2 != 0)) {
                            if ((!as.ﻐ().ﻛ(m119("阀蜉\ue99b末捒ﶮ", 60 >>> KeyEvent.keyCodeFromString(VersionInfo.MAVEN_GROUP)).intern(), str) ? 'I' : '^') == '^') {
                                return;
                            }
                        } else {
                            if (as.ﻐ().ﻛ(m119("阀蜉\ue99b末捒ﶮ", 6 - KeyEvent.keyCodeFromString(VersionInfo.MAVEN_GROUP)).intern(), str)) {
                                return;
                            }
                        }
                        r.m98(r.this);
                        int i2 = f84 + 107;
                        f83 = i2 % 128;
                        int i3 = i2 % 2;
                    }
                });
                as.ﻐ().ﾇ(r.m67(r.this));
                r.m99(r.this, applicationContext);
                r.m82(r.this, new ai(applicationContext, r.m76(r.this), r.m108(r.this), this.f80 != null, str, new q() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.3
                    public void onEvent(final String str2) {
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.3.3

                            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                            private static char f94 = 29882;

                            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                            private static int f95 = 0;

                            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                            private static int f96 = 1;

                            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                            private static char f97 = 6589;

                            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                            private static char f98 = 63511;

                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            private static char f99 = 719;

                            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                            private static String m122(String str3, int i) {
                                String str4;
                                Object charArray = str3;
                                if (str3 != null) {
                                    charArray = str3.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                synchronized (m.ﾒ) {
                                    char[] cArr2 = new char[cArr.length];
                                    m.ﾇ = 0;
                                    char[] cArr3 = new char[2];
                                    while (true) {
                                        int i2 = m.ﾇ;
                                        if (i2 < cArr.length) {
                                            cArr3[0] = cArr[i2];
                                            cArr3[1] = cArr[i2 + 1];
                                            int i3 = 58224;
                                            for (int i4 = 0; i4 < 16; i4++) {
                                                char c = cArr3[1];
                                                char c2 = cArr3[0];
                                                char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f97)) ^ ((c2 >>> 5) + f94)));
                                                cArr3[1] = c3;
                                                cArr3[0] = (char) (c2 - (((c3 >>> 5) + f99) ^ ((c3 + i3) ^ ((c3 << 4) + f98))));
                                                i3 -= 40503;
                                            }
                                            int i5 = m.ﾇ;
                                            cArr2[i5] = cArr3[0];
                                            cArr2[i5 + 1] = cArr3[1];
                                            m.ﾇ = i5 + 2;
                                        } else {
                                            str4 = new String(cArr2, 0, i);
                                        }
                                    }
                                }
                                return str4;
                            }

                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m123() {
                                int i = f96 + 81;
                                f95 = i % 128;
                                int i2 = i % 2;
                                r.m69(r.this).ﻛ(m122("ᐗꨓ\uee7b걮뜔⧿\uee7b걮\ue7b4깜项͍⓺讍伪\udf3a䤕\u0e83䛟륀Ꞃ䇏辛䴪", Process.getGidForName(VersionInfo.MAVEN_GROUP) + 24).intern(), Collections.singletonList(str2));
                                int i3 = f96 + 27;
                                f95 = i3 % 128;
                                int i4 = i3 % 2;
                            }
                        });
                    }
                }));
                if (!this.f82.isUserIdSet()) {
                    r.m76(r.this).ﱟ();
                    userId = r.m73(r.this).ﻏ();
                }
                if (r.this.m116()) {
                    r.m73(r.this).ﻛ(new ag() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.5
                        public void onEventReceived(JSONObject jSONObject) {
                            im.ﻛ(r.m71(r.this), ik.Ḽ, jSONObject, new Object[0]);
                        }
                    });
                }
                r.m73(r.this).ｋ(new je.e() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.2
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m121() {
                        r.m98(r.this);
                    }
                });
                r.m91(r.this, new ax(r.m67(r.this), r.m73(r.this), str, new bb(), new ISAdQualityInitListener() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.7
                    public final void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str2) {
                        r.m105(r.this, iSAdQualityInitError, str2);
                    }

                    public final void adQualitySdkInitSuccess() {
                        r.m75(r.this);
                    }
                }));
                r.m69(r.this).ﾇ(new ISAdQualityAdListener() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.10
                    public final void adClosed(String str2, ISAdQualityAdType iSAdQualityAdType) {
                        if (r.m62(r.this) != null) {
                            r.m62(r.this).adClosed(str2, iSAdQualityAdType);
                        }
                    }

                    public final void adDisplayed(String str2, ISAdQualityAdType iSAdQualityAdType) {
                        if (r.m62(r.this) != null) {
                            r.m62(r.this).adDisplayed(str2, iSAdQualityAdType);
                        }
                    }
                });
                r.m90(r.this, new ak(r.m69(r.this)));
                r.m101(r.this, new al(r.m73(r.this)));
                String strIntern2 = m117("鮧\uf7f1䍑\udeca⩋薵ᄽ沷\uf807䮾Ƛ㍜", 27763 - TextUtils.indexOf(VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m117("鮯\uf690䇭\udced⼣먪ᕙ枉\uf2a7䷟\ud8ed⬢蘞ᅌ揀ﺾ䧂ꓲ㜎舭ᵫ澁絛喕ꃸ㌔蹖ᤡ殟욥凜겧㽦", TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0', 0, 0) + 27942).intern());
                sb2.append(r.m108(r.this).ﻐ());
                n.ﾒ(strIntern2, sb2.toString());
                r rVar2 = r.this;
                Context context = this.f80;
                if (context == null) {
                    context = applicationContext;
                }
                r.m79(rVar2, context, userId);
                r.m85(r.this, applicationContext);
                r.m60(r.this);
                r.m65(r.this);
            } catch (Throwable th) {
                String strIntern3 = m117("鮣᎗讒\u0380뮘㏉ꮝ⎝\udb97厉쮑䎦ﮮ玨\uebb6探᮸鎲௰莖㮉뎘⯀ꏲ寛폌䯄쏞篆\uf3c8殜\ue3e8鯂Ꮞ", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 34819).intern();
                kb.ﾒ(m117("鮧\uf7f1䍑\udeca⩋薵ᄽ沷\uf807䮾Ƛ㍜", 27763 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), strIntern3, th, true, false, true);
                r.m105(r.this, ISAdQualityInitError.EXCEPTION_ON_INIT, strIntern3);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$3, reason: invalid class name */
    public class AnonymousClass3 implements at {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final /* synthetic */ boolean f109;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ boolean f110;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final /* synthetic */ boolean f111;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final /* synthetic */ String f112;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final /* synthetic */ Context f113;

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$3$4, reason: invalid class name */
        public class AnonymousClass4 extends it {

            /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$3$4$2, reason: invalid class name */
            public class AnonymousClass2 extends it {

                /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                private static int f115 = 1;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static char f116 = 48108;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static long f117;

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private static int f118;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static int f119;

                public AnonymousClass2() {
                }

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static String m129(String str, char c, int i, String str2, String str3) {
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
                        char[] cArr4 = (char[]) cArr.clone();
                        char[] cArr5 = (char[]) cArr2.clone();
                        cArr4[0] = (char) (c ^ cArr4[0]);
                        cArr5[2] = (char) (cArr5[2] + ((char) i));
                        int length = cArr3.length;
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
                                cArr6[i6] = (char) (((((long) (c3 ^ cArr3[i6])) ^ f117) ^ ((long) f119)) ^ ((long) f116));
                                j.ﻐ = i6 + 1;
                            } else {
                                str4 = new String(cArr6);
                            }
                        }
                    }
                    return str4;
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m130() {
                    r.m61(r.this).ﾇ(m129("敊㵾ⲫ팸꘤躵㼱㣩팓\udd9d镆낓밞⒁", (char) (View.combineMeasuredStates(0, 0) + 4464), 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "띚\uf65c灦向").intern(), new je.c() { // from class: com.ironsource.adqualitysdk.sdk.i.r.3.4.2.2

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static int f121 = 0;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static int f122 = 1;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static char f123 = 4;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static char[] f124 = {'f', 'l', 'a', 'g', '.', 'i', 'r', 's', 't', 'S', 'e', 'n', 'h', 'j', 'k', 'm'};

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static String m131(byte b, String str, int i) {
                            String str2;
                            Object charArray = str;
                            if (str != null) {
                                charArray = str.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (i.ﻏ) {
                                char[] cArr2 = f124;
                                char c = f123;
                                char[] cArr3 = new char[i];
                                if (i % 2 != 0) {
                                    i--;
                                    cArr3[i] = (char) (cArr[i] - b);
                                }
                                if (i > 1) {
                                    i.ﾒ = 0;
                                    while (true) {
                                        int i2 = i.ﾒ;
                                        if (i2 >= i) {
                                            break;
                                        }
                                        i.ﾇ = cArr[i2];
                                        i.ﻛ = cArr[i.ﾒ + 1];
                                        if (i.ﾇ == i.ﻛ) {
                                            cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                                            cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                                        } else {
                                            i.ｋ = i.ﾇ / c;
                                            i.ﱟ = i.ﾇ % c;
                                            i.ﻐ = i.ﻛ / c;
                                            i.ﮐ = i.ﻛ % c;
                                            if (i.ﱟ == i.ﮐ) {
                                                i.ｋ = ((i.ｋ + c) - 1) % c;
                                                i.ﻐ = ((i.ﻐ + c) - 1) % c;
                                                int i3 = (i.ｋ * c) + i.ﱟ;
                                                int i4 = (i.ﻐ * c) + i.ﮐ;
                                                int i5 = i.ﾒ;
                                                cArr3[i5] = cArr2[i3];
                                                cArr3[i5 + 1] = cArr2[i4];
                                            } else if (i.ｋ == i.ﻐ) {
                                                i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                                i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                                int i6 = (i.ｋ * c) + i.ﱟ;
                                                int i7 = (i.ﻐ * c) + i.ﮐ;
                                                int i8 = i.ﾒ;
                                                cArr3[i8] = cArr2[i6];
                                                cArr3[i8 + 1] = cArr2[i7];
                                            } else {
                                                int i9 = (i.ｋ * c) + i.ﮐ;
                                                int i10 = (i.ﻐ * c) + i.ﱟ;
                                                int i11 = i.ﾒ;
                                                cArr3[i11] = cArr2[i9];
                                                cArr3[i11 + 1] = cArr2[i10];
                                            }
                                        }
                                        i.ﾒ += 2;
                                    }
                                }
                                str2 = new String(cArr3);
                            }
                            return str2;
                        }

                        /* JADX WARN: Code duplicated, block: B:15:0x0026 */
                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        public final void m132(String str) {
                            final boolean zIsEmpty;
                            int i = f122 + 63;
                            f121 = i % 128;
                            if (i % 2 == 0) {
                                zIsEmpty = TextUtils.isEmpty(str);
                                if (zIsEmpty) {
                                    r.m61(r.this).ﾇ(m131((byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 124), "\u0001\u0002\u0003\u0000\b\u0004\u0006\u0007\u0004\u000b\n\u000b\u000b\b", 13 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0')).intern(), m131((byte) (66 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "\u0001\u0003\u0003\u0005¦", 5 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), null);
                                    int i2 = f122 + 5;
                                    f121 = i2 % 128;
                                    int i3 = i2 % 2;
                                }
                            } else {
                                zIsEmpty = TextUtils.isEmpty(str);
                                int i4 = 15 / 0;
                                if (zIsEmpty) {
                                    r.m61(r.this).ﾇ(m131((byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 124), "\u0001\u0002\u0003\u0000\b\u0004\u0006\u0007\u0004\u000b\n\u000b\u000b\b", 13 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0')).intern(), m131((byte) (66 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "\u0001\u0003\u0003\u0005¦", 5 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), null);
                                    int i5 = f122 + 5;
                                    f121 = i5 % 128;
                                    int i6 = i5 % 2;
                                }
                            }
                            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.r.3.4.2.2.3

                                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                                private static long f126 = -7831816361021396026L;

                                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                                private static int f127 = 1;

                                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                                private static int f128;

                                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                                private static String m133(String str2, int i7) {
                                    String str3;
                                    Object charArray = str2;
                                    if (str2 != null) {
                                        charArray = str2.toCharArray();
                                    }
                                    char[] cArr = (char[]) charArray;
                                    synchronized (g.ﾇ) {
                                        g.ﾒ = i7;
                                        char[] cArr2 = new char[cArr.length];
                                        g.ｋ = 0;
                                        while (true) {
                                            int i8 = g.ｋ;
                                            if (i8 < cArr.length) {
                                                cArr2[i8] = (char) (((long) (cArr[i8] ^ (g.ﾒ * i8))) ^ f126);
                                                g.ｋ++;
                                            } else {
                                                str3 = new String(cArr2);
                                            }
                                        }
                                    }
                                    return str3;
                                }

                                /* JADX WARN: Code duplicated, block: B:20:0x0057 */
                                /* JADX WARN: Code duplicated, block: B:21:0x006c */
                                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                public final void m134() {
                                    String strIntern;
                                    ai aiVarM73 = r.m73(r.this);
                                    String strIntern2 = m133("⮲\uf84b豣偘摜࡞\udc5c", 54268 - MotionEvent.axisFromString(VersionInfo.MAVEN_GROUP)).intern();
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    if (anonymousClass3.f111) {
                                        int i7 = f128 + 81;
                                        f127 = i7 % 128;
                                        if (!(i7 % 2 != 0)) {
                                            int i8 = 63 / 0;
                                            if (anonymousClass3.f112 != null) {
                                                strIntern = anonymousClass3.f112;
                                            } else {
                                                strIntern = m133("⮨졈\uec5c聛", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 58363).intern();
                                            }
                                        } else {
                                            if ((anonymousClass3.f112 != null ? '\"' : 'R') != '\"') {
                                                strIntern = m133("⮨졈\uec5c聛", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 58363).intern();
                                            } else {
                                                strIntern = anonymousClass3.f112;
                                            }
                                        }
                                    } else {
                                        strIntern = null;
                                        int i9 = f127 + 107;
                                        f128 = i9 % 128;
                                        int i10 = i9 % 2;
                                    }
                                    ax axVarM69 = r.m69(r.this);
                                    new gp(r.m71(r.this));
                                    r.m71(r.this);
                                    aiVarM73.ﾇ(strIntern2, jt.ｋ(strIntern, axVarM69, zIsEmpty, r.m76(r.this)));
                                    AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                                    if ((anonymousClass4.f110 ? (char) 29 : '+') == 29) {
                                        r.m73(r.this).ﾇ();
                                        int i11 = f128 + 119;
                                        f127 = i11 % 128;
                                        int i12 = i11 % 2;
                                    }
                                    int i13 = f127 + 29;
                                    f128 = i13 % 128;
                                    int i14 = i13 % 2;
                                }
                            });
                        }
                    });
                    int i = f118 + 81;
                    f115 = i % 128;
                    if ((i % 2 == 0 ? '*' : (char) 22) != '*') {
                    } else {
                        throw null;
                    }
                }
            }

            public AnonymousClass4() {
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m128() {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                if (anonymousClass3.f109) {
                    r.m69(r.this).ﻛ(AnonymousClass3.this.f113, new AnonymousClass2());
                }
            }
        }

        public AnonymousClass3(boolean z, Context context, boolean z2, String str, boolean z3) {
            this.f109 = z;
            this.f113 = context;
            this.f111 = z2;
            this.f112 = str;
            this.f110 = z3;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m127() {
            s.ﾒ(new AnonymousClass4());
        }
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static /* synthetic */ void m60(r rVar) {
        int i = f53 + 95;
        f56 = i % 128;
        if ((i % 2 == 0 ? 'J' : (char) 30) != 'J') {
            rVar.m87(true);
        } else {
            rVar.m87(false);
        }
        int i2 = f56 + 105;
        f53 = i2 % 128;
        if (i2 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static /* synthetic */ boolean m64(r rVar) {
        int i = f56 + 27;
        f53 = i % 128;
        int i2 = i % 2;
        boolean zM63 = rVar.m63();
        int i3 = f53 + 105;
        f56 = i3 % 128;
        if (i3 % 2 != 0) {
            return zM63;
        }
        int i4 = 32 / 0;
        return zM63;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static /* synthetic */ void m65(r rVar) {
        int i = f53 + 19;
        f56 = i % 128;
        int i2 = i % 2;
        rVar.m111(false);
        int i3 = f56 + 1;
        f53 = i3 % 128;
        if ((i3 % 2 != 0 ? '\\' : (char) 23) != '\\') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ ix m67(r rVar) {
        int i = f56 + 25;
        f53 = i % 128;
        char c = i % 2 != 0 ? 'N' : '0';
        ix ixVar = rVar.f58;
        if (c != '0') {
            int i2 = 15 / 0;
        }
        return ixVar;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static void m70() {
        char[] cArr = new char[1582];
        ByteBuffer.wrap("\u0000Iµ\u009ekÛ!\u0003×e\u008dtB¯ø÷®\u0001dA\u001a{Ï\u009c\u0085Ø;\"ñ\u0018§j\\¾\u0012ôÈ\u001e~^4eé½\u009f÷U\u0011\u000b]Á%v±,ðâ\u0002\u0098MNc\u0003«¹ÔoM%[Ûu\u0090³F\u0081ü\u0003²Nh{\u001d¡Ó\u0082\u0089\r?Yõ)ª¹`Å\u0016PÌI\u0082s7§íÁ£QY\u007f\u000fhÄ¬zÌ0\u0004æV\u009cxQ \u0007\u0089½2s0)}Þ¶\u0094ÎJ\u0017\u0000 ¶zk²!Ç×\u001bX\u0004íì3\u008eyW\u008f\u0010Õ(\u001aâ ªöT<#B\u0003\u0097Á\u0000Iµ\u009ekÛ!\u0003×e\u008dtB¯ø÷®\u0001dA\u001a{Ï\u009c\u0085Ø;\"ñ\u0018§j\\¾\u0012ôÈ\u001e~^4eé½\u009f÷U\u0011\u000b]Á%v³,óâ\u001e\u0098\\Ng\u0003·¹ÙoM%YÛf\u0090¸FÍü\u000b²_\u0000Iµ\u009ekÛ!\u0003×e\u008dtB¯ø÷®\u0001dA\u001a{Ïï\u0085Ï;-ñ}§#\\¹\u0012óÈ\u0003~C4mé°\u009fòU\u0002\u000bBÁ`vò,òâ\t\u0098MNn\u0003¼¹ÄoM%YÛf\u0090ºF\u0081ü\f²^h(\u001d°ÓÚ\u0089\n?_õ|ª¢`Æ\u0016\u0014Ì\u001d\u0082e7¹íÈ£\bY\u001e\u000fdÄ¶zÆ0\u0017^¬ëC5\u001b\u007f¯\u0089¯ÓÎ\u001cH¦\u001aðî:®D\u0084\u0091AÛ\u001feï¯£ù\u0089\u0002\u001fL_\u0096¥ \u0091j¸·\u007fÁ\u0015\u000bÕU¢\u009f\u008b(Qr\u0019¼÷Æ¯\u0010É]oç\u000b1É{õ\u0085\u009fÎZ\u0018=¢¡ì§6\u008fCO\u008d9×äa¼«\u0091ôW>b\u0000Cµ¬kô!@×@\u008d!B§øõ®\u0001dA\u001akÏ®\u0085ð;\u0000ñL§f\\ð\u0012ÔÈ9~v4`é\u0080\u009fëU\n\u000bTÁlv¦,æâL\u0098jNB\u0003\u0098¹\u0080o\u001a%SÛs\u0090¼F\u0081ü\u0000²Nhd\u001d¹Ó\u0082\u0089\u0000?Nõ)ª³`Î\u0016\u0000ÌI\u0082s7÷íÑ£\u0002Y[\u000fyÄøzÌ0\u0016æ\u0011\u0000Cµ¬kô!@×@\u008d!B§øõ®\u0001dA\u001akÏ®\u0085ð;\u0000ñL§f\\ð\u0012°ÈJ~V4té¡\u009fÕU\u000e\u000bAÁ%v±,þâ\u0002\u0098\u001eNr\u0003ó¹Âo\b%\u001aÛi\u0090¡FÍü\u0002²\u001bhg\u001d§Ó\u0082\u0089\n?Qõyª¢`Ú\u0016^\u0000Iµ\u009ekÛ!\u0003×e\u008dtB¯ø÷®\u0001dA\u001a{Ï\u009c\u0085Ø;\"ñ\u0016§t\\±\u0012îÈJ~V4hé£\u009fûU\n\u000b\\Á|vò,ìâ\u0004\u0098LNr\u0003·¹Ïo\u001a%TÛ)\u0000Iµ\u009ekÛ!\u0003×e\u008dtB¯ø÷®\u0001dA\u001a{Ï\u009c\u0085Ø;\"ñ\u0016§t\\±\u0012îÈJ~Y4aé§\u009fûU\u0019\u000b\u0018Álv¼,öâ\u0018\u0098PNg\u0003¿¹Éo\u0017%_Ûc\u0090ôF\u008cüN²Uhg\u001dõÓÌ\u0089\n?Yõmªö`×\u0016\u001fÌ\u001d\u0082y7¿íÑ£\u0005YZ\u000fdÄ¯zË0\\o\u0003ÚÔ\u0004\u0091NI¸/â>-å\u0097½ÁK\u000b\u000bu1 ¥ê\u0085Tg\u009e7Èi3í}¶§S\u0011][=\u0086óð¡:Ud\u0016® \u0019ïC»\u0000 µ«kè!\b×Y\u008d!B\u008føÿ®9d@\u001acÏ£\u0085õ;\u001dñO§#\\ \u0012ñÈ\u000b~C4bé¾\u009fìU\u0006\u0000sµ¢kõ!\n×X\u008d`\u0000 µºkó!\u0013×\\\u008d!B¼øþ®\tdF\u001amÏ¡\u0085¦;IC*öÐ(\u0087bg\u0094)ÎN\u0001Ò»\u009cír'.Y\u0019\u008cÉÆ\u009dxa²yä\b\u001fÐQ\u0085\u008bkeÀÐ:\u000emD\u008d²Ãè¤'8\u009d{Ë\u0099\u0001Ä\u007fîª$à~^Ì\u0094ÆÂõ90wj\u00ad¦\u001bÖQ¡\u0000Cµ¬kô!@×@\u008d!B\u00adøó®\td[\u001aeÏª\u0085¼;\u001cñE§f\\¢\u0012½È\u0003~S4$éü\u009f¾U\"\u000bkÁDv¶,Îâ\u0019\u0098XNj\u0003º¹Ôo\u0014%\u001aÛT\u0090\u0090FêüN²Lhi\u001d¦Ó\u0082\u0089\u001c?Tõ|ª¢`Ç\u0016\u001fÌJ\u0082d7ùÎ\u0082{y¥4ï\u009c\u0019\u0082C¯\u008cf64`\u0093ª\u0087Ô·\u0001}K3õÛ?\u008ci´\u0092bÜ<\u0006Ô°Ìú\u0096'YQ\u0004\u009bÔÅ²\u000f«¸hâ(,ÞV\u0096\u0080¤Í(w(¡òëª\u0015ü^m\u0088\u001f2Ó|\u008f¦¡Ók\u001dYG×ñ\u0086;¾da®\u0011ØÅ\u0002\u0081Lñù+#\u001cmÂ\u0097\u0084Á¾\nd´\u001bþü(\u0097R²\u009fpÉ4sÌ½¼ÒZg¼¹ùóS\u0005U_f\u0090¿*ý|\\¶HÈr\u001dûWëé\u001c#Lu0\u008e°À©\u001a\u001c¬Fæ0;«Mÿ\u0087\u0013Ù@\u00131¤©þù0XJH\u009c\u007fÑ·kÀ½\u0000\u0000Eµ\u009fkÈ!(×f\u008d Bîøî®\u001bdP\u001apÏï\u0085Õ;-ñ\u0016§j\\£\u0012½È\u0004~B4hé½\u009f°UK\u000bhÁiv·,þâ\u001f\u0098\\N&\u0003¾¹Áo\u0006%_Û'\u0090§FÔü\u001c²^h(\u001d¡ÓÍ\u0089O?Lõhª¥`Ð\u0016PÌ\\\u0082*7¡íÅ£\u001dYW\u000foÄøzË0\u001dæQ\u009c!Q·\u0007Ó½\u001fs,)-Þ¯\u0094ÔJ\u0011\u00003¶.k\u0092!ì×U\u008d6C`øü®àd%\u001a\u0002Ðt\u0085\u008c;ßñ\u0016§(]x\u0012ªÈÒ~X4\u0016êV\u009f\u0094U\u0082\u0000aµ£kã!\u0013×\\\u008dhB øü®EdL\u001amÏº\u0085±;\u001eñW§m\\¤\u0000Eµ\u009fkÈ!(×f\u008d BîøÂ®\u0007d@\u001a%Ï½\u0085ù;IñC§p\\¹\u0012óÈ\r~\u00174pé¹\u009fûUK\u000b\\Á`v´,þâ\u0019\u0098UNr\u0003ó¹Õo\u001e%_Ûu\u0090ôFèü*²\u001b\u0000.µíkÊ!\u000b×Q\u008d`B½øþ®HdX\u001acÏ¤\u0085ù;IñE§v\\¢\u0012øÈJ~C4kéñ\u009fîU\n\u000bKÁvvò,þâL\u0098LNh\u0003º¹Ño\u0018%_Û'\u0090¡FÒü\u000b²Ih(\u001d\u009cÓæ\u0089O?Zõfª¤`\u0083\u0016\u0015Ì\\\u0082i7¿í\u0084£\u0004YM\u000fnÄªz\u00850\u0006æP\u009c,Q\u0090\u0007õ½2s$)\\Þ¯\u0094ÆJ\u0018\u0000(¶zk¢!\u0088×&\u008d\u0006CDøòòÕG.\u0099cÓ\u0099%\u0098\u007fÄ°\u0011\nV\\\u0080\u0096èèû=\"w|É\u008c\u0003ÎUö®|àB:¢\u008cðÆ¨\u001b(ma§\u0082ùÆ3©\u0084\u0017ÞW\u0010ÀjÜ¼ùñeK\f\u0085ù01îs¤ RÅ\b÷Ç?}w+¯áÏ\u009föJ8\u0000f|aÉ«\u0017æ]A«Oñl>µ\u0084àÒ)\u0018Y\u0000tµ¿kû!\u0004×Q\u008dcB¯øø®\u0003d\u001b\u001aiÏ¹\u0085²;\rñT§-\\±\u0012óÈ\u000b~[4}é¥\u009f÷U\b\u000bKe:Ðë\u000e¼DC²\u0011è)'ª\u009d¡ËD\u0001\u001f\u007f9ªãà¡^\r\u0094KÂ+9÷wµ\u00adO\u001b\u0007Q9\u008cñú´0Qä©QF\u008f\u001eÅª3ªiË¦W\u001c\u0014Jö\u0080ÿþ\u0081+Ka\u0002ßæ\u0015®C\u0087¸[ö\u001b, \u009a©Ð\u008b\rH{\u0000±¡ï¿%\u0080\u0092\\È\u0010\u0006¦|þªÌçp]\u0019\u008bÆÁ´?¼tK¢*\u0018èV¸\u008c\u0096ùF7hmÖÛ\u0092\u0011¨N\u001c\u0084>òû(¤fÀÓN\t&Gî½ ë\u0085 ]\u009e8Ôö\u0002û\u0000Mµ¸ké!\u0013×\u0014\u008drB«øï®Hd\\\u001alÏ»\u0085ù;\u001bñX§b\\¼\u0012½È\u001e~R4wé¥\u009f¾U\u0006\u000bWÁav·,¿â\u000e\u0098\\N`\u0003¼¹Òo\b%\u001aÛn\u0090ºFÈü\u001a²Rhi\u001d¹ÓË\u0089\u0015?Uõgª±`\u0082\u0000aµ£kþ!\u0015×[\u008dhBªøµ®\u0001d[\u001avÏª\u0085ò;\u001dñ\u0018§b\\³\u0012éÈ\u0003~X4jéÿ\u009fÜU*\u000blÁQv\u0097,Íâ5\u0098fNE\u0003\u009b¹áo#%}ÛB\u0090\u0090\u0000Fµ¬kó!\u000b×Q\u008deBîøï®\u0007d\u0015\u001apÏª\u0085û;\u0000ñE§w\\µ\u0012ïÈJ~U4eé¥\u009fêU\u000e\u000bJÁ|vò,íâ\t\u0098ZNc\u0003º¹Öo\b%H\u0000Cµ¬kô!@×@\u008d!B½øþ®\u001cd\u0015\u001acÏ«\u0085¼;\u0005ñ_§p\\¤\u0012øÈ\u0004~R4véñ\u009f³UK\u000bqÁVv\u0093,ûâ=\u0098LNg\u0003¿¹Éo\u0019%CÛ'\u0090\u0087Fåü%²\u001bh\u007f\u001d´ÓÑ\u0089O?Oõaª£`×\u0016\u0014ÌR\u0082}7¹í\u008a\u0000Cµ¬kô!@×@\u008d!B½øþ®\u0006dQ\u001a\"Ï¬\u0085é;\u001añB§l\\½\u0012½È\u0007~R4`é¸\u009fÿU\u001f\u000bQÁjv¼,¿â\u001e\u0098\\Np\u0003¶¹Îo\u0018%_Û'\u0090ùF\u0081ü'²hhI\u001d±Óó\u0089\u001a?]õeª¿`×\u0016\tÌ\u001d\u0082Y7\u0093íï£QYI\u000fjÄ«z\u00850\u0001æW\u009cyQ\u00ad\u0007Â½\u001cs7)cÞô\u008fñ:\u001eäF®òXò\u0002\u0093Í\u000fwL!´ëã\u0095\u0090@\u001e\n[´¨~ð(ÞÓ\u000f\u009d\u000fGµñà»Òf\n\u0010MÚ\u00ad\u0084ãNØù\u000e£\rm¬\u0017îÁÂ\u008c\u00046|àªªíT\u0095\u001fKÉ3s\u0095=Úçû\u0092\u0003\\A\u0006¨°ïz×%\rïe\u0099»C¯\rë¸!b],ãÖå\u0080ÊKJõy¿¯iù\u0013\u009eÞ\u0002\u0088z2¨ü\u0086¦ÖQ\t\u001byÅ¯\u008f\u00899Ùä\r®4\u0000Cµ¬kô!@×@\u008d!B½øþ®\u001cd\u0015\u001aqÏª\u0085û;\u0004ñS§m\\¤\u0012½ÈG~\u00174Mé\u0082\u009fßU\u000f\u000biÁpv³,óâ\u0005\u0098MN\u007f\u0003ó¹óo)%qÛ'\u0090£FÀü\u001d²\u001bh{\u001d½Ó×\u0089\u001b?Xõfª¡`Í\u0016^\u0000Cµ¬kô!@×@\u008d!B½øþ®\u001cd\u0015\u001aaÏ \u0085ò;\u000fñ_§d\\ð\u0012°ÈJ~~4Wé\u0090\u009fúU:\u000bMÁdv¾,öâ\u0018\u0098@N&\u0003\u0080¹äo&%\u001aÛp\u0090µFÒüN²Hh`\u001d ÓÖ\u0089\u000b?Sõ~ª¸`\u008d\u0000Cµ¬kô!@×@\u008d!B½øþ®\u001cd\u0015\u001aaÏ \u0085ò;\u000fñ_§d\\ð\u0012°ÈJ~~4Wé\u0090\u009fúU:\u000bMÁdv¾,öâ\u0018\u0098@N&\u0003\u0080¹äo&%\u001aÛn\u0090§F\u0081ü\u000f²Whz\u001d°ÓÃ\u0089\u000b?Eõ)ª¿`Í\u0016\u0019ÌI\u0082c7¶íÈ£\u0018YD\u000fnÄ¼z\u008b\u0000iµªkô!\b×F\u008ddB\u0091øë®\u001adP\u001a]Ï¦\u0085ò;\u0000ñB§\\\\³\u0012òÈ\u0004~Q4mé¶".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1582);
        f54 = cArr;
        f55 = 7159271710447023565L;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ Context m71(r rVar) {
        int i = f56 + 121;
        int i2 = i % 128;
        f53 = i2;
        int i3 = i % 2;
        Context context = rVar.f71;
        int i4 = i2 + 25;
        f56 = i4 % 128;
        if (i4 % 2 != 0) {
            return context;
        }
        int i5 = 1 / 0;
        return context;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static /* synthetic */ ai m73(r rVar) {
        int i = f56 + 9;
        int i2 = i % 128;
        f53 = i2;
        int i3 = i % 2;
        ai aiVar = rVar.f66;
        int i4 = i2 + 59;
        f56 = i4 % 128;
        int i5 = i4 % 2;
        return aiVar;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static /* synthetic */ void m75(r rVar) {
        int i = f53 + 83;
        f56 = i % 128;
        int i2 = i % 2;
        rVar.m59();
        int i3 = f56 + 99;
        f53 = i3 % 128;
        if ((i3 % 2 != 0 ? '/' : 'S') == 'S') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ ao m76(r rVar) {
        int i = f56 + 93;
        f53 = i % 128;
        int i2 = i % 2;
        ao aoVarM72 = rVar.m72();
        int i3 = f53 + 75;
        f56 = i3 % 128;
        if ((i3 % 2 == 0 ? '=' : 'W') == 'W') {
            return aoVarM72;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ ai m82(r rVar, ai aiVar) {
        int i = f56 + 73;
        int i2 = i % 128;
        f53 = i2;
        int i3 = i % 2;
        rVar.f66 = aiVar;
        int i4 = i2 + 85;
        f56 = i4 % 128;
        int i5 = i4 % 2;
        return aiVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ ak m90(r rVar, ak akVar) {
        int i = f56 + 79;
        f53 = i % 128;
        char c = i % 2 != 0 ? 'A' : '%';
        rVar.f61 = akVar;
        if (c != 'A') {
            return akVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ al m101(r rVar, al alVar) {
        int i = f53 + 61;
        int i2 = i % 128;
        f56 = i2;
        int i3 = i % 2;
        rVar.f62 = alVar;
        int i4 = i2 + 1;
        f53 = i4 % 128;
        int i5 = i4 % 2;
        return alVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ Context m107(r rVar, Context context) {
        int i = f56 + 95;
        int i2 = i % 128;
        f53 = i2;
        int i3 = i % 2;
        rVar.f71 = context;
        int i4 = i2 + 75;
        f56 = i4 % 128;
        int i5 = i4 % 2;
        return context;
    }

    public void changeUserId(String str) {
        try {
            if (m81(str)) {
                boolean z = !str.equals(m72().ｋ());
                boolean z2 = ji.ｋ().ﻛ();
                if (z) {
                    int i = f53;
                    int i2 = i + 93;
                    f56 = i2 % 128;
                    int i3 = i2 % 2;
                    if ((z2 ? '$' : (char) 30) != 30) {
                        int i4 = i + 101;
                        f56 = i4 % 128;
                        if (i4 % 2 == 0) {
                            this.f66.ﾒ();
                            throw null;
                        }
                        this.f66.ﾒ();
                    }
                }
                m78(this.f71, str, z, true, z2);
            }
        } catch (Exception e) {
            String strIntern = m94((char) (TextUtils.getOffsetAfter(VersionInfo.MAVEN_GROUP, 0) + 22597), (ViewConfiguration.getJumpTapTimeout() >> 16) + 74, View.MeasureSpec.getMode(0) + 12).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m94((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 25988), 527 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0'), 21 - TextUtils.indexOf(VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP)).intern());
            sb.append(str);
            kb.ﾒ(strIntern, sb.toString(), e, true, false, true);
        }
    }

    public void initialize(Context context, String str) {
        int i = f56 + 29;
        f53 = i % 128;
        int i2 = i % 2;
        initialize(context, str, null);
        int i3 = f53 + 47;
        f56 = i3 % 128;
        if (i3 % 2 != 0) {
        } else {
            throw null;
        }
    }

    public synchronized void shutdown() {
        int i = f53 + 115;
        f56 = i % 128;
        int i2 = i % 2;
        m80(false);
        int i3 = f56 + 105;
        f53 = i3 % 128;
        if ((i3 % 2 != 0 ? '\f' : 'S') == '\f') {
            throw null;
        }
    }

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static /* synthetic */ al m57(r rVar) {
        int i = f56;
        int i2 = i + 117;
        f53 = i2 % 128;
        int i3 = i2 % 2;
        al alVar = rVar.f62;
        int i4 = i + 113;
        f53 = i4 % 128;
        if ((i4 % 2 != 0 ? '(' : (char) 18) == 18) {
            return alVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static /* synthetic */ Set m58(r rVar) {
        int i = f53;
        int i2 = i + 65;
        f56 = i2 % 128;
        int i3 = i2 % 2;
        Set<ISAdQualityInitListener> set = rVar.f59;
        int i4 = i + 17;
        f56 = i4 % 128;
        int i5 = i4 % 2;
        return set;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private void m59() {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.r.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m137() {
                for (ISAdQualityInitListener iSAdQualityInitListener : r.m58(r.this)) {
                    if (iSAdQualityInitListener != null) {
                        iSAdQualityInitListener.adQualitySdkInitSuccess();
                    }
                }
                r.m58(r.this).clear();
            }
        });
        int i = f53 + 119;
        f56 = i % 128;
        if ((i % 2 == 0 ? '.' : '\b') == '\b') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static /* synthetic */ je m61(r rVar) {
        int i = f56 + 31;
        f53 = i % 128;
        boolean z = i % 2 != 0;
        je jeVar = rVar.f60;
        if (!z) {
            return jeVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static /* synthetic */ ISAdQualityAdListener m62(r rVar) {
        int i = f53 + 27;
        f56 = i % 128;
        boolean z = i % 2 == 0;
        ISAdQualityAdListener iSAdQualityAdListener = rVar.f63;
        if (!z) {
            return iSAdQualityAdListener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private synchronized boolean m63() {
        boolean z;
        int i = f53;
        int i2 = i + 43;
        f56 = i2 % 128;
        if ((i2 % 2 == 0 ? '5' : 'I') != 'I') {
            throw null;
        }
        z = this.f73;
        int i3 = i + 87;
        f56 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            throw null;
        }
        throw th;
        return z;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private synchronized boolean m66() {
        int i = f53;
        int i2 = i + 49;
        f56 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.f74;
        int i4 = i + 43;
        f56 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return z;
        }
        int i5 = 24 / 0;
        return z;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private synchronized boolean m68() {
        boolean z;
        int i = f53 + 19;
        f56 = i % 128;
        if (i % 2 == 0) {
            z = this.f70;
            int i2 = 53 / 0;
        } else {
            z = this.f70;
        }
        return z;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ ax m69(r rVar) {
        int i = f56 + 39;
        f53 = i % 128;
        char c = i % 2 != 0 ? '5' : 'G';
        ax axVar = rVar.f64;
        if (c == '5') {
            int i2 = 51 / 0;
        }
        return axVar;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private synchronized ao m72() {
        ao aoVar;
        int i = f53 + 37;
        int i2 = i % 128;
        f56 = i2;
        int i3 = i % 2;
        aoVar = this.f76;
        int i4 = i2 + 81;
        f53 = i4 % 128;
        int i5 = i4 % 2;
        return aoVar;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private JSONObject m74() {
        int i = f56 + 21;
        f53 = i % 128;
        if (i % 2 != 0) {
            m72().ﱡ();
            throw null;
        }
        Map map = m72().ﱡ();
        if ((map != null ? 'V' : '\r') != '\r' && map.containsKey(m94((char) (TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0) + 34200), View.MeasureSpec.makeMeasureSpec(0, 0) + 960, 13 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
            try {
                return IronSourceVideoBridge.jsonObjectInit((String) map.get(m94((char) (34200 - ((Process.getThreadPriority(0) + 20) >> 6)), 960 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 13).intern()));
            } catch (JSONException unused) {
            }
        }
        int i2 = f53 + 121;
        f56 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m79(r rVar, Context context, String str) {
        int i = f53 + 39;
        f56 = i % 128;
        int i2 = i % 2;
        rVar.m78(context, str, true, false, true);
        int i3 = f53 + 35;
        f56 = i3 % 128;
        if (!(i3 % 2 == 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m85(r rVar, Context context) {
        int i = f56 + 121;
        f53 = i % 128;
        int i2 = i % 2;
        rVar.m77(context);
        int i3 = f53 + 87;
        f56 = i3 % 128;
        if ((i3 % 2 == 0 ? 'J' : (char) 0) != 'J') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ ax m91(r rVar, ax axVar) {
        int i = f56;
        int i2 = i + 27;
        f53 = i2 % 128;
        boolean z = i2 % 2 == 0;
        rVar.f64 = axVar;
        if (!z) {
            int i3 = 45 / 0;
        }
        int i4 = i + 125;
        f53 = i4 % 128;
        if ((i4 % 2 != 0 ? '7' : 'T') != '7') {
            return axVar;
        }
        int i5 = 13 / 0;
        return axVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ iw m102(r rVar) {
        int i = f53;
        int i2 = i + 105;
        f56 = i2 % 128;
        int i3 = i2 % 2;
        iw iwVar = rVar.f67;
        int i4 = i + 49;
        f56 = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 14 : 'C') != 14) {
            return iwVar;
        }
        int i5 = 50 / 0;
        return iwVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ aj m108(r rVar) {
        int i = f56 + 125;
        f53 = i % 128;
        char c = i % 2 != 0 ? (char) 15 : 'I';
        aj ajVar = rVar.f65;
        if (c == 15) {
            int i2 = 98 / 0;
        }
        return ajVar;
    }

    public void initialize(Context context, String str, ISAdQualityConfig iSAdQualityConfig) {
        if ((context instanceof Application ? (char) 29 : (char) 1) == 29) {
            int i = f56 + 103;
            f53 = i % 128;
            if (i % 2 == 0) {
                m84((Application) context, str, iSAdQualityConfig);
                return;
            } else {
                m84((Application) context, str, iSAdQualityConfig);
                throw null;
            }
        }
        if ((context != null ? 'H' : ')') != ')') {
            if (!(!(context.getApplicationContext() instanceof Application))) {
                m84((Application) context.getApplicationContext(), str, iSAdQualityConfig);
                return;
            }
        }
        if (context instanceof Activity) {
            m95((Activity) context, str, iSAdQualityConfig);
            int i2 = f56 + 25;
            f53 = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            } else {
                throw null;
            }
        }
        String strIntern = m94((char) (Process.myPid() >> 22), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, 74 - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
        n.ﻐ(m94((char) (22597 - View.resolveSizeAndState(0, 0, 0)), TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0) + 74, 12 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), strIntern);
        m86((Set<ISAdQualityInitListener>) iSAdQualityConfig.getAdQualityInitListeners(), ISAdQualityInitError.EXCEPTION_ON_INIT, strIntern);
        int i3 = f53 + 103;
        f56 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 27 : 'b') == 'b') {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if ((m114() ? '9' : 'G') != 'G') goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0030, code lost:
    
        if ((!m114()) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0036, code lost:
    
        if (m63() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        if (r1 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        r5.f61.ﾇ(r6);
        r6 = com.ironsource.adqualitysdk.sdk.i.r.f53 + 67;
        com.ironsource.adqualitysdk.sdk.i.r.f56 = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.n.ﻐ(m94((char) (22598 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 74 - android.widget.ExpandableListView.getPackedPositionGroup(0), 12 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m94((char) (36786 - android.view.View.MeasureSpec.makeMeasureSpec(0, 0)), 1332 - android.view.KeyEvent.getDeadChar(0, 0), 73 - (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.n.ﻐ(m94((char) ((android.view.KeyEvent.getMaxKeyCode() >> 16) + 22597), 74 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16), 11 - android.text.TextUtils.lastIndexOf(com.ironsource.mediationsdk.config.VersionInfo.MAVEN_GROUP, '0')).intern(), m94((char) ((-1) - ((byte) android.view.KeyEvent.getModifierMetaStateMask())), (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + 1265, android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 67).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sendCustomMediationRevenue(com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue r6) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.sendCustomMediationRevenue(com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue):void");
    }

    @Deprecated
    public void setUserConsent(boolean z) {
        int i = f53 + 83;
        f56 = i % 128;
        if (i % 2 == 0) {
            m72().ﾒ(z);
            throw null;
        }
        m72().ﾒ(z);
        int i2 = f56 + 97;
        f53 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final synchronized ax m112() {
        ax axVar;
        int i = f53 + 117;
        f56 = i % 128;
        if (!(i % 2 != 0)) {
            axVar = this.f64;
            int i2 = 46 / 0;
        } else {
            axVar = this.f64;
        }
        return axVar;
    }

    static {
        boolean z;
        m70();
        f57 = null;
        int i = f53 + 15;
        f56 = i % 128;
        if (i % 2 == 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
        } else {
            throw null;
        }
    }

    private r() {
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private synchronized void m80(boolean z) {
        int i = f53 + 97;
        f56 = i % 128;
        int i2 = i % 2;
        try {
            if (!(!m114())) {
                n.ﻐ(m94((char) (22597 - View.MeasureSpec.getMode(0)), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 73, TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0, 0) + 13).intern(), m94((char) Color.blue(0), TextUtils.getTrimmedLength(VersionInfo.MAVEN_GROUP) + 342, TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0) + 37).intern());
                return;
            }
            if (!m63()) {
                int i3 = f56 + 91;
                f53 = i3 % 128;
                int i4 = i3 % 2;
                n.ﻐ(m94((char) (22597 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 74 - View.MeasureSpec.getMode(0), TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0) + 13).intern(), m94((char) (MotionEvent.axisFromString(VersionInfo.MAVEN_GROUP) + 1), TextUtils.indexOf(VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP, 0, 0) + 378, 60 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern());
                int i5 = f56 + 27;
                f53 = i5 % 128;
                int i6 = i5 % 2;
                return;
            }
            String strIntern = m94((char) (View.combineMeasuredStates(0, 0) + 28490), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 436, TextUtils.getTrimmedLength(VersionInfo.MAVEN_GROUP) + 28).intern();
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(strIntern);
                sb.append(m94((char) Color.red(0), 464 - ExpandableListView.getPackedPositionChild(0L), KeyEvent.normalizeMetaState(0) + 24).intern());
                strIntern = sb.toString();
            }
            String str = as.ﻐ().ﾒ(m94((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 489 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 6 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strIntern);
                sb2.append(m94((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0, 0) + 496, 14 - TextUtils.indexOf(VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP, 0)).intern());
                sb2.append(str);
                strIntern = sb2.toString();
            }
            n.ﾒ(m94((char) (22597 - KeyEvent.keyCodeFromString(VersionInfo.MAVEN_GROUP)), 73 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 12).intern(), strIntern);
            m109(ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, strIntern);
            this.f72 = true;
            as.ﻐ().סּ();
            ih.ﻛ(this.f71).ｋ();
            this.f64.ﾇ();
            this.f67.ﻐ();
            this.f66.ｋ();
            hr.ﾇ();
        } catch (Exception e) {
            kb.ﾒ(m94((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 22597), 74 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 12 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), m94((char) (17262 - ((byte) KeyEvent.getModifierMetaStateMask())), (ViewConfiguration.getTapTimeout() >> 16) + 509, Color.green(0) + 19).intern(), e, true, false, true);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ boolean m89(r rVar) {
        int i = f56 + 99;
        f53 = i % 128;
        int i2 = i % 2;
        boolean zM68 = rVar.m68();
        int i3 = f56 + 1;
        f53 = i3 % 128;
        if ((i3 % 2 != 0 ? 'b' : '6') != 'b') {
            return zM68;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ iw m92(r rVar, iw iwVar) {
        int i = f53 + 21;
        f56 = i % 128;
        boolean z = i % 2 != 0;
        rVar.f67 = iwVar;
        if (z) {
            return iwVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ je m103(r rVar, je jeVar) {
        int i = f53 + 119;
        f56 = i % 128;
        char c = i % 2 == 0 ? 'J' : '^';
        rVar.f60 = jeVar;
        if (c != '^') {
            int i2 = 96 / 0;
        }
        return jeVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m110(r rVar, ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i = f56 + 123;
        f53 = i % 128;
        boolean z = i % 2 == 0;
        rVar.m104(iSAdQualityLogLevel);
        if (z) {
        } else {
            throw null;
        }
    }

    public void setAdListener(ISAdQualityAdListener iSAdQualityAdListener) {
        boolean z;
        boolean z2 = true;
        if (m114()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            int i = f56 + 19;
            f53 = i % 128;
            int i2 = i % 2;
            n.ﻐ(m94((char) (Color.argb(0, 0, 0, 0) + 22597), 73 - ImageFormat.getBitsPerPixel(0), 11 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0', 0, 0)).intern(), m94((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 1212, 53 - View.getDefaultSize(0, 0)).intern());
            int i3 = f56 + 69;
            f53 = i3 % 128;
            if (i3 % 2 != 0) {
                z2 = false;
            }
            if (z2) {
                return;
            } else {
                throw null;
            }
        }
        this.f63 = iSAdQualityAdListener;
        int i4 = f56 + 37;
        f53 = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setConfig(ISAdQualityConfig iSAdQualityConfig) {
        char c;
        char c2;
        if (m114()) {
            c = ';';
        } else {
            c = 15;
        }
        if (c != ';') {
            if (m66()) {
                c2 = 14;
            } else {
                c2 = '5';
            }
            if (c2 != 14) {
                this.f75 = iSAdQualityConfig;
                return;
            }
            int i = f53 + 119;
            f56 = i % 128;
            int i2 = i % 2;
            n.ﻐ(m94((char) (22597 - View.resolveSize(0, 0)), KeyEvent.keyCodeFromString(VersionInfo.MAVEN_GROUP) + 74, Drawable.resolveOpacity(0, 0) + 12).intern(), m94((char) View.resolveSizeAndState(0, 0, 0), View.MeasureSpec.getMode(0) + 1502, (ViewConfiguration.getFadingEdgeLength() >> 16) + 58).intern());
            return;
        }
        int i3 = f56 + 45;
        f53 = i3 % 128;
        int i4 = i3 % 2;
        n.ﻐ(m94((char) (22597 - KeyEvent.getDeadChar(0, 0)), TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0, 0) + 75, 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), m94((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1454 - Color.green(0), 48 - (Process.myPid() >> 22)).intern());
    }

    public void setSegment(final ISAdQualitySegment iSAdQualitySegment) {
        boolean z;
        char c;
        if (m114()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.r.4

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static int f131 = 1;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static int f132 = 0;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static char[] f133 = {'A', 'd', 'Q', 'u', 'a', 'l', 'i', 't', 'y', 'S', 'D', 'K', 'C', 'n', '\'', ' ', 's', 'e', 'g', 'm', '-', 'I', 'o', 'z', '.'};

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static char f134 = 5;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static String m135(byte b, String str, int i) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (i.ﻏ) {
                        char[] cArr2 = f133;
                        char c2 = f134;
                        char[] cArr3 = new char[i];
                        if (i % 2 != 0) {
                            i--;
                            cArr3[i] = (char) (cArr[i] - b);
                        }
                        if (i > 1) {
                            i.ﾒ = 0;
                            while (true) {
                                int i2 = i.ﾒ;
                                if (i2 >= i) {
                                    break;
                                }
                                i.ﾇ = cArr[i2];
                                i.ﻛ = cArr[i.ﾒ + 1];
                                if (i.ﾇ == i.ﻛ) {
                                    cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                                    cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                                } else {
                                    i.ｋ = i.ﾇ / c2;
                                    i.ﱟ = i.ﾇ % c2;
                                    i.ﻐ = i.ﻛ / c2;
                                    i.ﮐ = i.ﻛ % c2;
                                    if (i.ﱟ == i.ﮐ) {
                                        i.ｋ = ((i.ｋ + c2) - 1) % c2;
                                        i.ﻐ = ((i.ﻐ + c2) - 1) % c2;
                                        int i3 = (i.ｋ * c2) + i.ﱟ;
                                        int i4 = (i.ﻐ * c2) + i.ﮐ;
                                        int i5 = i.ﾒ;
                                        cArr3[i5] = cArr2[i3];
                                        cArr3[i5 + 1] = cArr2[i4];
                                    } else if (i.ｋ == i.ﻐ) {
                                        i.ﱟ = ((i.ﱟ + c2) - 1) % c2;
                                        i.ﮐ = ((i.ﮐ + c2) - 1) % c2;
                                        int i6 = (i.ｋ * c2) + i.ﱟ;
                                        int i7 = (i.ﻐ * c2) + i.ﮐ;
                                        int i8 = i.ﾒ;
                                        cArr3[i8] = cArr2[i6];
                                        cArr3[i8 + 1] = cArr2[i7];
                                    } else {
                                        int i9 = (i.ｋ * c2) + i.ﮐ;
                                        int i10 = (i.ﻐ * c2) + i.ﱟ;
                                        int i11 = i.ﾒ;
                                        cArr3[i11] = cArr2[i9];
                                        cArr3[i11 + 1] = cArr2[i10];
                                    }
                                }
                                i.ﾒ += 2;
                            }
                        }
                        str2 = new String(cArr3);
                    }
                    return str2;
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m136() {
                    int i = f132 + 57;
                    f131 = i % 128;
                    int i2 = i % 2;
                    if (r.m64(r.this)) {
                        if (r.m57(r.this) != null) {
                            r.m57(r.this).ﾇ(iSAdQualitySegment);
                            return;
                        }
                        return;
                    }
                    n.ﻐ(m135((byte) (TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0') + 116), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\t\u0005\u000b\f", 12 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), m135((byte) (Color.rgb(0, 0, 0) + 16777256), "\u000e\u0002\u000e\n\u0005\u0011\u0011\u0012\u0005\u0011\u0011\u0012\u0013\u000f\u0012\f\u0005\u0011\u0000\u0014\u0018\u0006\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0005\u0012\u0005\u000e\n\u0010\u000b\u0015\u0012\n\u0002\f\u0010\u0005\u000b\b\b\u0007\u0000\t\b\u0015\u0010\u0002V", (ViewConfiguration.getWindowTouchSlop() >> 8) + 55).intern());
                    int i3 = f131 + 63;
                    f132 = i3 % 128;
                    if ((i3 % 2 != 0 ? 'Q' : (char) 1) == 1) {
                        return;
                    }
                    try {
                        throw null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            });
            int i = f56 + 55;
            f53 = i % 128;
            int i2 = i % 2;
            return;
        }
        int i3 = f56 + 97;
        f53 = i3 % 128;
        int i4 = i3 % 2;
        n.ﻐ(m94((char) (22597 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 74, TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0, 0) + 13).intern(), m94((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1406 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 49 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern());
        int i5 = f56 + 5;
        f53 = i5 % 128;
        if (i5 % 2 != 0) {
            c = '\b';
        } else {
            c = ']';
        }
        if (c != '\b') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static r m83() {
        synchronized (r.class) {
            if (f57 == null) {
                f57 = new r();
            }
        }
        return f57;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ ix m93(r rVar, ix ixVar) {
        int i = f56 + 39;
        f53 = i % 128;
        char c = i % 2 != 0 ? 'I' : '8';
        rVar.f58 = ixVar;
        if (c == 'I') {
            int i2 = 13 / 0;
        }
        return ixVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m105(r rVar, ISAdQualityInitError iSAdQualityInitError, String str) {
        int i = f56 + 103;
        f53 = i % 128;
        char c = i % 2 != 0 ? '1' : (char) 21;
        rVar.m109(iSAdQualityInitError, str);
        if (c != 21) {
            int i2 = 33 / 0;
        }
        int i3 = f56 + 7;
        f53 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized boolean m116() {
        boolean z;
        int i = f56 + 37;
        int i2 = i % 128;
        f53 = i2;
        if ((i % 2 != 0 ? (char) 29 : (char) 17) != 29) {
            z = this.f69;
        } else {
            z = this.f69;
            int i3 = 81 / 0;
        }
        int i4 = i2 + 45;
        f56 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m98(r rVar) {
        int i = f56 + 41;
        f53 = i % 128;
        if (!(i % 2 != 0)) {
            rVar.m80(true);
        } else {
            rVar.m80(false);
        }
        int i2 = f53 + 119;
        f56 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        int i3 = 69 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m106(boolean z) {
        int i = f56 + 15;
        f53 = i % 128;
        if ((i % 2 != 0 ? '\n' : 'U') != 'U') {
            this.f70 = z;
            throw null;
        }
        this.f70 = z;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private synchronized void m111(boolean z) {
        int i = f56;
        int i2 = i + 65;
        f53 = i2 % 128;
        int i3 = i2 % 2;
        this.f74 = z;
        int i4 = i + 93;
        f53 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m99(r rVar, Context context) {
        int i = f53 + 89;
        f56 = i % 128;
        int i2 = i % 2;
        rVar.m97(context);
        int i3 = f56 + 93;
        f53 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m109(ISAdQualityInitError iSAdQualityInitError, String str) {
        int i = f53 + 93;
        f56 = i % 128;
        int i2 = i % 2;
        m86(this.f59, iSAdQualityInitError, str);
        int i3 = f56 + 87;
        f53 = i3 % 128;
        if (!(i3 % 2 != 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized ISAdQualityLogLevel m115() {
        int i = f56 + 37;
        f53 = i % 128;
        if (!(i % 2 == 0)) {
            throw null;
        }
        return this.f68;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m100(r rVar, boolean z) {
        int i = f53 + 37;
        f56 = i % 128;
        boolean z2 = i % 2 != 0;
        rVar.m106(z);
        if (!z2) {
            throw null;
        }
        int i2 = f53 + 111;
        f56 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m104(ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i = f56;
        int i2 = i + 3;
        f53 = i2 % 128;
        int i3 = i2 % 2;
        this.f68 = iSAdQualityLogLevel;
        int i4 = i + 1;
        f53 = i4 % 128;
        if ((i4 % 2 != 0 ? '(' : (char) 29) == '(') {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m95(Activity activity, String str, ISAdQualityConfig iSAdQualityConfig) {
        int i = f56 + 51;
        f53 = i % 128;
        int i2 = i % 2;
        m96(activity.getApplication(), activity, str, iSAdQualityConfig);
        int i3 = f53 + 99;
        f56 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0056 */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0155, code lost:
    
        if ((r5.isUserIdSet() ? '3' : ']') != ']') goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0164, code lost:
    
        if ((!r5.isUserIdSet()) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01c3, code lost:
    
        r11 = m94((char) android.text.TextUtils.getOffsetBefore(com.ironsource.mediationsdk.config.VersionInfo.MAVEN_GROUP, 0), (android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 233, (android.view.ViewConfiguration.getTouchSlop() >> 8) + 60).intern();
        com.ironsource.adqualitysdk.sdk.i.n.ﻐ(r0, r11);
        m86((java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener>) r5.getAdQualityInitListeners(), com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.ILLEGAL_USER_ID, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01ec, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m96(android.app.Application r11, android.app.Activity r12, java.lang.String r13, @androidx.annotation.Nullable com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r14) {
        /*
            Method dump skipped, instruction units count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.m96(android.app.Application, android.app.Activity, java.lang.String, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):void");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m84(Application application, String str, ISAdQualityConfig iSAdQualityConfig) {
        int i = f56 + 81;
        f53 = i % 128;
        int i2 = i % 2;
        m96(application, null, str, iSAdQualityConfig);
        int i3 = f56 + 9;
        f53 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized void m87(boolean z) {
        int i = f56 + 89;
        f53 = i % 128;
        if (i % 2 != 0) {
            this.f73 = false;
        } else {
            this.f73 = true;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m86(final Set<ISAdQualityInitListener> set, final ISAdQualityInitError iSAdQualityInitError, final String str) {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.r.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m138() {
                for (ISAdQualityInitListener iSAdQualityInitListener : set) {
                    if (iSAdQualityInitListener != null) {
                        iSAdQualityInitListener.adQualitySdkInitFailed(iSAdQualityInitError, str);
                    }
                }
                set.clear();
            }
        });
        int i = f56 + 37;
        f53 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean m88(ISAdQualityConfig iSAdQualityConfig) {
        int i = f53 + 121;
        f56 = i % 128;
        int i2 = i % 2;
        if ((this.f75 == null ? '\"' : '>') == '\"') {
            return true;
        }
        try {
            String str = (String) iSAdQualityConfig.getMetaData().get(m94((char) (TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0) + 34201), Gravity.getAbsoluteGravity(0, 0) + 960, (ViewConfiguration.getPressedStateDuration() >> 16) + 13).intern());
            if (!TextUtils.isEmpty(str)) {
                return IronSourceVideoBridge.jsonObjectInit(str).optBoolean(m94((char) ExpandableListView.getPackedPositionGroup(0L), 1559 - TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0'), ExpandableListView.getPackedPositionType(0L) + 22).intern());
            }
            int i3 = f53 + 105;
            f56 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean m81(String str) {
        if ((m114() ? '\r' : '_') != '\r') {
            if (!m63()) {
                n.ﻐ(m94((char) (22597 - (ViewConfiguration.getLongPressTimeout() >> 16)), KeyEvent.keyCodeFromString(VersionInfo.MAVEN_GROUP) + 74, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 12).intern(), m94((char) (MotionEvent.axisFromString(VersionInfo.MAVEN_GROUP) + 52956), 602 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 65 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern());
                int i = f53 + 49;
                f56 = i % 128;
                if (i % 2 != 0) {
                    return false;
                }
                throw null;
            }
            if (!TextUtils.isEmpty(str)) {
                int i2 = f53 + 83;
                f56 = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            n.ﻐ(m94((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 22597), 74 - TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0), 12 - Color.red(0)).intern(), m94((char) ((ViewConfiguration.getTapTimeout() >> 16) + 53780), 666 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getScrollBarSize() >> 8) + 34).intern());
            int i4 = f56 + 33;
            f53 = i4 % 128;
            if ((i4 % 2 != 0 ? ',' : '1') != ',') {
                return false;
            }
            int i5 = 30 / 0;
            return false;
        }
        n.ﻐ(m94((char) (22598 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0, 0) + 75, 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), m94((char) (Process.myPid() >> 22), (ViewConfiguration.getTapTimeout() >> 16) + 549, 51 - ImageFormat.getBitsPerPixel(0)).intern());
        int i6 = f53 + 85;
        f56 = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m78(Context context, String str, boolean z, boolean z2, boolean z3) {
        int i = f56 + 17;
        f53 = i % 128;
        if (i % 2 == 0) {
            String str2 = m72().ｋ();
            m72().ﾇ(str);
            if ((str == null ? (char) 29 : 'C') != 'C') {
                n.ﻐ(m94((char) (TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0', 0) + 22598), TextUtils.getOffsetAfter(VersionInfo.MAVEN_GROUP, 0) + 74, 11 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0', 0, 0)).intern(), m94((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 701 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 92 - Process.getGidForName(VersionInfo.MAVEN_GROUP)).intern());
            } else if (str.equals(m94((char) TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0), 792 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0'), (ViewConfiguration.getPressedStateDuration() >> 16) + 17).intern())) {
                String strIntern = m94((char) (22597 - TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0)), 74 - Drawable.resolveOpacity(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m94((char) (ExpandableListView.getPackedPositionChild(0L) + 1), Color.rgb(0, 0, 0) + 16778026, TextUtils.getOffsetAfter(VersionInfo.MAVEN_GROUP, 0) + 40).intern());
                sb.append(str);
                sb.append(m94((char) View.MeasureSpec.getSize(0), 851 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 77 - TextUtils.getOffsetAfter(VersionInfo.MAVEN_GROUP, 0)).intern());
                n.ﻐ(strIntern, sb.toString());
            } else {
                String strIntern2 = m94((char) (22596 - TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0')), 74 - Color.alpha(0), 11 - TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0, 0)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m94((char) (62092 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 927 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 33 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern());
                sb2.append(str);
                n.ﻛ(strIntern2, sb2.toString());
            }
            as.ﻐ().ﾇ(new AnonymousClass3(z, context, z2, str2, z3));
            JSONObject jSONObjectM74 = m74();
            if (jSONObjectM74 != null) {
                as.ﻐ().ﻛ(jSONObjectM74);
                return;
            }
            as.ﻐ().ﾇ(context, m72(), true);
            int i2 = f56 + 23;
            f53 = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            } else {
                throw null;
            }
        }
        m72().ｋ();
        m72().ﾇ(str);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m114() {
        boolean z;
        int i = f56 + 55;
        int i2 = i % 128;
        f53 = i2;
        int i3 = i % 2;
        z = this.f72;
        int i4 = i2 + 49;
        f56 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m97(Context context) {
        int i = f56 + 39;
        f53 = i % 128;
        int i2 = i % 2;
        String str = this.f60.ﾇ(m94((char) (31752 - (ViewConfiguration.getJumpTapTimeout() >> 16)), View.MeasureSpec.getSize(0) + 973, KeyEvent.normalizeMetaState(0) + 10).intern());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new je(context, m94((char) TextUtils.indexOf(VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP), (Process.myTid() >> 22) + 983, 25 - Color.red(0)).intern(), m94((char) (25929 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1007, 25 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern()).ﾒ(m94((char) (31752 - TextUtils.getOffsetAfter(VersionInfo.MAVEN_GROUP, 0)), 973 - Gravity.getAbsoluteGravity(0, 0), 9 - Process.getGidForName(VersionInfo.MAVEN_GROUP)).intern(), str);
        this.f60.ﾒ(m94((char) (31752 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getFadingEdgeLength() >> 16) + 973, 10 - TextUtils.getOffsetAfter(VersionInfo.MAVEN_GROUP, 0)).intern());
        int i3 = f56 + 11;
        f53 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m113() {
        int i = f56 + 105;
        f53 = i % 128;
        int i2 = i % 2;
        if (!(m114())) {
            if (!m63()) {
                this.f69 = true;
                int i3 = f53 + 45;
                f56 = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            int i5 = f53 + 121;
            f56 = i5 % 128;
            int i6 = i5 % 2;
            n.ﻐ(m94((char) (22597 - KeyEvent.normalizeMetaState(0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 74, 12 - TextUtils.getTrimmedLength(VersionInfo.MAVEN_GROUP)).intern(), m94((char) View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 1092, Color.alpha(0) + 48).intern());
            return;
        }
        n.ﻐ(m94((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 22597), TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0') + 75, 12 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m94((char) (58650 - AndroidCharacter.getMirror('0')), TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0) + 1032, 60 - (ViewConfiguration.getEdgeSlop() >> 16)).intern());
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m94(char c, int i, int i2) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i2];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i2) {
                    cArr[i3] = (char) ((((long) f54[i + i3]) ^ (((long) i3) * f55)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m77(Context context) {
        try {
            context.registerReceiver(new BroadcastReceiver() { // from class: com.ironsource.adqualitysdk.sdk.i.r.1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    jy.ﾒ(intent);
                }
            }, new IntentFilter(m94((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.blue(0) + 1140, TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0', 0, 0) + 38).intern()), null, s.ﻐ());
            int i = f56 + 109;
            f53 = i % 128;
            int i2 = i % 2;
        } catch (Throwable th) {
            n.ﾒ(m94((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 22597), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 74, (ViewConfiguration.getPressedStateDuration() >> 16) + 12).intern(), m94((char) Color.blue(0), View.MeasureSpec.getSize(0) + 1177, 35 - (Process.myPid() >> 22)).intern(), th);
        }
    }
}
