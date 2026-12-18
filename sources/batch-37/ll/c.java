package ll;

import java.io.ByteArrayInputStream;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: UpnpHeaders.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends nm.a {
    public static final Logger d = Logger.getLogger(c.class.getName());
    public Map<UpnpHeader.Type, List<UpnpHeader>> c;

    public c() {
    }

    public void a(String str, String str2) {
        this.c = null;
        super.a(str, str2);
    }

    @Override // java.util.Map
    public void clear() {
        this.c = null;
        super.clear();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public List<String> put(String str, List<String> list) {
        this.c = null;
        return super.h(str, list);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public List<String> remove(Object obj) {
        this.c = null;
        return super.k(obj);
    }

    public c(Map<String, List<String>> map) {
        super(map);
    }

    public void n(UpnpHeader.Type type, UpnpHeader upnpHeader) {
        Logger logger = d;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("Adding parsed header: " + upnpHeader);
        }
        List<UpnpHeader> linkedList = this.c.get(type);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.c.put(type, linkedList);
        }
        linkedList.add(upnpHeader);
    }

    public boolean o(UpnpHeader.Type type) {
        if (this.c == null) {
            t();
        }
        return this.c.containsKey(type);
    }

    public UpnpHeader[] p(UpnpHeader.Type type) {
        if (this.c == null) {
            t();
        }
        return this.c.get(type) != null ? (UpnpHeader[]) this.c.get(type).toArray(new UpnpHeader[this.c.get(type).size()]) : new UpnpHeader[0];
    }

    public void t() {
        this.c = new LinkedHashMap();
        Logger logger = d;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("Parsing all HTTP headers for known UPnP headers: " + size());
        }
        for (Map.Entry entry : entrySet()) {
            if (entry.getKey() != null) {
                UpnpHeader.Type byHttpName = UpnpHeader.Type.getByHttpName((String) entry.getKey());
                if (byHttpName == null) {
                    Logger logger2 = d;
                    if (logger2.isLoggable(Level.FINE)) {
                        logger2.fine("Ignoring non-UPNP HTTP header: " + ((String) entry.getKey()));
                    }
                } else {
                    for (String str : (List) entry.getValue()) {
                        UpnpHeader upnpHeaderC = UpnpHeader.c(byHttpName, str);
                        if (upnpHeaderC == null || upnpHeaderC.b() == null) {
                            Logger logger3 = d;
                            if (logger3.isLoggable(Level.FINE)) {
                                logger3.fine("Ignoring known but irrelevant header (value violates the UDA specification?) '" + byHttpName.getHttpName() + "': " + str);
                            }
                        } else {
                            n(byHttpName, upnpHeaderC);
                        }
                    }
                }
            }
        }
    }

    public c(ByteArrayInputStream byteArrayInputStream) {
        super(byteArrayInputStream);
    }

    public void m(UpnpHeader.Type type, UpnpHeader upnpHeader) {
        super.a(type.getHttpName(), upnpHeader.a());
        if (this.c != null) {
            n(type, upnpHeader);
        }
    }

    public UpnpHeader q(UpnpHeader.Type type) {
        if (p(type).length > 0) {
            return p(type)[0];
        }
        return null;
    }

    public <H extends UpnpHeader> H r(UpnpHeader.Type type, Class<H> cls) {
        UpnpHeader[] upnpHeaderArrP = p(type);
        if (upnpHeaderArrP.length == 0) {
            return null;
        }
        for (UpnpHeader upnpHeader : upnpHeaderArrP) {
            H h = (H) upnpHeader;
            if (cls.isAssignableFrom(h.getClass())) {
                return h;
            }
        }
        return null;
    }

    public String s(UpnpHeader.Type type) {
        UpnpHeader upnpHeaderQ = q(type);
        if (upnpHeaderQ != null) {
            return upnpHeaderQ.a();
        }
        return null;
    }

    public c(boolean z) {
        super(z);
    }
}
