package org.cryosarcticv;

import com.jme3.app.SimpleApplication;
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
        Geometry box1 = MeshBoxFactory.createBasicBox(assetManager, ColorRGBA.Cyan);

        viewPort.setBackgroundColor(new ColorRGBA(.12f, .16f, .22f, 1));
        box1.setLocalTranslation(new Vector3f(2, 2, 2));
        Geometry box2 = MeshBoxFactory.createBasicBox(assetManager, ColorRGBA.Green);
        rootNode.attachChild(box1);
        rootNode.attachChild(box2);
    }
}
