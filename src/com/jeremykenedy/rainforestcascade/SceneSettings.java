package com.jeremykenedy.rainforestcascade;

import android.content.SharedPreferences;
import java.util.Random;

final class SceneSettings {
  final boolean waterfall;
  int environment, season, species, leaves, fallStyle;
  int frameRate;
  float night,
      wind,
      direction,
      flow = 1,
      fog = 1,
      mist = 1,
      foam = 1,
      rays = 1,
      exposure = 1,
      leafSize = 1,
      sway = 1,
      camera = 1,
      waterWidth = 1,
      turbulence = 1;

  SceneSettings(SharedPreferences p) {
    waterfall = true;
    WaterfallOptions o =
        WaterfallOptions.resolve(
            p.getString("environment", "forest"),
            p.getString("lighting", "day"),
            p.getString("width", "curtain"),
            p.getString("speed", "natural"),
            p.getString("mist", "light"),
            p.getString("sunlight", "on"),
            p.getBoolean("randomize_all", false),
            new Random());
    environment = o.environment;
    season = 1;
    species = 0;
    leaves = 24;
    wind = .35f;
    night = o.night ? 1 : 0;
    flow = o.speed;
    mist = o.mist / 30f;
    rays = o.sunlight ? 1 : 0;
    waterWidth = o.framingScale < 1.1f ? .65f : o.framingScale > 1.2f ? 1.5f : 1;
    foam = level(p.getString("whitewater", "natural"), .2f, 1, 1.8f);
    String style = p.getString("waterfall_style", "curtain");
    fallStyle = "split".equals(style) ? 1 : "terraces".equals(style) ? 2 : 0;

    fog = level(p.getString("atmosphere", "natural"), .25f, .8f, 1.8f);
    exposure = level(p.getString("exposure", "natural"), .72f, 1, 1.25f);
    camera = level(p.getString("camera_motion", "natural"), 0, .65f, 1.4f);
    turbulence = level(p.getString("ripples", "natural"), .25f, 1, 2);
    String rate = p.getString("frame_rate", "24");
    frameRate = "30".equals(rate) ? 30 : "60".equals(rate) ? 60 : "15".equals(rate) ? 15 : 24;
  }

  static float level(String value, float low, float normal, float high) {
    if ("low".equals(value) || "off".equals(value) || "small".equals(value)) return low;
    if ("high".equals(value) || "large".equals(value)) return high;
    return normal;
  }
}
