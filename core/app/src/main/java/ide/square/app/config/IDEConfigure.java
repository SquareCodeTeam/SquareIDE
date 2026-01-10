package ide.square.app.config;

import android.util.Log;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import ide.square.app.util.FileUtil;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class IDEConfigure {
    private static final String TAG = "IDEConfigure";
    private File configPath;
    private JsonObject jsonObject;

    public IDEConfigure(File configPath) {
        this.configPath = configPath;
        init();
    }

    private void init() {
        try {
            ensureConfigFileReady();
            
            String configContent = FileUtil.readFileAsString(configPath);
            
            if (configContent != null && !configContent.trim().isEmpty()) {
                try {
                    jsonObject = JsonParser.parseString(configContent).getAsJsonObject();
                } catch (JsonSyntaxException e) {
                    Log.w(TAG, "Config JSON syntax error, create empty config: " + configPath.getAbsolutePath(), e);
                    jsonObject = new JsonObject();
                }
            } else {
                jsonObject = new JsonObject();
                saveObjectToFile();
            }
        } catch (IOException e) {
            Log.e(TAG, "Init config failure: " + configPath.getAbsolutePath(), e);
            jsonObject = new JsonObject();
        }
    }
    
    private void ensureConfigFileReady() throws IOException {
        if (configPath.exists()) {
            if (!configPath.isFile()) {
                Log.w(TAG, "Config path is directory not file, again create: " + configPath.getAbsolutePath());
                if (!configPath.delete()) {
                    throw new IOException("Unable delete config file: " + configPath.getAbsolutePath());
                }
                createConfigFile();
            }
        } else {
            createConfigFile();
        }
    }

    private void createConfigFile() throws IOException {
        File parentDir = configPath.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            if (!parentDir.mkdirs()) {
                throw new IOException("Unable create parent directory: " + parentDir.getAbsolutePath());
            }
        }
        if (!configPath.createNewFile()) {
            throw new IOException("Unable create config file: " + configPath.getAbsolutePath());
        }
        Log.i(TAG, "Create config file success: " + configPath.getAbsolutePath());
    }

    public void setBoolean(String key, boolean value) {
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        jsonObject.addProperty(key, value);
        saveObjectToFile();
    }

    public boolean getBoolean(String key) {
        if (jsonObject == null || !jsonObject.has(key)) {
            return false;
        }
        try {
            return jsonObject.get(key).getAsBoolean();
        } catch (Exception e) {
            Log.e(TAG, "Get boolean failure, key: " + key, e);
            return false;
        }
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        if (jsonObject == null || !jsonObject.has(key)) {
            return defaultValue;
        }
        try {
            return jsonObject.get(key).getAsBoolean();
        } catch (Exception e) {
            Log.e(TAG, "Get boolean failure, key: " + key, e);
            return defaultValue;
        }
    }

    private boolean saveObjectToFile() {
        if (jsonObject == null) {
            Log.e(TAG, "Config object is null, Unable save.");
            return false;
        }
        
        try {
            ensureConfigFileReady();
            
            String jsonString = jsonObject.toString();
            byte[] jsonData = jsonString.getBytes(StandardCharsets.UTF_8);
                
            try (OutputStream outputStream = new FileOutputStream(configPath)) {
                outputStream.write(jsonData);
                outputStream.flush();
                Log.d(TAG, "Config save success: " + configPath.getAbsolutePath());
            }
                
            return true;
        } catch (FileNotFoundException e) {
            Log.e(TAG, "Config file not found: " + configPath.getAbsolutePath(), e);
        } catch (IOException e) {
            Log.e(TAG, "Save config file when IOException: " + configPath.getAbsolutePath(), e);
        }
        return false;
    }
    
    public boolean hasKey(String key) {
        return jsonObject != null && jsonObject.has(key);
    }

    public void removeKey(String key) {
        if (jsonObject != null) {
            jsonObject.remove(key);
            saveObjectToFile();
        }
    }

    public void clear() {
        jsonObject = new JsonObject();
        saveObjectToFile();
    }
}