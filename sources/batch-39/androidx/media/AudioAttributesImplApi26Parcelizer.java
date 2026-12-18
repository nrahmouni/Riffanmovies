package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesImplApi26Parcelizer {
    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        versionedParcel.writeParcelable(((AudioAttributesImplApi21) audioAttributesImplApi26).mAudioAttributes, 1);
        versionedParcel.writeInt(((AudioAttributesImplApi21) audioAttributesImplApi26).mLegacyStreamType, 2);
    }

    public static AudioAttributesImplApi26 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        ((AudioAttributesImplApi21) audioAttributesImplApi26).mAudioAttributes = (AudioAttributes) versionedParcel.readParcelable(((AudioAttributesImplApi21) audioAttributesImplApi26).mAudioAttributes, 1);
        ((AudioAttributesImplApi21) audioAttributesImplApi26).mLegacyStreamType = versionedParcel.readInt(((AudioAttributesImplApi21) audioAttributesImplApi26).mLegacyStreamType, 2);
        return audioAttributesImplApi26;
    }
}
