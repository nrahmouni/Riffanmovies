package io.bidmachine.rendering.internal.animation;

import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.EventType;
import java.util.List;
import jh.b0;
import jh.r;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements io.bidmachine.rendering.internal.event.e {
    private static final a c = new a(null);
    private static final List d = r.b(EventType.OnClick);
    private final b a;
    private final vh.a b;

    public c(b bVar, vh.a aVar) {
        p.g(bVar, "animationController");
        this.a = bVar;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046 */
    public boolean a(List list) {
        boolean zA;
        p.g(list, "params");
        Object objY = b0.Y(list, 0);
        if (!(objY instanceof EventType)) {
            return false;
        }
        boolean z = true;
        Object objY2 = b0.Y(list, 1);
        if (!(objY2 instanceof Integer) || !d.contains(objY)) {
            return false;
        }
        vh.a aVar = this.b;
        Integer num = aVar != null ? (Integer) aVar.invoke() : null;
        if (num == null) {
            zA = false;
        } else {
            Integer num2 = num.intValue() != -1 ? num : null;
            if (num2 != null) {
                zA = this.a.a(num2.intValue());
            } else {
                zA = false;
            }
        }
        boolean zA2 = this.a.a(((Number) objY2).intValue());
        if (!zA && !zA2) {
            z = false;
        }
        o.b("AdAnimationEventInterceptor", "Intercept result=" + z + "; eventType=" + objY + "; viewId=" + objY2, new Object[0]);
        return z;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }
}
