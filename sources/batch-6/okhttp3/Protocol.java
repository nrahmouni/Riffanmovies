package okhttp3;

import java.io.IOException;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Protocol.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final Companion Companion = new Companion(null);
    private final String protocol;

    /* JADX INFO: compiled from: Protocol.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Protocol get(String str) throws IOException {
            p.g(str, "protocol");
            Protocol protocol = Protocol.HTTP_1_0;
            if (!p.b(str, protocol.protocol)) {
                protocol = Protocol.HTTP_1_1;
                if (!p.b(str, protocol.protocol)) {
                    protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (!p.b(str, protocol.protocol)) {
                        protocol = Protocol.HTTP_2;
                        if (!p.b(str, protocol.protocol)) {
                            protocol = Protocol.SPDY_3;
                            if (!p.b(str, protocol.protocol)) {
                                protocol = Protocol.QUIC;
                                if (!p.b(str, protocol.protocol)) {
                                    throw new IOException(p.p("Unexpected protocol: ", str));
                                }
                            }
                        }
                    }
                }
            }
            return protocol;
        }
    }

    public static final Protocol get(String str) throws IOException {
        return Companion.get(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }

    Protocol(String str) {
        this.protocol = str;
    }
}
