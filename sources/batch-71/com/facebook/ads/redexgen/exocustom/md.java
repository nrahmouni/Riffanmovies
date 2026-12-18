package com.facebook.ads.redexgen.exocustom;

import android.database.Cursor;
import com.facebook.ads.redexgen.X.9H;
import com.facebook.ads.redexgen.X.B4;
import com.facebook.ads.redexgen.X.B8;
import com.facebook.ads.redexgen.X.BB;
import com.facebook.ads.redexgen.X.BC;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class md implements BC {
    public final Cursor A00;

    public final /* synthetic */ boolean A01() {
        return BB.A00(this);
    }

    public md(Cursor cursor) {
        this.A00 = cursor;
    }

    public /* synthetic */ md(Cursor cursor, B4 b4) {
        this(cursor);
    }

    public final B8 A00() {
        return 9H.A03(this.A00);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.A00.close();
    }

    public final int getPosition() {
        return this.A00.getPosition();
    }

    public final boolean moveToPosition(int i) {
        return this.A00.moveToPosition(i);
    }
}
