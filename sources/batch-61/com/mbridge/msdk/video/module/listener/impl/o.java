package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import java.util.Map;

/* JADX INFO: compiled from: VideoViewStatisticsListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class o extends k {
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    public int t;
    private Map<Integer, String> u;
    private MBridgeVideoView.u v;
    private int w;

    /* JADX INFO: compiled from: VideoViewStatisticsListener.java */
    public class a implements Runnable {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.a;
            if (obj instanceof String) {
                o.this.b((String) obj);
            }
        }
    }

    public o(CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
        this.s = false;
        this.t = 0;
        this.w = -1;
        if (((k) this).a) {
            this.u = campaignEx.getAdvImpList();
        }
        this.t = campaignEx.getVideoCompleteTime();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x014a */
    /* JADX WARN: Code duplicated, block: B:77:0x014e */
    @Override // com.mbridge.msdk.video.module.listener.impl.f
    public void a(int i, Object obj) {
        int i2;
        CampaignEx campaignEx;
        try {
            if (i != 2) {
                int videoLength = 0;
                if (i != 20) {
                    if (i != 130) {
                        if (i == 6) {
                            if (((k) this).a && !this.p) {
                                this.p = true;
                                l();
                                com.mbridge.msdk.video.module.report.b.b(com.mbridge.msdk.foundation.controller.c.m().d(), ((k) this).b);
                            }
                        } else if (i != 7) {
                            if (i == 15) {
                                j();
                                h();
                                i();
                                if (q0.a().a("i_l_s_t_r_i", false) && !this.q) {
                                    this.q = true;
                                    MBridgeVideoView.u uVar = this.v;
                                    if (uVar != null) {
                                        uVar.a();
                                    }
                                }
                                if (obj == null || !(obj instanceof MBridgeVideoView.v)) {
                                    i2 = 0;
                                } else {
                                    int i3 = ((MBridgeVideoView.v) obj).a;
                                    videoLength = ((MBridgeVideoView.v) obj).b;
                                    i2 = i3;
                                }
                                if (videoLength == 0 && (campaignEx = ((k) this).b) != null) {
                                    videoLength = campaignEx.getVideoLength();
                                }
                                com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), ((k) this).b, i2, videoLength, ((k) this).j);
                                com.mbridge.msdk.video.module.report.b.a(((k) this).b, this.u, ((k) this).g, i2);
                                if (!this.r) {
                                    this.r = true;
                                    com.mbridge.msdk.video.module.report.b.a(((k) this).b, ((k) this).g);
                                }
                                if (!this.s) {
                                    int i4 = this.t;
                                    if (i4 != 0) {
                                        videoLength = i4;
                                    }
                                    if (i2 >= videoLength) {
                                        this.s = true;
                                        i = 17;
                                    }
                                }
                                o0.b("NotifyListener", "onPlayProgress:" + i2);
                                this.w = i2;
                            } else if (i != 16) {
                                switch (i) {
                                    case 11:
                                        a();
                                        l();
                                        break;
                                    case 12:
                                        a aVar = new a(obj);
                                        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                                            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
                                        } else {
                                            aVar.run();
                                        }
                                        l();
                                        c();
                                        b();
                                        e();
                                        a();
                                        break;
                                    case 13:
                                        c();
                                        b();
                                        break;
                                }
                            } else if (((k) this).a) {
                                this.p = true;
                                l();
                                com.mbridge.msdk.video.module.report.b.b(com.mbridge.msdk.foundation.controller.c.m().d(), ((k) this).b);
                            }
                        } else if (((k) this).a && obj != null && (obj instanceof Integer)) {
                            int iIntValue = ((Integer) obj).intValue();
                            if (iIntValue == 2) {
                                if (!this.o) {
                                    this.o = true;
                                    com.mbridge.msdk.video.module.report.b.e(com.mbridge.msdk.foundation.controller.c.m().d(), ((k) this).b);
                                }
                            } else if (iIntValue == 1 && !this.n) {
                                this.n = true;
                                com.mbridge.msdk.video.module.report.b.f(com.mbridge.msdk.foundation.controller.c.m().d(), ((k) this).b);
                            }
                        }
                    } else if (obj instanceof Integer) {
                        this.t = ((Integer) obj).intValue();
                    }
                } else if (q0.a().a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.u)) {
                    this.v = (MBridgeVideoView.u) obj;
                }
            } else if (((k) this).a) {
                this.p = true;
                l();
                com.mbridge.msdk.video.module.report.b.b(com.mbridge.msdk.foundation.controller.c.m().d(), ((k) this).b);
            }
            ((k) this).i.a(i, obj);
        } catch (Throwable th) {
            o0.b("NotifyListener", th.getMessage(), th);
        }
    }
}
