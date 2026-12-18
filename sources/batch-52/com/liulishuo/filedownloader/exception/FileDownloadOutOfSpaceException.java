package com.liulishuo.filedownloader.exception;

import android.annotation.TargetApi;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import t7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FileDownloadOutOfSpaceException extends IOException {
    private long breakpointBytes;
    private long freeSpaceBytes;
    private long requiredSpaceBytes;

    @TargetApi(CampaignEx.LINK_TYPE_9)
    public FileDownloadOutOfSpaceException(long j, long j2, long j3, Throwable th) {
        super(f.o("The file is too large to store, breakpoint in bytes:  %d, required space in bytes: %d, but free space in bytes: %d", new Object[]{Long.valueOf(j3), Long.valueOf(j2), Long.valueOf(j)}), th);
        a(j, j2, j3);
    }

    public final void a(long j, long j2, long j3) {
        this.freeSpaceBytes = j;
        this.requiredSpaceBytes = j2;
        this.breakpointBytes = j3;
    }

    public long getBreakpointBytes() {
        return this.breakpointBytes;
    }

    public long getFreeSpaceBytes() {
        return this.freeSpaceBytes;
    }

    public long getRequiredSpaceBytes() {
        return this.requiredSpaceBytes;
    }

    public FileDownloadOutOfSpaceException(long j, long j2, long j3) {
        super(f.o("The file is too large to store, breakpoint in bytes:  %d, required space in bytes: %d, but free space in bytes: %d", new Object[]{Long.valueOf(j3), Long.valueOf(j2), Long.valueOf(j)}));
        a(j, j2, j3);
    }
}
