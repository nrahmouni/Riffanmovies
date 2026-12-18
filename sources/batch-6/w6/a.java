package w6;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import com.green.hand.library.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EmojiManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    public static Context a;
    public static List<Integer> b = new ArrayList();
    public static List<Integer> c = new ArrayList();

    public static int b(int i) throws Resources.NotFoundException {
        for (int i2 = 0; i2 < b.size(); i2++) {
            if (b.get(i2).intValue() == i) {
                return c.get(i2).intValue();
            }
        }
        throw new Resources.NotFoundException("Unsupported emoji code <" + i + ">, which is not in Emoji list.");
    }

    /* JADX INFO: renamed from: w6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiManager.java */
    public static class C0009a extends ImageSpan {
        public C0009a(Drawable drawable) {
            super(drawable);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            Drawable drawable = getDrawable();
            int i6 = (((i5 - i3) - getDrawable().getBounds().bottom) / 2) + i3;
            canvas.save();
            canvas.translate(f, i6);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    public static int a(int i) {
        return b.get(i).intValue();
    }

    public static List<Integer> c(int i, int i2) {
        return new ArrayList(c.subList(i, i2));
    }

    public static int d() {
        return b.size();
    }

    public static CharSequence f(String str, float f) {
        boolean z;
        int codePoint;
        if (str == null) {
            return "";
        }
        char[] charArray = str.toCharArray();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        for (int i = 0; i < charArray.length; i++) {
            if (!Character.isHighSurrogate(charArray[i])) {
                if (!Character.isLowSurrogate(charArray[i])) {
                    z = false;
                    codePoint = charArray[i];
                } else if (i > 0) {
                    int i2 = i - 1;
                    if (Character.isSurrogatePair(charArray[i2], charArray[i])) {
                        z = true;
                        codePoint = Character.toCodePoint(charArray[i2], charArray[i]);
                    }
                }
                if (b.contains(Integer.valueOf(codePoint))) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(a.getResources(), BitmapFactory.decodeResource(a.getResources(), b(codePoint)));
                    int i3 = (int) f;
                    bitmapDrawable.setBounds(0, 0, i3, i3);
                    spannableStringBuilder.setSpan(new C0009a(bitmapDrawable), z ? i - 1 : i, i + 1, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void e(Context context) {
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        Resources resources = applicationContext.getResources();
        int[] intArray = resources.getIntArray(R.array.emoji_code_list);
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.emoji_res_list);
        if (intArray.length == typedArrayObtainTypedArray.length()) {
            for (int i = 0; i < intArray.length; i++) {
                b.add(Integer.valueOf(intArray[i]));
                c.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i, -1)));
            }
            typedArrayObtainTypedArray.recycle();
            return;
        }
        typedArrayObtainTypedArray.recycle();
        throw new IndexOutOfBoundsException("Code and resource are not match in Emoji xml.");
    }
}
