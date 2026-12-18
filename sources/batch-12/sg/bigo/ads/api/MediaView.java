package sg.bigo.ads.api;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.p.g;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.core.adview.f;
import sg.bigo.ads.core.f.a.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MediaView extends sg.bigo.ads.api.a<f> {

    public interface a {
        void a(sg.bigo.ads.core.player.b.b bVar);

        void a(boolean z);

        boolean a();

        void b();
    }

    public MediaView(@NonNull Context context) {
        super(context);
    }

    public MediaView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MediaView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @NonNull
    public final /* synthetic */ sg.bigo.ads.core.adview.c a() {
        return new f(this);
    }

    public final void a(Bitmap bitmap) {
        ((f) getViewImpl()).g = false;
        f fVar = (f) getViewImpl();
        if (bitmap != null) {
            int iA = e.a(((sg.bigo.ads.core.adview.c) fVar).a.getContext(), 10);
            int iA2 = e.a(((sg.bigo.ads.core.adview.c) fVar).a.getContext(), 4);
            RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(((sg.bigo.ads.core.adview.c) fVar).a.getContext());
            roundedFrameLayout.setCornerRadius(iA2);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            boolean z = ((width == height) && ((sg.bigo.ads.core.adview.c) fVar).a.getWidth() <= ((sg.bigo.ads.core.adview.c) fVar).a.getHeight()) || width > height;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(z ? -1 : -2, z ? -2 : -1, 17);
            layoutParams.setMargins(iA, iA, iA, iA);
            roundedFrameLayout.setLayoutParams(layoutParams);
            AdImageView adImageView = new AdImageView(((sg.bigo.ads.core.adview.c) fVar).a.getContext());
            adImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            u.a(adImageView, roundedFrameLayout, null, -1);
            u.a(roundedFrameLayout, ((sg.bigo.ads.core.adview.c) fVar).a, null, -1);
            adImageView.setBlurBorder(fVar.g);
            adImageView.setImageBitmap(bitmap);
        }
    }

    public final void a(@NonNull String str) {
        ((f) getViewImpl()).a(str);
    }

    public final void a(@NonNull o oVar, @Nullable g gVar) {
        ((f) getViewImpl()).a(oVar, gVar);
    }

    public final void a(@NonNull sg.bigo.ads.core.a.a aVar, @NonNull p pVar, sg.bigo.ads.core.g.c cVar) {
        ((f) getViewImpl()).a(aVar, pVar, cVar);
    }

    public final void a(@NonNull sg.bigo.ads.core.player.b.d dVar) {
        ((f) getViewImpl()).a(dVar);
    }

    public final float b(int i, int i2) {
        f fVar = (f) getViewImpl();
        if (fVar.c == null) {
            return 0.0f;
        }
        return fVar.c() > fVar.d() ? (((i2 * fVar.c()) / fVar.d()) * 1.0f) / i : (((i * fVar.d()) / fVar.c()) * 1.0f) / i2;
    }

    @NonNull
    public final a b() {
        return (a) getViewImpl();
    }

    public final void c() {
        f fVar = (f) getViewImpl();
        AdImageView adImageView = fVar.c;
        if (adImageView != null) {
            adImageView.setImageBitmap(null);
            fVar.c.a();
            fVar.c = null;
        }
        sg.bigo.ads.core.player.b.f fVar2 = fVar.b;
        if (fVar2 != null) {
            fVar2.d();
            fVar.b = null;
        }
    }

    public View getImage() {
        return ((f) getViewImpl()).c;
    }

    @Nullable
    public VideoController getVideoController() {
        return ((f) getViewImpl()).f;
    }

    public void setImageBlurBorder(boolean z) {
        ((f) getViewImpl()).g = z;
    }

    public void setMediaAreaClickable(boolean z) {
        ((f) getViewImpl()).e = Boolean.valueOf(z);
    }

    public void setOtherClickAreaClick(boolean z) {
        ((f) getViewImpl()).d = Boolean.valueOf(z);
    }
}
