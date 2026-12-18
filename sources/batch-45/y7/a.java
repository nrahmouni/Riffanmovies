package y7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureAlbumAdapter;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.List;
import l8.e;
import l8.l;

/* JADX INFO: compiled from: AlbumListPopWindow.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends PopupWindow {
    public final Context a;
    public View b;
    public RecyclerView c;
    public boolean d = false;
    public int e;
    public PictureAlbumAdapter f;
    public d g;

    /* JADX INFO: renamed from: y7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AlbumListPopWindow.java */
    public class ViewOnClickListenerC0003a implements View.OnClickListener {
        public ViewOnClickListenerC0003a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: AlbumListPopWindow.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (l.b()) {
                a.this.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: AlbumListPopWindow.java */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.super.dismiss();
            a.this.d = false;
        }
    }

    /* JADX INFO: compiled from: AlbumListPopWindow.java */
    public interface d {
        void a();

        void b();
    }

    public static a d(Context context) {
        return new a(context);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void c(List<LocalMediaFolder> list) {
        this.f.d(list);
        this.f.notifyDataSetChanged();
        this.c.getLayoutParams().height = list.size() > 8 ? this.e : -2;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.d) {
            return;
        }
        this.b.setAlpha(0.0f);
        d dVar = this.g;
        if (dVar != null) {
            dVar.b();
        }
        this.d = true;
        this.b.post(new c());
    }

    public void e() {
        List listE = this.f.e();
        for (int i = 0; i < listE.size(); i++) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) listE.get(i);
            localMediaFolder.r(false);
            this.f.notifyItemChanged(i);
            for (int i2 = 0; i2 < g8.a.l(); i2++) {
                if (TextUtils.equals(localMediaFolder.f(), ((LocalMedia) g8.a.n().get(i2)).t()) || localMediaFolder.a() == -1) {
                    localMediaFolder.r(true);
                    this.f.notifyItemChanged(i);
                    break;
                }
            }
        }
    }

    public List<LocalMediaFolder> f() {
        return this.f.e();
    }

    public LocalMediaFolder h(int i) {
        if (this.f.e().size() <= 0 || i >= this.f.e().size()) {
            return null;
        }
        return (LocalMediaFolder) this.f.e().get(i);
    }

    public int i() {
        return this.f.e().size();
    }

    public final void j() {
        this.e = (int) (((double) e.g(this.a)) * 0.6d);
        this.c = (RecyclerView) getContentView().findViewById(R.id.folder_list);
        this.b = getContentView().findViewById(R.id.rootViewBg);
        this.c.setLayoutManager(new WrapContentLinearLayoutManager(this.a));
        PictureAlbumAdapter pictureAlbumAdapter = new PictureAlbumAdapter();
        this.f = pictureAlbumAdapter;
        this.c.setAdapter(pictureAlbumAdapter);
        this.b.setOnClickListener(new ViewOnClickListenerC0003a());
        getContentView().findViewById(R.id.rootView).setOnClickListener(new b());
    }

    public void k(c8.a aVar) {
        this.f.h(aVar);
    }

    public void l(d dVar) {
        this.g = dVar;
    }

    public a(Context context) {
        this.a = context;
        setContentView(LayoutInflater.from(context).inflate(R.layout.ps_window_folder, (ViewGroup) null));
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(R.style.PictureThemeWindowStyle);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        j();
    }

    public int g() {
        if (i() <= 0) {
            return 0;
        }
        return h(0).g();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        if (f() != null && f().size() != 0) {
            if (l.c()) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                showAtLocation(view, 0, 0, iArr[1] + view.getHeight());
            } else {
                super.showAsDropDown(view);
            }
            this.d = false;
            d dVar = this.g;
            if (dVar != null) {
                dVar.a();
            }
            this.b.animate().alpha(1.0f).setDuration(250L).setStartDelay(250L).start();
            e();
        }
    }
}
