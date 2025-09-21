package ide.square.app;

import android.content.Context;
import android.util.Log;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import ide.square.app.util.FileUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class IDEConfigure {
    private File configFile;
    private JsonObject jsonObject;
    
    public IDEConfigure(Context context) {
        configFile = new File(context.getFilesDir(), "config.json");
        init();
    }
    
    private void init() {
        try {
            if (configFile == null) {
                Log.e("IDEConfigure", "Unable to get Config file.");
            }
            String configContent = FileUtil.readFileAsString(configFile);
            jsonObject = JsonParser.parseString(configContent).getAsJsonObject();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private boolean getBoolean(String key) {
        JsonElement element = jsonObject.get(key);
    
        if (element == null || element.isJsonNull()) {
            Log.w("IDEConfigure", "Json Element for key '" + key + "' is null or missing.");
            return false;
        }

        try {
            return element.getAsBoolean();
        } catch (ClassCastException | UnsupportedOperationException e) {
            Log.e("IDEConfigure", "Value for key '" + key + "' is not a boolean: " + element, e);
            return false;
        }
    }
    
    public boolean isIgnoreSetup() {
        return getBoolean("isIgnoreSetup");
    }
    
    public boolean isSdkInstalled() {
        return getBoolean("isSdkInstalled");
    }
    
    public File getConfigFile() {
        return configFile;
    }
}