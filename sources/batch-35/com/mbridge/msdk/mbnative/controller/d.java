package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.PreloadListener;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.g;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativePreloadController.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends com.mbridge.msdk.mbnative.controller.b {
    private static final String r = "d";
    private static Map<String, Map<Long, Object>> s = new HashMap();
    private static Map<String, Boolean> t = new HashMap();
    private static Map<String, k> u = new HashMap();
    private static Map<String, Integer> v = new HashMap();
    private static Map<String, Integer> w = new HashMap();
    private static d x = null;
    private static int y = -1;
    private static int z = -2;
    private j b;
    private com.mbridge.msdk.click.a c;
    private l d;
    private String e;
    private Map<String, Object> i;
    private List<Integer> j;
    public List<Integer> k;
    private List<Integer> l;
    private boolean m;
    private boolean n;
    private int o;
    private int p;
    public Queue<Integer> f = null;
    public Queue<Long> g = null;
    private int h = 0;
    private com.mbridge.msdk.foundation.same.task.b q = new com.mbridge.msdk.foundation.same.task.b(com.mbridge.msdk.foundation.controller.c.m().d());

    /* JADX INFO: compiled from: NativePreloadController.java */
    public class a extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }

        public a() {
        }
    }

    /* JADX INFO: compiled from: NativePreloadController.java */
    public class b extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private Runnable j;
        private com.mbridge.msdk.preload.listenter.a l;
        private List<String> h = null;
        private boolean i = false;
        private boolean k = true;

        /* JADX INFO: compiled from: NativePreloadController.java */
        public class a implements Runnable {
            public final /* synthetic */ CampaignUnit a;

            public a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (b.this.j != null) {
                    b bVar = b.this;
                    ((com.mbridge.msdk.mbnative.controller.b) d.this).a.removeCallbacks(bVar.j);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    d.this.a(this.a);
                }
                if (d.s.containsKey("0_" + ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId)) {
                    d.s.remove("0_" + ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId);
                }
                if (b.this.g > 0) {
                    if (((com.mbridge.msdk.foundation.entity.b) this.a).ads.size() > b.this.g) {
                        b bVar2 = b.this;
                        bVar2.d = bVar2.g;
                    } else {
                        b.this.d = ((com.mbridge.msdk.foundation.entity.b) this.a).ads.size();
                    }
                } else if (b.this.g == -1) {
                    b.this.d = 0;
                } else if (b.this.g == -3) {
                    b.this.d = ((com.mbridge.msdk.foundation.entity.b) this.a).ads.size();
                } else if (b.this.g == -2) {
                    if (this.a.getTemplate() == 3) {
                        if (b.this.f != 0) {
                            b bVar3 = b.this;
                            bVar3.d = bVar3.f;
                        }
                    } else if (b.this.e != 0) {
                        b bVar4 = b.this;
                        bVar4.d = bVar4.e;
                    }
                    if (b.this.d <= 0) {
                        b.this.d = ((Integer) d.v.get(((com.mbridge.msdk.foundation.same.net.c) b.this).unitId)).intValue();
                    }
                }
                if (((com.mbridge.msdk.foundation.entity.b) this.a).ads.size() < b.this.d) {
                    b.this.d = ((com.mbridge.msdk.foundation.entity.b) this.a).ads.size();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < ((com.mbridge.msdk.foundation.entity.b) this.a).ads.size(); i++) {
                    CampaignEx campaignEx = (CampaignEx) ((com.mbridge.msdk.foundation.entity.b) this.a).ads.get(i);
                    campaignEx.setCampaignUnitId(((com.mbridge.msdk.foundation.same.net.c) b.this).unitId);
                    boolean zC = t0.c(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx.getPackageName());
                    d.this.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
                    if (arrayList.size() < b.this.d && campaignEx.getOfferType() != 99) {
                        if (t0.c(campaignEx)) {
                            campaignEx.setRtinsType(zC ? 1 : 2);
                        }
                        if (com.mbridge.msdk.foundation.same.c.b(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        } else {
                            t0.a(((com.mbridge.msdk.foundation.same.net.c) b.this).unitId, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                        }
                        b.this.a(campaignEx, null, null);
                    }
                    d dVar = d.this;
                    dVar.a(dVar.m, campaignEx);
                }
                b bVar5 = b.this;
                d.this.a(arrayList2, ((com.mbridge.msdk.foundation.same.net.c) bVar5).unitId);
                com.mbridge.msdk.mbnative.cache.b bVarA = com.mbridge.msdk.mbnative.cache.c.a(this.a.getAds().get(0) != null ? ((CampaignEx) this.a.getAds().get(0)).getType() : 1);
                if (bVarA != null) {
                    bVarA.a(((com.mbridge.msdk.foundation.same.net.c) b.this).unitId, arrayList);
                }
                d.a(b.this.c, ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId);
                if (Looper.myLooper() != null && z) {
                    Looper.loop();
                }
                if (this.a.getAds().get(0) != null) {
                    com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), ((CampaignEx) this.a.getAds().get(0)).getMaitve(), ((CampaignEx) this.a.getAds().get(0)).getMaitve_src());
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativePreloadController.java */
        public class C0004b extends com.mbridge.msdk.foundation.same.c.a {
            public final /* synthetic */ CampaignEx a;
            public final /* synthetic */ Context b;

            public C0004b(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.a = campaignEx;
                this.b = context;
            }

            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.a, this.b, null);
            }
        }

        /* JADX INFO: compiled from: NativePreloadController.java */
        public class c implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;

            public c(String str, int i) {
                this.a = str;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (!b.this.i) {
                    if (b.this.j != null) {
                        b bVar = b.this;
                        ((com.mbridge.msdk.mbnative.controller.b) d.this).a.removeCallbacks(bVar.j);
                    }
                    if (b.this.a() == 1 || b.this.k) {
                        b bVar2 = b.this;
                        d dVar = d.this;
                        String str = this.a;
                        int iA = bVar2.a();
                        b bVar3 = b.this;
                        dVar.a(str, iA, ((com.mbridge.msdk.foundation.same.net.c) bVar3).unitId, ((com.mbridge.msdk.foundation.same.net.c) bVar3).placementId, bVar3.l);
                    }
                } else if (b.this.k) {
                    b bVar4 = b.this;
                    d dVar2 = d.this;
                    String str2 = this.a;
                    int iA2 = bVar4.a();
                    b bVar5 = b.this;
                    dVar2.a(str2, iA2, ((com.mbridge.msdk.foundation.same.net.c) bVar5).unitId, ((com.mbridge.msdk.foundation.same.net.c) bVar5).placementId, bVar5.l);
                }
                if (this.b == -1) {
                    d.b(b.this.c, ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId);
                }
                if (Looper.myLooper() == null || !z) {
                    return;
                }
                Looper.loop();
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativePreloadController.java */
        public class RunnableC0005d implements Runnable {
            public final /* synthetic */ List a;

            public RunnableC0005d(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (!b.this.i && b.this.j != null) {
                    b bVar = b.this;
                    ((com.mbridge.msdk.mbnative.controller.b) d.this).a.removeCallbacks(bVar.j);
                }
                List list = this.a;
                if (list != null && list.size() > 0) {
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        for (Campaign campaign : ((Frame) it.next()).getCampaigns()) {
                            d dVar = d.this;
                            dVar.a(dVar.m, campaign);
                        }
                    }
                    HashMap map = new HashMap();
                    map.put(Long.valueOf(System.currentTimeMillis()), this.a);
                    if (d.s.containsKey("1_" + ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId)) {
                        d.s.remove("1_" + ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId);
                    }
                    d.s.put("1_" + ((com.mbridge.msdk.foundation.same.net.c) b.this).unitId, map);
                }
                if (Looper.myLooper() == null || !z) {
                    return;
                }
                Looper.loop();
            }
        }

        public b(int i) {
            this.c = i;
        }

        public void b(List<String> list) {
            this.h = list;
        }

        public void c(int i) {
            this.e = i;
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(int i) {
            this.f = i;
        }

        public void b(int i) {
            this.g = i;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.l = aVar;
        }

        public void b(boolean z) {
            this.k = z;
        }

        public void a(boolean z) {
            this.i = z;
        }

        public void a(List<g> list, CampaignUnit campaignUnit) {
            d.this.n = true;
            d.this.a(true, this.l, (String) null);
            d.this.a(new Thread(new a(campaignUnit)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                com.mbridge.msdk.foundation.same.c.a(campaignEx, contextD, cVar, new C0004b(campaignEx, contextD, aVar));
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }

        public void a(int i, String str) {
            d.this.a(new Thread(new c(str, i)));
        }

        public void a(Runnable runnable) {
            this.j = runnable;
        }

        public void a(List<Frame> list) {
            d.this.a(new Thread(new RunnableC0005d(list)));
        }
    }

    /* JADX INFO: compiled from: NativePreloadController.java */
    public class c implements Runnable {
        private int a;
        private com.mbridge.msdk.foundation.same.task.d b;
        private int c;
        private String d;
        private String e;
        private com.mbridge.msdk.preload.listenter.a f;
        private boolean g = false;

        public void a(boolean z) {
            this.g = z;
        }

        public c(int i, com.mbridge.msdk.foundation.same.task.d dVar, int i2, String str, String str2) {
            this.a = i;
            this.b = dVar;
            this.c = i2;
            this.d = str;
            this.e = str2;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(true);
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
            } else {
                d.this.n = true;
                if (this.g || this.c == 1) {
                    d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
                }
            }
        }

        public void a(String str) {
            this.d = str;
        }
    }

    public static void b(int i, String str) {
        if (u.containsKey(str)) {
            k kVar = u.get(str);
            if (i == 1) {
                kVar.a(0);
            } else if (i == 2) {
                kVar.b(0);
            }
            u.put(str, kVar);
        }
    }

    public static Map<String, Integer> c() {
        return v;
    }

    public static Map<String, Integer> d() {
        return w;
    }

    public static Map<String, k> e() {
        return u;
    }

    public static Map<String, Map<Long, Object>> f() {
        return s;
    }

    public static Map<String, Boolean> g() {
        return t;
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        ((com.mbridge.msdk.mbnative.controller.b) this).a = new a();
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01f0 */
    public void a(Map<String, Object> map, int i) {
        String str;
        com.mbridge.msdk.preload.listenter.a aVar;
        String str2;
        List list;
        Object obj;
        try {
            this.i = map;
            this.n = false;
            if (map.containsKey("unit_id")) {
                String str3 = (String) map.get("unit_id");
                if (s.containsKey(((i + 1) % 2) + "_" + str3)) {
                    if (!s.containsKey(i + "_" + str3)) {
                        return;
                    }
                }
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                if (map.containsKey("isPreloadImg")) {
                    this.m = ((Boolean) map.get("isPreloadImg")).booleanValue();
                }
                com.mbridge.msdk.click.a aVar2 = this.c;
                if (aVar2 == null) {
                    this.c = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), str3);
                } else {
                    aVar2.a(str3);
                }
                if (map.containsKey("ad_frame_num")) {
                    this.h = ((Integer) map.get("ad_frame_num")).intValue();
                }
                if (map.containsKey("catetory")) {
                    this.e = (String) map.get("catetory");
                }
                if (t.containsKey(str3) && t.get(str3).booleanValue()) {
                    Map<String, Map<Long, Object>> mapF = f();
                    Map<Long, Object> map2 = mapF.get(i + "_" + str3);
                    com.mbridge.msdk.setting.g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                    if (map2 != null && map2.size() > 0) {
                        Long next = map2.keySet().iterator().next();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (gVarD == null) {
                            gVarD = h.b().a();
                        }
                        if (jCurrentTimeMillis - next.longValue() >= gVarD.Z() * 1000) {
                            mapF.remove(str3);
                        } else if (i == 1) {
                            return;
                        }
                    }
                }
                t.put(str3, Boolean.TRUE);
                this.p = 1;
                try {
                    if (map.containsKey("ad_num")) {
                        int iIntValue = ((Integer) map.get("ad_num")).intValue();
                        this.p = iIntValue;
                        if (iIntValue < 1) {
                            this.p = 1;
                        }
                        if (this.p > 10) {
                            this.p = 10;
                        }
                    }
                } catch (Exception unused) {
                    o0.b(r, "ADNUM MUST BE INTEGER");
                }
                v.put(str3, Integer.valueOf(this.p));
                com.mbridge.msdk.preload.listenter.a aVar3 = (!map.containsKey("preload_result_listener") || (obj = map.get("preload_result_listener")) == null) ? null : new com.mbridge.msdk.preload.listenter.a((PreloadListener) obj);
                String strB = com.mbridge.msdk.foundation.controller.c.m().b();
                String strC = com.mbridge.msdk.foundation.controller.c.m().c();
                if (map.containsKey("app_id") && map.containsKey("app_key") && map.containsKey("key_word")) {
                    strB = (String) map.get("app_id");
                    strC = (String) map.get("app_key");
                }
                a(strB, strC, str3);
                l lVarE = h.b().e(strB, str3);
                this.d = lVarE;
                if (lVarE == null) {
                    this.d = l.i(str3);
                }
                if (!map.containsKey(MBridgeConstans.PLACEMENT_ID) || map.get(MBridgeConstans.PLACEMENT_ID) == null) {
                    str = "";
                } else {
                    str = (String) map.get(MBridgeConstans.PLACEMENT_ID);
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                }
                String str4 = str;
                this.j = this.d.b();
                this.k = this.d.c();
                this.l = this.d.c();
                List<Integer> list2 = this.j;
                if (list2 == null || list2.size() <= 0) {
                    com.mbridge.msdk.preload.listenter.a aVar4 = aVar3;
                    if (aVar4 != null) {
                        aVar4.onPreloadFaild("do not have sorceList");
                        return;
                    }
                    return;
                }
                this.f = new LinkedList();
                Iterator<Integer> it = this.j.iterator();
                while (it.hasNext()) {
                    this.f.add(it.next());
                }
                List<Integer> list3 = this.l;
                if (list3 != null && list3.size() > 0) {
                    this.g = new LinkedList();
                    Iterator<Integer> it2 = this.l.iterator();
                    while (it2.hasNext()) {
                        this.g.add(Long.valueOf(it2.next().intValue() * VideoNativePlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD));
                    }
                }
                if (this.j.contains(1) && i == 0) {
                    try {
                        com.mbridge.msdk.preload.listenter.a aVar5 = aVar3;
                        str2 = str3;
                        try {
                            a(1, this.k.get(this.j.indexOf(1)).intValue() * VideoNativePlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD, i, this.d, str3, str4, false, aVar5);
                            com.mbridge.msdk.mbnative.cache.b bVarA = com.mbridge.msdk.mbnative.cache.c.a(1);
                            if (bVarA == null || (list = (List) bVarA.a(str2, 0)) == null || list.size() <= 0) {
                                aVar = aVar5;
                            } else {
                                aVar = aVar5;
                                try {
                                    a(true, aVar, (String) null);
                                } catch (Exception unused2) {
                                }
                            }
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        aVar = aVar3;
                        str2 = str3;
                    }
                } else {
                    aVar = aVar3;
                    str2 = str3;
                }
                a(i, this.d, str2, str4, aVar);
                l lVar = this.d;
                d().put(str2, Integer.valueOf(lVar != null ? lVar.y() * this.p : 1));
                try {
                    int i2 = MBMediaView.p0;
                    e.a(com.mbridge.msdk.foundation.controller.c.m().d(), str2);
                    m0.a();
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a();
                    int iA = a(map.containsKey("native_info") ? (String) map.get("native_info") : null);
                    if (iA <= 0) {
                        iA = this.p;
                    }
                    List<Campaign> listA = a(str2, iA);
                    if (listA != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i3 = 0; i3 < listA.size(); i3++) {
                            CampaignEx campaignEx = (CampaignEx) listA.get(i3);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList.add(campaignEx);
                            }
                        }
                        if (arrayList.size() > 0) {
                            Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, com.mbridge.msdk.foundation.controller.c.m().d(), str2, new CopyOnWriteArrayList(arrayList), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, str2);
                        }
                    }
                } catch (Throwable unused5) {
                    o0.b(r, "init cam cache failed");
                }
            }
        } catch (Exception e) {
            o0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
        }
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e) {
            o0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
        }
        return 0;
    }

    public List<Campaign> a(String str, int i) {
        com.mbridge.msdk.mbnative.cache.b bVarA;
        l lVarE = h.b().e("", str);
        this.d = lVarE;
        if (lVarE == null) {
            this.d = l.i(str);
        }
        List<Integer> listB = this.d.b();
        this.j = listB;
        if (listB == null || listB.size() <= 0 || !this.j.contains(1) || (bVarA = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return (List) bVarA.a(str, i);
    }

    public void a(int i, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar) {
        Queue<Integer> queue = this.f;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int iIntValue = this.f.poll().intValue();
            long jLongValue = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.g;
            if (queue2 != null && queue2.size() > 0) {
                jLongValue = this.g.poll().longValue();
            }
            o0.c(r, "preload start queue adsource = " + iIntValue);
            a(iIntValue, jLongValue, str, str2, this.i, i, lVar, aVar);
        } catch (Throwable unused) {
            o0.b(r, "queue poll exception");
        }
    }

    public void a(int i, long j, String str, String str2, Map<String, Object> map, int i2, l lVar, com.mbridge.msdk.preload.listenter.a aVar) {
        com.mbridge.msdk.mbnative.cache.b bVarA;
        if (i != 1 && (bVarA = com.mbridge.msdk.mbnative.cache.c.a(i)) != null) {
            List list = (List) bVarA.a(str, this.p);
            if (list != null && list.size() > 0) {
                a(true, aVar, (String) null);
                return;
            }
        }
        if (i == 1) {
            a(i, j, i2, lVar, str, str2, true, aVar);
        } else if (i != 2) {
            a(i, j, i2, lVar, str, str2, aVar, false);
        } else {
            a(2, j, i2, lVar, str, str2, aVar, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02af */
    /* JADX WARN: Code duplicated, block: B:128:0x02be */
    /* JADX WARN: Code duplicated, block: B:130:0x02d0 */
    /* JADX WARN: Code duplicated, block: B:133:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:142:0x0303 */
    /* JADX WARN: Code duplicated, block: B:146:0x030e */
    /* JADX WARN: Code duplicated, block: B:148:0x0311 */
    /* JADX WARN: Code duplicated, block: B:149:0x0326 */
    /* JADX WARN: Code duplicated, block: B:150:0x0327 */
    /* JADX WARN: Code duplicated, block: B:151:0x0329 */
    /* JADX WARN: Code duplicated, block: B:154:0x0378 */
    /* JADX WARN: Code duplicated, block: B:157:0x0385 */
    /* JADX WARN: Code duplicated, block: B:162:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:167:0x0414 */
    /* JADX WARN: Code duplicated, block: B:168:0x0416 */
    /* JADX WARN: Code duplicated, block: B:171:0x0447 */
    /* JADX WARN: Code duplicated, block: B:172:0x045b */
    /* JADX WARN: Code duplicated, block: B:174:0x0460 */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x0311, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:151:0x0329, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public void a(int i, long j, int i2, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar, boolean z2) {
        int i3;
        int i4;
        int iOptInt;
        int iA;
        int i5;
        String strA;
        b bVar;
        long j2;
        k kVar;
        JSONArray jSONArrayB;
        JSONException e;
        String str3;
        int iOptInt2;
        String string;
        List list;
        List list2;
        try {
            com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a();
            int iF = this.d.f();
            int iE = this.d.e();
            com.mbridge.msdk.mbnative.service.net.a aVar2 = new com.mbridge.msdk.mbnative.service.net.a(com.mbridge.msdk.foundation.controller.c.m().d());
            com.mbridge.msdk.foundation.same.net.wrapper.e eVar = new com.mbridge.msdk.foundation.same.net.wrapper.e();
            String strB = com.mbridge.msdk.foundation.controller.c.m().b();
            String strC = com.mbridge.msdk.foundation.controller.c.m().c();
            Map<String, Object> map = this.i;
            if (map != null && map.containsKey("app_id") && this.i.containsKey("app_key") && this.i.containsKey("key_word") && this.i.get("key_word") != null) {
                if (this.i.get("app_id") instanceof String) {
                    strB = (String) this.i.get("app_id");
                }
                if (this.i.get("app_key") instanceof String) {
                    strC = (String) this.i.get("app_key");
                }
                String str4 = this.i.get("key_word") instanceof String ? (String) this.i.get("key_word") : null;
                if (!TextUtils.isEmpty(str4)) {
                    eVar.a("smart", i0.b(str4));
                }
            }
            String str5 = strB;
            String str6 = strC;
            eVar.a("app_id", str5);
            eVar.a("unit_id", str);
            eVar.a("req_type", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            if (!TextUtils.isEmpty(this.e)) {
                eVar.a("category", this.e);
            }
            if (!TextUtils.isEmpty(str2)) {
                eVar.a(MBridgeConstans.PLACEMENT_ID, str2);
            }
            eVar.a("sign", SameMD5.getMD5(str5 + str6));
            eVar.a("only_impression", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            String strD = t0.d(str);
            if (!TextUtils.isEmpty(strD)) {
                eVar.a("j", strD);
            }
            int iIntValue = v.get(str).intValue();
            if (iF != y && iF != 0 && iIntValue != 0) {
                if (i2 == 0) {
                    com.mbridge.msdk.mbnative.cache.b bVarA = com.mbridge.msdk.mbnative.cache.c.a(i);
                    if (z2) {
                        if (bVarA != null && (list2 = (List) bVarA.a(str, iIntValue)) != null && list2.size() > 0) {
                            a(true, aVar, (String) null);
                            return;
                        } else {
                            if (this.n) {
                                a("", i2, str, str2, aVar);
                                return;
                            }
                            return;
                        }
                    }
                    if (i != 1 && bVarA != null && (list = (List) bVarA.a(str, iIntValue)) != null && list.size() > 0) {
                        a(true, aVar, (String) null);
                        return;
                    }
                }
                if (iIntValue != 0) {
                    eVar.a("ad_num", iIntValue + "");
                }
                if (this.h != 0) {
                    eVar.a("frame_num", this.h + "");
                }
                if (this.i.containsKey("native_info")) {
                    String str7 = (String) this.i.get("native_info");
                    if (TextUtils.isEmpty(str7)) {
                        i3 = iIntValue;
                    } else {
                        o0.b(r, "nativeinfo" + str7);
                        try {
                            JSONArray jSONArray = new JSONArray(str7);
                            if (jSONArray.length() > 0) {
                                str3 = str7;
                                int i6 = 0;
                                iOptInt = 0;
                                iOptInt2 = 0;
                                while (i6 < jSONArray.length()) {
                                    try {
                                        JSONObject jSONObject = (JSONObject) jSONArray.opt(i6);
                                        int i7 = iOptInt;
                                        i3 = iIntValue;
                                        try {
                                            int iOptInt3 = jSONObject.optInt("id", 0);
                                            if (2 == iOptInt3) {
                                                iOptInt = jSONObject.optInt("ad_num");
                                                if (iF > 0) {
                                                    try {
                                                        jSONObject.put("ad_num", iF);
                                                    } catch (JSONException e2) {
                                                        e = e2;
                                                        o0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
                                                        i4 = iOptInt2;
                                                        string = str3;
                                                        eVar.a("native_info", string);
                                                        iF = i3;
                                                        eVar.a("ad_num", iF + "");
                                                        eVar.a("ping_mode", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                                        if (h.b().d(com.mbridge.msdk.foundation.controller.c.m().b()) == null) {
                                                            h.b().a();
                                                        }
                                                        if (!NativeController.b(this.i)) {
                                                            jSONArrayB = t0.b(com.mbridge.msdk.foundation.controller.c.m().d(), str);
                                                            if (jSONArrayB.length() > 0) {
                                                                eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.h, t0.a(jSONArrayB));
                                                            }
                                                        }
                                                        a(eVar, i);
                                                        if (u.containsKey(str)) {
                                                            iA = 0;
                                                        } else {
                                                            iA = 0;
                                                        }
                                                        if (this.i.containsKey("native_info")) {
                                                            i5 = 1;
                                                            if (i == 1) {
                                                                eVar.a("tnum", this.o + "");
                                                            } else if (i == i5) {
                                                                eVar.a("tnum", this.p + "");
                                                            }
                                                        } else {
                                                            i5 = 1;
                                                            if (i == i5) {
                                                                eVar.a("tnum", this.p + "");
                                                            }
                                                        }
                                                        eVar.a("offset", iA + "");
                                                        eVar.a("ad_type", "42");
                                                        eVar.a("ad_source_id", i + "");
                                                        strA = com.mbridge.msdk.foundation.same.buffer.b.a(str, "native");
                                                        if (!TextUtils.isEmpty(strA)) {
                                                            eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.g, strA);
                                                        }
                                                        if (this.i.containsKey("native_video_width")) {
                                                            eVar.a("video_width", ((Integer) this.i.get("native_video_width")).intValue() + "");
                                                        }
                                                        if (this.i.containsKey("native_video_height")) {
                                                            eVar.a("video_height", ((Integer) this.i.get("native_video_height")).intValue() + "");
                                                        }
                                                        eVar.a("video_version", "2.0");
                                                        bVar = new b(i);
                                                        bVar.setUnitId(str);
                                                        bVar.setPlacementId(str2);
                                                        bVar.setAdType(42);
                                                        bVar.d(i3);
                                                        bVar.c(iOptInt);
                                                        bVar.e(i4);
                                                        bVar.b(iE);
                                                        bVar.a(aVar);
                                                        if (i == 1) {
                                                            bVar.b(true);
                                                        } else {
                                                            bVar.b(true);
                                                        }
                                                        bVar.b(NativeController.a(this.i));
                                                        c cVar = new c(1, bVar, i2, str, str2);
                                                        bVar.a(cVar);
                                                        bVar.a(i2);
                                                        cVar.a(aVar);
                                                        cVar.a(z2);
                                                        cVar.a(str);
                                                        if (i2 == 0) {
                                                            j2 = j;
                                                            aVar2.choiceV3OrV5BySetting(1, eVar, bVar, "", com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                                                        } else {
                                                            j2 = j;
                                                            if (i2 == 1) {
                                                                aVar2.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.utils.d.h().b0, eVar, bVar, MBInterstitialActivity.INTENT_CAMAPIGN, com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                                                            }
                                                        }
                                                        ((com.mbridge.msdk.mbnative.controller.b) this).a.postDelayed(cVar, j2);
                                                        return;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                if (3 == iOptInt3) {
                                                    iOptInt2 = jSONObject.optInt("ad_num");
                                                    if (iF > 0) {
                                                        jSONObject.put("ad_num", iF);
                                                    }
                                                }
                                                iOptInt = i7;
                                            }
                                            i6++;
                                            iIntValue = i3;
                                        } catch (JSONException e3) {
                                            e = e3;
                                            iOptInt = i7;
                                        }
                                    } catch (JSONException e4) {
                                        e = e4;
                                        i3 = iIntValue;
                                    }
                                }
                                i3 = iIntValue;
                                i4 = iOptInt2;
                            } else {
                                i3 = iIntValue;
                                str3 = str7;
                                i4 = 0;
                                iOptInt = 0;
                            }
                            try {
                                this.o = Math.max(iOptInt, i4);
                                string = jSONArray.toString();
                            } catch (JSONException e5) {
                                e = e5;
                                iOptInt2 = i4;
                                o0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
                                i4 = iOptInt2;
                                string = str3;
                            }
                        } catch (JSONException e6) {
                            e = e6;
                            i3 = iIntValue;
                            str3 = str7;
                            iOptInt = 0;
                            iOptInt2 = 0;
                        }
                        eVar.a("native_info", string);
                    }
                    iF = i3;
                    eVar.a("ad_num", iF + "");
                    eVar.a("ping_mode", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                    if (h.b().d(com.mbridge.msdk.foundation.controller.c.m().b()) == null) {
                        h.b().a();
                    }
                    if (!NativeController.b(this.i)) {
                        jSONArrayB = t0.b(com.mbridge.msdk.foundation.controller.c.m().d(), str);
                        if (jSONArrayB.length() > 0) {
                            eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.h, t0.a(jSONArrayB));
                        }
                    }
                    a(eVar, i);
                    if (u.containsKey(str) || (kVar = u.get(str)) == null) {
                        iA = 0;
                    } else if (i == 1 || i != 2) {
                        iA = kVar.a();
                    } else {
                        iA = kVar.b();
                    }
                    if (this.i.containsKey("native_info")) {
                        i5 = 1;
                        if (i == 1) {
                            eVar.a("tnum", this.o + "");
                        } else if (i == i5) {
                            eVar.a("tnum", this.p + "");
                        }
                    } else {
                        i5 = 1;
                        if (i == i5) {
                            eVar.a("tnum", this.p + "");
                        }
                    }
                    eVar.a("offset", iA + "");
                    eVar.a("ad_type", "42");
                    eVar.a("ad_source_id", i + "");
                    strA = com.mbridge.msdk.foundation.same.buffer.b.a(str, "native");
                    if (!TextUtils.isEmpty(strA)) {
                        eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.g, strA);
                    }
                    if (this.i.containsKey("native_video_width") && (this.i.get("native_video_width") instanceof Integer)) {
                        eVar.a("video_width", ((Integer) this.i.get("native_video_width")).intValue() + "");
                    }
                    if (this.i.containsKey("native_video_height") && (this.i.get("native_video_height") instanceof Integer)) {
                        eVar.a("video_height", ((Integer) this.i.get("native_video_height")).intValue() + "");
                    }
                    eVar.a("video_version", "2.0");
                    bVar = new b(i);
                    bVar.setUnitId(str);
                    bVar.setPlacementId(str2);
                    bVar.setAdType(42);
                    bVar.d(i3);
                    bVar.c(iOptInt);
                    bVar.e(i4);
                    bVar.b(iE);
                    bVar.a(aVar);
                    if (i == 1 || z2) {
                        bVar.b(true);
                    }
                    bVar.b(NativeController.a(this.i));
                    c cVar2 = new c(1, bVar, i2, str, str2);
                    bVar.a(cVar2);
                    bVar.a(i2);
                    cVar2.a(aVar);
                    cVar2.a(z2);
                    cVar2.a(str);
                    if (i2 == 0) {
                        j2 = j;
                        aVar2.choiceV3OrV5BySetting(1, eVar, bVar, "", com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                    } else {
                        j2 = j;
                        if (i2 == 1) {
                            aVar2.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.utils.d.h().b0, eVar, bVar, MBInterstitialActivity.INTENT_CAMAPIGN, com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                        }
                    }
                    ((com.mbridge.msdk.mbnative.controller.b) this).a.postDelayed(cVar2, j2);
                    return;
                }
                i3 = iIntValue;
                if (iF != z && iF != 0) {
                    i4 = 0;
                    iOptInt = 0;
                }
                eVar.a("ad_num", iF + "");
                eVar.a("ping_mode", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                if (h.b().d(com.mbridge.msdk.foundation.controller.c.m().b()) == null) {
                    h.b().a();
                }
                if (!NativeController.b(this.i)) {
                    jSONArrayB = t0.b(com.mbridge.msdk.foundation.controller.c.m().d(), str);
                    if (jSONArrayB.length() > 0) {
                        eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.h, t0.a(jSONArrayB));
                    }
                }
                a(eVar, i);
                if (u.containsKey(str)) {
                    iA = 0;
                } else {
                    iA = 0;
                }
                if (this.i.containsKey("native_info")) {
                    i5 = 1;
                    if (i == 1) {
                        eVar.a("tnum", this.o + "");
                    } else if (i == i5) {
                        eVar.a("tnum", this.p + "");
                    }
                } else {
                    i5 = 1;
                    if (i == i5) {
                        eVar.a("tnum", this.p + "");
                    }
                }
                eVar.a("offset", iA + "");
                eVar.a("ad_type", "42");
                eVar.a("ad_source_id", i + "");
                strA = com.mbridge.msdk.foundation.same.buffer.b.a(str, "native");
                if (!TextUtils.isEmpty(strA)) {
                    eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.g, strA);
                }
                if (this.i.containsKey("native_video_width")) {
                    eVar.a("video_width", ((Integer) this.i.get("native_video_width")).intValue() + "");
                }
                if (this.i.containsKey("native_video_height")) {
                    eVar.a("video_height", ((Integer) this.i.get("native_video_height")).intValue() + "");
                }
                eVar.a("video_version", "2.0");
                bVar = new b(i);
                bVar.setUnitId(str);
                bVar.setPlacementId(str2);
                bVar.setAdType(42);
                bVar.d(i3);
                bVar.c(iOptInt);
                bVar.e(i4);
                bVar.b(iE);
                bVar.a(aVar);
                if (i == 1) {
                    bVar.b(true);
                } else {
                    bVar.b(true);
                }
                bVar.b(NativeController.a(this.i));
                c cVar3 = new c(1, bVar, i2, str, str2);
                bVar.a(cVar3);
                bVar.a(i2);
                cVar3.a(aVar);
                cVar3.a(z2);
                cVar3.a(str);
                if (i2 == 0) {
                    j2 = j;
                    aVar2.choiceV3OrV5BySetting(1, eVar, bVar, "", com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                } else {
                    j2 = j;
                    if (i2 == 1) {
                        aVar2.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.utils.d.h().b0, eVar, bVar, MBInterstitialActivity.INTENT_CAMAPIGN, com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                    }
                }
                ((com.mbridge.msdk.mbnative.controller.b) this).a.postDelayed(cVar3, j2);
                return;
                i4 = 0;
                iOptInt = 0;
                iF = i3;
                eVar.a("ad_num", iF + "");
                eVar.a("ping_mode", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                if (h.b().d(com.mbridge.msdk.foundation.controller.c.m().b()) == null) {
                    h.b().a();
                }
                if (!NativeController.b(this.i)) {
                    jSONArrayB = t0.b(com.mbridge.msdk.foundation.controller.c.m().d(), str);
                    if (jSONArrayB.length() > 0) {
                        eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.h, t0.a(jSONArrayB));
                    }
                }
                a(eVar, i);
                if (u.containsKey(str)) {
                    iA = 0;
                } else {
                    iA = 0;
                }
                if (this.i.containsKey("native_info")) {
                    i5 = 1;
                    if (i == 1) {
                        eVar.a("tnum", this.o + "");
                    } else if (i == i5) {
                        eVar.a("tnum", this.p + "");
                    }
                } else {
                    i5 = 1;
                    if (i == i5) {
                        eVar.a("tnum", this.p + "");
                    }
                }
                eVar.a("offset", iA + "");
                eVar.a("ad_type", "42");
                eVar.a("ad_source_id", i + "");
                strA = com.mbridge.msdk.foundation.same.buffer.b.a(str, "native");
                if (!TextUtils.isEmpty(strA)) {
                    eVar.a(com.mbridge.msdk.foundation.same.net.wrapper.e.g, strA);
                }
                if (this.i.containsKey("native_video_width")) {
                    eVar.a("video_width", ((Integer) this.i.get("native_video_width")).intValue() + "");
                }
                if (this.i.containsKey("native_video_height")) {
                    eVar.a("video_height", ((Integer) this.i.get("native_video_height")).intValue() + "");
                }
                eVar.a("video_version", "2.0");
                bVar = new b(i);
                bVar.setUnitId(str);
                bVar.setPlacementId(str2);
                bVar.setAdType(42);
                bVar.d(i3);
                bVar.c(iOptInt);
                bVar.e(i4);
                bVar.b(iE);
                bVar.a(aVar);
                if (i == 1) {
                    bVar.b(true);
                } else {
                    bVar.b(true);
                }
                bVar.b(NativeController.a(this.i));
                c cVar4 = new c(1, bVar, i2, str, str2);
                bVar.a(cVar4);
                bVar.a(i2);
                cVar4.a(aVar);
                cVar4.a(z2);
                cVar4.a(str);
                if (i2 == 0) {
                    j2 = j;
                    aVar2.choiceV3OrV5BySetting(1, eVar, bVar, "", com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                } else {
                    j2 = j;
                    if (i2 == 1) {
                        aVar2.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.utils.d.h().b0, eVar, bVar, MBInterstitialActivity.INTENT_CAMAPIGN, com.mbridge.msdk.foundation.same.c.a(j2, 30000L));
                    }
                }
                ((com.mbridge.msdk.mbnative.controller.b) this).a.postDelayed(cVar4, j2);
                return;
            }
            a("The request was refused", i2, str, str2, aVar);
        } catch (Exception e7) {
            String str8 = r;
            o0.b(str8, com.mbridge.msdk.mbnative.common.a.a(e7));
            o0.b(str8, e7.getMessage());
        }
    }

    public static void a(int i, String str) {
        k kVar;
        if (u.containsKey(str)) {
            kVar = u.get(str);
        } else {
            kVar = new k();
        }
        int iIntValue = v.get(str).intValue();
        int iIntValue2 = d().containsKey(str) ? d().get(str).intValue() : 1;
        if (i == 1) {
            int iA = iIntValue + kVar.a();
            kVar.a(iA <= iIntValue2 ? iA : 0);
        } else if (i == 2) {
            int iB = iIntValue + kVar.b();
            kVar.b(iB <= iIntValue2 ? iB : 0);
        }
        u.put(str, kVar);
    }

    public void a(String str, int i, String str2, String str3, com.mbridge.msdk.preload.listenter.a aVar) {
        Log.e(r, str);
        try {
            Queue<Integer> queue = this.f;
            if ((queue != null && queue.size() <= 0) || this.f == null) {
                a(false, aVar, str);
            } else {
                a(i, this.d, str2, str3, aVar);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.b == null) {
            this.b = new j();
        }
        this.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, str3);
    }

    public void a(boolean z2, com.mbridge.msdk.preload.listenter.a aVar, String str) {
        if (z2) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
            return;
        }
        if (aVar == null || aVar.a()) {
            return;
        }
        aVar.a(true);
        aVar.onPreloadFaild(str);
    }

    public void a(boolean z2, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z2 && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z2 && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<CampaignEx> list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        int i = MBMediaView.p0;
                        Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                        if (objInvoke != null) {
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, com.mbridge.msdk.foundation.controller.c.m().d(), str, new CopyOnWriteArrayList(list), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, str);
                        }
                    } catch (Exception unused) {
                        o0.b(r, "please import the videocommon aar");
                    }
                }
            } catch (Exception e) {
                o0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }
    }
}
