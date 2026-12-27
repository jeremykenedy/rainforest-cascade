package com.jeremykenedy.rainforestcascade;

public final class SettingsValues {
  private SettingsValues() {}

  static final String[][] EXTRA = {
    {"atmosphere", "Distance haze", "natural", "low|natural|high"},
    {"exposure", "Scene brightness", "natural", "low|natural|high"},
    {"camera_motion", "Camera travel", "natural", "off|natural|high"},
    {"ripples", "Water ripples", "natural", "low|natural|high"},
    {"frame_rate", "Frame rate", "24", "15|24|30|60"},
    {"waterfall_style", "Waterfall formation", "curtain", "curtain|split|terraces"},
    {"whitewater", "Foam at the falls", "natural", "low|natural|high"}
  };

  public static boolean isSupported(String key, String value) {
    if (key == null || value == null) return false;
    if ("environment".equals(key))
      return oneOf(value, "forest", "stone", "canyon", "garden", "random");
    if ("lighting".equals(key)) return oneOf(value, "day", "night", "random");
    if ("width".equals(key)) return oneOf(value, "narrow", "curtain", "wide", "random");
    if ("speed".equals(key)) return oneOf(value, "slow", "natural", "fast", "random");
    if ("mist".equals(key)) return oneOf(value, "off", "light", "heavy", "random");
    if ("sunlight".equals(key)) return oneOf(value, "off", "on", "random");
    if ("show_clock".equals(key)) return oneOf(value, "true", "false");
    if ("randomize_all".equals(key)) return oneOf(value, "true", "false");
    for (String[] row : EXTRA) {
      if (row[0].equals(key)) return oneOf(value, row[3].split("\\|"));
    }
    return false;
  }

  private static boolean oneOf(String value, String... allowed) {
    for (String option : allowed) if (option.equals(value)) return true;
    return false;
  }
}
