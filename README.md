# LearnJMonkeyEngine

## Create Project

1. Open IntelliJ IDEA
2. Create Maven Project

## Dependencies

```xml
<dependencies>
    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-core -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-core</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-desktop -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-desktop</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-lwjgl3 -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-lwjgl3</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-plugins -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-plugins</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-jogg -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-jogg</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-effects -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-effects</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-terrain -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-terrain</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-bullet -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-bullet</artifactId>
        <version>3.3.2-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-bullet-native -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-bullet-native</artifactId>
        <version>3.3.2-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-networking -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-networking</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-niftygui -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-niftygui</artifactId>
        <version>3.10.0-stable</version>
    </dependency>

    <!-- Source: https://mvnrepository.com/artifact/org.jmonkeyengine/jme3-testdata -->
    <dependency>
        <groupId>org.jmonkeyengine</groupId>
        <artifactId>jme3-testdata</artifactId>
        <version>2026-10-31-3</version>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.codehaus.mojo</groupId>
            <artifactId>exec-maven-plugin</artifactId>
            <version>3.5.0</version>
            <configuration>
                <mainClass>org.cryosarcticv.Launcher</mainClass>
            </configuration>
        </plugin>
    </plugins>
</build>
```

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

## Code Changes

1. App --> Launcher
2. AppTest --> Launcher
3. com.example.App --> org.{company}.Launcher
4. Create `public class Main extends SimpleApplication` where `import com.jme3.app.SimpleApplication;`
5. Add JME3 code to Main
    ```java
    import com.jme3.app.SimpleApplication;
    import com.jme3.material.Material;
    import com.jme3.math.ColorRGBA;
    import com.jme3.scene.Geometry;
    import com.jme3.scene.shape.Box;
    
    public class Main extends SimpleApplication {
        @Override
        public void simpleInitApp() {
            Geometry box = new Geometry("Box", new Box(1, 1, 1));
            Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
            material.setColor("Color", ColorRGBA.Yellow);
            box.setMaterial(material);
            rootNode.attachChild(box);
        }
    }

    ```
6. Run Main in Launcher
    ```java
    public class Launcher {
        static void main(String[] args) {
            new Main().start();
        }
    }
    ```