package com.mgs.carparking.netbean;

import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import wh.p;

/* JADX INFO: compiled from: VideoSetSpeedEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class VideoSetSpeedEntry {
    private int id;
    private boolean isSelector;
    private String name;

    public VideoSetSpeedEntry(int i, String str, boolean z) {
        p.g(str, VideoStayTimeEntry.NAME);
        this.id = i;
        this.name = str;
        this.isSelector = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isSelector() {
        return this.isSelector;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setName(String str) {
        p.g(str, "<set-?>");
        this.name = str;
    }

    public final void setSelector(boolean z) {
        this.isSelector = z;
    }
}
