package com.mgs.carparking.netbean;

import java.io.Serializable;

/* JADX INFO: compiled from: HomeTitleEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class HomeTitleEntry implements Serializable {
    private String channel_name;
    private int id;
    private int vod_type_id;

    public final String getChannel_name() {
        return this.channel_name;
    }

    public final int getId() {
        return this.id;
    }

    public final int getVod_type_id() {
        return this.vod_type_id;
    }

    public final void setChannel_name(String str) {
        this.channel_name = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setVod_type_id(int i) {
        this.vod_type_id = i;
    }
}
