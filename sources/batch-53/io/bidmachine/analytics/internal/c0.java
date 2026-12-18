package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c0 implements g0.a {
    private final e0 a;

    public BytesValue a(h0.a aVar) throws FileNotFoundException {
        n nVarA = this.a.a();
        if (nVarA == null) {
            throw new FileNotFoundException("No data received yet");
        }
        if (nVarA.e()) {
            throw new FileNotFoundException("Empty data");
        }
        return BytesValue.newBuilder().setValue(ByteString.readFrom(new ByteArrayInputStream(nVarA.toString().getBytes(fi.c.b)))).build();
    }

    public c0(e0 e0Var) {
        this.a = e0Var;
    }
}
