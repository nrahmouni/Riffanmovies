package ab;

import android.graphics.Canvas;
import android.widget.ImageView;
import bb.f;
import bb.g;
import cb.e;
import com.opensource.svgaplayer.SVGAVideoEntity;
import fi.y;
import java.util.ArrayList;
import java.util.List;
import wh.p;

/* JADX INFO: compiled from: SGVADrawer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public final e a;
    public final SVGAVideoEntity b;

    /* JADX INFO: renamed from: ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SGVADrawer.kt */
    public final class C0000a {
        public final String a;
        public final String b;
        public final g c;
        public final /* synthetic */ a d;

        public C0000a(a aVar, String str, String str2, g gVar) {
            p.h(gVar, "frameEntity");
            this.d = aVar;
            this.a = str;
            this.b = str2;
            this.c = gVar;
        }

        public final g a() {
            return this.c;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }
    }

    public a(SVGAVideoEntity sVGAVideoEntity) {
        p.h(sVGAVideoEntity, "videoItem");
        this.b = sVGAVideoEntity;
        this.a = new e();
    }

    public void a(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        p.h(canvas, "canvas");
        p.h(scaleType, "scaleType");
        this.a.f(canvas.getWidth(), canvas.getHeight(), (float) this.b.q().b(), (float) this.b.q().a(), scaleType);
    }

    public final e b() {
        return this.a;
    }

    public final SVGAVideoEntity c() {
        return this.b;
    }

    public final List<C0000a> d(int i) {
        String strB;
        List<f> listP = this.b.p();
        ArrayList arrayList = new ArrayList();
        for (f fVar : listP) {
            C0000a c0000a = null;
            if (i >= 0 && i < fVar.a().size() && (strB = fVar.b()) != null && (y.A(strB, ".matte", false, 2, null) || ((g) fVar.a().get(i)).a() > 0.0d)) {
                c0000a = new C0000a(this, fVar.c(), fVar.b(), (g) fVar.a().get(i));
            }
            if (c0000a != null) {
                arrayList.add(c0000a);
            }
        }
        return arrayList;
    }
}
