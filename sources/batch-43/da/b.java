package da;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.ui.MainActivity;
import com.mgs.carparking.ui.login.splash.SplashActivity;
import com.mgs.carparking.ui.login.splash.SplashOpenSetActivity;
import com.mgs.carparking.ui.login.splash.SplashWxActivity;
import com.mgs.carparking.widgets.BannerView;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AdShowUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public static fa.g a;

    public static void c(AdInfoDetailEntry adInfoDetailEntry, Activity activity) {
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void A(Activity activity, RelativeLayout relativeLayout, AdInfoDetailEntry adInfoDetailEntry) {
        fa.g gVar = new fa.g(activity);
        a = gVar;
        gVar.b(adInfoDetailEntry, 16);
        AdNumShowDao.getInstance().updateWxBannerVideoPauseNum(AdNumShowDao.getInstance().getNum(96) + 1);
    }

    public static void B(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new ea.b(activity).b(frameLayout, adInfoDetailEntry, 24);
        AdNumShowDao.getInstance().updateOpenSetHome3Num(AdNumShowDao.getInstance().getNum(92) + 1);
    }

    public static void C(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new fa.j(activity).a(frameLayout, adInfoDetailEntry, 24);
        AdNumShowDao.getInstance().updateWxRankBannerAdNum(AdNumShowDao.getInstance().getNum(105) + 1);
    }

    public static void D(Activity activity, FrameLayout frameLayout, ArrayList<BannerView.Banner> arrayList, AdInfoDetailEntry adInfoDetailEntry) {
        ea.b bVar = new ea.b(activity);
        if (!f9.e.a(arrayList)) {
            arrayList.add(new BannerView.Banner(adInfoDetailEntry, null, bVar, "", "", "", true, true));
        } else if (frameLayout != null) {
            bVar.b(frameLayout, adInfoDetailEntry, 2);
        }
        AdNumShowDao.getInstance().updateRotationMobNum(AdNumShowDao.getInstance().getNum(14) + 1);
    }

    public static void E(Activity activity, FrameLayout frameLayout, ArrayList<BannerView.Banner> arrayList, AdInfoDetailEntry adInfoDetailEntry) {
        fa.b bVar = new fa.b(activity);
        if (!f9.e.a(arrayList)) {
            arrayList.add(new BannerView.Banner(adInfoDetailEntry, bVar, null, "", "", "", true, true));
        }
        AdNumShowDao.getInstance().updateRotationTdNum(AdNumShowDao.getInstance().getNum(4) + 1);
    }

    public static void F(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new ea.b(activity).b(frameLayout, adInfoDetailEntry, 23);
        AdNumShowDao.getInstance().updatePlayInfoTd1Num(AdNumShowDao.getInstance().getNum(18) + 1);
    }

    public static void G(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new fa.j(activity).a(frameLayout, adInfoDetailEntry, 23);
        AdNumShowDao.getInstance().updateRotationTdNum(AdNumShowDao.getInstance().getNum(17) + 1);
    }

    public static void H(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new ea.b(activity).b(frameLayout, adInfoDetailEntry, 24);
        AdNumShowDao.getInstance().updateOpenSetHome3Num(AdNumShowDao.getInstance().getNum(92) + 1);
    }

    public static void I(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new fa.j(activity).a(frameLayout, adInfoDetailEntry, 22);
        AdNumShowDao.getInstance().updateWxSearchBannerAdNum(AdNumShowDao.getInstance().getNum(107) + 1);
    }

    public static void L(MainActivity mainActivity, AdInfoDetailEntry adInfoDetailEntry) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("adInfoDetailEntry", adInfoDetailEntry);
        bundle.putBoolean("flag", true);
        mainActivity.startActivity(SplashWxActivity.class, bundle);
        mainActivity.overridePendingTransition(0, 0);
    }

    public static void M(MainActivity mainActivity, AdInfoDetailEntry adInfoDetailEntry) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("adInfoDetailEntry", adInfoDetailEntry);
        bundle.putBoolean("flag", true);
        mainActivity.startActivity(SplashOpenSetActivity.class, bundle);
        mainActivity.overridePendingTransition(0, 0);
    }

    public static void N(SplashActivity splashActivity, AdInfoDetailEntry adInfoDetailEntry) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("adInfoDetailEntry", adInfoDetailEntry);
        Intent intent = new Intent(splashActivity, (Class<?>) SplashWxActivity.class);
        intent.putExtras(bundle);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(splashActivity, intent);
        splashActivity.overridePendingTransition(0, 0);
        splashActivity.finish();
    }

    public static void O(SplashActivity splashActivity, AdInfoDetailEntry adInfoDetailEntry) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("adInfoDetailEntry", adInfoDetailEntry);
        Intent intent = new Intent(splashActivity, (Class<?>) SplashOpenSetActivity.class);
        intent.putExtras(bundle);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(splashActivity, intent);
        splashActivity.overridePendingTransition(0, 0);
        splashActivity.finish();
    }

    public static void d(AdInfoDetailEntry adInfoDetailEntry, Activity activity) {
        new fa.f(activity).b(adInfoDetailEntry);
    }

    public static void e(AdInfoDetailEntry adInfoDetailEntry, Activity activity) {
        new ea.d(activity).a(adInfoDetailEntry, 9);
    }

    public static void v(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new ea.b(activity).b(frameLayout, adInfoDetailEntry, 15);
        AdNumShowDao.getInstance().updateOpenSetHome3Num(AdNumShowDao.getInstance().getNum(92) + 1);
    }

    public static void w(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new fa.e(activity).a(frameLayout, adInfoDetailEntry, 15);
        AdNumShowDao.getInstance().updateHome3Num(AdNumShowDao.getInstance().getNum(91) + 1);
    }

    public static void x(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new ea.b(activity).b(frameLayout, adInfoDetailEntry, 25);
        AdNumShowDao.getInstance().updateOpenSetHome3Num(AdNumShowDao.getInstance().getNum(92) + 1);
    }

    public static void y(Activity activity, FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new fa.j(activity).a(frameLayout, adInfoDetailEntry, 25);
        AdNumShowDao.getInstance().updateBannerMoreNum(AdNumShowDao.getInstance().getNum(101) + 1);
    }

    public static void z(Activity activity, RelativeLayout relativeLayout, AdInfoDetailEntry adInfoDetailEntry) {
        new ea.d(activity).a(adInfoDetailEntry, 16);
        AdNumShowDao.getInstance().updateOsetVideoPauseNum(AdNumShowDao.getInstance().getNum(97) + 1);
    }

    public static void J(MainActivity mainActivity, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(21);
        if (num >= list.size() - 1) {
            a(mainActivity, list, 0);
        } else {
            a(mainActivity, list, num + 1);
        }
    }

    public static void K(SplashActivity splashActivity, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(21);
        if (num >= list.size() - 1) {
            g(splashActivity, list, 0);
        } else {
            g(splashActivity, list, num + 1);
        }
    }

    public static void a(MainActivity mainActivity, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(2)) {
                    AdNumShowDao.getInstance().updateSplashIndex(i);
                    L(mainActivity, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    a(mainActivity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSplashIndex(i);
            L(mainActivity, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(28)) {
                    AdNumShowDao.getInstance().updateSplashIndex(i);
                    M(mainActivity, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    a(mainActivity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSplashIndex(i);
            M(mainActivity, adInfoDetailEntry);
        }
    }

    public static void b(Activity activity, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(70);
        if (num >= list.size() - 1) {
            f(activity, list, 0);
        } else {
            f(activity, list, num + 1);
        }
    }

    public static void f(Activity activity, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 1) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(71)) {
                    AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
                    c(adInfoDetailEntry, activity);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    f(activity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
            c(adInfoDetailEntry, activity);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(72)) {
                    AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
                    d(adInfoDetailEntry, activity);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    f(activity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
            d(adInfoDetailEntry, activity);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(73)) {
                    AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
                    e(adInfoDetailEntry, activity);
                    return;
                } else {
                    int i6 = i + 1;
                    if (i6 != list.size()) {
                        i2 = i6;
                    }
                    f(activity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
            e(adInfoDetailEntry, activity);
            return;
        }
        AdNumShowDao.getInstance().updateInterstitialHomeIndex(i);
    }

    public static void g(SplashActivity splashActivity, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(2)) {
                    AdNumShowDao.getInstance().updateSplashIndex(i);
                    N(splashActivity, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    g(splashActivity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSplashIndex(i);
            N(splashActivity, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(28)) {
                    AdNumShowDao.getInstance().updateSplashIndex(i);
                    O(splashActivity, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    g(splashActivity, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSplashIndex(i);
            O(splashActivity, adInfoDetailEntry);
            return;
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(splashActivity, new Intent(splashActivity, (Class<?>) MainActivity.class));
        splashActivity.finish();
    }

    public static void h(Activity activity, FrameLayout frameLayout, ArrayList<BannerView.Banner> arrayList, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(22);
        if (num >= list.size() - 1) {
            i(activity, frameLayout, arrayList, list, 0);
        } else {
            i(activity, frameLayout, arrayList, list, num + 1);
        }
    }

    public static void i(Activity activity, FrameLayout frameLayout, ArrayList<BannerView.Banner> arrayList, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(4)) {
                    AdNumShowDao.getInstance().updateRotationIndex(i);
                    E(activity, frameLayout, arrayList, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    i(activity, frameLayout, arrayList, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateRotationIndex(i);
            E(activity, frameLayout, arrayList, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(84)) {
                    AdNumShowDao.getInstance().updateRotationIndex(i);
                    D(activity, frameLayout, arrayList, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    i(activity, frameLayout, arrayList, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateRotationIndex(i);
            D(activity, frameLayout, arrayList, adInfoDetailEntry);
        }
    }

    public static void j(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(27);
        if (num >= list.size() - 1) {
            k(activity, frameLayout, list, 0);
        } else {
            k(activity, frameLayout, list, num + 1);
        }
    }

    public static void k(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(17)) {
                    AdNumShowDao.getInstance().updateSearchIndex(i);
                    G(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    k(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSearchIndex(i);
            G(activity, frameLayout, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(18)) {
                    AdNumShowDao.getInstance().updateSearchIndex(i);
                    F(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    k(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSearchIndex(i);
            F(activity, frameLayout, adInfoDetailEntry);
        }
    }

    public static void l(Activity activity, RelativeLayout relativeLayout, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(95);
        if (num >= list.size() - 1) {
            m(activity, relativeLayout, list, 0);
        } else {
            m(activity, relativeLayout, list, num + 1);
        }
    }

    public static void m(Activity activity, RelativeLayout relativeLayout, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(96)) {
                    AdNumShowDao.getInstance().updateBannerVideoPauseIndexNum(i);
                    A(activity, relativeLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    m(activity, relativeLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateBannerVideoPauseIndexNum(i);
            A(activity, relativeLayout, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(97)) {
                    AdNumShowDao.getInstance().updateBannerVideoPauseIndexNum(i);
                    z(activity, relativeLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    m(activity, relativeLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateBannerVideoPauseIndexNum(i);
            z(activity, relativeLayout, adInfoDetailEntry);
        }
    }

    public static void n(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(90);
        if (num >= list.size() - 1) {
            o(activity, frameLayout, list, 0);
        } else {
            o(activity, frameLayout, list, num + 1);
        }
    }

    public static void o(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(91)) {
                    AdNumShowDao.getInstance().updateHome3Index(i);
                    w(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    k(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateHome3Index(i);
            w(activity, frameLayout, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(92)) {
                    AdNumShowDao.getInstance().updateHome3Index(i);
                    v(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    k(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateHome3Index(i);
            v(activity, frameLayout, adInfoDetailEntry);
        }
    }

    public static void p(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(101)) {
                    AdNumShowDao.getInstance().updateBannerModeIndex(i);
                    y(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    p(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateBannerModeIndex(i);
            y(activity, frameLayout, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(92)) {
                    AdNumShowDao.getInstance().updateBannerModeIndex(i);
                    x(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    k(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateBannerModeIndex(i);
            x(activity, frameLayout, adInfoDetailEntry);
        }
    }

    public static void q(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(100);
        if (num >= list.size() - 1) {
            p(activity, frameLayout, list, 0);
        } else {
            p(activity, frameLayout, list, num + 1);
        }
    }

    public static void r(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(105)) {
                    AdNumShowDao.getInstance().updateRankBannerAdIndexNum(i);
                    C(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    r(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateRankBannerAdIndexNum(i);
            C(activity, frameLayout, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(92)) {
                    AdNumShowDao.getInstance().updateRankBannerAdIndexNum(i);
                    B(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    r(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateRankBannerAdIndexNum(i);
            B(activity, frameLayout, adInfoDetailEntry);
        }
    }

    public static void s(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(104);
        if (num >= list.size() - 1) {
            r(activity, frameLayout, list, 0);
        } else {
            r(activity, frameLayout, list, num + 1);
        }
    }

    public static void t(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list, int i) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        int i2 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(107)) {
                    AdNumShowDao.getInstance().updateSearchBannerAdIndexNum(i);
                    I(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i + 1;
                    if (i3 != list.size()) {
                        i2 = i3;
                    }
                    t(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSearchBannerAdIndexNum(i);
            I(activity, frameLayout, adInfoDetailEntry);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(92)) {
                    AdNumShowDao.getInstance().updateSearchBannerAdIndexNum(i);
                    H(activity, frameLayout, adInfoDetailEntry);
                    return;
                } else {
                    int i5 = i + 1;
                    if (i5 != list.size()) {
                        i2 = i5;
                    }
                    t(activity, frameLayout, list, i2);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateSearchBannerAdIndexNum(i);
            H(activity, frameLayout, adInfoDetailEntry);
        }
    }

    public static void u(Activity activity, FrameLayout frameLayout, List<AdInfoDetailEntry> list) {
        int num = AdNumShowDao.getInstance().getNum(106);
        if (num >= list.size() - 1) {
            t(activity, frameLayout, list, 0);
        } else {
            t(activity, frameLayout, list, num + 1);
        }
    }
}
