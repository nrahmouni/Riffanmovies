package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hw {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f182 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f183 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f187 = 169;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f188 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f189 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Map<hz.a, hu> f190;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f186 = {248, 267, 275, 270, 268, 285, 239, 274, 279, 269, 283, 238, 280, 201, 272, 271, 286, 278, 281, 266, 273, 284, 277, 289, 236, 246, 213, 287, 227};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f185 = (char) 6;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char[] f184 = {' ', 't', 'y', 'p', 'e', 'f', 'r', 'o', 'm', 'c', 'l', 'a', 's', ':', 'h', 'i', ',', 'n', 'u', 'd', 'E', 'g', 'O', 'b', 'j', 'F', '!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private <T> ht<T> m141(Object obj, hu huVar) {
        int i = f183 + 47;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            ht<T> htVarM147 = m147(m154(obj, huVar.m137().get(0), (ht) null), huVar, 1);
            int i3 = f183 + 123;
            f182 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i3 % 2 != 0) {
                throw null;
            }
            return htVarM147;
        } catch (Exception e) {
            n.ﻛ(m150(null, null, TextUtils.lastIndexOf("", '0', 0) + ByteString.CONCATENATE_BY_COPY_SIZE, "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m150(null, null, Color.blue(0) + 127, "\u0095\u0086\u0094\u0093\u008e\u0092\u008d\u008b\u0090\u008e\u008a\u0097\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u008e\u008f\u0089\u0088\u0086\u0086\u0084\u008f\u008e\u008b\u008d\u008b\u008b\u008c").intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<Object> m151(Class cls, Object obj, hp hpVar) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<Field> it = hr.m116().m118().m90(cls, hpVar).iterator();
            int i = f183 + 125;
            f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            while (true) {
                if ((it.hasNext() ? 'P' : (char) 24) != 'P') {
                    break;
                }
                arrayList.add(it.next().get(obj));
            }
        } catch (Throwable unused) {
            String strIntern = m150(null, null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m150(null, null, 126 - MotionEvent.axisFromString(""), "\u008e\u008f\u0089\u0088\u0086\u0086\u0084\u008f\u008e\u008b\u008d\u008b\u008b\u008c").intern());
            sb.append(hpVar.m98());
            sb.append(m159((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 44), "\u0001\u0002\u0003\u0004\u0005\u0001\u0000\u000b\b\tL", KeyEvent.normalizeMetaState(0) + 11).intern());
            sb.append(cls);
            sb.append(m159((byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 72), "\u0003\u0006\u000b\u0006¼¼", Drawable.resolveOpacity(0, 0) + 6).intern());
            n.ｋ(strIntern, sb.toString());
        }
        int i3 = f182 + 121;
        f183 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i3 % 2 == 0)) {
            return arrayList;
        }
        int i4 = 67 / 0;
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static <T> T m158(Class cls, Object obj, hp hpVar, T t) {
        int i = f182 + 67;
        f183 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 == 0 ? (char) 16 : '(') == 16) {
                hr.m116().m118().m88(cls, hpVar);
                throw null;
            }
            Field fieldM88 = hr.m116().m118().m88(cls, hpVar);
            if (fieldM88 == null) {
                return t;
            }
            T t2 = (T) fieldM88.get(obj);
            int i2 = f183 + 117;
            f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i2 % 2 == 0) {
                return t2;
            }
            throw null;
        } catch (Throwable unused) {
            String strIntern = m150(null, null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m150(null, null, 127 - View.MeasureSpec.getSize(0), "\u008e\u008f\u0089\u0088\u0086\u0086\u0084\u008f\u008e\u008b\u008d\u008b\u008b\u008c").intern());
            sb.append(hpVar.m98());
            sb.append(m159((byte) (MotionEvent.axisFromString("") + 45), "\u0001\u0002\u0003\u0004\u0005\u0001\u0000\u000b\b\tL", TextUtils.indexOf((CharSequence) "", '0', 0) + 12).intern());
            sb.append(cls);
            sb.append(m159((byte) (((byte) KeyEvent.getModifierMetaStateMask()) + 74), "\u0003\u0006\u000b\u0006¼¼", TextUtils.indexOf((CharSequence) "", '0') + 7).intern());
            n.ｋ(strIntern, sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final <T> ht<T> m162(Object obj, hy hyVar, hq hqVar, List<String> list, int i) {
        ht<T> htVarM164 = m164(obj, new hz.d().ﾒ(true).ｋ(hyVar, hqVar, list, i));
        int i2 = f183 + 91;
        f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return htVarM164;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final <T> ht<T> m164(Object obj, hz hzVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        hz.a aVar = hzVar.ｋ(obj.getClass());
        hu huVar = this.f190.get(aVar);
        if (huVar != null) {
            int i = f182 + 17;
            f183 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            ht<T> htVarM141 = m141(obj, huVar);
            if ((htVarM141 != null ? '=' : (char) 17) == '=' && m145(hzVar.ﻐ(), htVarM141)) {
                StringBuilder sb = new StringBuilder();
                sb.append(m150(null, null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, "\u008e\u0089\u0088\u008e\u0095\u0086\u0094\u0093\u008e\u0092\u008d\u008b\u0090\u008e\u008a\u0089\u0091\u008d\u0090").intern());
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(m159((byte) (80 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), "\u0006\u000e", Color.argb(0, 0, 0, 0) + 2).intern());
                m156(htVarM141, obj, sb.toString());
                return htVarM141;
            }
            String strIntern = m150(null, null, 127 - TextUtils.getTrimmedLength(""), "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(obj);
            sb2.append(m159((byte) (TextUtils.getCapsMode("", 0, 0) + 4), "\f\u0001\u0005\t\u0002\r\u0002\u0006\u0010\rw", 11 - View.MeasureSpec.getSize(0)).intern());
            n.ｋ(strIntern, sb2.toString());
            this.f190.remove(aVar);
            int i3 = f183 + 123;
            f182 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        }
        ia<T> iaVar = new ia<>(hzVar);
        ht<T> htVarM142 = m142(obj, iaVar, 0, null);
        if (htVarM142 == null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m159((byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 15), "\r\u000b\u0002\u0001\u0001\u000b\u0017\f\u0012\u0001\u0010\f/", 12 - Process.getGidForName("")).intern());
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb3.append(m159((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 9), "\u0006\u000e\f\u0004", 4 - View.MeasureSpec.getSize(0)).intern());
            sb3.append(iaVar.m185().size());
            sb3.append(m150(null, null, 127 - View.MeasureSpec.makeMeasureSpec(0, 0), "\u0086\u0084\u0096\u008e\u0089\u0088\u008e\u0096\u0086\u0085\u0084\u0083\u0082\u008d\u008e").intern());
            m156((ht) null, obj, sb3.toString());
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(m150(null, null, MotionEvent.axisFromString("") + ByteString.CONCATENATE_BY_COPY_SIZE, "\u008e\u0089\u0088\u008e\u008a\u0089\u0091\u008d\u0090").intern());
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb4.append(m159((byte) (9 - TextUtils.getOffsetBefore("", 0)), "\u0006\u000e\f\u0004", TextUtils.lastIndexOf("", '0', 0) + 5).intern());
        sb4.append(iaVar.m185().size());
        sb4.append(m150(null, null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, "\u0086\u0084\u0096\u008e\u0089\u0088\u008e\u0096\u0086\u0085\u0084\u0083\u0082\u008d\u008e").intern());
        m156(htVarM142, obj, sb4.toString());
        this.f190.put(aVar, iaVar.m187());
        return htVarM142;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static <T> ht<T> m154(Object obj, List<Field> list, ht htVar) throws IllegalAccessException {
        Object obj2;
        Iterator<Field> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return htVar;
            }
            int i = f182 + 17;
            f183 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            Field next = it.next();
            if (WeakReference.class.isAssignableFrom(next.getType())) {
                int i3 = f183 + 71;
                f182 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i4 = i3 % 2;
                obj2 = ((WeakReference) next.get(obj)).get();
            } else {
                obj2 = next.get(obj);
            }
            htVar = m143(next, obj, htVar);
            obj = obj2;
        }
    }

    public hw() {
        m150(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        this.f190 = new HashMap();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private <T> ht<T> m142(Object obj, ia<T> iaVar, int i, ht htVar) {
        Field[] fieldArrM160;
        if (i != iaVar.m182().ﻛ()) {
            int i2 = f183 + 77;
            f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i2 % 2 != 0) {
                throw null;
            }
            if ((obj != null ? 'A' : 'X') != 'X') {
                if ((!iaVar.m185().contains(obj) ? (char) 31 : (char) 17) != 17) {
                    if ((i > 0 ? 'C' : (char) 5) == 5 || !(obj instanceof Activity)) {
                        iaVar.m185().add(obj);
                        try {
                            if (iaVar.m182().ﾇ() != null) {
                                fieldArrM160 = iaVar.m182().ﾇ().m115(obj);
                                int i3 = f182 + 13;
                                f183 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                                int i4 = i3 % 2;
                            } else {
                                fieldArrM160 = m160(obj.getClass(), iaVar.m182().ﻐ(i));
                            }
                            hu huVarM187 = iaVar.m187();
                            int length = fieldArrM160.length;
                            int i5 = f183 + 119;
                            f182 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                            int i6 = i5 % 2;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= length) {
                                    break;
                                }
                                Field field = fieldArrM160[i7];
                                field.setAccessible(true);
                                huVarM187.m139(field);
                                ht<T> htVarM148 = m148(m143(field, obj, htVar), iaVar, i);
                                if ((htVarM148 != null ? '[' : '\r') != '\r') {
                                    int i8 = f182 + 21;
                                    f183 = i8 % ByteString.CONCATENATE_BY_COPY_SIZE;
                                    int i9 = i8 % 2;
                                    if (!iaVar.m188()) {
                                        return htVarM148;
                                    }
                                }
                                huVarM187.m140(field);
                                i7++;
                            }
                        } catch (Throwable th) {
                            n.ﻛ(m150(null, null, 127 - View.MeasureSpec.makeMeasureSpec(0, 0), "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m159((byte) (23 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), "\u0012\b\u0007\b\f\u0006\u0016\u0003\u008a\u008a\u0010\f\u0012\u0003\u0017\u0012\u001c\u0000\u0007\u0003\u001b\r\n\u0010z", Gravity.getAbsoluteGravity(0, 0) + 25).intern(), th);
                        }
                        return null;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List<ht> m167(Object obj, hz hzVar) {
        ia iaVar = new ia(hzVar);
        iaVar.m184();
        m142(obj, iaVar, 0, null);
        ArrayList arrayList = new ArrayList(iaVar.m181());
        int i = f182 + 17;
        f183 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? 'H' : 'A') == 'A') {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private <T> ht<T> m147(ht htVar, hu huVar, int i) {
        if ((i < huVar.m137().size() ? (char) 31 : 'F') == 'F') {
            return htVar;
        }
        List<Field> list = huVar.m137().get(i);
        Object objMo134 = htVar.mo134();
        List listM155 = m155(objMo134);
        if (listM155 == null) {
            String strIntern = m150(null, null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 127, "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m150(null, null, (KeyEvent.getMaxKeyCode() >> 16) + 127, "\u008e\u008a\u0084\u009c\u0088\u0084\u0085\u0084\u008b\u008e\u009b\u0093\u0094\u009a\u008e\u008b\u008d\u008e\u0089\u008d\u0088\u0086\u0085\u0084\u0097\u0097\u008d\u0099\u008e\u008a\u0084\u0086\u0085\u0084\u0093\u0098\u008c").intern());
            sb.append(objMo134.getClass());
            n.ｋ(strIntern, sb.toString());
            return null;
        }
        Iterator it = listM155.iterator();
        int i2 = f182 + 37;
        f183 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        while (true) {
            if (it.hasNext()) {
                int i4 = f183 + 55;
                f182 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i5 = i4 % 2;
                Object next = it.next();
                try {
                    ht htVarM154 = m154(next, list, m153(objMo134, next, htVar));
                    if (htVarM154 != null) {
                        return m147(htVarM154, huVar, 1 + i);
                    }
                    continue;
                } catch (Exception unused) {
                }
            } else {
                int i6 = f183 + 123;
                f182 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if ((i6 % 2 != 0 ? 'C' : 'a') != 'C') {
                    return null;
                }
                int i7 = 78 / 0;
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static <T> ht<T> m153(Object obj, Object obj2, ht htVar) {
        int i = f183 + 53;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        if (obj instanceof Collection) {
            hx hxVar = new hx((Collection) obj, obj2, htVar);
            int i3 = f182 + 105;
            f183 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return hxVar;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        hx hxVar2 = new hx((Map) obj, obj2, htVar);
        int i5 = f182 + 23;
        f183 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i6 = i5 % 2;
        return hxVar2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Field[] m160(Class cls, int i) {
        Field[] declaredFields = cls.getDeclaredFields();
        int i2 = f183 + 77;
        f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        int i4 = 0;
        while (true) {
            if (!(cls == null)) {
                int i5 = f182 + 55;
                int i6 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                f183 = i6;
                int i7 = i5 % 2;
                if ((i4 != i ? '4' : 'W') == 'W') {
                    break;
                }
                int i8 = i6 + 27;
                f182 = i8 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i8 % 2 != 0) {
                    cls = cls.getSuperclass();
                    int i9 = 61 / 0;
                    if (cls != null) {
                        declaredFields = jz.ﾒ(declaredFields, cls.getDeclaredFields());
                    }
                } else {
                    cls = cls.getSuperclass();
                    if (cls != null) {
                        declaredFields = jz.ﾒ(declaredFields, cls.getDeclaredFields());
                    }
                }
                i4++;
            } else {
                break;
            }
        }
        return declaredFields;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<String> m165(Object obj, List<String> list, int i) {
        ia iaVar = new ia(new hz.d().ﻛ(true).ｋ(true).ﻐ(-1).ﾒ(new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.hw.5
            @Override // com.ironsource.adqualitysdk.sdk.i.hy
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final boolean mo168(ht htVar) {
                return htVar.mo134() instanceof String;
            }
        }, list, i));
        iaVar.m184();
        m142(obj, iaVar, 0, null);
        ArrayList arrayList = new ArrayList(iaVar.m180());
        int i2 = f183 + 93;
        f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i2 % 2 != 0 ? 'V' : '[') != 'V') {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m163(Class cls, String str) {
        int i = f183 + 5;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 != 0 ? (char) 11 : 'b') == 11) {
            m149((Object) null, cls, str);
            throw null;
        }
        String strM149 = m149((Object) null, cls, str);
        int i2 = f182 + 107;
        f183 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i2 % 2 != 0) {
            return strM149;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m166(Object obj, String str) {
        int i = f182 + 33;
        f183 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? 'F' : '$') != 'F') {
            return m149(obj, obj.getClass(), str);
        }
        String strM149 = m149(obj, obj.getClass(), str);
        int i2 = 40 / 0;
        return strM149;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m159(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f184;
            char c = f185;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ht m148(ht htVar, ia iaVar, int i) {
        Object objMo134 = htVar.mo134();
        ht htVarM148 = null;
        if (!iaVar.m185().contains(objMo134)) {
            int i2 = f183 + 71;
            f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (!(i2 % 2 != 0)) {
                if (!iaVar.m180().contains(objMo134)) {
                    if ((iaVar.m182().ﾇ(i) ? '0' : (char) 18) != 18 && m145(iaVar.m182().ﻐ(), htVar)) {
                        int i3 = f183 + 15;
                        f182 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        if (i3 % 2 == 0) {
                            if ((iaVar.m188() ? '4' : (char) 17) == '4') {
                                int i4 = f183 + 33;
                                f182 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                                if (i4 % 2 == 0) {
                                    iaVar.m183(htVar);
                                    iaVar.m186(objMo134);
                                } else {
                                    iaVar.m183(htVar);
                                    iaVar.m186(objMo134);
                                    try {
                                        throw null;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            return htVar;
                        }
                        iaVar.m188();
                        try {
                            throw null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (objMo134 instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) objMo134;
                        if (weakReference.get() != null) {
                            int i5 = f183 + 71;
                            f182 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                            int i6 = i5 % 2;
                            if (iaVar.m182().ﾒ(i) && m146(weakReference.get(), (List<String>) iaVar.m182().ﾒ())) {
                                return m142(weakReference.get(), iaVar, i + 1, htVar);
                            }
                        }
                    }
                    if (m146(objMo134, (List<String>) iaVar.m182().ﾒ())) {
                        return m142(objMo134, iaVar, i + 1, htVar);
                    }
                    if (iaVar.m182().ｋ()) {
                        int i7 = f182 + 59;
                        f183 = i7 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i8 = i7 % 2;
                        if (objMo134 != null) {
                            iaVar.m185().add(objMo134);
                        }
                    }
                    List listM152 = m152(objMo134, iaVar.m182(), i);
                    hu huVarM187 = iaVar.m187();
                    if (listM152 == null) {
                        return null;
                    }
                    Iterator it = listM152.iterator();
                    while (it.hasNext()) {
                        ht htVarM153 = m153(objMo134, it.next(), htVar);
                        huVarM187.m138();
                        htVarM148 = m148(htVarM153, iaVar, i);
                        if (htVarM148 != null) {
                            int i9 = f182 + 125;
                            f183 = i9 % ByteString.CONCATENATE_BY_COPY_SIZE;
                            if (!(i9 % 2 == 0)) {
                                if (!iaVar.m188()) {
                                    return htVarM148;
                                }
                            } else {
                                int i10 = 81 / 0;
                                if ((!iaVar.m188() ? '5' : '$') != '$') {
                                    return htVarM148;
                                }
                            }
                        }
                        huVarM187.m136();
                    }
                    return htVarM148;
                }
            } else {
                iaVar.m180().contains(objMo134);
                try {
                    throw null;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List m155(Object obj) {
        int i = f183 + 33;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        List listM144 = m144(obj, true, true);
        int i3 = f183 + 73;
        f182 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return listM144;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Field[] m157(Class cls) {
        ArrayList arrayList = new ArrayList();
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (i < length) {
            int i2 = f182 + 93;
            f183 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            Field field = declaredFields[i];
            if ((field.getType().equals(String.class) ? (char) 20 : '_') == 20) {
                int i4 = f183 + 91;
                f182 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                boolean z = i4 % 2 == 0;
                arrayList.add(field);
                if (z) {
                    int i5 = f182 + 1;
                    f183 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i6 = i5 % 2;
                } else {
                    throw null;
                }
            }
            i++;
            int i7 = f183 + 23;
            f182 = i7 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i8 = i7 % 2;
        }
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m145(hy hyVar, ht htVar) {
        boolean zMo168;
        int i = f183 + 9;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 != 0 ? '.' : (char) 22) != 22) {
                zMo168 = hyVar.mo168(htVar);
                int i2 = 4 / 0;
            } else {
                zMo168 = hyVar.mo168(htVar);
            }
            int i3 = f182 + 59;
            f183 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return zMo168;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m146(Object obj, List<String> list) {
        int i = f183 + 3;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f182 = i2;
        int i3 = i % 2;
        if ((obj != null ? '[' : (char) 26) == 26) {
            return false;
        }
        int i4 = i2 + 59;
        f183 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        boolean z = i4 % 2 == 0;
        Class<?> cls = obj.getClass();
        if (!z) {
            return jz.ﻐ(cls, list);
        }
        jz.ﻐ(cls, list);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List m144(Object obj, boolean z, boolean z2) {
        int i = f183;
        int i2 = i + 107;
        f182 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        if (!(!(obj instanceof Collection))) {
            int i4 = i + 17;
            f182 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
            if (z) {
                ArrayList arrayList = new ArrayList((Collection) obj);
                int i6 = f183 + 111;
                f182 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i7 = i6 % 2;
                return arrayList;
            }
        }
        if (!(obj instanceof Map) || !z2) {
            return null;
        }
        Map map = (Map) obj;
        ArrayList arrayList2 = new ArrayList(map.values());
        arrayList2.addAll(map.keySet());
        return arrayList2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m156(ht htVar, Object obj, String str) {
        int i = f183 + 53;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 != 0 ? '4' : '5') == '4') {
            throw null;
        }
        if (htVar == null) {
            String strIntern = m150(null, null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            sb.append(m150(null, null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u008e\u009d").intern());
            sb.append(str);
            n.ﱡ(strIntern, sb.toString());
            return;
        }
        String strIntern2 = m150(null, null, (Process.myPid() >> 22) + 127, "\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj);
        sb2.append(m150(null, null, (Process.myTid() >> 22) + 127, "\u008e\u009d").intern());
        sb2.append(str);
        sb2.append(m150(null, null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u008e\u0084\u0091\u0097\u0094\u009c\u008e\u009b").intern());
        sb2.append(htVar.mo134());
        n.ﱡ(strIntern2, sb2.toString());
        int i2 = f182 + 13;
        f183 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i2 % 2 != 0) {
            return;
        }
        int i3 = 13 / 0;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static <T> ht<T> m143(Field field, Object obj, ht htVar) {
        hx hxVar = new hx(field, obj, htVar);
        int i = f183 + 1;
        f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 == 0) {
            return hxVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m161(Object obj, JSONArray jSONArray) {
        if (jSONArray != null) {
            int i = f183 + 23;
            f182 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                int i4 = f183 + 119;
                f182 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i4 % 2 == 0) {
                    String strM166 = m166(obj, jSONArray.optString(i3));
                    if (strM166 != null) {
                        int i5 = f182 + 47;
                        f183 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        if (!(i5 % 2 == 0)) {
                            return strM166;
                        }
                        throw null;
                    }
                } else {
                    m166(obj, jSONArray.optString(i3));
                    throw null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static List m152(Object obj, hz hzVar, int i) {
        int i2 = f182 + 9;
        f183 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i2 % 2 == 0 ? ':' : (char) 30) == 30) {
            return m144(obj, hzVar.ﻛ(i), hzVar.ｋ(i));
        }
        m144(obj, hzVar.ﻛ(i), hzVar.ｋ(i));
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m149(Object obj, Class cls, String str) {
        while (true) {
            if ((cls != null ? ';' : 'b') == 'b') {
                return null;
            }
            int i = f182 + 99;
            f183 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            if (cls.equals(Object.class)) {
                return null;
            }
            Field[] fieldArrM157 = m157(cls);
            int length = fieldArrM157.length;
            int i3 = 0;
            while (true) {
                if ((i3 < length ? '[' : (char) 3) != '[') {
                    break;
                }
                Field field = fieldArrM157[i3];
                field.setAccessible(true);
                try {
                    String str2 = (String) field.get(obj);
                    if (str2 != null) {
                        int i4 = f183 + 21;
                        f182 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i5 = i4 % 2;
                        if ((Pattern.compile(str).matcher(str2).matches() ? '1' : 'E') != 'E') {
                            int i6 = f183 + 85;
                            f182 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                            if (i6 % 2 == 0) {
                                return str2;
                            }
                            int i7 = 53 / 0;
                            return str2;
                        }
                    }
                    int i8 = f182 + 97;
                    f183 = i8 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i9 = i8 % 2;
                } catch (Exception unused) {
                }
                i3++;
            }
            cls = cls.getSuperclass();
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m150(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f186;
            int i2 = f187;
            if (f189) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f188) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }
}
