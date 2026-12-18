package org.fourthline.cling.support.avtransport.lastchange;

import java.net.URI;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.InvalidValueException;
import org.fourthline.cling.support.model.PlayMode;
import org.fourthline.cling.support.model.RecordMediumWriteStatus;
import org.fourthline.cling.support.model.RecordQualityMode;
import org.fourthline.cling.support.model.StorageMedium;
import org.fourthline.cling.support.model.TransportAction;
import org.fourthline.cling.support.model.TransportState;
import org.fourthline.cling.support.model.TransportStatus;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class AVTransportVariable {
    public static Set<Class<? extends dm.b>> a = new HashSet<Class<? extends dm.b>>() { // from class: org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.1
        {
            add(x.class);
            add(y.class);
            add(t.class);
            add(r.class);
            add(p.class);
            add(f.class);
            add(w.class);
            add(s.class);
            add(g.class);
            add(q.class);
            add(o.class);
            add(h.class);
            add(i.class);
            add(e.class);
            add(j.class);
            add(k.class);
            add(a.class);
            add(m.class);
            add(b.class);
            add(n.class);
            add(l.class);
            add(v.class);
            add(d.class);
            add(u.class);
            add(c.class);
        }
    };

    public static class c extends dm.f {
    }

    public static class d extends dm.f {
    }

    public static class u extends dm.f {
    }

    public static class v extends dm.f {
    }

    public static class a extends dm.g {
        public a(URI uri) {
            super(uri);
        }
    }

    public static class b extends dm.f {
        public b(String str) {
            super(str);
        }
    }

    public static class e extends dm.f {
        public e(String str) {
            super(str);
        }
    }

    public static class f extends dm.c<PlayMode> {
        public f(PlayMode playMode) {
            super(playMode);
        }
    }

    public static class g extends dm.c<RecordQualityMode> {
        public g(RecordQualityMode recordQualityMode) {
            super(recordQualityMode);
        }
    }

    public static class h extends dm.h {
        public h(org.fourthline.cling.model.types.b bVar) {
            super(bVar);
        }
    }

    public static class i extends dm.f {
        public i(String str) {
            super(str);
        }
    }

    public static class j extends dm.f {
        public j(String str) {
            super(str);
        }
    }

    public static class k extends dm.g {
        public k(URI uri) {
            super(uri);
        }
    }

    public static class l extends dm.d<TransportAction> {
        public l(TransportAction[] transportActionArr) {
            super(transportActionArr);
        }
    }

    public static class m extends dm.g {
        public m(URI uri) {
            super(uri);
        }
    }

    public static class n extends dm.f {
        public n(String str) {
            super(str);
        }
    }

    public static class o extends dm.h {
        public o(org.fourthline.cling.model.types.b bVar) {
            super(bVar);
        }
    }

    public static class p extends r {
        public p(StorageMedium[] storageMediumArr) {
            super(storageMediumArr);
        }
    }

    public static class q extends dm.d<RecordQualityMode> {
        public q(RecordQualityMode[] recordQualityModeArr) {
            super(recordQualityModeArr);
        }
    }

    public static class r extends dm.d<StorageMedium> {
        public r(StorageMedium[] storageMediumArr) {
            super(storageMediumArr);
        }
    }

    public static class s extends dm.c<RecordMediumWriteStatus> {
        public s(RecordMediumWriteStatus recordMediumWriteStatus) {
            super(recordMediumWriteStatus);
        }
    }

    public static class t extends dm.c<StorageMedium> {
        public t(StorageMedium storageMedium) {
            super(storageMedium);
        }
    }

    public static class w extends dm.f {
        public static final Pattern b = Pattern.compile("^-?\\d+(/\\d+)?$", 2);

        public w(String str) {
            super(str);
            if (b.matcher(str).matches()) {
            } else {
                throw new InvalidValueException("Can't parse TransportPlaySpeed speeds.");
            }
        }
    }

    public static class x extends dm.c<TransportState> {
        public x(TransportState transportState) {
            super(transportState);
        }
    }

    public static class y extends dm.c<TransportStatus> {
        public y(TransportStatus transportStatus) {
            super(transportStatus);
        }
    }
}
