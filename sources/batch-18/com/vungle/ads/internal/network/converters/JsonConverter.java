package com.vungle.ads.internal.network.converters;

import di.n;
import ih.s;
import java.io.IOException;
import okhttp3.ResponseBody;
import ri.h;
import th.b;
import wh.i;
import wh.p;
import wi.a;
import wi.c;
import wi.l;

/* JADX INFO: compiled from: JsonConverter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class JsonConverter<E> implements Converter<ResponseBody, E> {
    public static final Companion Companion = new Companion(null);
    private static final a json = l.b(null, new vh.l<c, s>() { // from class: com.vungle.ads.internal.network.converters.JsonConverter$Companion$json$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((c) obj);
            return s.a;
        }

        public final void invoke(c cVar) {
            p.g(cVar, "$this$Json");
            cVar.f(true);
            cVar.d(true);
            cVar.e(false);
            cVar.c(true);
        }
    }, 1, null);
    private final n kType;

    /* JADX INFO: compiled from: JsonConverter.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public JsonConverter(n nVar) {
        p.g(nVar, "kType");
        this.kType = nVar;
    }

    public E convert(ResponseBody responseBody) throws IOException {
        if (responseBody != null) {
            try {
                String strString = responseBody.string();
                if (strString != null) {
                    E e2 = (E) json.b(h.b(a.d.a(), this.kType), strString);
                    b.a(responseBody, null);
                    return e2;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(responseBody, th);
                    throw th2;
                }
            }
        }
        b.a(responseBody, null);
        return null;
    }
}
