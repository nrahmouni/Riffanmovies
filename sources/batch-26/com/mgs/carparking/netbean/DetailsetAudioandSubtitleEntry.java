package com.mgs.carparking.netbean;

import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import wh.p;

/* JADX INFO: compiled from: DetailsetAudioandSubtitleEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DetailsetAudioandSubtitleEntry {
    private String detailname;
    private int id;
    private boolean isSelector;
    private String name;

    public DetailsetAudioandSubtitleEntry(int i, String str, String str2, boolean z) {
        p.g(str, VideoLookHistoryEntry.NAME);
        p.g(str2, "detailname");
        this.id = i;
        this.name = str;
        this.detailname = str2;
        this.isSelector = z;
    }

    public final String getDetailname() {
        return this.detailname;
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

    public final void setDetailname(String str) {
        p.g(str, "<set-?>");
        this.detailname = str;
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
