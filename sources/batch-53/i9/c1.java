package i9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.model.DOWNLOADCOMPLETEVIEWMODEL;
import com.mgs.carparking.ui.mine.DownloadCompleteSecondActivity;
import com.mgs.carparking.ui.mine.DownloadVideoPlayActivity;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: ITEMDOWNLOADCOMPLETEVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c1 extends mj.c<DOWNLOADCOMPLETEVIEWMODEL> {
    public ObservableField<Boolean> b;
    public DOWNLOADCOMPLETEVIEWMODEL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<VideoDownloadEntity> f148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f149e;
    public ObservableField<String> f;
    public ObservableField<String> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public oj.b f150h;
    public oj.b i;
    public oj.b j;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f148d.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (this.c.g.get()) {
            ObservableField<Boolean> observableField = this.b;
            observableField.set(Boolean.valueOf(!((Boolean) observableField.get()).booleanValue()));
            if (!((Boolean) this.b.get()).booleanValue()) {
                this.c.j.remove(this);
                this.c.h.set(ak.r.a().getResources().getString(R.string.text_all_select));
            } else {
                this.c.j.add(this);
                if (this.c.k.size() == this.c.j.size()) {
                    this.c.h.set(ak.r.a().getResources().getString(R.string.text_unall_select));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (this.f148d.size() > 1) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("entityList", (Serializable) this.f148d);
            this.c.startActivity(DownloadCompleteSecondActivity.class, bundle);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("videoDownloadEntry", this.f148d.get(0));
            bundle2.putBoolean("flag", false);
            this.c.startActivity(DownloadVideoPlayActivity.class, bundle2);
        }
    }

    public c1(@NonNull DOWNLOADCOMPLETEVIEWMODEL downloadcompleteviewmodel, List<VideoDownloadEntity> list) {
        super(downloadcompleteviewmodel);
        this.b = new ObservableField<>(Boolean.FALSE);
        this.f149e = new ObservableField<>("");
        this.f = new ObservableField<>("");
        this.g = new ObservableField<>("");
        this.f150h = new oj.b(new z0(this));
        this.i = new oj.b(new a1(this));
        this.j = new oj.b(new b1(this));
        this.c = downloadcompleteviewmodel;
        this.f148d = list;
        if (list.size() > 0) {
            if (list.size() == 1) {
                this.g.set("");
                this.f.set(list.get(0).getComplete_name());
            } else {
                this.g.set(list.size() + ak.r.a().getResources().getString(R.string.text_colections));
                this.f.set(list.get(0).getName());
            }
        }
        long size = 0;
        for (int i = 0; i < list.size(); i++) {
            size += list.get(i).getSize();
        }
        this.f149e.set(da.g0.a(size));
    }
}
