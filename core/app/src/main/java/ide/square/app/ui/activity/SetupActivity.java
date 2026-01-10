package ide.square.app.ui.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import ide.square.app.databinding.ActivitySetupBinding;

public class SetupActivity extends AppCompatActivity {
    private ActivitySetupBinding binding;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySetupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        MaterialButton grantManagerAllFilesPermission = binding.grantManagerAllFilesPermission;
        grantManagerAllFilesPermission.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                grantManagerAllFilesPermission();
            }
        });
    }

    private void grantManagerAllFilesPermission() {
        Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivity(intent);
    }
}