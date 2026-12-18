package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new Parcelable.Creator<BackStackRecordState>() { // from class: androidx.fragment.app.BackStackRecordState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BackStackRecordState[] newArray(int i) {
            return new BackStackRecordState[i];
        }
    };
    private static final String TAG = "FragmentManager";
    public final int mBreadCrumbShortTitleRes;
    public final CharSequence mBreadCrumbShortTitleText;
    public final int mBreadCrumbTitleRes;
    public final CharSequence mBreadCrumbTitleText;
    public final int[] mCurrentMaxLifecycleStates;
    public final ArrayList<String> mFragmentWhos;
    public final int mIndex;
    public final String mName;
    public final int[] mOldMaxLifecycleStates;
    public final int[] mOps;
    public final boolean mReorderingAllowed;
    public final ArrayList<String> mSharedElementSourceNames;
    public final ArrayList<String> mSharedElementTargetNames;
    public final int mTransition;

    public BackStackRecordState(BackStackRecord backStackRecord) {
        int size = ((FragmentTransaction) backStackRecord).mOps.size();
        this.mOps = new int[size * 6];
        if (!((FragmentTransaction) backStackRecord).mAddToBackStack) {
            throw new IllegalStateException("Not on back stack");
        }
        this.mFragmentWhos = new ArrayList<>(size);
        this.mOldMaxLifecycleStates = new int[size];
        this.mCurrentMaxLifecycleStates = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) ((FragmentTransaction) backStackRecord).mOps.get(i);
            int i3 = i2 + 1;
            this.mOps[i2] = op.mCmd;
            ArrayList<String> arrayList = this.mFragmentWhos;
            Fragment fragment = op.mFragment;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.mOps;
            int i4 = i3 + 1;
            iArr[i3] = op.mFromExpandedOp ? 1 : 0;
            int i5 = i4 + 1;
            iArr[i4] = op.mEnterAnim;
            int i6 = i5 + 1;
            iArr[i5] = op.mExitAnim;
            int i7 = i6 + 1;
            iArr[i6] = op.mPopEnterAnim;
            iArr[i7] = op.mPopExitAnim;
            this.mOldMaxLifecycleStates[i] = op.mOldMaxState.ordinal();
            this.mCurrentMaxLifecycleStates[i] = op.mCurrentMaxState.ordinal();
            i++;
            i2 = i7 + 1;
        }
        this.mTransition = ((FragmentTransaction) backStackRecord).mTransition;
        this.mName = ((FragmentTransaction) backStackRecord).mName;
        this.mIndex = backStackRecord.mIndex;
        this.mBreadCrumbTitleRes = ((FragmentTransaction) backStackRecord).mBreadCrumbTitleRes;
        this.mBreadCrumbTitleText = ((FragmentTransaction) backStackRecord).mBreadCrumbTitleText;
        this.mBreadCrumbShortTitleRes = ((FragmentTransaction) backStackRecord).mBreadCrumbShortTitleRes;
        this.mBreadCrumbShortTitleText = ((FragmentTransaction) backStackRecord).mBreadCrumbShortTitleText;
        this.mSharedElementSourceNames = ((FragmentTransaction) backStackRecord).mSharedElementSourceNames;
        this.mSharedElementTargetNames = ((FragmentTransaction) backStackRecord).mSharedElementTargetNames;
        this.mReorderingAllowed = ((FragmentTransaction) backStackRecord).mReorderingAllowed;
    }

    private void fillInBackStackRecord(@NonNull BackStackRecord backStackRecord) {
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i >= this.mOps.length) {
                ((FragmentTransaction) backStackRecord).mTransition = this.mTransition;
                ((FragmentTransaction) backStackRecord).mName = this.mName;
                ((FragmentTransaction) backStackRecord).mAddToBackStack = true;
                ((FragmentTransaction) backStackRecord).mBreadCrumbTitleRes = this.mBreadCrumbTitleRes;
                ((FragmentTransaction) backStackRecord).mBreadCrumbTitleText = this.mBreadCrumbTitleText;
                ((FragmentTransaction) backStackRecord).mBreadCrumbShortTitleRes = this.mBreadCrumbShortTitleRes;
                ((FragmentTransaction) backStackRecord).mBreadCrumbShortTitleText = this.mBreadCrumbShortTitleText;
                ((FragmentTransaction) backStackRecord).mSharedElementSourceNames = this.mSharedElementSourceNames;
                ((FragmentTransaction) backStackRecord).mSharedElementTargetNames = this.mSharedElementTargetNames;
                ((FragmentTransaction) backStackRecord).mReorderingAllowed = this.mReorderingAllowed;
                return;
            }
            FragmentTransaction.Op op = new FragmentTransaction.Op();
            int i3 = i + 1;
            op.mCmd = this.mOps[i];
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(TAG, "Instantiate " + backStackRecord + " op #" + i2 + " base fragment #" + this.mOps[i3]);
            }
            op.mOldMaxState = Lifecycle.State.values()[this.mOldMaxLifecycleStates[i2]];
            op.mCurrentMaxState = Lifecycle.State.values()[this.mCurrentMaxLifecycleStates[i2]];
            int[] iArr = this.mOps;
            int i4 = i3 + 1;
            if (iArr[i3] == 0) {
                z = false;
            }
            op.mFromExpandedOp = z;
            int i5 = i4 + 1;
            int i6 = iArr[i4];
            op.mEnterAnim = i6;
            int i7 = i5 + 1;
            int i8 = iArr[i5];
            op.mExitAnim = i8;
            int i9 = i7 + 1;
            int i10 = iArr[i7];
            op.mPopEnterAnim = i10;
            int i11 = iArr[i9];
            op.mPopExitAnim = i11;
            ((FragmentTransaction) backStackRecord).mEnterAnim = i6;
            ((FragmentTransaction) backStackRecord).mExitAnim = i8;
            ((FragmentTransaction) backStackRecord).mPopEnterAnim = i10;
            ((FragmentTransaction) backStackRecord).mPopExitAnim = i11;
            backStackRecord.addOp(op);
            i2++;
            i = i9 + 1;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public BackStackRecord instantiate(@NonNull FragmentManager fragmentManager) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        fillInBackStackRecord(backStackRecord);
        backStackRecord.mIndex = this.mIndex;
        for (int i = 0; i < this.mFragmentWhos.size(); i++) {
            String str = this.mFragmentWhos.get(i);
            if (str != null) {
                ((FragmentTransaction.Op) ((FragmentTransaction) backStackRecord).mOps.get(i)).mFragment = fragmentManager.findActiveFragment(str);
            }
        }
        backStackRecord.bumpBackStackNesting(1);
        return backStackRecord;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.mOps);
        parcel.writeStringList(this.mFragmentWhos);
        parcel.writeIntArray(this.mOldMaxLifecycleStates);
        parcel.writeIntArray(this.mCurrentMaxLifecycleStates);
        parcel.writeInt(this.mTransition);
        parcel.writeString(this.mName);
        parcel.writeInt(this.mIndex);
        parcel.writeInt(this.mBreadCrumbTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbTitleText, parcel, 0);
        parcel.writeInt(this.mBreadCrumbShortTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbShortTitleText, parcel, 0);
        parcel.writeStringList(this.mSharedElementSourceNames);
        parcel.writeStringList(this.mSharedElementTargetNames);
        parcel.writeInt(this.mReorderingAllowed ? 1 : 0);
    }

    @NonNull
    public BackStackRecord instantiate(@NonNull FragmentManager fragmentManager, @NonNull Map<String, Fragment> map) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        fillInBackStackRecord(backStackRecord);
        for (int i = 0; i < this.mFragmentWhos.size(); i++) {
            String str = this.mFragmentWhos.get(i);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment != null) {
                    ((FragmentTransaction.Op) ((FragmentTransaction) backStackRecord).mOps.get(i)).mFragment = fragment;
                } else {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.mName + " failed due to missing saved state for Fragment (" + str + ")");
                }
            }
        }
        return backStackRecord;
    }

    public BackStackRecordState(Parcel parcel) {
        this.mOps = parcel.createIntArray();
        this.mFragmentWhos = parcel.createStringArrayList();
        this.mOldMaxLifecycleStates = parcel.createIntArray();
        this.mCurrentMaxLifecycleStates = parcel.createIntArray();
        this.mTransition = parcel.readInt();
        this.mName = parcel.readString();
        this.mIndex = parcel.readInt();
        this.mBreadCrumbTitleRes = parcel.readInt();
        this.mBreadCrumbTitleText = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mBreadCrumbShortTitleRes = parcel.readInt();
        this.mBreadCrumbShortTitleText = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mSharedElementSourceNames = parcel.createStringArrayList();
        this.mSharedElementTargetNames = parcel.createStringArrayList();
        this.mReorderingAllowed = parcel.readInt() != 0;
    }
}
