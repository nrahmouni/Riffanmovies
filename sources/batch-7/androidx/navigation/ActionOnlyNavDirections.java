package androidx.navigation;

import android.os.Bundle;
import wh.p;

/* JADX INFO: compiled from: ActionOnlyNavDirections.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ActionOnlyNavDirections implements NavDirections {
    private final int actionId;
    private final Bundle arguments = new Bundle();

    public static /* synthetic */ ActionOnlyNavDirections copy$default(ActionOnlyNavDirections actionOnlyNavDirections, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = actionOnlyNavDirections.getActionId();
        }
        return actionOnlyNavDirections.copy(i);
    }

    public final int component1() {
        return getActionId();
    }

    public final ActionOnlyNavDirections copy(int i) {
        return new ActionOnlyNavDirections(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && p.b(ActionOnlyNavDirections.class, obj.getClass()) && getActionId() == ((ActionOnlyNavDirections) obj).getActionId();
    }

    public int getActionId() {
        return this.actionId;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public String toString() {
        return "ActionOnlyNavDirections(actionId=" + getActionId() + ')';
    }

    public ActionOnlyNavDirections(int i) {
        this.actionId = i;
    }

    public int hashCode() {
        return 31 + getActionId();
    }
}
