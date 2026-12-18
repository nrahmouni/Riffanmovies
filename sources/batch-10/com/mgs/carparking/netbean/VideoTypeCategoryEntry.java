package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: VideoTypeCategoryEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VideoTypeCategoryEntry {
    private boolean isSelector;
    private List<String> tagList;
    private String typeName;
    public int videoType;

    public final List<String> getTagList() {
        return this.tagList;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final boolean isSelector() {
        return this.isSelector;
    }

    public final void setSelector(boolean z) {
        this.isSelector = z;
    }

    public final void setTagList(List<String> list) {
        this.tagList = list;
    }

    public final void setTypeName(String str) {
        this.typeName = str;
    }
}
