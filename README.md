# LearnJMonkeyEngine

## Setup Git

```shell
git init
git lfs install
```

### 3d Models and Scenes

```shell
git lfs track "*.j3o" "*.blend" "*.fbx" "*.glb" "*.gltf" "*.obj" "*.mesh" "*.dae" "*.3ds" "*.bin"
```

### Texture and Images

```shell
git lfs track "*.png" "*.jpg" "*.jpeg" "*.tga" "*.dds" "*.hdr" "*.psd" "*.xcf"
```

### Audio

```shell
git lfs track "*.ogg" "*.wav" "*.mp3" "*.flac"
```

### Video

```shell
git lfs track "*.mp4" "*.mov" "*.mkv"
```

### Archives

```shell
git lfs track "*.zip" "*.7z"
```

### Fonts

```shell
git lfs track "*.ttf" "*.otf"
```

### Verify LFS Files

```shell
git lfs track
```

### Add GitIgnore

```shell
git add .gitattributes
```