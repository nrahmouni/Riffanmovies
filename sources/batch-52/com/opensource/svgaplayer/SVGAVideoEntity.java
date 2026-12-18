package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import bb.f;
import cb.c;
import ci.g;
import ci.i;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.proto.MovieParams;
import com.opensource.svgaplayer.proto.SpriteEntity;
import fi.y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh.b0;
import jh.n;
import jh.s;
import jh.t;
import kotlin.jvm.internal.Ref;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;
import za.b;
import za.d;

/* JADX INFO: compiled from: SVGAVideoEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class SVGAVideoEntity {
    public boolean a;
    public MovieEntity b;
    public c c;
    public int d;
    public int e;
    public List<f> f;
    public List<bb.a> g;
    public SoundPool h;
    public HashMap<String, Bitmap> i;
    public File j;
    public int k;
    public int l;

    /* JADX INFO: compiled from: SVGAVideoEntity.kt */
    public static final class a implements SoundPool.OnLoadCompleteListener {
        public final /* synthetic */ Ref.IntRef a;
        public final /* synthetic */ MovieEntity b;
        public final /* synthetic */ vh.a c;

        public a(Ref.IntRef intRef, MovieEntity movieEntity, vh.a aVar) {
            this.a = intRef;
            this.b = movieEntity;
            this.c = aVar;
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
            Ref.IntRef intRef = this.a;
            int i3 = intRef.element + 1;
            intRef.element = i3;
            List<AudioEntity> list = this.b.audios;
            p.c(list, "entity.audios");
            if (i3 >= list.size()) {
                this.c.invoke();
            }
        }
    }

    public SVGAVideoEntity(JSONObject jSONObject, File file, int i, int i2) {
        p.h(jSONObject, "json");
        p.h(file, "cacheDir");
        this.a = true;
        this.c = new c(0.0d, 0.0d, 0.0d, 0.0d);
        this.d = 15;
        this.f = s.h();
        this.g = s.h();
        this.i = new HashMap<>();
        this.l = i;
        this.k = i2;
        this.j = file;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("movie");
        if (jSONObjectOptJSONObject != null) {
            y(jSONObjectOptJSONObject);
            try {
                s(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            v(jSONObject);
        }
    }

    public final void A(MovieEntity movieEntity, vh.a<ih.s> aVar) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        SoundPool soundPoolI = i(movieEntity);
        this.h = soundPoolI;
        if (soundPoolI != null) {
            soundPoolI.setOnLoadCompleteListener(new a(intRef, movieEntity, aVar));
        }
    }

    public final void a() {
        SoundPool soundPool = this.h;
        if (soundPool != null) {
            soundPool.release();
        }
        this.h = null;
        this.g = s.h();
        this.f = s.h();
        this.i.clear();
    }

    public final Bitmap b(String str) {
        return d.a.a(str, this.l, this.k);
    }

    public final Bitmap c(byte[] bArr, String str) {
        Bitmap bitmapA = b.a.a(bArr, this.l, this.k);
        return bitmapA != null ? bitmapA : b(str);
    }

    public final bb.a d(AudioEntity audioEntity, HashMap<String, File> map) {
        Throwable th;
        bb.a aVar = new bb.a(audioEntity);
        Integer num = audioEntity.startTime;
        double dIntValue = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.totalTime;
        double dIntValue2 = num2 != null ? num2.intValue() : 0;
        if (((int) dIntValue2) == 0) {
            return aVar;
        }
        File file = map.get(audioEntity.audioKey);
        if (file != null) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                double dAvailable = fileInputStream.available();
                long j = (long) ((dIntValue / dIntValue2) * dAvailable);
                try {
                    SoundPool soundPool = this.h;
                    aVar.f(soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) dAvailable, 1)) : null);
                    ih.s sVar = ih.s.a;
                    th.b.a(fileInputStream, null);
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        th.b.a(fileInputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        return aVar;
    }

    public final HashMap<String, byte[]> g(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> setEntrySet;
        HashMap<String, byte[]> map = new HashMap<>();
        Map<String, ByteString> map2 = movieEntity.images;
        if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                p.c(byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List listS = n.S(byteArray, new g(0, 3));
                    if (((Number) listS.get(0)).byteValue() == 73 && ((Number) listS.get(1)).byteValue() == 68 && ((Number) listS.get(2)).byteValue() == 51) {
                        p.c(str, "imageKey");
                        map.put(str, byteArray);
                    }
                }
            }
        }
        return map;
    }

    public final String h(String str, String str2) {
        String str3 = this.j.getAbsolutePath() + "/" + str;
        String str4 = str3 + ".png";
        String str5 = this.j.getAbsolutePath() + "/" + str2 + ".png";
        if (new File(str3).exists()) {
            return str3;
        }
        if (new File(str4).exists()) {
            return str4;
        }
        return new File(str5).exists() ? str5 : "";
    }

    public final SoundPool i(MovieEntity movieEntity) {
        SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
        List<AudioEntity> list = movieEntity.audios;
        p.c(list, "entity.audios");
        return audioAttributes.setMaxStreams(i.d(12, list.size())).build();
    }

    public final boolean j() {
        return this.a;
    }

    public final List<bb.a> k() {
        return this.g;
    }

    public final int l() {
        return this.d;
    }

    public final int m() {
        return this.e;
    }

    public final HashMap<String, Bitmap> n() {
        return this.i;
    }

    public final SoundPool o() {
        return this.h;
    }

    public final List<f> p() {
        return this.f;
    }

    public final c q() {
        return this.c;
    }

    public final void r(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> setEntrySet;
        Map<String, ByteString> map = movieEntity.images;
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
            p.c(byteArray, "byteArray");
            if (byteArray.length >= 4) {
                List listS = n.S(byteArray, new g(0, 3));
                if (((Number) listS.get(0)).byteValue() != 73 || ((Number) listS.get(1)).byteValue() != 68 || ((Number) listS.get(2)).byteValue() != 51) {
                    String strUtf8 = ((ByteString) entry.getValue()).utf8();
                    p.c(strUtf8, "entry.value.utf8()");
                    Object key = entry.getKey();
                    p.c(key, "entry.key");
                    Bitmap bitmapC = c(byteArray, h(strUtf8, (String) key));
                    if (bitmapC != null) {
                        HashMap<String, Bitmap> map2 = this.i;
                        Object key2 = entry.getKey();
                        p.c(key2, "entry.key");
                        map2.put((String) key2, bitmapC);
                    }
                }
            }
        }
    }

    public final void s(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("images");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            p.c(itKeys, "imgJson.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObjectOptJSONObject.get(next).toString();
                p.c(next, "imgKey");
                String strH = h(string, next);
                if (strH.length() == 0) {
                    return;
                }
                String strK = y.K(next, ".matte", "", false, 4, null);
                Bitmap bitmapB = b(strH);
                if (bitmapB != null) {
                    this.i.put(strK, bitmapB);
                }
            }
        }
    }

    public final void t(final vh.a<ih.s> aVar) throws IOException {
        p.h(aVar, "callback");
        MovieEntity movieEntity = this.b;
        if (movieEntity == null) {
            aVar.invoke();
            return;
        }
        if (movieEntity == null) {
            p.s();
        }
        x(movieEntity, new vh.a<ih.s>() { // from class: com.opensource.svgaplayer.SVGAVideoEntity$prepare$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m9invoke();
                return ih.s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m9invoke() {
                aVar.invoke();
            }
        });
    }

    public final void u(MovieEntity movieEntity) {
        List<f> listH;
        List<SpriteEntity> list = movieEntity.sprites;
        if (list != null) {
            listH = new ArrayList<>(t.r(list, 10));
            for (SpriteEntity spriteEntity : list) {
                p.c(spriteEntity, "it");
                listH.add(new f(spriteEntity));
            }
        } else {
            listH = s.h();
        }
        this.f = listH;
    }

    public final void v(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sprites");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new f(jSONObjectOptJSONObject));
                }
            }
        }
        this.f = b0.B0(arrayList);
    }

    public final void w(boolean z) {
        this.a = z;
    }

    public final void x(MovieEntity movieEntity, vh.a<ih.s> aVar) throws IOException {
        List<AudioEntity> list = movieEntity.audios;
        if (list == null || list.isEmpty()) {
            aVar.invoke();
            return;
        }
        A(movieEntity, aVar);
        HashMap<String, File> mapF = f(movieEntity);
        List<AudioEntity> list2 = movieEntity.audios;
        ArrayList arrayList = new ArrayList(t.r(list2, 10));
        for (AudioEntity audioEntity : list2) {
            p.c(audioEntity, MimeTypes.BASE_TYPE_AUDIO);
            arrayList.add(d(audioEntity, mapF));
        }
        this.g = arrayList;
    }

    public final void y(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("viewBox");
        if (jSONObjectOptJSONObject != null) {
            this.c = new c(0.0d, 0.0d, jSONObjectOptJSONObject.optDouble("width", 0.0d), jSONObjectOptJSONObject.optDouble("height", 0.0d));
        }
        this.d = jSONObject.optInt("fps", 20);
        this.e = jSONObject.optInt("frames", 0);
    }

    public final void z(MovieParams movieParams) {
        Float f = movieParams.viewBoxWidth;
        double dFloatValue = f != null ? f.floatValue() : 0.0f;
        Float f2 = movieParams.viewBoxHeight;
        this.c = new c(0.0d, 0.0d, dFloatValue, f2 != null ? f2.floatValue() : 0.0f);
        Integer num = movieParams.fps;
        this.d = num != null ? num.intValue() : 20;
        Integer num2 = movieParams.frames;
        this.e = num2 != null ? num2.intValue() : 0;
    }

    public final File e(File file, byte[] bArr) throws IOException {
        file.createNewFile();
        new FileOutputStream(file).write(bArr);
        return file;
    }

    public final HashMap<String, File> f(MovieEntity movieEntity) throws IOException {
        File fileE;
        HashMap<String, byte[]> mapG = g(movieEntity);
        HashMap<String, File> map = new HashMap<>();
        if (mapG.size() > 0) {
            for (Map.Entry<String, byte[]> entry : mapG.entrySet()) {
                File fileA = SVGACache.c.a(entry.getKey());
                String key = entry.getKey();
                if (fileA.exists()) {
                    fileE = fileA;
                } else {
                    fileE = null;
                }
                if (fileE == null) {
                    fileE = e(fileA, entry.getValue());
                }
                map.put(key, fileE);
            }
        }
        return map;
    }

    public SVGAVideoEntity(MovieEntity movieEntity, File file, int i, int i2) {
        p.h(movieEntity, "entity");
        p.h(file, "cacheDir");
        this.a = true;
        this.c = new c(0.0d, 0.0d, 0.0d, 0.0d);
        this.d = 15;
        this.f = s.h();
        this.g = s.h();
        this.i = new HashMap<>();
        this.l = i;
        this.k = i2;
        this.j = file;
        this.b = movieEntity;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            z(movieParams);
        }
        try {
            r(movieEntity);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        u(movieEntity);
    }
}
