package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: ShortVideoSysConfEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ShortVideoSysConfEntry {
    private List<String> channel;
    private boolean isAudit;
    private int version;

    public final List<String> getChannel() {
        return this.channel;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean isAudit() {
        return this.isAudit;
    }

    public final void setAudit(boolean z) {
        this.isAudit = z;
    }

    public final void setChannel(List<String> list) {
        this.channel = list;
    }

    public final void setVersion(int i2) {
        this.version = i2;
    }
}
