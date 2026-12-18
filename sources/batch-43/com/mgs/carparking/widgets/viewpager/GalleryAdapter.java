package com.mgs.carparking.widgets.viewpager;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import java.util.List;
import ua.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class GalleryAdapter extends PagerAdapter {
    public List<RecommandVideosEntity> h;
    public Context i;
    public b j;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.i("wangyi", "点击了");
            b bVar = GalleryAdapter.this.j;
            if (bVar != null) {
                bVar.a(this.a);
            }
        }
    }

    public interface b {
        void a(int i);
    }

    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void a(b bVar) {
        this.j = bVar;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public int getCount() {
        return this.h.size();
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.i).inflate(R.layout.item_home_multiple_gallery_item_content, viewGroup, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.item_img);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_title);
        textView.setText(this.h.get(i).getName());
        c.c(this.i, this.h.get(i).getCoverUrl(), R.drawable.ic_video_default, R.drawable.ic_video_default, imageView, false);
        viewInflate.setOnClickListener(new a(i));
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    public GalleryAdapter(Context context, List<RecommandVideosEntity> list) {
        this.i = context;
        this.h = list;
    }
}
