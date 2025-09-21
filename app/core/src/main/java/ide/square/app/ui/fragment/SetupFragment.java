package ide.square.app.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ide.square.app.databinding.FragmentSetupBinding;

public class SetupFragment extends Fragment {
    private FrameLayout mContentFrameLayout;
        
    private FragmentSetupBinding mBinding;
    
    private ImageView mIconImage;
    private TextView mTitle;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mBinding = FragmentSetupBinding.inflate(inflater, container, false);
        mContentFrameLayout = mBinding.layoutContainer;
        mIconImage = mBinding.icon;
        mTitle = mBinding.title;
        return mBinding.getRoot();
    }

    public FrameLayout getContentFrameLayout() {
        return mContentFrameLayout;
    }
    
    public ImageView getIconImage() {
        return mIconImage;
    }
    
    public TextView getTitle() {
        return mTitle;
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mBinding = null;
    }
}