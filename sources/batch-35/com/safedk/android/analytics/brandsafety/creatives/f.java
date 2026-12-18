package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends d {
    private static final String d = "VastAdParser";
    private static final CharSequence e = "acao/yes";
    public static final List<VastAdTagUri> c = new ArrayList();

    public static class a {
        private boolean a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private List<String> i;
        private List<String> j;
        private List<String> k;
        private List<String> l;
        private List<String> m;
        private List<String> n;
        private List<String> o;
        private List<String> p;
        private List<String> q;
        private List<String> r;

        a(String str, String str2, String str3, String str4, ArrayList<String> arrayList, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, boolean z, String str5, List<String> list8, String str6, List<String> list9) {
            this.a = false;
            this.k = new ArrayList();
            this.l = new ArrayList();
            this.m = new ArrayList();
            this.n = new ArrayList();
            this.d = str;
            this.e = str2;
            this.b = str3;
            this.c = str4;
            this.k = arrayList;
            this.l = list;
            this.m = list2;
            this.n = list3;
            this.o = list4;
            this.p = list5;
            this.q = list6;
            this.r = list7;
            this.a = z;
            this.g = z ? str5 : null;
            this.j = list8;
            this.h = str6;
            this.i = list9;
            k.b(f.d, "Vast ad created:\nvastAdId=" + str + "\nadSystem=" + str2 + "\nclickUrl=" + str3 + "\nvideoUrl=" + str4 + "\nprefetchResourceUrls=" + (arrayList != null ? arrayList.toString() : "null") + "\nstaticResourceUrls=" + (list != null ? list.toString() : "null") + "\niframeResourceUrls=" + (list2 != null ? list2.toString() : "null") + "\nhtmlResourceUrls=" + (list3 != null ? list3.toString() : "null") + "\nvideoCompletedUrls=" + (list4 != null ? list4.toString() : "null") + "\nvideoTrackingEventUrls=" + (list5 != null ? list5.toString() : "null") + "\nclickTrackingUrls=" + (list6 != null ? list6.toString() : "null") + "\ncompanionClickTrackingUrls=" + (list7 != null ? list7.toString() : "null") + "\ncontainsMediaFileWithJsAppAttribute=" + z + "\nadParameters=" + (str5 != null ? str5.toString() : "null") + "\nimpressionUrls=" + (list8 != null ? list8.toString() : "null") + "\nmediaUrlList=" + (list9 != null ? list9.toString() : "null"));
        }

        a(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
            this.a = false;
            this.k = new ArrayList();
            this.l = new ArrayList();
            this.m = new ArrayList();
            this.n = new ArrayList();
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.j = list;
            this.o = list2;
            this.p = list3;
            this.q = list4;
            this.r = list5;
            k.b(f.d, "Vast ad created:\nvastAdId=" + str + "\nadSystem=" + str2 + "\nvastAdUri=" + str3 + "\nvideoCompletedUrls=" + (list2 != null ? list2.toString() : "null") + "\nvideoTrackingEventUrls=" + (list3 != null ? list3.toString() : "null") + "\nclickTrackingUrls=" + (list4 != null ? list4.toString() : "null") + "\ncompanionClickTrackingUrls=" + (list5 != null ? list5.toString() : "null") + "\nimpressionUrls=" + (list != null ? list.toString() : "null"));
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.d;
        }

        public void a(String str) {
            this.d = str;
        }

        public String d() {
            return this.e;
        }

        public void b(String str) {
            this.e = str;
        }

        public String e() {
            return this.f;
        }

        public void c(String str) {
            this.f = str;
        }

        public String f() {
            return this.g;
        }

        public String g() {
            return this.h;
        }

        public List<String> h() {
            return this.i;
        }

        public List<String> i() {
            return this.j;
        }

        public void a(List<String> list) {
            this.j = list;
        }

        public List<String> j() {
            return this.k;
        }

        public List<String> k() {
            return this.l;
        }

        public List<String> l() {
            return this.m;
        }

        public List<String> m() {
            return this.n;
        }

        public List<String> n() {
            return this.o;
        }

        public void b(List<String> list) {
            this.o = list;
        }

        public List<String> o() {
            return this.p;
        }

        public void c(List<String> list) {
            this.p = list;
        }

        public List<String> p() {
            return this.q;
        }

        public void d(List<String> list) {
            this.q = list;
        }

        public List<String> q() {
            return this.r;
        }

        public void e(List<String> list) {
            this.r = list;
        }

        public boolean r() {
            return this.a && !s();
        }

        private boolean s() {
            for (String str : this.i) {
                if (k.z(str)) {
                    Logger.d(f.d, "video file exists: " + str);
                    return true;
                }
            }
            k.b(f.d, "video file doesn't exist: " + h().toString());
            return false;
        }

        public String toString() {
            return "vastAdId=" + (this.d == null ? "null" : this.d) + ", adSystem=" + (this.e == null ? "null" : this.e) + ", clickUrl=" + (this.b == null ? "null" : this.b) + ", videoUrl=" + (this.c == null ? "null" : this.c) + ", vastAdUri=" + (this.f == null ? "null" : this.f) + ", mediaUrlList=" + (this.i == null ? "null" : this.i.toString());
        }
    }

    public static ArrayList<a> a(String str, boolean z, String str2) {
        ArrayList<a> arrayList = new ArrayList<>();
        List listA = k.a(com.safedk.android.utils.f.v(), str);
        if (listA.size() == 0) {
            Logger.d(d, "No ad blocks detected, exiting");
            return arrayList;
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            a aVarB = b((String) it.next(), z, str2);
            if (aVarB != null) {
                arrayList.add(aVarB);
            }
        }
        return arrayList;
    }

    private static String a(String str, String str2) throws UnsupportedEncodingException {
        if (CreativeInfoManager.a(str2, AdNetworkConfiguration.ao, false) && str.contains("%25")) {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            Logger.d(d, "Decoding URL - url was decoded once");
            if (strDecode.contains("%25")) {
                strDecode = URLDecoder.decode(strDecode, "UTF-8");
                Logger.d(d, "Decoding URL - url was decoded twice");
            }
            return strDecode;
        }
        return str;
    }

    public static a b(String str, boolean z, String str2) {
        try {
            k.b(d, "vast ad info parse started, response = " + str);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (a(com.safedk.android.utils.f.t(), str, -1, z).size() == 0) {
                Logger.d(d, "No ad blocks detected, exiting");
                return null;
            }
            String strA = null;
            String strA2 = null;
            List<String> listA = a(com.safedk.android.utils.f.u(), str, 1, z);
            if (listA.size() > 0) {
                strA = a(listA.get(0), false);
                Logger.d(d, "Ad ID detected: " + strA);
            }
            String strA3 = null;
            List<String> listA2 = a(com.safedk.android.utils.f.m(), str, 1, z);
            if (listA2.size() > 0) {
                strA3 = a(k.k(a(listA2.get(0), z)), str2);
                k.b(d, "Vast ad uri added to followed urls : " + strA3);
                c.add(new PrefetchVastAdTagUri(strA3));
            }
            List<String> listA3 = a(com.safedk.android.utils.f.r(), str, 1, z);
            if (listA3.size() > 0) {
                strA2 = a(listA3.get(0), false);
                Logger.d(d, "Ad system detected : " + strA2);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = a(com.safedk.android.utils.f.d(), str, 1, z).iterator();
            while (it.hasNext()) {
                String strReplace = k.k(a(it.next(), z)).replace("\\/", "/");
                arrayList.add(strReplace);
                Logger.d(d, "impression url identified : " + strReplace);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            List<String> listA4 = a(com.safedk.android.utils.f.g(), str, 1, 2, z);
            for (int i = 0; i < listA4.size(); i += 2) {
                String str3 = listA4.get(i);
                String strK = k.k(a(listA4.get(i + 1), z));
                if (str3.equals("skip") || str3.equals("complete")) {
                    arrayList3.add(strK);
                    Logger.d(d, "Video complete url identified : " + strK);
                } else {
                    arrayList2.add(strK);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<String> it2 = a(com.safedk.android.utils.f.f(), str, 1, z).iterator();
            while (it2.hasNext()) {
                arrayList4.add(k.k(a(it2.next(), z)));
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<String> it3 = a(com.safedk.android.utils.f.e(), str, 1, z).iterator();
            while (it3.hasNext()) {
                arrayList5.add(k.k(a(it3.next(), z)));
            }
            if (strA3 != null) {
                return a(strA3, strA, strA2, arrayList, arrayList3, arrayList2, arrayList4, arrayList5);
            }
            return a(str, z, str, strA, strA2, arrayList, arrayList3, arrayList2, arrayList4, arrayList5);
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.e(d, "failed to parse vast data", th);
            return null;
        }
    }

    private static a a(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        if (str == null) {
            return null;
        }
        Logger.d(d, "vast ad uri detected: " + str);
        return new a(str2, str3, str, list, list2, list3, list4, list5);
    }

    private static a a(String str, boolean z, String str2, String str3, String str4, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        String strA;
        String str5;
        Logger.d(d, "no vast ad tag uri");
        boolean z2 = false;
        String str6 = null;
        String str7 = null;
        String strA2 = null;
        String strA3 = null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        List<String> listA = a(com.safedk.android.utils.f.s(), str2, 0, false);
        Logger.d(d, "Number of creatives XML elements: " + listA.size());
        if (listA.size() == 0) {
            k.b(d, "Number of creatives XML elements is 0, the xml is:\n" + str2);
        }
        String str8 = null;
        for (String str9 : listA) {
            List<String> listA2 = a(com.safedk.android.utils.f.n(), str9, 1, false);
            if (listA2.size() > 0) {
                Logger.d(d, "companion click url list: " + listA2.toString());
                strA = a(listA2.get(0), false);
            } else {
                Logger.d(d, "companion click url list is empty");
                strA = str8;
            }
            List<String> listA3 = a(com.safedk.android.utils.f.q(), str9, 1, false);
            if (listA3.size() > 0) {
                Logger.d(d, "click url list: " + listA3);
                strA3 = a(listA3.get(0), z);
                if (strA == null) {
                    strA = a(listA3.get(0), false);
                }
                Iterator<String> it = listA3.iterator();
                while (it.hasNext()) {
                    arrayList.add(a(it.next(), z));
                }
            } else {
                Logger.d(d, "click url list is empty");
            }
            if (!TextUtils.isEmpty(strA)) {
                str6 = strA;
            }
            for (String str10 : a(com.safedk.android.utils.f.p(), str9, -1, z)) {
                List<String> listA4 = a(com.safedk.android.utils.f.o(), str10, -1, z);
                List<String> listA5 = a(com.safedk.android.utils.f.p(), str10, 1, z);
                String strA4 = a(listA5.get(0), z);
                if (listA4.size() > 0) {
                    z2 = true;
                    arrayList.add(strA4);
                    Logger.d(d, "contains media file with JS app attribute");
                } else if (listA5.size() > 0) {
                    arrayList5.add(strA4);
                    Logger.d(d, "adding media file : " + strA4);
                } else {
                    Logger.d(d, "cannot detect media resource in. skipping");
                }
            }
            List<String> listA6 = a(com.safedk.android.utils.f.h(), str9, 1, z);
            if (listA6.size() > 0) {
                strA2 = a(listA6.get(0), z);
                if (k.v(strA2)) {
                    k.b(d, "ad parameters is JSON : " + strA2);
                    ArrayList<String> arrayListH = k.h(strA2);
                    if (arrayListH.size() > 0) {
                        for (String str11 : arrayListH) {
                            Logger.d(d, "ad parameters media url : " + str11);
                            if (k.z(str11)) {
                                Logger.d(d, "ad parameters media url is video url : " + str11);
                                arrayList5.add(a(str11, z));
                            }
                        }
                    }
                } else {
                    k.b(d, "found ad parameters = " + strA2);
                }
            }
            List<String> listA7 = a(com.safedk.android.utils.f.l(), str2, 1, z);
            if (listA7.size() > 0) {
                arrayList.add("element:ytId:" + listA7.get(0));
                Logger.d(d, "handle no vast ad Uri - added element to prefetch collection: " + listA7.get(0));
            }
            String str12 = null;
            Iterator it2 = arrayList5.iterator();
            while (true) {
                str5 = str12;
                if (!it2.hasNext()) {
                    str12 = null;
                    break;
                }
                str12 = (String) it2.next();
                if (k.z(str12) && str12.contains(e)) {
                    Logger.d(d, "found google videoUrl : " + str12);
                    break;
                }
                if (!k.z(str12) || str5 != null) {
                    str12 = str5;
                }
            }
            if (str12 == null && str5 != null) {
                Logger.d(d, "found first MP4 videoUrl : " + str5);
                str12 = str5;
            }
            if (str12 == null && arrayList5.size() > 0) {
                str12 = (String) arrayList5.get(0);
                Logger.d(d, "found first videoUrl : " + str12);
            }
            if (!TextUtils.isEmpty(str12)) {
                if (!arrayList.contains(str12)) {
                    arrayList.add(str12);
                }
                str7 = str12;
            }
            if (!TextUtils.isEmpty(strA)) {
                Logger.d(d, "VAST ad found click Url = " + strA);
            }
            if (!TextUtils.isEmpty(str12)) {
                Logger.d(d, "VAST ad found video url = " + str12);
            }
            str8 = strA;
        }
        a(str, z, arrayList2, com.safedk.android.utils.f.k());
        a(str, z, arrayList3, com.safedk.android.utils.f.j());
        a(str, z, arrayList4, com.safedk.android.utils.f.i());
        if (str6 != null) {
            arrayList.remove(str6);
        }
        return new a(str3, str4, str6, str7, arrayList, arrayList2, arrayList3, arrayList4, list2, list3, list4, list5, z2, strA2, list, strA3, arrayList5);
    }

    private static void a(String str, boolean z, List<String> list, Pattern pattern) {
        Iterator<String> it = a(pattern, str, 1, z).iterator();
        while (it.hasNext()) {
            String strE = k.E(it.next());
            List<String> listA = a(com.safedk.android.utils.f.w(), strE, 1, z);
            if (listA.size() > 0) {
                strE = listA.get(0);
            }
            try {
                new URL(strE);
                list.add(strE);
            } catch (MalformedURLException e2) {
                Logger.d(d, "resources inner text is malformed. cannot add this url to the resources list");
            }
        }
    }

    public static boolean a(String str) {
        return com.safedk.android.utils.f.b().matcher(str).find();
    }

    public static void b(String str) {
        List<String> listA = a(com.safedk.android.utils.f.m(), str, 1, true);
        if (listA.size() > 0) {
            String strK = k.k(a(listA.get(0), true));
            k.b(d, "Vast ad uri added to followed urls : " + strK);
            c.add(new PrefetchVastAdTagUri(strK));
        }
    }
}
