package ide.square.app.ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.provider.DocumentsContract;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.documentfile.provider.DocumentFile;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import ide.square.app.IDEApplication;
import ide.square.app.IDEConfigure;
import ide.square.app.databinding.ActivityMainBinding;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.riuntul.material.activity.ToolbarActivity;

public class MainActivity extends AppCompatActivity {
    private IDEConfigure mConfig;
    
    private ActivityMainBinding mBinding;
    
    private boolean mShouldKeepSplashOn = true;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        mBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());
        splashScreen.setKeepOnScreenCondition(() -> mShouldKeepSplashOn);
        checkSdkInstalled();
    }
    
    protected void checkSdkInstalled() {
        mConfig = new IDEConfigure(this);
        File configFile = mConfig.getConfigFile();
        
        if (!configFile.exists()) {
            try {
                configFile.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(configFile);
                fileOutputStream.write(new String("{}").getBytes());
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            setup();
        } else {
            if (!mConfig.isSdkInstalled()) {
                setup();
            } else {
                mShouldKeepSplashOn = false;
            }
        }
    }
    
    protected void setup() {
        mShouldKeepSplashOn = false;
        Intent intent = new Intent(MainActivity.this, SetupActivity.class);
        startActivity(intent);
        finish();
    }
    
    private void openProjectDir() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        Uri uri = Uri.parse("content://com.android.externalstorage.documents/document/primary:SquareIDEProjects");
        intent.putExtra(DocumentsContract.EXTRA_INITIAL_URI, uri);
        startActivityForResult(intent, 1);
    }
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data == null || resultCode != Activity.RESULT_OK) return;
        switch (requestCode) {
            case (1) -> {
                openProject(data);
            }
        }
    }
    
    private void openProject(Intent data) {
        DocumentFile projectDir = DocumentFile.fromTreeUri(this, data.getData()).createDirectory(".squareide");
    }
}