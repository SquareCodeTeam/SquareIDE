package ide.square.app;

import android.app.Application;

import com.google.android.material.color.DynamicColors;
import ide.square.app.config.ConfigManager;
import ide.square.app.config.IDEConfigure;
import ide.square.app.eventbus.EventBusManager;
import ide.square.app.eventbus.api.SubscribeEvent;
import java.io.File;

public class IDEApplication extends Application {
    
    @Override
    public void onCreate() {
        super.onCreate();
        DynamicColors.applyToActivitiesIfAvailable(this);
    }
}