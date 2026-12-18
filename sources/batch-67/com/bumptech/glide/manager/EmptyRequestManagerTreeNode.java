package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class EmptyRequestManagerTreeNode implements RequestManagerTreeNode {
    @NonNull
    public Set<RequestManager> getDescendants() {
        return Collections.emptySet();
    }
}
