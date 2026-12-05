package org.cryosarcticv;

import com.jme3.app.SimpleApplication;
import com.jme3.bounding.BoundingBox;
import com.jme3.input.KeyInput;
import com.jme3.input.controls.KeyTrigger;
import com.jme3.light.AmbientLight;
import com.jme3.light.DirectionalLight;
import com.jme3.math.ColorRGBA;
import com.jme3.math.Vector3f;
import com.jme3.scene.Geometry;
import com.jme3.scene.Spatial;

public class Main extends SimpleApplication {
    @Override
    public void simpleInitApp() {
        flyCam.setMoveSpeed(12f);
        flyCam.setRotationSpeed(2f);
        flyCam.setZoomSpeed(5f);

        // Down = E (up stays on Q)
        inputManager.deleteMapping("FLYCAM_Lower");
        inputManager.addMapping("FLYCAM_Lower", new KeyTrigger(KeyInput.KEY_E));
        inputManager.addListener(flyCam, "FLYCAM_Lower");

        viewPort.setBackgroundColor(new ColorRGBA(.12f, .16f, .22f, 1));

        MeshFactory meshFactory = new MeshFactory(assetManager);

//        Spatial model1 = meshFactory.loadRemoteModel("https://raw.githubusercontent.com/KhronosGroup/glTF-Sample-Assets/refs/heads/main/");
//        model1.setLocalTranslation(new Vector3f(-4, 0, 0));
//        rootNode.attachChild(model1);


        String filepath = "Models/Trash_Bin_1.glb";
        Spatial model = assetManager.loadModel(filepath);
        model.updateGeometricState();
        model.setLocalTranslation(new Vector3f(-4, 0, 0));
        BoundingBox bounds = new BoundingBox();
        bounds.mergeLocal(model.getWorldBound());
        float height = Math.max(0.001f, bounds.getYExtent() * 2f);
        model.setLocalScale(2.5f / height);
        rootNode.attachChild(model);

        Geometry box1 = meshFactory.createBasicBox(ColorRGBA.Cyan);
        box1.setLocalTranslation(new Vector3f(2, 2, 2));
        rootNode.attachChild(box1);

        Geometry box2 = meshFactory.createBasicBox(ColorRGBA.Green);
        rootNode.attachChild(box2);

        DirectionalLight sun = new DirectionalLight();
        sun.setDirection(new Vector3f(-1, -2, -1).normalizeLocal());
        sun.setColor(ColorRGBA.White);
        rootNode.addLight(sun);
        AmbientLight ambient = new AmbientLight();
        ambient.setColor(ColorRGBA.White.mult(.4f));
        rootNode.addLight(ambient);
    }
}
