package com.bumptech.glide.annotation.compiler;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
@interface Index {
    String[] extensions() default {};

    String[] modules() default {};
}
