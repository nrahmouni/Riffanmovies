package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class y implements g0.a {
    private final File a;

    public y(File file) {
        this.a = file;
    }

    public BytesValue a(h0.a aVar) {
        BytesValue.Builder builderNewBuilder = BytesValue.newBuilder();
        FileInputStream fileInputStream = new FileInputStream(new File(this.a, s0.b(aVar.a())));
        try {
            ByteString from = ByteString.readFrom(fileInputStream);
            th.b.a(fileInputStream, null);
            return builderNewBuilder.setValue(from).build();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                th.b.a(fileInputStream, th);
                throw th2;
            }
        }
    }
}
