package chuangyuan.ycj.videolibrary.offline;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import chuangyuan.ycj.videolibrary.R;
import chuangyuan.ycj.videolibrary.R$style;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.exoplayer2.ui.TrackSelectionView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class TrackSelectionDialog extends DialogFragment {
    public final SparseArray<TrackSelectionViewFragment> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<Integer> f16b = new ArrayList<>();
    public int c;
    public DialogInterface.OnClickListener d;
    public DialogInterface.OnDismissListener e;

    public static final class TrackSelectionViewFragment extends Fragment implements TrackSelectionView.c {
        public b.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17b;
        public boolean c;
        public boolean d;
        public boolean e;
        public List<DefaultTrackSelector.SelectionOverride> f;

        public void b(boolean z, List<DefaultTrackSelector.SelectionOverride> list) {
            this.e = z;
            this.f = list;
        }

        @Nullable
        public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
            View viewInflate = layoutInflater.inflate(R.layout.exo_track_selection_dialog, viewGroup, false);
            TrackSelectionView trackSelectionView = (TrackSelectionView) viewInflate.findViewById(R.id.exo_track_selection_view);
            trackSelectionView.setShowDisableOption(true);
            trackSelectionView.setAllowMultipleOverrides(this.d);
            trackSelectionView.setAllowAdaptiveSelections(this.c);
            trackSelectionView.d(this.a, this.f17b, this.e, this.f, this);
            return viewInflate;
        }

        public TrackSelectionViewFragment() {
            setRetainInstance(true);
        }
    }

    public final class a extends FragmentPagerAdapter {
        public a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        public int getCount() {
            return TrackSelectionDialog.this.a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) TrackSelectionDialog.this.a.valueAt(i);
        }

        @Nullable
        public CharSequence getPageTitle(int i) {
            return TrackSelectionDialog.h(TrackSelectionDialog.this.getResources(), ((Integer) TrackSelectionDialog.this.f16b.get(i)).intValue());
        }
    }

    public static String h(Resources resources, int i) {
        if (i == 1) {
            return resources.getString(R.string.exo_track_selection_title_audio);
        }
        if (i == 2) {
            return resources.getString(R.string.exo_track_selection_title_video);
        }
        if (i == 3) {
            return resources.getString(R.string.exo_track_selection_title_text);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        this.d.onClick(getDialog(), -1);
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AppCompatDialog appCompatDialog = new AppCompatDialog(getActivity(), R$style.TrackSelectionDialogThemeOverlay);
        appCompatDialog.setTitle(this.c);
        return appCompatDialog;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.track_selection_dialog, viewGroup, false);
        TabLayout tabLayout = (TabLayout) viewInflate.findViewById(R.id.track_selection_dialog_tab_layout);
        ViewPager viewPager = (ViewPager) viewInflate.findViewById(R.id.track_selection_dialog_view_pager);
        Button button = (Button) viewInflate.findViewById(R.id.track_selection_dialog_cancel_button);
        Button button2 = (Button) viewInflate.findViewById(R.id.track_selection_dialog_ok_button);
        viewPager.setAdapter(new a(getChildFragmentManager()));
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.setVisibility(this.a.size() <= 1 ? 8 : 0);
        button.setOnClickListener(new r.a(this));
        button2.setOnClickListener(new r.b(this));
        return viewInflate;
    }

    public TrackSelectionDialog() {
        setRetainInstance(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.e.onDismiss(dialogInterface);
    }
}
