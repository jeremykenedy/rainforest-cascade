# Configuration

Open Rainforest Cascade from the TV launcher. Choices are saved on this TV and apply the next time Preview or the screensaver starts. The original scene controls retain Random and the master randomization choice. The new appearance controls use explicit values.

| Setting | Choices | Default |
| --- | --- | --- |
| Surroundings | Forest, mossy stone, canyon, garden, random | Forest |
| Lighting | Day, night, random | Day |
| Waterfall width | Narrow, curtain, wide, random | Curtain |
| Flow speed | Slow, natural, fast, random | Natural |
| Mist | Off, light, heavy, random | Light |
| Sunlight | Off, on, random | On |
| Formation | Curtain, split, terraces | Curtain |
| Whitewater foam | Low, natural, high | Natural |
| Distance haze | Low, natural, high | Natural |
| Scene brightness | Low, natural, high | Natural |
| Camera travel | Off, natural, high | Natural |
| Water ripples | Low, natural, high | Natural |
| Frame rate | 15, 24, 30, 60 fps | 24 fps |
| Clock | On, off | Off |
| Randomize original scene selections on start | On, off | Off |

The frame rate is a requested ceiling. Actual frame delivery depends on the TV. Choose 15 or 24 fps when the device is under load. Camera Off fixes the viewpoint while the scene continues to animate.

In 1.2.0, `width` changes the water formation's physical width. Earlier versions used it as camera zoom. The saved values stay valid. The source footage and pre-rendered garden are replaced by live geometry. Your other saved choices are retained.

## Host settings provider

The authority is `com.jeremykenedy.rainforestcascade.settings`. The `schema` URI returns keys, labels, types, defaults, choices and Random support. The `settings` URI returns saved values. Update with `key` and `value` columns. Unsupported keys and values are rejected. The provider works locally and does not contact a server.
