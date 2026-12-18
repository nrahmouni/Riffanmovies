package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: HomeMultipleVideoEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class HomeMultipleVideoEntry {
    private String moduleCoverUrl;
    private int moduleId;
    private String moduleName;
    private int type;
    private List<RecommandVideosEntity> videoList;

    public final String getModuleCoverUrl() {
        return this.moduleCoverUrl;
    }

    public final int getModuleId() {
        return this.moduleId;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final int getType() {
        return this.type;
    }

    public final List<RecommandVideosEntity> getVideoList() {
        return this.videoList;
    }

    public final void setModuleCoverUrl(String str) {
        this.moduleCoverUrl = str;
    }

    public final void setModuleId(int i) {
        this.moduleId = i;
    }

    public final void setModuleName(String str) {
        this.moduleName = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setVideoList(List<RecommandVideosEntity> list) {
        this.videoList = list;
    }
}
