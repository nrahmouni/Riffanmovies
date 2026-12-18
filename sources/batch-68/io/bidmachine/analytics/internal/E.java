package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.BytesValue;
import io.bidmachine.protobuf.sdk.OSLog;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class E implements g0.a {
    private final J a;
    private final F b = new F();

    public BytesValue a(h0.a aVar) throws FileNotFoundException {
        ArrayList arrayList = new ArrayList();
        InputStream inputStreamA = this.a.a(aVar.a());
        if (inputStreamA != null) {
            Reader inputStreamReader = new InputStreamReader(inputStreamA, fi.c.b);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator it = th.k.d(bufferedReader).iterator();
                while (it.hasNext()) {
                    F.b bVarA = this.b.a((String) it.next());
                    if (bVarA != null) {
                        arrayList.add(OSLog.Record.newBuilder().setTimestamp(b0.a(bVarA.d())).setTag(bVarA.c()).setLevel(bVarA.a()).setMessage(bVarA.b()).setSource("").build());
                    }
                }
                ih.s sVar = ih.s.a;
                th.b.a(bufferedReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    th.b.a(bufferedReader, th);
                    throw th2;
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException("No records found");
        }
        return BytesValue.newBuilder().setValue(OSLog.newBuilder().addAllRecords(arrayList).build().toByteString()).build();
    }

    public E(J j2) {
        this.a = j2;
    }
}
