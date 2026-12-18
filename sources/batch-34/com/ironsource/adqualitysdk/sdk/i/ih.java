package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ih {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f33 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f34 = 1;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static long f35;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static long f36;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static ih f37;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char[] f38;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static final Object f39;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final Handler f40;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final Context f41;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f42 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f44 = new HashMap<>();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final HashMap<String, ArrayList<e>> f43 = new HashMap<>();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final ArrayList<d> f45 = new ArrayList<>();

    public static class e {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f49 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f50 = -5058332882042908242L;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f51;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public boolean f52;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final IntentFilter f53;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final BroadcastReceiver f54;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m87(String str, int i) {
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
                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f50);
                        g.ｋ++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            }
            return str2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append(m87("釼磄䏓⫦㗻Დ\ue791캵\ud9ad", 59663 - View.combineMeasuredStates(0, 0)).intern());
            sb.append(this.f54);
            sb.append(m87("醎\udbd5\u05fd侕릮\ue35a\u2d72靘", View.MeasureSpec.makeMeasureSpec(0, 0) + 18973).intern());
            sb.append(this.f53);
            sb.append(m87("釓", Color.alpha(0) + 60737).intern());
            String string = sb.toString();
            int i = f51 + 35;
            f49 = i % 128;
            int i2 = i % 2;
            return string;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m77(ih ihVar) {
        int i = f34 + 59;
        f33 = i % 128;
        boolean z = i % 2 != 0;
        ihVar.m82();
        if (z) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static ih m78(Context context) {
        ih ihVar;
        synchronized (f39) {
            if (f37 == null) {
                f37 = new ih(context.getApplicationContext());
            }
            ihVar = f37;
        }
        return ihVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m80() {
        f36 = 4406068861374965067L;
        f38 = new char[]{6249, 17321, 44966, 2993, 30603, 54174, 16280, 39828, 51172, 9140, 36841, 60383, 22495, 46037, 8089, 48861, 58745, 2416, 44400, 53572, 30019, 39250, 15644, 'A', 23444, 47002, 5004, 28595, 52157, 10218, 33709, 57297, 15324, 38866, 62375, 20404, 42996, 64515, 4220, 46168, 51300, 27763, 32891, 9319, 30795, 39944, 12370, 21565, 59425, 3117, 41009, 50376, 6352, 48275, 53483, 29933, 35050, 11506, 16527, 58497, 14469, 23787, 61603, 5309, 43188, 52554, 24898, 47923, 57540, 3259, 43167, 54435, 28852, 40124, 14496, 25739, 32977, 11476, 18682, 62692, 4336, 48372, 55310, 1090, 41044, 52333, 26667, 37950, 12324, 23626, 63562, 9222, 16444, 60541, 58975, 48554, 20900, 62898, 35213, 11651, 'c', 23446, 47002, 4992, 28603, 52156, 10168, 33720, 't', 23438, 47006, 4992, 26344, 15620, 53528, 29974, 2350, 44345, 16697, 58748, 47447, 23895, 61786, 38259, 10598, 52600};
        f35 = -1139156583847797769L;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m86() {
        int i = f33 + 7;
        f34 = i % 128;
        if ((i % 2 == 0 ? (char) 21 : '@') != 21) {
            this.f42 = false;
        } else {
            this.f42 = false;
        }
        m83();
    }

    public static class d {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final ArrayList<e> f47;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final Intent f48;

        public d(Intent intent, ArrayList<e> arrayList) {
            this.f48 = intent;
            this.f47 = arrayList;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m82() {
        int size;
        d[] dVarArr;
        while (true) {
            synchronized (this.f44) {
                size = this.f45.size();
                if (size <= 0) {
                    return;
                }
                dVarArr = new d[size];
                this.f45.toArray(dVarArr);
                this.f45.clear();
            }
            for (int i = 0; i < size; i++) {
                d dVar = dVarArr[i];
                for (int i2 = 0; i2 < dVar.f47.size(); i2++) {
                    dVar.f47.get(i2).f54.onReceive(this.f41, dVar.f48);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m83() {
        synchronized (this.f44) {
            Iterator it = new HashMap(this.f44).keySet().iterator();
            while (it.hasNext()) {
                m76((BroadcastReceiver) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m84() {
        int i = f34 + 35;
        f33 = i % 128;
        if (i % 2 != 0) {
        }
        this.f42 = true;
    }

    static {
        m80();
        f39 = new Object();
        int i = f34 + 123;
        f33 = i % 128;
        int i2 = i % 2;
    }

    private ih(Context context) {
        this.f41 = context;
        this.f40 = new Handler(context.getMainLooper()) { // from class: com.ironsource.adqualitysdk.sdk.i.ih.5
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    ih.m77(ih.this);
                }
            }
        };
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m76(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f44) {
            ArrayList<IntentFilter> arrayListRemove = this.f44.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int i = 0; i < arrayListRemove.size(); i++) {
                IntentFilter intentFilter = arrayListRemove.get(i);
                for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                    String action = intentFilter.getAction(i2);
                    ArrayList<e> arrayList = this.f43.get(action);
                    if (arrayList != null) {
                        int i3 = 0;
                        while (i3 < arrayList.size()) {
                            if (arrayList.get(i3).f54 == broadcastReceiver) {
                                arrayList.remove(i3);
                                i3--;
                            }
                            i3++;
                        }
                        if (arrayList.size() <= 0) {
                            this.f43.remove(action);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m81(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f38[i2 + i3]) ^ (((long) i3) * f35)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m85(Intent intent) {
        int i;
        ArrayList<e> arrayList;
        String str;
        ArrayList arrayList2;
        char c;
        String strIntern;
        String strIntern2 = m79("┇쾉\uf072\ue52d输끨ꔷ侟灂攺\u0feaぅ┤쿶\uf070\ue509迵끗ꔆ俹炽", AndroidCharacter.getMirror('0') + 60029).intern();
        if (!this.f42) {
            return false;
        }
        synchronized (this.f44) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f41.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(m81((ViewConfiguration.getScrollBarSize() >> 8) + 15, TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0), (char) (ImageFormat.getBitsPerPixel(0) + 6204)).intern());
                sb.append(strResolveTypeIfNeeded);
                sb.append(m81(8 - Drawable.resolveOpacity(0, 0), (-16777201) - Color.rgb(0, 0, 0), (char) (48894 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern());
                sb.append(scheme);
                sb.append(m79("╫瞳考튮潾맖쪵朏놝쉰\u1c8d", 21142 - ImageFormat.getBitsPerPixel(0)).intern());
                sb.append(intent);
                Log.v(strIntern2, sb.toString());
            }
            ArrayList<e> arrayList3 = this.f43.get(intent.getAction());
            if (arrayList3 != null) {
                if (z) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m81((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 12, Process.getGidForName(RootConfig.DEFAULT_URL) + 24, (char) KeyEvent.getDeadChar(0, 0)).intern());
                    sb2.append(arrayList3);
                    Log.v(strIntern2, sb2.toString());
                }
                ArrayList arrayList4 = null;
                int i2 = 0;
                while (i2 < arrayList3.size()) {
                    e eVar = arrayList3.get(i2);
                    if (z) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(m79("┆㼻ᄝ欛䵧ꝷ륃鍛\uf5e3쾳ↆ㮑ᷮ矸䧖ꏀ葻鸌\uf010쩤Ⱬًᡏ独", 6673 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
                        sb3.append(eVar.f53);
                        Log.v(strIntern2, sb3.toString());
                    }
                    if (eVar.f52) {
                        if (z) {
                            Log.v(strIntern2, m81(31 - (ViewConfiguration.getLongPressTimeout() >> 16), KeyEvent.getDeadChar(0, 0) + 36, (char) (ExpandableListView.getPackedPositionType(0L) + 42964)).intern());
                        }
                        i = i2;
                        arrayList2 = arrayList4;
                        arrayList = arrayList3;
                        str = scheme;
                    } else {
                        i = i2;
                        ArrayList arrayList5 = arrayList4;
                        arrayList = arrayList3;
                        str = scheme;
                        int iMatch = eVar.f53.match(action, strResolveTypeIfNeeded, scheme, data, categories, strIntern2);
                        if (iMatch >= 0) {
                            if (z) {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(m81(27 - ((Process.getThreadPriority(0) + 20) >> 6), 67 - View.getDefaultSize(0, 0), (char) (Color.blue(0) + 47891)).intern());
                                sb4.append(Integer.toHexString(iMatch));
                                Log.v(strIntern2, sb4.toString());
                            }
                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                            arrayList6.add(eVar);
                            eVar.f52 = true;
                            arrayList2 = arrayList6;
                        } else {
                            arrayList2 = arrayList5;
                            if (z) {
                                if (iMatch == -4) {
                                    c = '0';
                                    strIntern = m81(View.MeasureSpec.getMode(0) + 8, ExpandableListView.getPackedPositionGroup(0L) + 100, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern();
                                } else if (iMatch == -3) {
                                    c = '0';
                                    strIntern = m81((ViewConfiguration.getScrollBarSize() >> 8) + 6, 94 - Gravity.getAbsoluteGravity(0, 0), (char) (58942 - ExpandableListView.getPackedPositionGroup(0L))).intern();
                                } else if (iMatch == -2) {
                                    c = '0';
                                    strIntern = m79("┯ᓿ䚕끕", 12757 - ((Process.getThreadPriority(0) + 20) >> 6)).intern();
                                } else if (iMatch != -1) {
                                    strIntern = m81(14 - (Process.myTid() >> 22), 112 - ExpandableListView.getPackedPositionType(0L), (char) (26268 - MotionEvent.axisFromString(RootConfig.DEFAULT_URL))).intern();
                                    c = '0';
                                } else {
                                    c = '0';
                                    strIntern = m81(4 - Color.blue(0), 108 - ExpandableListView.getPackedPositionGroup(0L), (char) (AndroidCharacter.getMirror('0') - '0')).intern();
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(m79("╫ᛊ䉏뿁\ueba3✚შ䱞롣\uf586Ⅸዄ仧먈\uf7ea⍐ύ䢗葸\uf1ccⶼᤖ䪧蘜", 13217 - View.combineMeasuredStates(0, 0)).intern());
                                sb5.append(strIntern);
                                Log.v(strIntern2, sb5.toString());
                            }
                            i2 = i + 1;
                            scheme = str;
                            arrayList3 = arrayList;
                            arrayList4 = arrayList2;
                        }
                    }
                    c = '0';
                    i2 = i + 1;
                    scheme = str;
                    arrayList3 = arrayList;
                    arrayList4 = arrayList2;
                }
                ArrayList arrayList7 = arrayList4;
                if (arrayList7 != null) {
                    for (int i3 = 0; i3 < arrayList7.size(); i3++) {
                        ((e) arrayList7.get(i3)).f52 = false;
                    }
                    this.f45.add(new d(intent, arrayList7));
                    if (!this.f40.hasMessages(1)) {
                        this.f40.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m79(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f36);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }
}
