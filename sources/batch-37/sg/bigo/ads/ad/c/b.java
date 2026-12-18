package sg.bigo.ads.ad.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.p.f;
import sg.bigo.ads.common.p.g;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public ImageView a;
    public sg.bigo.ads.ad.b.c b;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.c.b$1, reason: invalid class name */
    public class AnonymousClass1 implements g {
        public final /* synthetic */ sg.bigo.ads.api.b.d.a a;

        public AnonymousClass1(sg.bigo.ads.api.b.d.a aVar) {
            this.a = aVar;
        }

        public final void a(int i, @NonNull String str, String str2) {
            sg.bigo.ads.api.b.d.a aVar;
            b bVar = b.this;
            sg.bigo.ads.ad.b.c cVar = bVar.b;
            if (cVar == null || bVar.a == null || (aVar = this.a) == null) {
                return;
            }
            aVar.a(cVar, i, 3001, str);
        }

        public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
            b bVar = b.this;
            sg.bigo.ads.ad.b.c cVar = bVar.b;
            if (cVar == null || bVar.a == null || this.a == null) {
                return;
            }
            cVar.a(bitmap, 1);
            b.this.a.setImageBitmap(bitmap);
            this.a.a(b.this.b);
        }
    }

    public b(@NonNull sg.bigo.ads.ad.b.c cVar) {
        ImageView imageView;
        Context context;
        this.b = cVar;
        if (cVar == null || (context = ((sg.bigo.ads.ad.c) cVar).b.f) == null) {
            imageView = null;
        } else {
            imageView = new ImageView(context);
            int iA = e.a(context, 38);
            imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iA, iA));
            imageView.setVisibility(8);
        }
        this.a = imageView;
    }

    public final void a() {
        ImageView imageView = this.a;
        if (imageView != null) {
            u.b(imageView);
            this.a = null;
        }
        sg.bigo.ads.ad.b.c cVar = this.b;
        if (cVar != null) {
            cVar.destroy();
            this.b = null;
        }
    }
}
