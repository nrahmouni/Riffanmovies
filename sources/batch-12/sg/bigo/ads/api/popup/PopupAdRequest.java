package sg.bigo.ads.api.popup;

import androidx.annotation.Nullable;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PopupAdRequest extends b<PopupAdRequest> {

    public static class Builder extends c<Builder, PopupAdRequest> {
        public PopupAdRequest createAdRequest() {
            return new PopupAdRequest(((c) this).mSlotId, ((c) this).mServerBidPayload);
        }
    }

    public PopupAdRequest(String str, @Nullable String str2) {
        super(str, str2);
    }

    public final int c() {
        return 20;
    }
}
