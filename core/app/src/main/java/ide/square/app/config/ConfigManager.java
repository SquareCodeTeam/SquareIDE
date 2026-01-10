package ide.square.app.config;

import android.util.Log;

import java.io.File;

public class ConfigManager {
    private static final String TAG = "ConfigManager";
    
    private static volatile IDEConfigure INSTANCE;

    private ConfigManager() {}

    public static void initialize(File configPath) {
        if (configPath == null) {
            throw new IllegalArgumentException("Config path cannot be null");
        }
        
        if (INSTANCE != null) {
            Log.w(TAG, "ConfigManager has already been initialized.");
            return;
        }
        
        synchronized (ConfigManager.class) {
            if (INSTANCE == null) {
                INSTANCE = new IDEConfigure(configPath);
                Log.i(TAG, "ConfigManager initialized with path: " + configPath.getAbsolutePath());
            }
        }
    }

    public static IDEConfigure getInstance() {
        if (INSTANCE == null) {
            synchronized (ConfigManager.class) {
                if (INSTANCE == null) {
                    throw new IllegalStateException("ConfigManager must be initialized first by calling initialize(File configPath).");
                }
            }
        }
        return INSTANCE;
    }
}