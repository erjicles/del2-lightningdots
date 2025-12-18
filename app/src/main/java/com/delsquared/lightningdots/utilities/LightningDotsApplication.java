package com.delsquared.lightningdots.utilities;

import android.app.Application;
import android.app.backup.BackupManager;
import android.content.Context;

import com.delsquared.lightningdots.billing.BillingHelper;

public class LightningDotsApplication extends Application {
    private static final String CLASS_NAME = LightningDotsApplication.class.getSimpleName();

    public static final Object lockSharedPreferences = new Object();

    public static int numberOfGameTransitions = 0;

    public LightningDotsApplication() {
        super();
        String methodName = CLASS_NAME + ".constructor";
        UtilityFunctions.logDebug(methodName, "Entered");
    }

    @Override
    public void onCreate() {
        String methodName = CLASS_NAME + ".onCreate";
        UtilityFunctions.logDebug(methodName, "Entered");
        super.onCreate();

        ApplicationStartupHelper.performStartupTasks(this);
    }

    public BillingHelper getBillingHelperInstanceAndStartConnection() {
        String methodName = CLASS_NAME + ".getBillingHelperInstanceAndStartConnection";
        UtilityFunctions.logDebug(methodName, "Entered");

        BillingHelper billingHelper = BillingHelper.getInstance(this);
        billingHelper.startConnection();
        return billingHelper;
    }

    public static void dataChanged(Context context) {
        String methodName = CLASS_NAME + ".dataChanged";
        UtilityFunctions.logDebug(methodName, "Entered");

        try {

            // Call the backup manager data changed
            BackupManager backupManager = new BackupManager(context);
            backupManager.dataChanged();

            UtilityFunctions.logDebug(methodName,"dataChanged() call complete.");
        } catch (Exception e) {
            UtilityFunctions.logError(methodName, "Call to dataChanged() failed", e);
        }
    }

}
