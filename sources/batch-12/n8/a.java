package n8;

import ak.o;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.adapter.BannerViewHolder;
import io.bidmachine.rendering.R;
import java.util.ArrayList;
import java.util.List;
import ua.c;

/* JADX INFO: compiled from: MyBannerAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements oa.a {
    public List<RecommandVideosEntity> a;
    public Context b;

    /* JADX INFO: renamed from: n8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MyBannerAdapter.java */
    public class C0008a extends BannerViewHolder {
        public ImageView b;
        public TextView c;

        public C0008a(View view) {
            super(view);
            this.b = (ImageView) view.findViewById(R.id.item_img);
            this.c = (TextView) view.findViewById(R.id.tv_title);
        }
    }

    public void a(BannerViewHolder bannerViewHolder, int i) {
        C0008a c0008a = (C0008a) bannerViewHolder;
        if (o.b(this.a.get(i).getCoverUrl())) {
            c0008a.b.setImageResource(R.drawable.ic_video_default_horizontal);
        } else {
            c.c(this.b, this.a.get(i).getCoverUrl(), R.drawable.ic_video_default_horizontal, R.drawable.ic_video_default_horizontal, c0008a.b, false);
        }
        c0008a.c.setText(this.a.get(i).getName());
    }

    public BannerViewHolder b(ViewGroup viewGroup, int i) {
        return new C0008a(LayoutInflater.from(this.b).inflate(R.layout.home_banner_item, viewGroup, false));
    }

    public int getCount() {
        return this.a.size();
    }

    public a(Context context, List<RecommandVideosEntity> list) {
        new ArrayList();
        this.b = context;
        this.a = list;
    }
}
