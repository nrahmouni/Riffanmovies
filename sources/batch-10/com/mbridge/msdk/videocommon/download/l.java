package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: UnitCacheCtroller.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class l {
    private com.mbridge.msdk.videocommon.listener.a c;
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> e;
    private Context h;
    private String j;
    private com.mbridge.msdk.videocommon.setting.c k;
    private int m;
    private k p;
    private boolean q;
    private List<CampaignEx> a = new ArrayList();
    private boolean b = true;
    private String d = "";
    private c f = new a();
    private CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> g = new CopyOnWriteArrayList<>();
    private long i = 3600L;
    private int l = 1;
    public com.mbridge.msdk.setting.l n = null;
    public com.mbridge.msdk.setting.l o = null;

    /* JADX INFO: compiled from: UnitCacheCtroller.java */
    public class a implements c {
        public void onProgress(long j, int i) {
            if (i == 5 || i == 4) {
                l.this.b = true;
                l.this.d();
            }
            if (i == 2) {
                l.this.b = true;
            }
        }

        public a() {
        }
    }

    /* JADX INFO: compiled from: UnitCacheCtroller.java */
    public class b implements com.mbridge.msdk.videocommon.listener.a {
        public final /* synthetic */ CampaignEx a;

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            if (l.this.c != null) {
                l.this.c.a(str);
            }
            if (l.this.e == null || l.this.e.size() <= 0 || this.a == null) {
                return;
            }
            com.mbridge.msdk.videocommon.listener.a aVar = (com.mbridge.msdk.videocommon.listener.a) l.this.e.get(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
            if (aVar != null) {
                aVar.a(str);
                l.this.e.remove(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
            }
        }

        public b(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            if (l.this.c != null) {
                l.this.c.a(str, str2);
            }
            CampaignEx campaignEx = this.a;
            if (campaignEx == null || campaignEx.getRsIgnoreCheckRule() == null || this.a.getRsIgnoreCheckRule().size() <= 0 || !this.a.getRsIgnoreCheckRule().contains(0)) {
                if (l.this.e == null || l.this.e.size() <= 0 || this.a == null) {
                    return;
                }
                com.mbridge.msdk.videocommon.listener.a aVar = (com.mbridge.msdk.videocommon.listener.a) l.this.e.get(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
                if (aVar != null) {
                    aVar.a(str, str2);
                    l.this.e.remove(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
                    return;
                }
                return;
            }
            o0.c("UnitCacheCtroller", "Is not check video download status");
        }
    }

    public l(Context context, List<CampaignEx> list, String str, int i) {
        this.m = 1;
        try {
            boolean zB = j.a().b(i);
            this.q = zB;
            if (zB) {
                this.j = str;
                this.m = i;
                this.p = new k(list, str, i);
                return;
            }
        } catch (Exception unused) {
            this.p = null;
            this.q = false;
        }
        this.h = com.mbridge.msdk.foundation.controller.c.m().d();
        List<CampaignEx> list2 = this.a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.j = str;
        this.m = i;
        a(this.a);
    }

    private boolean a(CampaignEx.c cVar) {
        return true;
    }

    public CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> c() {
        k kVar;
        return (!this.q || (kVar = this.p) == null) ? this.g : kVar.e();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d6 */
    public void d() {
        int iG;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.j();
            return;
        }
        b();
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                if (!a(this.g)) {
                    this.b = true;
                }
                for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                    if (map != null) {
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value != null && !value.o()) {
                                if (this.m == 95) {
                                    this.b = true;
                                }
                                int iJ = value.j();
                                CampaignEx campaignExC = value.c();
                                if (campaignExC != null && iJ == 0) {
                                    iJ = com.mbridge.msdk.videocommon.download.b.getInstance().b(campaignExC.getId(), campaignExC.getVideoUrlEncode());
                                }
                                int i = iJ;
                                value.a(new b(campaignExC));
                                int iB = b(campaignExC);
                                if (this.m == 1) {
                                    if (this.n == null) {
                                        this.n = com.mbridge.msdk.setting.l.i(this.j);
                                    }
                                    iB = a(campaignExC);
                                }
                                int i2 = iB;
                                value.d(i2);
                                int i3 = this.m;
                                if (i3 == 94 || i3 == 287 || i3 == 95) {
                                    if (this.k == null) {
                                        this.k = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j, this.m == 287);
                                    }
                                    com.mbridge.msdk.videocommon.setting.c cVar = this.k;
                                    iG = cVar != null ? cVar.g() : 0;
                                } else {
                                    if (i3 != 298) {
                                        iG = 0;
                                    } else {
                                        if (this.o == null) {
                                            this.o = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                                        }
                                        com.mbridge.msdk.setting.l lVar = this.o;
                                        if (lVar != null) {
                                            iG = lVar.i();
                                        } else {
                                            iG = 0;
                                        }
                                    }
                                    if (this.m == 1) {
                                        if (this.n == null) {
                                            this.n = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                                        }
                                        com.mbridge.msdk.setting.l lVar2 = this.n;
                                        if (lVar2 != null) {
                                            iG = lVar2.i();
                                        }
                                    }
                                }
                                value.b(iG);
                                int videoCtnType = campaignExC != null ? campaignExC.getVideoCtnType() : 1;
                                value.e(videoCtnType);
                                o0.b("UnitCacheCtroller", "ready_rate : " + i2 + " cd_rate : " + iG + " videoCtnType : " + videoCtnType);
                                if (a(value, b(campaignExC))) {
                                    String videoUrlEncode = campaignExC != null ? campaignExC.getVideoUrlEncode() : "";
                                    com.mbridge.msdk.videocommon.listener.a aVar = this.c;
                                    if (aVar != null) {
                                        int i4 = this.m;
                                        if (i4 == 297 || i4 == 298) {
                                            try {
                                                aVar.a(videoUrlEncode);
                                            } catch (Exception e) {
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("UnitCacheCtroller", e.getMessage());
                                                }
                                            }
                                        }
                                    }
                                    ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap = this.e;
                                    if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                                        String requestId = campaignExC != null ? campaignExC.getRequestId() : "";
                                        com.mbridge.msdk.videocommon.listener.a aVar2 = this.e.get(requestId + "_" + campaignExC.getSecondRequestIndex());
                                        if (aVar2 != null) {
                                            try {
                                                aVar2.a(videoUrlEncode);
                                            } catch (Exception e2) {
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("UnitCacheCtroller", e2.getMessage());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i != 1 && (i != 5 || !a(value, i2))) {
                                    if (i == 4) {
                                        continue;
                                    } else {
                                        if (k0.s(this.h) != 9 && this.l == 2) {
                                            return;
                                        }
                                        if (i == 2 || this.b) {
                                            value.a(this.f);
                                            if (a(value, i2)) {
                                                int i5 = this.m;
                                                if (i5 == 94 || i5 == 287) {
                                                    value.w();
                                                }
                                            } else {
                                                int i6 = this.m;
                                                if (i6 == 1 || i6 == 95 || i6 == 298) {
                                                    this.b = false;
                                                }
                                                value.w();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void e() {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.k();
            return;
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                        if (map != null) {
                            Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                                if (value != null && value.j() == 1) {
                                    value.c("playing and stop download");
                                    value.b();
                                    this.g.remove(map);
                                    return;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("UnitCacheCtroller", th.getMessage());
                }
            }
        }
    }

    public void b(List<CampaignEx> list) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a(list);
            return;
        }
        List<CampaignEx> list2 = this.a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        a(this.a);
    }

    public void f(CampaignEx campaignEx) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.h(campaignEx);
            return;
        }
        List<CampaignEx> list = this.a;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        a(this.a);
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a(aVar);
        } else {
            this.c = aVar;
        }
    }

    private int c(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.o == null) {
                    this.o = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return this.o.C();
            }
            if (campaignEx.getAdType() == 42) {
                return a((CampaignEx) null);
            }
            if (this.k == null) {
                this.k = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j, false);
            }
            return this.k.w();
        } catch (Throwable th) {
            o0.b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    public void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a(str, aVar);
            return;
        }
        if (this.e == null) {
            this.e = new ConcurrentHashMap<>();
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.e.put(str, aVar);
    }

    public void b() {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a();
            return;
        }
        if (q0.a().a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.g) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = 0;
                while (i < this.g.size()) {
                    Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i);
                    Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                        if (value != null) {
                            if (jCurrentTimeMillis - value.i() > this.i * 1000 && value.j() == 1) {
                                value.c("download timeout");
                                value.c(this.l);
                                value.b();
                                this.g.remove(map);
                                i--;
                            }
                            if (value.j() != 1 && value.j() != 5 && value.j() != 0) {
                                value.b();
                                this.g.remove(map);
                                i--;
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb */
    private void a(List<CampaignEx> list) {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        boolean z;
        com.mbridge.msdk.videocommon.setting.a aVarC;
        com.mbridge.msdk.videocommon.setting.c cVar;
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.get(0) != null) {
            this.d = list.get(0).getCurrentLocalRid();
        }
        a();
        b();
        int i = this.m;
        if (i == 1) {
            try {
                if (!TextUtils.isEmpty(this.j)) {
                    com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                    this.n = lVarE;
                    if (lVarE == null) {
                        this.n = com.mbridge.msdk.setting.l.i(this.j);
                    }
                    com.mbridge.msdk.setting.l lVar = this.n;
                    if (lVar != null) {
                        this.i = lVar.p();
                        this.l = this.n.q();
                    }
                }
            } catch (Exception unused) {
                o0.b("UnitCacheCtroller", "make sure your had put native video jar into your project");
                return;
            }
        } else if (i == 287) {
            try {
                aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
                if (aVarC == null) {
                    com.mbridge.msdk.videocommon.setting.b.b().a();
                }
                if (aVarC != null) {
                    this.i = aVarC.c();
                }
                if (!TextUtils.isEmpty(this.j)) {
                    this.k = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                cVar = this.k;
                if (cVar != null) {
                    this.l = cVar.l();
                }
            } catch (Exception unused2) {
                o0.b("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        } else if (i == 298) {
            com.mbridge.msdk.setting.l lVarA = com.mbridge.msdk.setting.h.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
            this.o = lVarA;
            if (lVarA == null) {
                this.o = com.mbridge.msdk.setting.h.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
            }
            com.mbridge.msdk.setting.l lVar2 = this.o;
            if (lVar2 != null) {
                this.i = lVar2.p();
                this.l = this.o.q();
            }
        } else if (i == 94) {
            try {
                aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
                if (aVarC == null) {
                    com.mbridge.msdk.videocommon.setting.b.b().a();
                }
                if (aVarC != null) {
                    this.i = aVarC.c();
                }
                if (!TextUtils.isEmpty(this.j)) {
                    this.k = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                cVar = this.k;
                if (cVar != null) {
                    this.l = cVar.l();
                }
            } catch (Exception unused3) {
                o0.b("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        } else if (i == 95) {
            try {
                if (!TextUtils.isEmpty(this.j)) {
                    com.mbridge.msdk.setting.l lVarE2 = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                    if (lVarE2 == null) {
                        lVarE2 = com.mbridge.msdk.setting.l.j(this.j);
                    }
                    if (lVarE2 != null) {
                        this.i = lVarE2.p();
                        this.l = lVarE2.q();
                    }
                }
            } catch (Exception unused4) {
                o0.b("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                return;
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = list.get(i2);
            if (campaignEx != null) {
                int i3 = this.m;
                String str = (i3 != 94 && i3 != 287) ? campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken() : campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                if ((d(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.g) != null) {
                    synchronized (copyOnWriteArrayList) {
                        int i4 = 0;
                        while (true) {
                            try {
                                if (i4 >= this.g.size()) {
                                    z = false;
                                    break;
                                }
                                Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i4);
                                if (map != null && map.containsKey(str)) {
                                    com.mbridge.msdk.videocommon.download.a aVar = map.get(str);
                                    if (aVar != null) {
                                        aVar.e(campaignEx);
                                        aVar.c(this.l);
                                        aVar.b(false);
                                        map.remove(str);
                                        map.put(str, aVar);
                                        this.g.set(i4, map);
                                    }
                                    z = true;
                                    break;
                                }
                                i4++;
                            } catch (Throwable th) {
                                if (MBridgeConstans.DEBUG) {
                                    o0.b("UnitCacheCtroller", th.getMessage());
                                }
                            }
                        }
                        if (!z) {
                            com.mbridge.msdk.videocommon.download.a aVar2 = new com.mbridge.msdk.videocommon.download.a(this.h, campaignEx, this.j, this.l);
                            aVar2.c(this.l);
                            aVar2.a(this.m);
                            HashMap map2 = new HashMap();
                            map2.put(str, aVar2);
                            this.g.add(map2);
                        } else {
                            e(campaignEx);
                        }
                    }
                }
            }
        }
        List<CampaignEx> list2 = this.a;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.a.clear();
    }

    private void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("cache", 1);
                eVar.a("ready_rate", Integer.valueOf(b(campaignEx)));
                if (b(campaignEx) == 100) {
                    eVar.a("resumed_breakpoint", "2");
                } else {
                    eVar.a("resumed_breakpoint", "1");
                }
                eVar.a("resource_type", 4);
                eVar.a("scenes", "1");
                eVar.a("url", campaignEx.getVideoUrlEncode());
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_download_start", campaignEx, eVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public l(Context context, CampaignEx campaignEx, String str, int i) {
        this.m = 1;
        try {
            boolean zB = j.a().b(i);
            this.q = zB;
            if (zB) {
                this.j = str;
                this.m = i;
                this.p = new k(campaignEx, str, i);
                return;
            }
        } catch (Exception unused) {
            this.p = null;
            this.q = false;
        }
        this.h = com.mbridge.msdk.foundation.controller.c.m().d();
        List<CampaignEx> list = this.a;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.j = str;
        this.m = i;
        a(this.a);
    }

    private int b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return c(campaignEx);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0198 */
    /* JADX WARN: Code duplicated, block: B:106:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:118:0x01cb */
    /* JADX WARN: Code duplicated, block: B:120:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:122:0x01ed */
    /* JADX WARN: Code duplicated, block: B:125:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:130:0x0200 */
    /* JADX WARN: Code duplicated, block: B:134:0x020b */
    /* JADX WARN: Code duplicated, block: B:136:0x0218 */
    /* JADX WARN: Code duplicated, block: B:145:0x0239 */
    /* JADX WARN: Code duplicated, block: B:147:0x023f */
    /* JADX WARN: Code duplicated, block: B:148:0x0241 */
    /* JADX WARN: Code duplicated, block: B:150:0x0245 */
    /* JADX WARN: Code duplicated, block: B:160:0x0265 */
    /* JADX WARN: Code duplicated, block: B:161:0x0267 */
    /* JADX WARN: Code duplicated, block: B:193:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:194:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:195:0x0209 */
    /* JADX WARN: Code duplicated, block: B:199:0x018a */
    /* JADX WARN: Code duplicated, block: B:200:0x0228 */
    /* JADX WARN: Code duplicated, block: B:202:0x01fa */
    /* JADX WARN: Code duplicated, block: B:205:0x0236 */
    /* JADX WARN: Code duplicated, block: B:214:0x0196 */
    /* JADX WARN: Code duplicated, block: B:88:0x0161 */
    /* JADX WARN: Code duplicated, block: B:90:0x0173 */
    /* JADX WARN: Code duplicated, block: B:96:0x0184 */
    public com.mbridge.msdk.videocommon.download.a b(int i, boolean z) {
        List listB;
        boolean z2;
        char c;
        boolean zIsEmpty;
        int iJ;
        int i2;
        long jI;
        int i3;
        k kVar;
        i = i;
        z = z;
        if (this.q && (kVar = this.p) != null) {
            return kVar.i();
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                try {
                    int i4 = this.m;
                    char c2 = 287;
                    int i5 = 94;
                    boolean z3 = true;
                    if (i4 != 94 && i4 != 287) {
                        listB = com.mbridge.msdk.videocommon.cache.a.a().c(this.j, 1);
                        if (listB == null) {
                            return null;
                        }
                    } else {
                        listB = com.mbridge.msdk.videocommon.cache.a.a().b(this.j, 1, z);
                        if ((listB == null || listB.size() == 0) && (i == 94 || i == 287)) {
                            listB = com.mbridge.msdk.videocommon.cache.a.a().c(this.j, 1, z);
                        }
                        if (listB != null) {
                            o0.a("UnitCacheCtroller", "UnitCache isReady campaignList = " + listB.size());
                        } else {
                            o0.a("UnitCacheCtroller", "UnitCache isReady campaignList = 0");
                            return null;
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i6 = 0;
                    while (i6 < this.g.size()) {
                        Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i6);
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value == null || value.c() == null) {
                                z2 = z3;
                            } else {
                                CampaignEx campaignExC = value.c();
                                Iterator it2 = listB.iterator();
                                boolean z4 = false;
                                while (it2.hasNext()) {
                                    if (campaignExC.getId().equals(((CampaignEx) it2.next()).getId())) {
                                        z4 = true;
                                    }
                                }
                                if (z4 && ((!z || campaignExC.isBidCampaign()) && (z || !campaignExC.isBidCampaign()))) {
                                    String str = campaignExC.getendcard_url();
                                    String videoUrlEncode = campaignExC.getVideoUrlEncode();
                                    String strE = campaignExC.getRewardTemplateMode() != null ? campaignExC.getRewardTemplateMode().e() : "";
                                    CampaignEx.c rewardTemplateMode = campaignExC.getRewardTemplateMode();
                                    if (this.m == i5 || i == 287) {
                                        if (TextUtils.isEmpty(strE) || strE.contains("cmpt=1") || a(this.m, campaignExC, strE)) {
                                            if (b(str, campaignExC)) {
                                                if (value.o()) {
                                                    value.t();
                                                } else {
                                                    if (y0.a(videoUrlEncode)) {
                                                        if (a(rewardTemplateMode)) {
                                                            return value;
                                                        }
                                                    } else if (a(value, b(campaignExC)) && a(rewardTemplateMode)) {
                                                        return value;
                                                    }
                                                    zIsEmpty = TextUtils.isEmpty(value.f());
                                                    iJ = value.j();
                                                    if (this.m != 298) {
                                                    }
                                                    if (iJ == 5) {
                                                        if (value.o()) {
                                                            value.t();
                                                            this.g.remove(map);
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                        } else if (!zIsEmpty) {
                                                            value.a(0, 0);
                                                            if (this.m == 95) {
                                                                return value;
                                                            }
                                                        } else {
                                                            if (a(str, campaignExC)) {
                                                            }
                                                            return null;
                                                        }
                                                    } else {
                                                        if (!q0.a().a("u_n_c_e_d", true)) {
                                                            jI = value.i();
                                                            if (value.j() == 1) {
                                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                                if (jCurrentTimeMillis - jI > this.i * 1000) {
                                                                    value.c("download timeout");
                                                                    value.b();
                                                                    this.g.remove(map);
                                                                    i6--;
                                                                    i3 = this.m;
                                                                    if (i3 != 1) {
                                                                    }
                                                                }
                                                            } else {
                                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                            }
                                                            if (this.m == 95) {
                                                                if (value.o()) {
                                                                    return value;
                                                                }
                                                                value.t();
                                                                this.g.remove(map);
                                                            } else {
                                                                if (q0.a().a("u_n_c_e_d", true)) {
                                                                }
                                                                z2 = true;
                                                                if (iJ == 1) {
                                                                    if (value.o()) {
                                                                        i5 = 94;
                                                                        c = 287;
                                                                        z3 = z2;
                                                                        c2 = c;
                                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                                    } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                        return value;
                                                                    }
                                                                }
                                                                i2 = this.m;
                                                                i5 = 94;
                                                                c = 287;
                                                                if (i2 != 94) {
                                                                }
                                                                z3 = z2;
                                                                c2 = c;
                                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                            }
                                                        } else {
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                            if (this.m == 95) {
                                                                if (value.o()) {
                                                                    return value;
                                                                }
                                                                value.t();
                                                                this.g.remove(map);
                                                            } else {
                                                                if (q0.a().a("u_n_c_e_d", true)) {
                                                                }
                                                                z2 = true;
                                                                if (iJ == 1) {
                                                                    if (value.o()) {
                                                                        i5 = 94;
                                                                        c = 287;
                                                                        z3 = z2;
                                                                        c2 = c;
                                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                                    } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                        return value;
                                                                    }
                                                                }
                                                                i2 = this.m;
                                                                i5 = 94;
                                                                c = 287;
                                                                if (i2 != 94) {
                                                                }
                                                                z3 = z2;
                                                                c2 = c;
                                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                            }
                                                        }
                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                        c2 = 287;
                                                        i5 = 94;
                                                        z3 = true;
                                                    }
                                                    i6--;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    c2 = 287;
                                                    i5 = 94;
                                                    z3 = true;
                                                }
                                            } else {
                                                zIsEmpty = TextUtils.isEmpty(value.f());
                                                iJ = value.j();
                                                if (this.m != 298 && a(value, b(campaignExC))) {
                                                    return value;
                                                }
                                                if (iJ == 5) {
                                                    if (value.o()) {
                                                        value.t();
                                                        this.g.remove(map);
                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                    } else if (!zIsEmpty) {
                                                        value.a(0, 0);
                                                        if (this.m == 95) {
                                                            return value;
                                                        }
                                                    } else {
                                                        if (a(str, campaignExC) || !a(rewardTemplateMode)) {
                                                            return null;
                                                        }
                                                        return value;
                                                    }
                                                } else {
                                                    if (!q0.a().a("u_n_c_e_d", true)) {
                                                        jI = value.i();
                                                        if (value.j() == 1) {
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                            if (jCurrentTimeMillis - jI > this.i * 1000) {
                                                                value.c("download timeout");
                                                                value.b();
                                                                this.g.remove(map);
                                                                i6--;
                                                                i3 = this.m;
                                                                if (i3 != 1 || i3 == 94) {
                                                                }
                                                            }
                                                        } else {
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                        }
                                                        if (this.m == 95) {
                                                            if (value.o()) {
                                                                return value;
                                                            }
                                                            value.t();
                                                            this.g.remove(map);
                                                        } else if (q0.a().a("u_n_c_e_d", true) && (iJ == 4 || iJ == 2)) {
                                                            this.g.remove(map);
                                                            value.b();
                                                        } else {
                                                            z2 = true;
                                                            if (iJ == 1) {
                                                                if (value.o()) {
                                                                    i5 = 94;
                                                                    c = 287;
                                                                    z3 = z2;
                                                                    c2 = c;
                                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                                } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY && a(value, b(campaignExC)) && a(str, campaignExC) && a(rewardTemplateMode)) {
                                                                    return value;
                                                                }
                                                            }
                                                            i2 = this.m;
                                                            i5 = 94;
                                                            c = 287;
                                                            if ((i2 != 94 || i2 == 287) && a(value, b(campaignExC)) && a(str, campaignExC) && a(rewardTemplateMode)) {
                                                            }
                                                            z3 = z2;
                                                            c2 = c;
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                        }
                                                    } else {
                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                        if (this.m == 95) {
                                                            if (value.o()) {
                                                                return value;
                                                            }
                                                            value.t();
                                                            this.g.remove(map);
                                                        } else {
                                                            if (q0.a().a("u_n_c_e_d", true)) {
                                                            }
                                                            z2 = true;
                                                            if (iJ == 1) {
                                                                if (value.o()) {
                                                                    i5 = 94;
                                                                    c = 287;
                                                                    z3 = z2;
                                                                    c2 = c;
                                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                                } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                    return value;
                                                                }
                                                            }
                                                            i2 = this.m;
                                                            i5 = 94;
                                                            c = 287;
                                                            return i2 != 94 ? value : value;
                                                            z3 = z2;
                                                            c2 = c;
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                        }
                                                    }
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    c2 = 287;
                                                    i5 = 94;
                                                    z3 = true;
                                                }
                                                i6--;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                c2 = 287;
                                                i5 = 94;
                                                z3 = true;
                                            }
                                        }
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                        z2 = true;
                                        i5 = 94;
                                        c = 287;
                                        z3 = z2;
                                        c2 = c;
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                    } else {
                                        zIsEmpty = TextUtils.isEmpty(value.f());
                                        iJ = value.j();
                                        if (this.m != 298) {
                                        }
                                        if (iJ == 5) {
                                            if (value.o()) {
                                                value.t();
                                                this.g.remove(map);
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                            } else if (!zIsEmpty) {
                                                value.a(0, 0);
                                                if (this.m == 95) {
                                                    return value;
                                                }
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                z2 = true;
                                                i5 = 94;
                                                c = 287;
                                                z3 = z2;
                                                c2 = c;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                            } else {
                                                if (a(str, campaignExC)) {
                                                }
                                                return null;
                                            }
                                        } else {
                                            if (!q0.a().a("u_n_c_e_d", true)) {
                                                jI = value.i();
                                                if (value.j() == 1) {
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    if (jCurrentTimeMillis - jI > this.i * 1000) {
                                                        value.c("download timeout");
                                                        value.b();
                                                        this.g.remove(map);
                                                        i6--;
                                                        i3 = this.m;
                                                        if (i3 != 1) {
                                                        }
                                                    }
                                                } else {
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                }
                                                if (this.m == 95) {
                                                    if (value.o()) {
                                                        return value;
                                                    }
                                                    value.t();
                                                    this.g.remove(map);
                                                } else {
                                                    if (q0.a().a("u_n_c_e_d", true)) {
                                                    }
                                                    z2 = true;
                                                    if (iJ == 1) {
                                                        if (value.o()) {
                                                            i5 = 94;
                                                            c = 287;
                                                            z3 = z2;
                                                            c2 = c;
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                        } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                            return value;
                                                        }
                                                    }
                                                    i2 = this.m;
                                                    i5 = 94;
                                                    c = 287;
                                                    if (i2 != 94) {
                                                    }
                                                    z3 = z2;
                                                    c2 = c;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                }
                                            } else {
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                if (this.m == 95) {
                                                    if (value.o()) {
                                                        return value;
                                                    }
                                                    value.t();
                                                    this.g.remove(map);
                                                } else {
                                                    if (q0.a().a("u_n_c_e_d", true)) {
                                                    }
                                                    z2 = true;
                                                    if (iJ == 1) {
                                                        if (value.o()) {
                                                            i5 = 94;
                                                            c = 287;
                                                            z3 = z2;
                                                            c2 = c;
                                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                                        } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                            return value;
                                                        }
                                                    }
                                                    i2 = this.m;
                                                    i5 = 94;
                                                    c = 287;
                                                    if (i2 != 94) {
                                                    }
                                                    z3 = z2;
                                                    c2 = c;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                }
                                            }
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            c2 = 287;
                                            i5 = 94;
                                            z3 = true;
                                        }
                                        i6--;
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                        c2 = 287;
                                        i5 = 94;
                                        z3 = true;
                                    }
                                } else {
                                    z2 = true;
                                }
                            }
                            c = c2;
                            z3 = z2;
                            c2 = c;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        }
                        i6++;
                        z = z;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        i = i;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private void a() {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i = 0;
                    while (i < this.g.size()) {
                        Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i);
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value != null && value.c() != null && value.o()) {
                                value.t();
                                this.g.remove(map);
                                i--;
                            }
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
                o0.b("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        ny4cht.kjvsq2: Type inference error: updates count limit reached with updateSeq = 7421. Try increasing type updates limit count.
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:26)
        */
    public java.util.List<com.mbridge.msdk.videocommon.download.a> a(java.lang.String r26, int r27, boolean r28, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r29, boolean r30, com.mbridge.msdk.foundation.same.report.metrics.e r31) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.a(java.lang.String, int, boolean, java.util.List, boolean, com.mbridge.msdk.foundation.same.report.metrics.e):java.util.List");
    }

    private boolean b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !d(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
            return y0.b(H5DownLoadManager.getInstance().getH5ResAddress(str)) || y0.b(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str));
        }
        o0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
        return true;
    }

    public void b(String str) {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.c(str);
            return;
        }
        try {
            synchronized (this.g) {
                if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.g) != null && copyOnWriteArrayList.size() > 0) {
                    for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                        if (map != null) {
                            for (Map.Entry<String, com.mbridge.msdk.videocommon.download.a> entry : map.entrySet()) {
                                if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                    this.g.remove(map);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("UnitCacheCtroller", e.getMessage());
            }
        }
    }

    public boolean a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            CampaignEx campaignEx = list.get(i);
            if (campaignEx == null || !a(new com.mbridge.msdk.videocommon.download.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, str, this.l), b(campaignEx), false) || !a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i) {
        long jH = aVar.h();
        long jE = aVar.e();
        if (TextUtils.isEmpty(aVar.d())) {
            o0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i == 0) {
            if (aVar.c() != null && !TextUtils.isEmpty(aVar.c().getVideoUrlEncode())) {
                return true;
            }
        } else if (jE > 0 && jH * 100 >= jE * ((long) i)) {
            if (i != 100 || aVar.j() == 5) {
                return true;
            }
            aVar.b();
            return false;
        }
        return false;
    }

    public static boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i, boolean z) {
        long jH = aVar.h();
        long jE = aVar.e();
        if (TextUtils.isEmpty(aVar.d())) {
            o0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx campaignExC = aVar.c();
        if (campaignExC != null) {
            if (campaignExC.getRsIgnoreCheckRule() != null && campaignExC.getRsIgnoreCheckRule().size() > 0 && campaignExC.getRsIgnoreCheckRule().contains(0)) {
                o0.c("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (campaignExC.getIsTimeoutCheckVideoStatus() == 1 && campaignExC.getVideoCheckType() == 1) {
                return true;
            }
            if (z && campaignExC.getVideoCheckType() == 1) {
                if (i == 0) {
                    return true;
                }
                if ((jE != 0 || jH != 0) && jH >= ((long) (i / 100)) * jE) {
                    campaignExC.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return a(aVar, i);
    }

    private boolean a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !t0.l(str)) || y0.a(str) || b(str, campaignEx);
            }
            o0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            o0.b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    private boolean a(int i, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
            o0.c("UnitCacheCtroller", "Is not check template download status");
            return true;
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0) {
            o0.a("UnitCacheCtroller", "check template 下载情况：" + H5DownLoadManager.getInstance().getH5ResAddress(str));
            if (H5DownLoadManager.getInstance().getH5ResAddress(str) == null) {
                return false;
            }
        }
        return true;
    }

    public com.mbridge.msdk.videocommon.download.a a(int i, boolean z) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.d();
        }
        try {
            return b(i, z);
        } catch (Throwable th) {
            o0.b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public com.mbridge.msdk.videocommon.download.a a(String str) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.a(str);
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                    if (map != null && map.containsKey(str)) {
                        return map.get(str);
                    }
                }
            } catch (Throwable unused) {
                o0.b("UnitCacheCtroller", "failed to get campaignTast by cid");
            }
            return null;
        }
    }

    private boolean a(CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList) {
        try {
            for (Map<String, com.mbridge.msdk.videocommon.download.a> map : copyOnWriteArrayList) {
                if (map != null) {
                    Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().j() == 1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private int a(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.setting.l lVar = this.n;
            if (lVar != null) {
                return lVar.C();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("UnitCacheCtroller", e.getMessage());
            }
        }
        return 100;
    }
}
