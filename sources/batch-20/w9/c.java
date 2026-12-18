package w9;

import ak.o;
import ak.p;
import ak.r;
import android.text.TextUtils;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.db.VideoCollectionDao;
import com.mgs.carparking.netbean.VideoCollectionBeanEntry;
import da.c0;
import fg.u;
import i9.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: compiled from: CollectionImp.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c implements w9.a {
    public w9.b a;
    public int b = 1;
    public boolean c = false;
    public int d = 0;
    public List<VideoCollectionBeanEntry> e = new ArrayList();
    public List<String> f = new ArrayList();

    /* JADX INFO: compiled from: CollectionImp.java */
    public class a implements u<BaseResponse<List<VideoCollectionBeanEntry>>> {
        public void onSubscribe(jg.b bVar) {
        }

        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<VideoCollectionBeanEntry>> baseResponse) {
            if (baseResponse.isOk() && !t8.b.a((Collection) baseResponse.getResult())) {
                c.this.e.addAll((Collection) baseResponse.getResult());
                if (c.this.a != null) {
                    c.this.a.showData(c.this.e);
                }
            }
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_login_fail));
        }
    }

    /* JADX INFO: compiled from: CollectionImp.java */
    public class b implements u<BaseResponse<String>> {
        public void onSubscribe(jg.b bVar) {
        }

        public b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                for (String str : c.this.f) {
                    for (int i = 0; i < c.this.e.size(); i++) {
                        if (TextUtils.equals(str, String.valueOf(((VideoCollectionBeanEntry) c.this.e.get(i)).getId()))) {
                            VideoCollectionDao.getInstance().delete(((VideoCollectionBeanEntry) c.this.e.get(i)).getId());
                            c.this.e.remove(c.this.e.get(i));
                        }
                    }
                }
                c.this.f.clear();
                if (c.this.a != null) {
                    c.this.a.delete();
                }
            }
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_login_fail));
        }
    }

    public void a() {
        this.c = !this.c;
        this.f.clear();
        w9.b bVar = this.a;
        if (bVar != null) {
            bVar.setEdits(this.c ? R.drawable.ic_edit_close : R.drawable.ic_edits);
        }
    }

    public boolean b() {
        return this.c;
    }

    public void c() {
        if (this.f.size() == this.e.size()) {
            this.f.clear();
            w9.b bVar = this.a;
            if (bVar != null) {
                bVar.whole(r.a().getResources().getString(R.string.text_all_select));
            }
        } else {
            this.f.clear();
            Iterator<VideoCollectionBeanEntry> it = this.e.iterator();
            while (it.hasNext()) {
                this.f.add(String.valueOf(it.next().getId()));
            }
            w9.b bVar2 = this.a;
            if (bVar2 != null) {
                bVar2.whole(r.a().getResources().getString(R.string.text_unall_select));
            }
        }
        w9.b bVar3 = this.a;
        if (bVar3 != null) {
            bVar3.refresh(-1);
        }
    }

    public void d(String str, int i) {
        if (!this.c) {
            w9.b bVar = this.a;
            if (bVar != null) {
                bVar.video(str);
                return;
            }
            return;
        }
        if (this.f.contains(str)) {
            this.f.remove(str);
        } else {
            this.f.add(str);
        }
        if (this.f.size() == this.e.size()) {
            w9.b bVar2 = this.a;
            if (bVar2 != null) {
                bVar2.whole(r.a().getResources().getString(R.string.text_unall_select));
            }
        } else {
            w9.b bVar3 = this.a;
            if (bVar3 != null) {
                bVar3.whole(r.a().getResources().getString(R.string.text_all_select));
            }
        }
        w9.b bVar4 = this.a;
        if (bVar4 != null) {
            bVar4.refresh(i);
        }
    }

    public void delete() {
        if (this.f.size() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        String str = "";
        for (String str2 : this.f) {
            str = o.c(str) ? str + str2 : str + "," + str2;
        }
        map.put("vod_ids", str);
        u8.a.a().H(map).k(new c0()).e(new l()).e(new i9.c()).c(new b());
    }

    public void e() {
        u8.a.a().D(new HashMap()).k(new c0()).e(new l()).e(new i9.c()).c(new a());
    }

    public void f(String str, int i) {
        if (this.f.contains(str)) {
            this.f.remove(str);
        } else {
            this.f.add(str);
        }
        if (this.f.size() == this.e.size()) {
            w9.b bVar = this.a;
            if (bVar != null) {
                bVar.whole(r.a().getResources().getString(R.string.text_unall_select));
            }
        } else {
            w9.b bVar2 = this.a;
            if (bVar2 != null) {
                bVar2.whole(r.a().getResources().getString(R.string.text_all_select));
            }
        }
        w9.b bVar3 = this.a;
        if (bVar3 != null) {
            bVar3.refresh(i);
        }
    }

    public boolean g(String str) {
        return this.f.contains(str);
    }

    public c(w9.b bVar) {
        this.a = bVar;
    }
}
