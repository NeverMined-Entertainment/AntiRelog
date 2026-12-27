package ru.leymooo.antirelog.config;

import ru.leymooo.annotatedyaml.Annotations.*;
import ru.leymooo.annotatedyaml.ConfigurationSection;

@Comment("Для того, чтобы отключить сообщение, оставьте его пустым")
public class Messages implements ConfigurationSection {

    @Key("pvp-started")
    private String pvpStarted = "&bВы начали &e&lPVP&b!";
    @Key("pvp-started-title")
    private String pvpStartedTitle = "&bAntiRelog";
    @Key("pvp-started-subtitle")
    private String pvpStartedSubtitle = "Вы вошли в режим &ePVP&a!";
    @Key("pvp-stopped")
    private String pvpStopped = "&e&lPVP &bокончено";
    @Key("pvp-stopped-title")
    private String pvpStoppedTitle = "&bAntiRelog";
    @Key("pvp-stopped-subtitle")
    private String pvpStoppedSubtitle = "Вы вышли из режима &ePVP&a!";
    @Key("pvp-stopped-actionbar")
    private String pvpStoppedActionbar = "&e&lPVP &aокончено, Вы снова можете использовать команды и выходить из игры!";
    @Key("in-pvp-bossbar")
    private String inPvpBossbar = "&r&lРежим &c&lPVP &r&l- &a&l%time% &r&l%formated-sec%.";
    @Key("in-duels-pvp-bossbar")
    private String inDuelsPvpBossbar = "&r&lРежим &c&lPVP &r&l- &a&l%time% &r&l%formated-sec%.";
    @Key("infinity-pvp-bossbar")
    private String infinityPvpBossbar = "&r&lРежим &c&lPVP &f&l- &aАКТИВЕН";
    @Key("in-pvp-actionbar")
    private String inPvpActionbar = "&r&lРежим &c&lPVP&r&l, не выходите из игры &a&l%time% &r&l%formated-sec%.";
    @Key("pvp-leaved")
    private String pvpLeaved = "&aИгрок &c&l%player% &aпокинул игру во время &b&lПВП&a и был наказан.";
    @Key("commands-disabled")
    private String commandsDisabled = "&b&lВы не можете использовать команды в &e&lPvP&b&l. &b&lПодождите &a&l%time% &b&l%formated-sec%.";
    @Key("item-cooldown")
    private String itemCooldown = "&b&lВы сможете использовать этот предмет через &a&l%time% &b&l%formated-sec%.";
    @Key("item-disabled-in-pvp")
    private String itemDisabledInPvp = "&b&lВы не можете использовать этот предмет в &e&lPVP &b&lрежиме";
    @Key("totem-cooldown")
    private String totemCooldown = "&b&lТотем небыл использован, т.к был недавно использован. Тотем будет доступен через &a&l%time% &b&l%formated-sec%.";
    @Key("totem-disabled-in-pvp")
    private String totemDisabledInPvp = "&b&lТотем небыл использован, т.к он отключен в &e&lPVP &b&lрежиме";
    @Key("pvp-started-with-powerups")
    @Comment("Данное сообщение будет появляться только тогда, когда настроена функция 'commands-on-powerups-disable'")
    private String pvpStartedWithPowerups = "&c&lВы начали пвп с включеным GM/FLY/и тд и за это получили негативный эффект";
    @Key("ender-chest-cant-open")
    private String enderChestCantOpen = "&b&lВы не можете открывать эндер-сундуки в &e&lPvP&b&l. &b&lПодождите &a&l%time% &b&lсекунд.";
    @Key("health-potion-cooldown")
    private String healthPotionCooldown = "&b&lЗелье исцеления не было использовано, т. к. было недавно использовано. Зелье будет доступно через &a&l%time% &b&lсекунд.";
    @Key("elytra-disabled")
    private String elytraDisabled = "&b&lВы не можете надевать элитры в &e&lPvP&b&l. Подождите &a&l%time% &b&lсекунд.";

    public String getPvpStarted() {
        return pvpStarted;
    }

    public String getPvpStartedTitle() {
        return pvpStartedTitle;
    }

    public String getPvpStartedSubtitle() {
        return pvpStartedSubtitle;
    }

    public String getPvpStopped() {
        return pvpStopped;
    }

    public String getPvpStoppedTitle() {
        return pvpStoppedTitle;
    }

    public String getPvpStoppedSubtitle() {
        return pvpStoppedSubtitle;
    }

    public String getPvpStoppedActionbar() {
        return pvpStoppedActionbar;
    }

    public String getInPvpBossbar() {
        return inPvpBossbar;
    }

    public String getInDuelsPvpBossbar() {
        return inDuelsPvpBossbar;
    }

    public String getInfinityPvpBossbar() {
        return infinityPvpBossbar;
    }

    public String getInPvpActionbar() {
        return inPvpActionbar;
    }

    public String getPvpLeaved() {
        return pvpLeaved;
    }

    public String getCommandsDisabled() {
        return commandsDisabled;
    }

    public String getItemCooldown() {
        return itemCooldown;
    }

    public String getItemDisabledInPvp() {
        return itemDisabledInPvp;
    }

    public String getTotemCooldown() {
        return totemCooldown;
    }

    public String getTotemDisabledInPvp() {
        return totemDisabledInPvp;
    }

    public String getPvpStartedWithPowerups() {
        return pvpStartedWithPowerups;
    }

    public String getEnderChestCantOpen() {
        return enderChestCantOpen;
    }

    public String getHealthPotionCooldown() {
        return healthPotionCooldown;
    }

    public String getElytraDisabled() {
        return elytraDisabled;
    }

    @Override
    public String toString() {
        return "Messages{" +
                "pvpStarted='" + pvpStarted + '\'' +
                ", pvpStartedTitle='" + pvpStartedTitle + '\'' +
                ", pvpStartedSubtitle='" + pvpStartedSubtitle + '\'' +
                ", pvpStopped='" + pvpStopped + '\'' +
                ", pvpStoppedTitle='" + pvpStoppedTitle + '\'' +
                ", pvpStoppedSubtitle='" + pvpStoppedSubtitle + '\'' +
                ", pvpStoppedActionbar='" + pvpStoppedActionbar + '\'' +
                ", inPvpBossbar='" + inPvpBossbar + '\'' +
                ", inPvpActionbar='" + inPvpActionbar + '\'' +
                ", pvpLeaved='" + pvpLeaved + '\'' +
                ", commandsDisabled='" + commandsDisabled + '\'' +
                ", itemCooldown='" + itemCooldown + '\'' +
                ", itemDisabledInPvp='" + itemDisabledInPvp + '\'' +
                ", totemCooldown='" + totemCooldown + '\'' +
                ", totemDisabledInPvp='" + totemDisabledInPvp + '\'' +
                ", pvpStartedWithPowerups='" + pvpStartedWithPowerups + '\'' +
                '}';
    }
}
