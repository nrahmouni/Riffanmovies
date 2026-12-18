package io.bidmachine.rendering.model;

import android.graphics.Bitmap;
import java.util.List;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class PrivacySheetParams {
    private final String a;
    private final String b;
    private final List c;

    public static final class Action {
        private final ActionType a;
        private final String b;
        private final String c;
        private Bitmap d;

        public Action(ActionType actionType, String str, String str2) {
            p.g(actionType, "type");
            p.g(str, "title");
            p.g(str2, "data");
            this.a = actionType;
            this.b = str;
            this.c = str2;
        }

        public static /* synthetic */ Action copy$default(Action action, ActionType actionType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                actionType = action.a;
            }
            if ((i & 2) != 0) {
                str = action.b;
            }
            if ((i & 4) != 0) {
                str2 = action.c;
            }
            return action.copy(actionType, str, str2);
        }

        public final ActionType component1() {
            return this.a;
        }

        public final String component2() {
            return this.b;
        }

        public final String component3() {
            return this.c;
        }

        public final Action copy(ActionType actionType, String str, String str2) {
            p.g(actionType, "type");
            p.g(str, "title");
            p.g(str2, "data");
            return new Action(actionType, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Action)) {
                return false;
            }
            Action action = (Action) obj;
            return this.a == action.a && p.b(this.b, action.b) && p.b(this.c, action.c);
        }

        public final String getData() {
            return this.c;
        }

        public final Bitmap getIcon() {
            return this.d;
        }

        public final String getTitle() {
            return this.b;
        }

        public final ActionType getType() {
            return this.a;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Action(type=" + this.a + ", title=" + this.b + ", data=" + this.c + ')';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Action(ActionType actionType, String str, String str2, Bitmap bitmap) {
            this(actionType, str, str2);
            p.g(actionType, "type");
            p.g(str, "title");
            p.g(str2, "data");
            this.d = bitmap;
        }

        public /* synthetic */ Action(ActionType actionType, String str, String str2, Bitmap bitmap, int i, i iVar) {
            this(actionType, str, str2, (i & 8) != 0 ? null : bitmap);
        }
    }

    public enum ActionType {
        REDIRECT,
        COPY_TO_CLIPBOARD
    }

    public PrivacySheetParams(String str, String str2, List<Action> list) {
        p.g(str, "title");
        p.g(str2, "subtitle");
        p.g(list, "actions");
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacySheetParams copy$default(PrivacySheetParams privacySheetParams, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = privacySheetParams.a;
        }
        if ((i & 2) != 0) {
            str2 = privacySheetParams.b;
        }
        if ((i & 4) != 0) {
            list = privacySheetParams.c;
        }
        return privacySheetParams.copy(str, str2, list);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final List<Action> component3() {
        return this.c;
    }

    public final PrivacySheetParams copy(String str, String str2, List<Action> list) {
        p.g(str, "title");
        p.g(str2, "subtitle");
        p.g(list, "actions");
        return new PrivacySheetParams(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacySheetParams)) {
            return false;
        }
        PrivacySheetParams privacySheetParams = (PrivacySheetParams) obj;
        return p.b(this.a, privacySheetParams.a) && p.b(this.b, privacySheetParams.b) && p.b(this.c, privacySheetParams.c);
    }

    public final List<Action> getActions() {
        return this.c;
    }

    public final String getSubtitle() {
        return this.b;
    }

    public final String getTitle() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "PrivacySheetParams(title=" + this.a + ", subtitle=" + this.b + ", actions=" + this.c + ')';
    }
}
