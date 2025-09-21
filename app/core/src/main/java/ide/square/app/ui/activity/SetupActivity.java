package ide.square.app.ui.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import ide.square.app.databinding.ActivitySetupBinding;
import org.riuntul.material.activity.ToolbarActivity;
import ide.square.shared.R;

public class SetupActivity extends ToolbarActivity {
    private ActivitySetupBinding mBinding;
        
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mBinding = ActivitySetupBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());
        final ActionBar actionbar = getSupportActionBar();
        if (actionbar != null) {
            actionbar.setDisplayHomeAsUpEnabled(true);
            actionbar.setHomeAsUpIndicator(R.drawable.ic_close);
        }
        
        Toolbar toolbar = getSupportToolbar();
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            
            @Override
            public void onClick(View view) {
                exitSetupDialog();
            }
        });
    }

    @Override
    public void onBackPressed() {
        exitSetupDialog();
    }


    private void exitSetupDialog() {
        new MaterialAlertDialogBuilder(this).setPositiveButton(R.string.close, (dialogInterface, code) -> {
            finish();
        }).setNegativeButton(R.string.cancel, (dialogInterface, code) -> {
            dialogInterface.dismiss();
        }).setTitle(R.string.ignore_setup).create().show();
    }
}