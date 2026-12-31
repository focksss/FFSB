package ffsb.client.config;

import ffsb.client.feature.features.*;

public class Config {
    public boolean antiBlindEnabled = true;

    public boolean antiScrollEnabled = true;

    public boolean fullbrightEnabled = true;
    public float fullbrightGamma = 5.0F;

    public boolean triggerBotEnabled = true;

    public boolean autoclickerEnabled = false;
    public float autoclickerRandomizationFactor = 0.1F;
    public float autoClickerAvgCps = 10.0F;

    public void updateInternal() {
        Antiblind.INSTANCE.setEnabled(antiBlindEnabled);

        AntiScroll.INSTANCE.setEnabled(antiScrollEnabled);

        Fullbright.INSTANCE.setEnabled(fullbrightEnabled);
        Fullbright.INSTANCE.gamma = fullbrightGamma;

        TriggerBot.INSTANCE.setEnabled(triggerBotEnabled);

        Autoclicker.INSTANCE.setEnabled(autoclickerEnabled);
        Autoclicker.INSTANCE.randomizationFactor = autoclickerRandomizationFactor;
        Autoclicker.INSTANCE.avgCps = autoClickerAvgCps;
    }
}
