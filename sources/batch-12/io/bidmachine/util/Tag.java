package io.bidmachine.util;

import ih.h;
import kotlin.b;
import vh.a;
import wh.p;

/* JADX INFO: compiled from: Tag.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Tag {
    private final String name;
    private final h tag$delegate;

    public Tag(String str) {
        p.g(str, "name");
        this.name = str;
        this.tag$delegate = b.b(new a<String>() { // from class: io.bidmachine.util.Tag$tag$2
            {
                super(0);
            }

            public final String invoke() {
                return this.this$0.name + " @" + UtilsKt.createHexHashCode(this.this$0);
            }
        });
    }

    private final String getTag() {
        return (String) this.tag$delegate.getValue();
    }

    public String toString() {
        return getTag();
    }
}
