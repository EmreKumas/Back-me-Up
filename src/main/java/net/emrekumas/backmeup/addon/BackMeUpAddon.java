package net.emrekumas.backmeup.addon;

import api.BTWAddon;
import api.config.AddonConfig;
import net.emrekumas.backmeup.command.BackMeUpCommand;
import net.emrekumas.backmeup.controller.SingletonController;

import static net.emrekumas.backmeup.constants.ConfigProperties.*;

public class BackMeUpAddon extends BTWAddon {

    @Override
    public void initialize() {
        this.registerAddonCommand(new BackMeUpCommand());
    }

    @Override
    public void registerConfigProperties(AddonConfig config) {
        config.registerBoolean(ENABLED.name(), true, "Enables backups");
        config.registerBoolean(NOTIFICATION.name(), false, "Sends notification when backup is complete");
        config.registerLong(DAY_START_OFFSET.name(), 6000, "If you're playing with mods, you can enter the offset ticks in which the initial day starts. Leave 6000 if using none.");
        config.registerString(BACKUP_FOLDER.name(), "null", "Defaults to game_folder/backups");
        config.registerString(BACKUP_FREQUENCY_UNIT.name(), "h", "d for day, h for hour (in game time)");
        config.registerInt(BACKUP_FREQUENCY.name(), 12, "How frequent backups should be made");
        config.registerString(CLEANUP_POLICY.name(), "never_clean", "queued or never_clean");
        config.registerInt(QUEUE_SIZE.name(), 10, "(only for queued cleanup_policy) max number of backups, when exceeds, removes the oldest one");
    }

    @Override
    public void handleConfigProperties(AddonConfig config) {
        SingletonController.getConfigurationController().loadConfigurations(config);
    }
}
