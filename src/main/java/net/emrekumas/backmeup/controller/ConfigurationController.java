package net.emrekumas.backmeup.controller;

import net.minecraft.server.MinecraftServer;

import java.nio.file.Path;
import api.config.AddonConfig;

import static net.emrekumas.backmeup.constants.ConfigProperties.*;

public class ConfigurationController {

    private static final String BACKUPS = "backups";

    private boolean enabled;
    private boolean notificationEnabled;
    private long dayStartOffset;
    private Path backupFolder;
    private String backupFolderString;
    private String backupFrequencyUnit;
    private int backupFrequency;
    private String cleanupPolicy;
    private int queueSize;

    public void loadConfigurations(AddonConfig config) {
        enabled = config.getBoolean(ENABLED.name());
        notificationEnabled = config.getBoolean(NOTIFICATION.name());
        dayStartOffset = config.getLong(DAY_START_OFFSET.name());
        backupFolderString = config.getString(BACKUP_FOLDER.name());
        backupFrequencyUnit = config.getString(BACKUP_FREQUENCY_UNIT.name());
        backupFrequency = config.getInt(BACKUP_FREQUENCY.name());
        cleanupPolicy = config.getString(CLEANUP_POLICY.name());
        queueSize = config.getInt(QUEUE_SIZE.name());
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isNotificationEnabled() {
        return notificationEnabled;
    }

    public long getDayStartOffset() {
        return dayStartOffset;
    }

    public Path getBackupFolder() {
        if (backupFolder != null) {
            return backupFolder;
        }

        if (backupFolderString == null || backupFolderString.equals("null")) {
            backupFolder = MinecraftServer.getServer().getFile(BACKUPS).toPath();
        } else {
            backupFolder = Path.of(backupFolderString);
        }

        return backupFolder;
    }

    public String getBackupFrequencyUnit() {
        return backupFrequencyUnit;
    }

    public int getBackupFrequency() {
        return backupFrequency;
    }

    public String getCleanupPolicy() {
        return cleanupPolicy;
    }

    public int getQueueSize() {
        return queueSize;
    }
}
