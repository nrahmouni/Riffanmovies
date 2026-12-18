package sg.bigo.ads.ad.interstitial.multi_img.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Button;
import sg.bigo.ads.R;
import sg.bigo.ads.api.MediaView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b extends d<MediaView> {
    public final Button a;

    public b(Context context, sg.bigo.ads.ad.interstitial.multi_img.c cVar, boolean z, int i, int i2) {
        super(context, cVar, z, i, i2, R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_media_layout, R.id.inter_media_layout, R.id.inter_media, R.id.inter_media_main_background);
        this.a = (Button) ((d) this).j.findViewById(R.id.inter_btn_mute);
    }

    public final void a(final Bitmap bitmap) {
        ((MediaView) ((d) this).l).post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.multi_img.view.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b.this.b(bitmap);
            }
        });
    }

    public final boolean a() {
        if (super.a()) {
            return true;
        }
        sg.bigo.ads.ad.interstitial.multi_img.c cVar = ((d) this).g;
        return cVar != null && cVar.d == 3;
    }

    public final boolean b() {
        int i;
        int i2 = ((d) this).i;
        return i2 == 4 || i2 == 3 || (i = ((d) this).h) == 4 || i == 3;
    }

    public final boolean c() {
        int i;
        int i2 = ((d) this).i;
        return i2 == 5 || i2 == 4 || (i = ((d) this).h) == 5 || i == 4;
    }
}
