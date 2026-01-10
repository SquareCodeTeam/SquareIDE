package ide.square.app.framgment.setup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import ide.square.app.databinding.FragmentPermissionsBinding;

public class PermissionsFragment extends Fragment {
    private FragmentPermissionsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPermissionsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
}