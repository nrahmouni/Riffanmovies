package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.safedk.android.internal.partials.InMobiFilesBridge;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Wb implements o0 {
    public final byte[] a;
    public final String b;

    public Wb(String str, byte[] bArr) {
        wh.p.g(bArr, "imageBytes");
        wh.p.g(str, "location");
        this.a = bArr;
        this.b = str;
    }

    public final Object a() {
        byte[] bArr = this.a;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        wh.p.d(bitmapDecodeByteArray);
        StringBuilder sb = new StringBuilder();
        String string = UUID.randomUUID().toString();
        wh.p.f(string, "toString(...)");
        sb.append(string);
        sb.append(".jpg");
        String string2 = sb.toString();
        File file = new File(this.b);
        if (!file.exists()) {
            file.mkdirs();
        }
        bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, InMobiFilesBridge.fileOutputStreamCtor(new File(this.b + '/' + string2)));
        wh.p.g("StoreProcess", "tag");
        wh.p.g("screenshot file saved", "message");
        Log.i("StoreProcess", "screenshot file saved");
        return this.b + '/' + string2;
    }
}
