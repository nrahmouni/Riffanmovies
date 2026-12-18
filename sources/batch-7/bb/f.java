package bb;

import androidx.core.graphics.drawable.IconCompat;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity;
import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.SpriteEntity;
import java.util.ArrayList;
import java.util.List;
import jh.b0;
import jh.s;
import jh.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: SVGAVideoSpriteEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    public final String a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<g> f12c;

    public f(JSONObject jSONObject) {
        p.h(jSONObject, IconCompat.EXTRA_OBJ);
        this.a = jSONObject.optString("imageKey");
        this.b = jSONObject.optString("matteKey");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("frames");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    g gVar = new g(jSONObjectOptJSONObject);
                    if ((!gVar.d().isEmpty()) && ((SVGAVideoShapeEntity) b0.W(gVar.d())).e() && arrayList.size() > 0) {
                        gVar.f(((g) b0.h0(arrayList)).d());
                    }
                    arrayList.add(gVar);
                }
            }
        }
        this.f12c = b0.B0(arrayList);
    }

    public final List<g> a() {
        return this.f12c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public f(SpriteEntity spriteEntity) {
        List<g> listH;
        p.h(spriteEntity, IconCompat.EXTRA_OBJ);
        this.a = spriteEntity.imageKey;
        this.b = spriteEntity.matteKey;
        List<FrameEntity> list = spriteEntity.frames;
        if (list != null) {
            listH = new ArrayList<>(t.r(list, 10));
            g gVar = null;
            for (FrameEntity frameEntity : list) {
                p.c(frameEntity, "it");
                g gVar2 = new g(frameEntity);
                if ((!gVar2.d().isEmpty()) && ((SVGAVideoShapeEntity) b0.W(gVar2.d())).e() && gVar != null) {
                    gVar2.f(gVar.d());
                }
                listH.add(gVar2);
                gVar = gVar2;
            }
        } else {
            listH = s.h();
        }
        this.f12c = listH;
    }
}
