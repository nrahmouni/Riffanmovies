package hm;

import org.fourthline.cling.support.model.Channel;

/* JADX INFO: compiled from: ChannelVolumeDB.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d {
    public Channel a;
    public Integer b;

    public Channel a() {
        return this.a;
    }

    public Integer b() {
        return this.b;
    }

    public String toString() {
        return "VolumeDB: " + b() + " (" + a() + ")";
    }

    public d(Channel channel, Integer num) {
        this.a = channel;
        this.b = num;
    }
}
