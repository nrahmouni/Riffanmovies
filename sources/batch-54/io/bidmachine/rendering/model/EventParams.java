package io.bidmachine.rendering.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class EventParams {
    private final EventType a;
    private final List b;
    private final String c;

    public EventParams(EventType eventType, String str, List<EventTaskParams> list) {
        p.g(eventType, "eventType");
        p.g(str, "source");
        p.g(list, "eventTaskParamsList");
        this.a = eventType;
        this.b = list;
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.c = lowerCase;
    }

    public final List<EventTaskParams> getEventTaskParamsList() {
        return this.b;
    }

    public final EventType getEventType() {
        return this.a;
    }

    public final String getSource() {
        return this.c;
    }

    public /* synthetic */ EventParams(EventType eventType, String str, List list, int i, i iVar) {
        this(eventType, str, (i & 4) != 0 ? new ArrayList() : list);
    }
}
