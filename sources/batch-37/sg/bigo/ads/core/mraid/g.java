package sg.bigo.ads.core.mraid;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum g {
    CLOSE("close"),
    UNLOAD("unload"),
    EXPAND { // from class: sg.bigo.ads.core.mraid.g.1
        @Override // sg.bigo.ads.core.mraid.g
        public final boolean a(@NonNull n nVar) {
            return nVar == n.a;
        }
    },
    USE_CUSTOM_CLOSE("usecustomclose"),
    OPEN { // from class: sg.bigo.ads.core.mraid.g.2
        @Override // sg.bigo.ads.core.mraid.g
        public final boolean a(@NonNull n nVar) {
            return true;
        }
    },
    RESIZE { // from class: sg.bigo.ads.core.mraid.g.3
        @Override // sg.bigo.ads.core.mraid.g
        public final boolean a(@NonNull n nVar) {
            return true;
        }
    },
    SET_ORIENTATION_PROPERTIES("setOrientationProperties"),
    PLAY_VIDEO { // from class: sg.bigo.ads.core.mraid.g.4
        @Override // sg.bigo.ads.core.mraid.g
        public final boolean a(@NonNull n nVar) {
            return nVar == n.a;
        }
    },
    STORE_PICTURE { // from class: sg.bigo.ads.core.mraid.g.5
        @Override // sg.bigo.ads.core.mraid.g
        public final boolean a(@NonNull n nVar) {
            return true;
        }
    },
    CREATE_CALENDAR_EVENT { // from class: sg.bigo.ads.core.mraid.g.6
        @Override // sg.bigo.ads.core.mraid.g
        public final boolean a(@NonNull n nVar) {
            return true;
        }
    },
    UNSPECIFIED("");


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final String f62l;

    g(@NonNull String str) {
        this.f62l = str;
    }

    /* synthetic */ g(String str, byte b) {
        this(str);
    }

    public static g a(@NonNull String str) {
        for (g gVar : values()) {
            if (gVar.f62l.equals(str)) {
                return gVar;
            }
        }
        return UNSPECIFIED;
    }

    public boolean a(@NonNull n nVar) {
        return false;
    }
}
