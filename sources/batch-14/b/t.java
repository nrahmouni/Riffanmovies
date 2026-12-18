package b;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.yk.e.activity.GameActivity;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: GameActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class t implements View.OnTouchListener {
    public final /* synthetic */ GameActivity a;

    public t(GameActivity gameActivity) {
        this.a = gameActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    return false;
                }
                float x = motionEvent.getX() - GameActivity.IL1Iii(this.a);
                float y = motionEvent.getY() - GameActivity.ILil(this.a);
                float x2 = this.a.I丨iL.getX();
                float y2 = this.a.I丨iL.getY();
                int width = this.a.I丨iL.getWidth();
                int height = this.a.I丨iL.getHeight();
                float f = x2 + x;
                float f2 = height + f;
                GameActivity gameActivity = this.a;
                int i = gameActivity.Ll丨1;
                if (f2 > i) {
                    gameActivity.I丨iL.setX(i - height);
                } else if (f <= 0.0f) {
                    gameActivity.I丨iL.setX(0.0f);
                } else {
                    gameActivity.I丨iL.setX(f);
                }
                float f3 = y2 + y;
                float f4 = width + f3;
                GameActivity gameActivity2 = this.a;
                int i2 = gameActivity2.lIi丨I;
                if (f4 > i2) {
                    gameActivity2.I丨iL.setY(i2 - width);
                } else if (f3 <= 0.0f) {
                    gameActivity2.I丨iL.setY(0.0f);
                } else {
                    gameActivity2.I丨iL.setY(f3);
                }
                return true;
            }
            float x3 = this.a.I丨iL.getX();
            float x4 = this.a.I丨iL.getX();
            GameActivity gameActivity3 = this.a;
            float x5 = gameActivity3.Ll丨1 - gameActivity3.I丨iL.getX();
            float y3 = this.a.I丨iL.getY();
            GameActivity gameActivity4 = this.a;
            float y4 = gameActivity4.lIi丨I - gameActivity4.I丨iL.getY();
            if (x4 > x5) {
                x4 = x5;
            }
            if (y3 > y4) {
                y3 = y4;
            }
            if (x4 < y3) {
                if (x4 == x5) {
                    GameActivity gameActivity5 = this.a;
                    ImageView imageView = gameActivity5.I丨iL;
                    imageView.setX(gameActivity5.Ll丨1 - imageView.getWidth());
                } else {
                    this.a.I丨iL.setX(0.0f);
                }
            } else if (y3 == y4) {
                GameActivity gameActivity6 = this.a;
                ImageView imageView2 = gameActivity6.I丨iL;
                imageView2.setY(gameActivity6.lIi丨I - imageView2.getHeight());
            } else {
                this.a.I丨iL.setY(0.0f);
            }
            int iDip2px = StringUtil.dip2px(this.a, 1.0f);
            GameActivity gameActivity7 = this.a;
            float f5 = gameActivity7.ILL;
            float f6 = iDip2px;
            if (f5 <= x3 - f6 || f5 >= x3 + f6) {
                return true;
            }
            GameActivity.IL1Iii(gameActivity7, false);
            return false;
        }
        GameActivity.IL1Iii(this.a, motionEvent.getX());
        GameActivity.ILil(this.a, motionEvent.getY());
        GameActivity gameActivity8 = this.a;
        gameActivity8.ILL = gameActivity8.I丨iL.getX();
        return true;
    }
}
