package androidx.window.layout;

import wh.i;

/* JADX INFO: compiled from: FoldingFeature.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface FoldingFeature extends DisplayFeature {

    /* JADX INFO: compiled from: FoldingFeature.kt */
    public static final class OcclusionType {
        private final String description;
        public static final Companion Companion = new Companion(null);
        public static final OcclusionType NONE = new OcclusionType("NONE");
        public static final OcclusionType FULL = new OcclusionType("FULL");

        /* JADX INFO: compiled from: FoldingFeature.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }
        }

        public String toString() {
            return this.description;
        }

        private OcclusionType(String str) {
            this.description = str;
        }
    }

    /* JADX INFO: compiled from: FoldingFeature.kt */
    public static final class Orientation {
        private final String description;
        public static final Companion Companion = new Companion(null);
        public static final Orientation VERTICAL = new Orientation("VERTICAL");
        public static final Orientation HORIZONTAL = new Orientation("HORIZONTAL");

        /* JADX INFO: compiled from: FoldingFeature.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }
        }

        public String toString() {
            return this.description;
        }

        private Orientation(String str) {
            this.description = str;
        }
    }

    /* JADX INFO: compiled from: FoldingFeature.kt */
    public static final class State {
        public static final Companion Companion = new Companion(null);
        public static final State FLAT = new State("FLAT");
        public static final State HALF_OPENED = new State("HALF_OPENED");
        private final String description;

        /* JADX INFO: compiled from: FoldingFeature.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }
        }

        public String toString() {
            return this.description;
        }

        private State(String str) {
            this.description = str;
        }
    }

    OcclusionType getOcclusionType();

    Orientation getOrientation();

    State getState();

    boolean isSeparating();
}
