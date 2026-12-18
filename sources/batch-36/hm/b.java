package hm;

import org.fourthline.cling.support.model.Channel;

/* JADX INFO: compiled from: ChannelMute.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    public Channel a;
    public Boolean b;

    public Channel a() {
        return this.a;
    }

    public Boolean b() {
        return this.b;
    }

    public String toString() {
        return "Mute: " + b() + " (" + a() + ")";
    }

    public b(Channel channel, Boolean bool) {
        this.a = channel;
        this.b = bool;
    }
}
