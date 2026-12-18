package e8;

import android.content.Context;
import android.text.TextUtils;
import c8.v;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.io.File;
import java.io.FileFilter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import l8.j;
import l8.l;
import l8.o;
import l8.s;

/* JADX INFO: compiled from: SandboxFileLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:21:0x0054 */
    /* JADX WARN: Code duplicated, block: B:69:0x0153 */
    /* JADX WARN: Code duplicated, block: B:83:0x01ab */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2 */
    public static ArrayList<LocalMedia> a(Context context, String str) {
        MessageDigest messageDigest;
        long jLastModified;
        int i;
        int i2;
        int iC;
        int iB;
        long j;
        int iC2;
        int iB2;
        long jA;
        File[] fileArr;
        int i3;
        ArrayList<LocalMedia> arrayList;
        LocalMedia localMediaA;
        v vVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<LocalMedia> arrayList2 = new ArrayList<>();
        File file = new File(str);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new a());
            if (fileArrListFiles == null) {
                return arrayList2;
            }
            PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
                messageDigest = null;
            }
            int length = fileArrListFiles.length;
            int i4 = 0;
            while (i4 < length) {
                File file2 = fileArrListFiles[i4];
                String strI = j.i(file2.getAbsolutePath());
                if (pictureSelectionConfigC.a != x7.e.c() ? pictureSelectionConfigC.a != x7.e.d() ? pictureSelectionConfigC.a != x7.e.b() || x7.d.d(strI) : x7.d.i(strI) : x7.d.h(strI)) {
                    List list = pictureSelectionConfigC.Q;
                    if ((list == null || list.size() <= 0 || pictureSelectionConfigC.Q.contains(strI)) && (pictureSelectionConfigC.E || !x7.d.f(strI))) {
                        String absolutePath = file2.getAbsolutePath();
                        long length2 = file2.length();
                        if (length2 <= 0) {
                            messageDigest = messageDigest;
                            arrayList = arrayList2;
                            fileArr = fileArrListFiles;
                            i = length;
                            i2 = i4;
                        } else {
                            if (messageDigest != null) {
                                messageDigest.update(absolutePath.getBytes());
                                jLastModified = new BigInteger(1, messageDigest.digest()).longValue();
                            } else {
                                jLastModified = file2.lastModified() / 1000;
                            }
                            i = length;
                            i2 = i4;
                            long jE = s.e(Integer.valueOf(file.getName().hashCode()));
                            ArrayList<LocalMedia> arrayList3 = arrayList2;
                            long jLastModified2 = file2.lastModified() / 1000;
                            if (x7.d.i(strI)) {
                                a8.b bVarL = j.l(context, absolutePath);
                                iC2 = bVarL.c();
                                iB2 = bVarL.b();
                                jA = bVarL.a();
                                iC = iC2;
                                iB = iB2;
                                j = jA;
                            } else if (x7.d.d(strI)) {
                                a8.b bVarD = j.d(context, absolutePath);
                                iC2 = bVarD.c();
                                iB2 = bVarD.b();
                                jA = bVarD.a();
                                iC = iC2;
                                iB = iB2;
                                j = jA;
                            } else {
                                a8.b bVarF = j.f(context, absolutePath);
                                iC = bVarF.c();
                                iB = bVarF.b();
                                j = 0;
                            }
                            if (x7.d.i(strI) || x7.d.d(strI)) {
                                fileArr = fileArrListFiles;
                                int i5 = pictureSelectionConfigC.r;
                                if ((i5 <= 0 || j >= i5) && (((i3 = pictureSelectionConfigC.q) <= 0 || j <= i3) && j != 0)) {
                                    localMediaA = LocalMedia.a();
                                    localMediaA.g0(jLastModified);
                                    localMediaA.n0(absolutePath);
                                    localMediaA.p0(absolutePath);
                                    localMediaA.d0(file2.getName());
                                    localMediaA.m0(file.getName());
                                    localMediaA.b0(j);
                                    localMediaA.P(pictureSelectionConfigC.a);
                                    localMediaA.i0(strI);
                                    localMediaA.u0(iC);
                                    localMediaA.f0(iB);
                                    localMediaA.r0(length2);
                                    localMediaA.N(jE);
                                    localMediaA.a0(jLastModified2);
                                    vVar = PictureSelectionConfig.g1;
                                    if (vVar == null && vVar.a(localMediaA)) {
                                        arrayList = arrayList3;
                                    } else {
                                        if (!l.e()) {
                                            absolutePath = null;
                                        }
                                        localMediaA.q0(absolutePath);
                                        arrayList = arrayList3;
                                        arrayList.add(localMediaA);
                                    }
                                } else {
                                    arrayList = arrayList3;
                                }
                            } else {
                                fileArr = fileArrListFiles;
                                localMediaA = LocalMedia.a();
                                localMediaA.g0(jLastModified);
                                localMediaA.n0(absolutePath);
                                localMediaA.p0(absolutePath);
                                localMediaA.d0(file2.getName());
                                localMediaA.m0(file.getName());
                                localMediaA.b0(j);
                                localMediaA.P(pictureSelectionConfigC.a);
                                localMediaA.i0(strI);
                                localMediaA.u0(iC);
                                localMediaA.f0(iB);
                                localMediaA.r0(length2);
                                localMediaA.N(jE);
                                localMediaA.a0(jLastModified2);
                                vVar = PictureSelectionConfig.g1;
                                if (vVar == null) {
                                    if (!l.e()) {
                                        absolutePath = null;
                                    }
                                    localMediaA.q0(absolutePath);
                                    arrayList = arrayList3;
                                    arrayList.add(localMediaA);
                                } else {
                                    if (!l.e()) {
                                        absolutePath = null;
                                    }
                                    localMediaA.q0(absolutePath);
                                    arrayList = arrayList3;
                                    arrayList.add(localMediaA);
                                }
                            }
                        }
                    } else {
                        messageDigest = messageDigest;
                        arrayList = arrayList2;
                        fileArr = fileArrListFiles;
                        i = length;
                        i2 = i4;
                    }
                } else {
                    messageDigest = messageDigest;
                    arrayList = arrayList2;
                    fileArr = fileArrListFiles;
                    i = length;
                    i2 = i4;
                }
                i4 = i2 + 1;
                length = i;
                arrayList2 = arrayList;
                messageDigest = messageDigest;
                fileArrListFiles = fileArr;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: compiled from: SandboxFileLoader.java */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isDirectory();
        }
    }

    public static LocalMediaFolder b(Context context, String str) {
        ArrayList<LocalMedia> arrayListA = a(context, str);
        if (arrayListA != null && arrayListA.size() > 0) {
            o.f(arrayListA);
            LocalMedia localMedia = arrayListA.get(0);
            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
            localMediaFolder.o(localMedia.t());
            localMediaFolder.m(localMedia.u());
            localMediaFolder.n(localMedia.q());
            localMediaFolder.j(localMedia.e());
            localMediaFolder.p(arrayListA.size());
            localMediaFolder.l(arrayListA);
            return localMediaFolder;
        }
        return null;
    }
}
