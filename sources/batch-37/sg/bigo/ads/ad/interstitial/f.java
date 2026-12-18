package sg.bigo.ads.ad.interstitial;

import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f {
    public final int a;
    public final int b;
    public final String c;
    public final boolean d;

    /* JADX WARN: Enum visitor error
    ny4cht.hn6rpj: Init of enum field 'a' uses external variables
    	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
    	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
    	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
    	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
    	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final a a;
        public static final a b;
        public static final a c;
        public static final a d;
        public static final a e;
        public static final a f;
        public static final a g;
        public static final a h;
        public static final a i;
        public static final a j;
        public static final a k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f26l;
        public static final a m;
        public static final a n;
        public static final a o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f27p;
        private static final /* synthetic */ a[] v;
        public final int q;
        public final int r;
        public final int s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f28t;
        public final int u;

        static {
            int i2 = R.string.bigo_ad_ic_blank;
            int i3 = R.drawable.bigo_ad_ic_star;
            int i4 = R.string.bigo_ad_comment_num_text;
            a aVar = new a("STAR", 0, 0, i2, i3, i4, 0);
            a = aVar;
            int i5 = R.string.bigo_ad_download_num_text;
            a aVar2 = new a("DOWNLOAD_NUM", 1, 0, i2, 0, i5, 0);
            b = aVar2;
            int i6 = R.drawable.bigo_ad_ic_everyone;
            int i7 = R.string.bigo_ad_ic_everyone;
            a aVar3 = new a("Everyone", 2, 0, 0, i6, i7, R.drawable.bigo_ad_ic_everyone_ic_info);
            c = aVar3;
            int i8 = R.drawable.bigo_ad_ic_web;
            int i9 = R.string.bigo_ad_ic_web;
            a aVar4 = new a("WEB", 3, 1, 0, i8, i9, 0);
            d = aVar4;
            int i10 = R.drawable.bigo_ad_ic_recommend;
            int i11 = R.string.bigo_ad_ic_recommended;
            a aVar5 = new a("RECOMMENDED", 4, 1, 0, i10, i11, 0);
            e = aVar5;
            a aVar6 = new a("REVIEWS", 5, 3, 0, R.drawable.bigo_ad_ic_star2, i4, 0);
            f = aVar6;
            int i12 = R.drawable.bigo_ad_ic_phone;
            int i13 = R.string.bigo_ad_ic_application;
            a aVar7 = new a("APPLICATION", 6, 2, 0, i12, i13, 0);
            g = aVar7;
            a aVar8 = new a("DOWNLOAD", 7, 2, 0, R.drawable.bigo_ad_ic_download_box, i5, 0);
            h = aVar8;
            a aVar9 = new a("STAR_WHITE", 8, 0, i2, R.drawable.bigo_ad_ic_star_white, i4, 0);
            i = aVar9;
            a aVar10 = new a("DOWNLOAD_NUM_WHITE", 9, 0, i2, 0, i5, 0);
            j = aVar10;
            a aVar11 = new a("Everyone_WHITE", 10, 0, 0, R.drawable.bigo_ad_ic_everyone_white, i7, R.drawable.bigo_ad_ic_info_white);
            k = aVar11;
            a aVar12 = new a("WEB_WHITE", 11, 4, 0, R.drawable.bigo_ad_ic_web_white, i9, 0);
            f26l = aVar12;
            a aVar13 = new a("RECOMMENDED_WHITE", 12, 4, 0, R.drawable.bigo_ad_ic_recommend_white, i11, 0);
            m = aVar13;
            a aVar14 = new a("REVIEWS_WHITE", 13, 12, 0, R.drawable.bigo_ad_ic_star2_white, i4, 0);
            n = aVar14;
            a aVar15 = new a("APPLICATION_WHITE", 14, 8, 0, R.drawable.bigo_ad_ic_phone_white, i13, 0);
            o = aVar15;
            a aVar16 = new a("DOWNLOAD_WHITE", 15, 8, 0, R.drawable.bigo_ad_ic_download_box_white, i5, 0);
            f27p = aVar16;
            v = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16};
        }

        private a(String str, int i2, int i3, int i4, int i5, int i6, int i7) {
            super(str, i2);
            this.q = i3;
            this.r = i4;
            this.s = i5;
            this.f28t = i6;
            this.u = i7;
        }

        public static List<a> a(int i2) {
            a[] aVarArrValues = values();
            ArrayList arrayList = new ArrayList();
            for (a aVar : aVarArrValues) {
                int i3 = aVar.q;
                if ((i3 & i2) > 0 || i3 == i2) {
                    arrayList.add(aVar);
                }
            }
            return arrayList;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) v.clone();
        }
    }

    public f(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = !sg.bigo.ads.common.utils.q.a(str);
    }
}
