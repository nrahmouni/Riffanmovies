package com.vungle.ads.internal.network;

import kotlinx.serialization.internal.EnumDescriptor;
import ri.f;
import ui.e;
import vi.g0;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: TpatSender.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@f
public enum HttpMethod {
    GET,
    POST;

    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: TpatSender.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ri.b<HttpMethod> serializer() {
            return new g0<HttpMethod>() { // from class: com.vungle.ads.internal.network.HttpMethod$$serializer
                public static final /* synthetic */ ti.f descriptor;

                public ri.b<?>[] childSerializers() {
                    return new ri.b[0];
                }

                /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
                public HttpMethod m95deserialize(e eVar) {
                    p.g(eVar, "decoder");
                    return HttpMethod.values()[eVar.E(getDescriptor())];
                }

                public ti.f getDescriptor() {
                    return descriptor;
                }

                public void serialize(ui.f fVar, HttpMethod httpMethod) {
                    p.g(fVar, "encoder");
                    p.g(httpMethod, "value");
                    fVar.t(getDescriptor(), httpMethod.ordinal());
                }

                static {
                    EnumDescriptor enumDescriptor = new EnumDescriptor("com.vungle.ads.internal.network.HttpMethod", 2);
                    enumDescriptor.k("GET", false);
                    enumDescriptor.k("POST", false);
                    descriptor = enumDescriptor;
                }

                public ri.b<?>[] typeParametersSerializers() {
                    return g0.a.a(this);
                }
            };
        }
    }
}
