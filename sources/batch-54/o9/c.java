package o9;

import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoMoreEntry;
import da.c0;
import f9.e;
import fg.u;
import i9.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: compiled from: VideoMoreImp.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c implements o9.a {
    public b a;
    public int b = 0;
    public int c = 1;
    public List<RecommandVideosEntity> d = new ArrayList();

    /* JADX INFO: compiled from: VideoMoreImp.java */
    public class a implements u<BaseResponse<VideoMoreEntry>> {
        public final /* synthetic */ boolean a;

        public void onSubscribe(jg.b bVar) {
        }

        public a(boolean z) {
            this.a = z;
        }

        public void onError(Throwable th) {
            if (c.this.a != null) {
                c.this.a.isLoading(false);
                c.this.a.loadNoNet(true);
            }
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<VideoMoreEntry> baseResponse) {
            if (baseResponse.isOk() && !e.a(baseResponse.getResult().getVod_list())) {
                if (!e.a(baseResponse.getResult().getVod_list())) {
                    if (c.this.a != null) {
                        c.this.a.isLoading(false);
                    }
                    if (this.a) {
                        c.this.d.clear();
                        c.this.b = 0;
                    }
                    for (RecommandVideosEntity recommandVideosEntity : baseResponse.getResult().getVod_list()) {
                        c.e(c.this);
                        c.this.d.add(recommandVideosEntity);
                        if (c.this.b == 2 && AppApplication.adInfoEntry.getAd_position_17() != null && AppApplication.adInfoEntry.getAd_position_17().size() > 0 && AppApplication.adInfoEntry.getAd_position_17() != null && AppApplication.adInfoEntry.getAd_position_17().size() > 0) {
                            c.this.d.add(null);
                        }
                    }
                    c.f(c.this);
                    if (c.this.a != null) {
                        c.this.a.showData(c.this.d);
                        return;
                    }
                    return;
                }
                c.this.a.resetNoMoreData();
                return;
            }
            if (!e.a(c.this.d)) {
                c.this.a.resetNoMoreData();
            }
        }
    }

    public static /* synthetic */ int e(c cVar) {
        int i = cVar.b;
        cVar.b = i + 1;
        return i;
    }

    public static /* synthetic */ int f(c cVar) {
        int i = cVar.c;
        cVar.c = i + 1;
        return i;
    }

    public void g(boolean z, int i) {
        if (z) {
            this.c = 1;
        }
        HashMap map = new HashMap();
        map.put("pn", Integer.valueOf(this.c));
        map.put("topic_id", Integer.valueOf(i));
        u8.a.a().a(map).k(new c0()).e(new l()).e(new i9.c()).c(new a(z));
    }

    public void onClick(RecommandVideosEntity recommandVideosEntity) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onClick(recommandVideosEntity);
        }
    }

    public c(b bVar) {
        this.a = bVar;
    }
}
