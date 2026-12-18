package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: HomeVideoPageEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class HomeVideoPageEntry {
    private boolean isHasNextPage;
    private List<RecommandVideosEntity> list;
    private int pageNum;
    private int total;

    public final List<RecommandVideosEntity> getList() {
        return this.list;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getTotal() {
        return this.total;
    }

    public final boolean isHasNextPage() {
        return this.isHasNextPage;
    }

    public final void setHasNextPage(boolean z) {
        this.isHasNextPage = z;
    }

    public final void setList(List<RecommandVideosEntity> list) {
        this.list = list;
    }

    public final void setPageNum(int i) {
        this.pageNum = i;
    }

    public final void setTotal(int i) {
        this.total = i;
    }
}
