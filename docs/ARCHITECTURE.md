# Architecture

Rainforest Cascade uses an Android DreamService, preview activity, local settings activity and settings provider. A native OpenGL ES 2.0 view renders a seeded 3D world. Geometry is generated once per graphics context, uploaded to one vertex buffer and drawn in opaque and translucent passes. The vertex shader evaluates ongoing motion from elapsed time. The fragment shader combines original bark, moss, rock and soil materials with leaf veins, lighting and water. Material images are mapped onto geometry. Clouds and the sky are shaded separately.

The waterfall is rendered from a changing 3D water surface, with moving flow detail, pool reflections, ripples and impact spray. Choose a continuous curtain, split falls or terraces. Stone, canyon and forest surroundings use different rock materials. The garden setting retains the planted forest environment.

The renderer requests frames at the selected rate while active. Stopping cancels its frame callback and pauses the GL thread. Resuming preserves the context where supported and pauses the simulation clock for the elapsed inactive period. If Android recreates the context, geometry and shaders are rebuilt. The optional clock is a separate Android overlay, updated once per second.

The app targets API 36 and requires API 23 or later and OpenGL ES 2.0. Display resolution determines the render surface. A 4K display does not establish sustained 4K performance. The app works offline and has no network permission. The separately run installer contacts GitHub when fetching releases.
