package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: ShortVideoEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ShortVideoEntry {
    private String clickNum;
    private String score;
    private String videoCoverUrl;
    private int videoId;
    private List<ShortVideoListEntry> videoList;

    public final String getClickNum() {
        return this.clickNum;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getVideoCoverUrl() {
        return this.videoCoverUrl;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final List<ShortVideoListEntry> getVideoList() {
        return this.videoList;
    }

    public final void setClickNum(String str) {
        this.clickNum = str;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setVideoCoverUrl(String str) {
        this.videoCoverUrl = str;
    }

    public final void setVideoId(int i) {
        this.videoId = i;
    }

    public final void setVideoList(List<ShortVideoListEntry> list) {
        this.videoList = list;
    }
}
