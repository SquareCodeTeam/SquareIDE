package ide.square.app.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

import ide.square.app.config.ConfigManager;

import java.io.File;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private boolean keepSplashScreen = true;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        final SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        
        splashScreen.setKeepOnScreenCondition(() -> keepSplashScreen);
        
        initializeConfigManager();
        
        checkSdkInstalled();
    }
    
    private void initializeConfigManager() {
        try {
            File configFile = new File(getFilesDir(), "config.json");
            ConfigManager.initialize(configFile);
        } catch (Exception e) {
            jumpToSetupActivity();
        }
    }
    
    private void checkSdkInstalled() {
        try {
            boolean isSdkInstalled = ConfigManager.getInstance().getBoolean("isSdkInstalled", false);
            boolean isSkipSetup = ConfigManager.getInstance().getBoolean("isSkipSetup", false);
            
            Log.d(TAG, "isSdkInstalled: " + isSdkInstalled + ", isSkipSetup: " + isSkipSetup);
            
            if (isSdkInstalled && isSkipSetup) {
                enterMainApplication();
            } else {
                jumpToSetupActivity();
            }
        } catch (Exception e) {
            jumpToSetupActivity();
        }
    }
    
    private void enterMainApplication() {
        keepSplashScreen = false;
        finish();
    }
    
    private void jumpToSetupActivity() {
        keepSplashScreen = false;
        
        Intent intent = new Intent(this, SetupActivity.class);
        startActivity(intent);
        finish();
    }
}