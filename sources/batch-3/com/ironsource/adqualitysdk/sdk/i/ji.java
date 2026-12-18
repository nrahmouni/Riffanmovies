package com.ironsource.adqualitysdk.sdk.i;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ji {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static ji f51;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public boolean f53 = false;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Set<jh> f52 = new HashSet();

    @TargetApi(14)
    public static class d extends ji implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f54 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f55 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static long f56 = -94023936668216804L;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private WeakReference<Activity> f57;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private WeakReference<Application> f58;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private Map<Activity, Boolean> f59;

        private d() {
            this.f59 = new WeakHashMap();
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private void m99(Activity activity) {
            int i = f54 + 119;
            f55 = i % 128;
            int i2 = i % 2;
            Iterator<jh> it = m92().iterator();
            while (true) {
                if ((it.hasNext() ? 'X' : (char) 27) != 'X') {
                    return;
                }
                int i3 = f55 + 73;
                f54 = i3 % 128;
                if (!(i3 % 2 == 0)) {
                    it.next().ﻛ(activity);
                    throw null;
                }
                it.next().ﻛ(activity);
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji
        /* JADX INFO: renamed from: ﻛ */
        public final synchronized boolean mo95() {
            int i = f54 + 71;
            f55 = i % 128;
            int i2 = i % 2;
            if ((this.f59.size() > 0 ? (char) 22 : 'C') != 22) {
                return false;
            }
            int i3 = f54 + 1;
            f55 = i3 % 128;
            if (!(i3 % 2 == 0)) {
                return true;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji
        /* JADX INFO: renamed from: ｋ */
        public final synchronized void mo96(Application application, Activity activity) {
            if (this.f58 == null) {
                this.f58 = new WeakReference<>(application);
                if (activity != null) {
                    m101(activity);
                    synchronized (this) {
                        this.f59.put(activity, Boolean.TRUE);
                    }
                }
                application.registerActivityLifecycleCallbacks(this);
            }
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private void m101(final Activity activity) {
            this.f57 = new WeakReference<>(activity);
            s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ji.d.3
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m102() throws Exception {
                    jy.ﻛ(activity);
                }
            });
            int i = f54 + 49;
            f55 = i % 128;
            int i2 = i % 2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            try {
                synchronized (ji.class) {
                    if (this.f57 == null) {
                        m101(activity);
                        ji.class.notifyAll();
                    }
                }
                Iterator<jh> it = m92().iterator();
                while (it.hasNext()) {
                    it.next().onActivityCreated(activity, bundle);
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ViewConfiguration.getTapTimeout() >> 16).intern(), m98("튨튷틭Ù猗흝ၽ晆骪젛㮜껗䉨뀤\ue22bᜈ\u0b9b禯ꪼ徯\uf301℟ዜ蠪룪\uee9e\ud954\uf08d恭噯", (-1) - ImageFormat.getBitsPerPixel(0)).intern(), e, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            int i = f55 + 55;
            f54 = i % 128;
            int i2 = i % 2;
            try {
                Iterator<jh> it = m92().iterator();
                while (true) {
                    if (!(it.hasNext())) {
                        return;
                    }
                    int i3 = f54 + 95;
                    f55 = i3 % 128;
                    if (!(i3 % 2 != 0)) {
                        it.next().onActivityDestroyed(activity);
                        throw null;
                    }
                    it.next().onActivityDestroyed(activity);
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m98("숴ꁘ쉱父㜻鍱\ue343镸訶뫴羰巩勴싋ꘇ\ue436ᬇୀ\uee90겑\ue39d台困笓ꡡ鱧鵭ε烻⒝엌쯓", TextUtils.indexOf((CharSequence) "", '0') + 1).intern(), e, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            int i = f55 + 101;
            f54 = i % 128;
            int i2 = i % 2;
            try {
                Iterator<jh> it = m92().iterator();
                while (true) {
                    if ((it.hasNext() ? 'X' : '\f') != 'X') {
                        return;
                    }
                    int i3 = f54 + 15;
                    f55 = i3 % 128;
                    if ((i3 % 2 == 0 ? 'M' : '_') != 'M') {
                        it.next().onActivityPaused(activity);
                    } else {
                        it.next().onActivityPaused(activity);
                        int i4 = 4 / 0;
                    }
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern(), m98("븞\udc72빛ผ完ￆ\udb63굘\uf61c웞ጇ旉⻞뻡쪰\udc16札睪舧钱龷\u2fda㩇䌧푏\ue04b\uf1dd㮂\u0cda", View.combineMeasuredStates(0, 0)).intern(), e, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            int i = f55 + 121;
            f54 = i % 128;
            try {
                if ((i % 2 != 0 ? '/' : '1') != '1') {
                    m101(activity);
                    m92().iterator();
                    throw null;
                }
                m101(activity);
                Iterator<jh> it = m92().iterator();
                while (it.hasNext()) {
                    int i2 = f55 + 103;
                    f54 = i2 % 128;
                    if (!(i2 % 2 == 0)) {
                        it.next().onActivityResumed(activity);
                        throw null;
                    }
                    it.next().onActivityResumed(activity);
                }
                int i3 = f55 + 113;
                f54 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ExpandableListView.getPackedPositionGroup(0L)).intern(), m98("婬⨴娩\uf85a᰿롵ῡ槚ቮ\u3098咴ꅋ쪬䢧贃ᢔ荟脬얔倳篅\ud99c練螧〹ᘋ뙨（\ue8a9껬", Color.alpha(0)).intern(), e, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            int i = f54 + 15;
            f55 = i % 128;
            int i2 = i % 2;
            try {
                Iterator<jh> it = m92().iterator();
                while (true) {
                    if ((it.hasNext() ? '\n' : (char) 15) != '\n') {
                        return;
                    }
                    int i3 = f54 + 77;
                    f55 = i3 % 128;
                    int i4 = i3 % 2;
                    it.next().onActivitySaveInstanceState(activity, bundle);
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m98("跙䢄趜髪镝ㄗØ監엛刨\uddd6빲ᴙ⨗ѡޭ哪\ue39c䳶伊거묬\uf496颟\ue788璾㼚\ue015㼗챋枻⡍皧藋긺燯츭嵹훛륩", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern(), e, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            try {
                if (this.f57 == null) {
                    m101(activity);
                }
                synchronized (this) {
                    this.f59.put(activity, Boolean.TRUE);
                }
                Iterator<jh> it = m92().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStarted(activity);
                }
                if (activity.getLocalClassName().equals(m98("䯏ಓ䮬\udee0氷졢\ue134靎ϊᙱ⒣径\udb56湜ﴞ\ue62e鋯ꞓ떋껩橪］ප祵↑ザ왾ǉ錄衃黛즹낺쇍坺逢ࠠ\u1977⾣墡쁜勫\uf823\ue306鿆ꪛ낃", TextUtils.indexOf("", "")).intern())) {
                    return;
                }
                synchronized (this) {
                    if (this.f59.size() == 1 && !this.f53) {
                        m99(activity);
                    }
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ViewConfiguration.getKeyRepeatTimeout() >> 16).intern(), m98("煂宀焇觮\uf127啭㢛亠㥀䄬리蘱\ue182㤓怛㿮ꡱ\uf098⢌睉僫꠨郬ꃜᬆ枭孷\ud86b쎇\udf58", ViewConfiguration.getMaximumFlingVelocity() >> 16).intern(), e, false);
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji
        /* JADX INFO: renamed from: ﾒ */
        public final Activity mo97() {
            int i = f55;
            int i2 = i + 99;
            f54 = i2 % 128;
            int i3 = i2 % 2;
            WeakReference<Activity> weakReference = this.f57;
            if (!(weakReference == null)) {
                return weakReference.get();
            }
            int i4 = i + 63;
            f54 = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            try {
                Iterator<jh> it = m92().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStopped(activity);
                }
                this.f53 = activity.isChangingConfigurations();
                int size = -1;
                synchronized (this) {
                    if (this.f59.containsKey(activity) && !activity.getLocalClassName().equals(m98("䯏ಓ䮬\udee0氷졢\ue134靎ϊᙱ⒣径\udb56湜ﴞ\ue62e鋯ꞓ떋껩橪］ප祵↑ザ왾ǉ錄衃黛즹낺쇍坺逢ࠠ\u1977⾣墡쁜勫\uf823\ue306鿆ꪛ낃", KeyEvent.getMaxKeyCode() >> 16).intern())) {
                        this.f59.remove(activity);
                        size = this.f59.size();
                    }
                }
                if (size >= 0 && size == 0 && !this.f53) {
                    m100(activity);
                }
            } catch (Exception e) {
                kb.ﾇ(m98("뻇豽뺀帍冭\uf5fa⚨傞\uf6d6隝ᤞ項⹁\ueee4삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", TextUtils.indexOf("", "")).intern(), m98("똾ꃀ뙻犮\ued04䥎瓽ˆ︼멬ꖏ쩗⛾쉓簸玈漍\u0bd8㒯㬯鞗卨賏\uecba\udc7a鳣䝖鐉ӻ␘", Color.green(0)).intern(), e, false);
            }
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m98(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.ﾒ) {
                char[] cArr2 = f.ﾒ(f56, cArr, i);
                f.ﾇ = 4;
                while (true) {
                    int i2 = f.ﾇ;
                    if (i2 < cArr2.length) {
                        f.ﻛ = i2 - 4;
                        int i3 = f.ﾇ;
                        cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f56));
                        f.ﾇ++;
                    } else {
                        str2 = new String(cArr2, 4, cArr2.length - 4);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private void m100(Activity activity) {
            Iterator<jh> it = m92().iterator();
            int i = f54 + 51;
            f55 = i % 128;
            int i2 = i % 2;
            while (true) {
                if ((it.hasNext() ? (char) 25 : 'X') != 25) {
                    return;
                }
                int i3 = f55 + 105;
                f54 = i3 % 128;
                int i4 = i3 % 2;
                it.next().ｋ(activity);
            }
        }
    }

    public static class e extends ji {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f61 = 0;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f62 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f63 = 52991;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f64 = 18793;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char f65 = 49886;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char f66 = 60324;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private Context f67;

        public /* synthetic */ e(byte b) {
            this();
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji
        /* JADX INFO: renamed from: ﻛ */
        public final boolean mo95() {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f67.getSystemService(m103("쇎\uf538잁✝㘹\u1a8b갞鋬", (ViewConfiguration.getTapTimeout() >> 16) + 8).intern())).getRunningAppProcesses();
            if (!(runningAppProcesses != null)) {
                int i = f61 + 23;
                f62 = i % 128;
                return i % 2 == 0;
            }
            String packageName = this.f67.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                int i2 = f61 + 41;
                f62 = i2 % 128;
                int i3 = i2 % 2;
                if (!(runningAppProcessInfo.importance != 100)) {
                    if ((runningAppProcessInfo.processName.equals(packageName) ? 'Z' : (char) 28) == 'Z') {
                        return true;
                    }
                }
                int i4 = f61 + 49;
                f62 = i4 % 128;
                int i5 = i4 % 2;
            }
            return false;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji
        /* JADX INFO: renamed from: ｋ */
        public final synchronized void mo96(Application application, Activity activity) {
            int i = f62;
            int i2 = i + 45;
            f61 = i2 % 128;
            int i3 = i2 % 2;
            if (application == null) {
                if ((activity != null ? '`' : (char) 18) == '`') {
                    this.f67 = activity.getApplicationContext();
                }
                int i4 = f61 + 63;
                f62 = i4 % 128;
                int i5 = i4 % 2;
                return;
            }
            int i6 = i + 59;
            f61 = i6 % 128;
            if ((i6 % 2 != 0 ? (char) 18 : '?') != 18) {
                this.f67 = application.getApplicationContext();
            } else {
                this.f67 = application.getApplicationContext();
                throw null;
            }
        }

        private e() {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji
        /* JADX INFO: renamed from: ﾒ */
        public final Activity mo97() {
            int i = f61;
            int i2 = i + 9;
            f62 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 88 / 0;
            }
            int i4 = i + 123;
            f62 = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m103(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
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
                            char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f64)) ^ ((c2 >>> 5) + f63)));
                            cArr3[1] = c3;
                            cArr3[0] = (char) (c2 - (((c3 >>> 5) + f66) ^ ((c3 + i3) ^ ((c3 << 4) + f65))));
                            i3 -= 40503;
                        }
                        int i5 = m.ﾇ;
                        cArr2[i5] = cArr3[0];
                        cArr2[i5 + 1] = cArr3[1];
                        m.ﾇ = i5 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i);
                    }
                }
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m93(jh jhVar) {
        this.f52.remove(jhVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m94(jh jhVar) {
        this.f52.add(jhVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo95();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public abstract void mo96(Application application, Activity activity);

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract Activity mo97();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static synchronized ji m91() {
        if (f51 == null) {
            f51 = new d((byte) 0);
        }
        return f51;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized List<jh> m92() {
        return new ArrayList(this.f52);
    }
}
