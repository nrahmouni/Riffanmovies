package z;

import org.fourthline.cling.support.model.Channel;
import wh.p;

/* JADX INFO: compiled from: AudioRenderServiceImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e extends gm.a {
    public final c c;

    public org.fourthline.cling.model.types.b[] a() {
        return new org.fourthline.cling.model.types.b[]{new org.fourthline.cling.model.types.b(0L)};
    }

    public Channel[] c() {
        return new Channel[]{Channel.Master};
    }

    public e(c cVar) {
        p.g(cVar, "audioControl");
        this.c = cVar;
    }

    public boolean e(org.fourthline.cling.model.types.b bVar, String str) {
        p.g(bVar, "instanceId");
        p.g(str, "channelName");
        return this.c.b(str);
    }

    public org.fourthline.cling.model.types.d f(org.fourthline.cling.model.types.b bVar, String str) {
        p.g(bVar, "instanceId");
        p.g(str, "channelName");
        return this.c.a(str);
    }
}
