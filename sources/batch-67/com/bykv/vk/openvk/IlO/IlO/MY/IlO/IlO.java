package com.bykv.vk.openvk.IlO.IlO.MY.IlO;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO;
import com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.MY;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class IlO extends MediaDataSource {
    public static final ConcurrentHashMap<String, IlO> IlO = new ConcurrentHashMap<>();
    private final EO Cc;
    private long EO = -2147483648L;
    private final com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO MY;
    private final Context tV;

    public EO IlO() {
        return this.Cc;
    }

    public static IlO IlO(Context context, EO eo) {
        IlO ilO = new IlO(context, eo);
        IlO.put(eo.cl(), ilO);
        return ilO;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.Cc.zPa();
        com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO eo = this.MY;
        if (eo != null) {
            eo.MY();
        }
        IlO.remove(this.Cc.cl());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.EO == -2147483648L) {
            if (this.tV == null || TextUtils.isEmpty(this.Cc.zPa())) {
                return -1L;
            }
            this.EO = this.MY.EO();
        }
        return this.EO;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        int iIlO = this.MY.IlO(j, bArr, i, i2);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return iIlO;
    }

    public IlO(Context context, EO eo) {
        this.tV = context;
        this.Cc = eo;
        this.MY = new MY(context, eo);
    }
}
