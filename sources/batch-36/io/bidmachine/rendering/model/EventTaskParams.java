package io.bidmachine.rendering.model;

import java.util.List;
import jh.s;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class EventTaskParams {
    public static final Companion Companion = new Companion(null);
    public static final String STATE_GROUP_DEFAULT = "default";
    private final EventTaskType a;
    private final String b;
    private final Object c;
    private final List d;

    public EventTaskParams(EventTaskType eventTaskType, String str, Object obj, List<String> list) {
        p.g(eventTaskType, "eventTaskType");
        p.g(str, "target");
        p.g(list, "stateGroups");
        this.a = eventTaskType;
        this.b = str;
        this.c = obj;
        this.d = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventTaskParams copy$default(EventTaskParams eventTaskParams, EventTaskType eventTaskType, String str, Object obj, List list, int i, Object obj2) {
        if ((i & 1) != 0) {
            eventTaskType = eventTaskParams.a;
        }
        if ((i & 2) != 0) {
            str = eventTaskParams.b;
        }
        if ((i & 4) != 0) {
            obj = eventTaskParams.c;
        }
        if ((i & 8) != 0) {
            list = eventTaskParams.d;
        }
        return eventTaskParams.copy(eventTaskType, str, obj, list);
    }

    public final EventTaskType component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final Object component3() {
        return this.c;
    }

    public final List<String> component4() {
        return this.d;
    }

    public final EventTaskParams copy(EventTaskType eventTaskType, String str, Object obj, List<String> list) {
        p.g(eventTaskType, "eventTaskType");
        p.g(str, "target");
        p.g(list, "stateGroups");
        return new EventTaskParams(eventTaskType, str, obj, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventTaskParams)) {
            return false;
        }
        EventTaskParams eventTaskParams = (EventTaskParams) obj;
        return this.a == eventTaskParams.a && p.b(this.b, eventTaskParams.b) && p.b(this.c, eventTaskParams.c) && p.b(this.d, eventTaskParams.d);
    }

    public final EventTaskType getEventTaskType() {
        return this.a;
    }

    public final List<String> getStateGroups() {
        return this.d;
    }

    public final String getTarget() {
        return this.b;
    }

    public final Object getValue() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Object obj = this.c;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "EventTaskParams(eventTaskType=" + this.a + ", target=" + this.b + ", value=" + this.c + ", stateGroups=" + this.d + ')';
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public /* synthetic */ EventTaskParams(EventTaskType eventTaskType, String str, Object obj, List list, int i, i iVar) {
        this(eventTaskType, str, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? s.h() : list);
    }
}
