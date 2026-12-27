package org.polyfrost.overlaytweaks.config;

import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.overlaytweaks.OverlayTweaks;

public class OverlayTweaksConfig extends Config {
    public OverlayTweaksConfig() {
        super(OverlayTweaks.ID + ".json", OverlayTweaks.NAME, Category.QOL);
        loadFrom("patcher.toml");
    }

    @Slider(
        title = "overlaytweaks.config.water_density",
        description = "overlaytweaks.config.water_density.description",
        min = 0, max = 100
    )
    public int waterDensity = 100;

    // Miscellaneous

    @Slider(
        title = "overlaytweaks.config.pumpkin_overlay_opacity",
        description = "overlaytweaks.config.pumpkin_overlay_opacity.description",
        min = 0, max = 100
    )
    public int pumpkinOverlayOpacity = 100;

    @Switch(
        title = "overlaytweaks.config.render_hand_when_zoomed",
        description = "overlaytweaks.config.render_hand_when_zoomed.description"
    )
    public boolean renderHandWhenZoomed;

    // public float handInvisibilityOpacity = 0F;
    // public HeartDisplay heartDisplayType = HeartDisplay.DEFAULT;

    // HUD


    @Switch(
        title = "overlaytweaks.config.remove_water_overlay",
        description = "overlaytweaks.config.remove_water_overlay.description"
    )
    public boolean removeWaterOverlay;

    @Slider(
        title = "overlaytweaks.config.fire_overlay_height",
        description = "overlaytweaks.config.fire_overlay_height.description",
        min = -0.5F, max = 1.5F
    )
    public float fireOverlayHeight;

    @Slider(
        title = "overlaytweaks.config.fire_overlay_opacity",
        description = "overlaytweaks.config.fire_overlay_opacity.description",
        min = 0, max = 100
    )
    public int fireOverlayOpacity = 100;

    @Switch(
        title = "overlaytweaks.config.hide_fire_overlay_with_fire_resistance",
        description = "overlaytweaks.config.hide_fire_overlay_with_fire_resistance.description"
    )
    public boolean hideFireOverlayWithFireResistance;


    // public boolean removeItemTooltip = false;  -- why does anyone want this
    // public Color subtitleColor = new Color(0F, 0F, 0F, 1F);  -- why, just let the server set it

    // Effects

    // public float elderGuardianOpacity = 100F;
    // public float elderGuardianScale = 1F;
    @Switch(
        title = "overlaytweaks.config.custom_vignette_darkness",
        description = "overlaytweaks.config.custom_vignette_darkness.description"
    )
    public boolean customVignetteDarkness = false;

    @Slider(
        title = "overlaytweaks.config.custom_vignette_darkness_value",
        description = "overlaytweaks.config.custom_vignette_darkness_value.description",
        min = 0, max = 100
    )
    public int customVignetteDarknessValue = 0;

    @Slider(
        title = "overlaytweaks.config.suffocation_overlay_brightness",
        description = "overlaytweaks.config.suffocation_overlay_brightness.description",
        min = 0, max = 100
    )
    public int suffocationOverlayBrightness = 100;

    @Slider(
        title = "overlaytweaks.config.nether_portal_opacity",
        description = "overlaytweaks.config.nether_portal_opacity.description",
        min = 0, max = 100
    )
    public int netherPortalOpacity = 100;

    // ---- 1.17+ or smth ----
    // public float equipableOpacity = 100F;
    // public float freezingOpacity = 100F;
    // public float spyglassOpacity = 100F;
    // public Color spyglassColor = new Color(-16777216);


    // Items

    // ----- 1.9+ -----
    // public float customShieldHeight = 0F;
    // public float customShieldOpacity = 100F;
    // public boolean colorShieldCooldown = false;
    // public Color shieldColorHigh = new Color(1F, 0F, 0F);
    // public Color shieldColorMid = new Color(0.75F, 0.37F, 0.2F);
    // public Color shieldColorLow = new Color(1F, 1F, 0F);
}
