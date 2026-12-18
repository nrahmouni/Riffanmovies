package ua;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import io.bidmachine.util.R;
import z7.f;

/* JADX INFO: compiled from: GlideEngine.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a implements f {

    /* JADX INFO: compiled from: GlideEngine.java */
    public static final class b {
        public static final a a = new a();
    }

    public a() {
    }

    public static a g() {
        return b.a;
    }

    @Override // z7.f
    public void a(Context context, String str, ImageView imageView) {
        if (!l8.a.a(context)) {
            return;
        }
        Glide.with(context).load(str).into(imageView);
    }

    @Override // z7.f
    public void b(Context context) {
        if (!l8.a.a(context)) {
            return;
        }
        Glide.with(context).pauseRequests();
    }

    @Override // z7.f
    public void c(Context context, ImageView imageView, String str, int i, int i2) {
        if (!l8.a.a(context)) {
            return;
        }
        ((RequestBuilder) Glide.with(context).load(str).override(i, i2)).into(imageView);
    }

    @Override // z7.f
    public void d(Context context) {
        if (!l8.a.a(context)) {
            return;
        }
        Glide.with(context).resumeRequests();
    }

    @Override // z7.f
    public void e(Context context, String str, ImageView imageView) {
        if (!l8.a.a(context)) {
            return;
        }
        ((RequestBuilder) ((RequestBuilder) ((RequestBuilder) ((RequestBuilder) Glide.with(context).asBitmap().load(str).override(180, 180)).sizeMultiplier(0.5f)).transform(new Transformation[]{new CenterCrop(), new RoundedCorners(8)})).placeholder(R.drawable.ps_image_placeholder)).into(imageView);
    }

    @Override // z7.f
    public void f(Context context, String str, ImageView imageView) {
        if (!l8.a.a(context)) {
            return;
        }
        ((RequestBuilder) ((RequestBuilder) ((RequestBuilder) Glide.with(context).load(str).override(200, 200)).centerCrop()).placeholder(R.drawable.ps_image_placeholder)).into(imageView);
    }
}
