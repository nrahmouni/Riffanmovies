package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: VipEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class VipEntry {
    private int payment_guild_enable;
    private String payment_guild_url;
    private List<VipListItemEntry> payment_list;

    public final int getPayment_guild_enable() {
        return this.payment_guild_enable;
    }

    public final String getPayment_guild_url() {
        return this.payment_guild_url;
    }

    public final List<VipListItemEntry> getPayment_list() {
        return this.payment_list;
    }

    public final void setPayment_guild_enable(int i) {
        this.payment_guild_enable = i;
    }

    public final void setPayment_guild_url(String str) {
        this.payment_guild_url = str;
    }

    public final void setPayment_list(List<VipListItemEntry> list) {
        this.payment_list = list;
    }
}
