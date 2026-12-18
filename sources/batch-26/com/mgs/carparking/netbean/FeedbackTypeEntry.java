package com.mgs.carparking.netbean;

import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import wh.p;

/* JADX INFO: compiled from: FeedbackTypeEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class FeedbackTypeEntry {
    private boolean isFlag;
    private String name;

    public FeedbackTypeEntry(String str, boolean z) {
        p.g(str, VideoLookHistoryEntry.NAME);
        this.name = str;
        this.isFlag = z;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isFlag() {
        return this.isFlag;
    }

    public final void setFlag(boolean z) {
        this.isFlag = z;
    }

    public final void setName(String str) {
        p.g(str, "<set-?>");
        this.name = str;
    }
}
