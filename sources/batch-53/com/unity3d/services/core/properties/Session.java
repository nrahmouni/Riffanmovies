package com.unity3d.services.core.properties;

/* JADX INFO: compiled from: Session.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface Session {
    public static final Default Default = Default.$$INSTANCE;

    /* JADX INFO: compiled from: Session.kt */
    public static final class Default implements Session {
        public static final /* synthetic */ Default $$INSTANCE = new Default();
        private static final String id = SessionIdReader.INSTANCE.getSessionId();

        private Default() {
        }

        @Override // com.unity3d.services.core.properties.Session
        public String getId() {
            return id;
        }
    }

    String getId();
}
