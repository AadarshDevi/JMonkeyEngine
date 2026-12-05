package org.cryosarcticv;

import com.jme3.asset.AssetManager;
import com.jme3.asset.plugins.UrlLocator;
import com.jme3.bounding.BoundingBox;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.scene.Geometry;
import com.jme3.scene.Spatial;
import com.jme3.scene.shape.Box;

public class MeshFactory {

    private final AssetManager assetManager;

    public MeshFactory(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    public Geometry createBasicBox(ColorRGBA colorRGBA) {
        Geometry box = new Geometry("Box", new Box(1, 1, 1));
        Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
        material.setColor("Color", colorRGBA);
        box.setMaterial(material);
        return box;
    }

    public Spatial loadRemoteModel(String urlPath) {
        assetManager.registerLocator(urlPath, UrlLocator.class);
        Spatial model = assetManager.loadModel("Models/BoomBox/glTF-Binary/BoomBox.glb");
        model.updateGeometricState();
        BoundingBox bounds = new BoundingBox();
        bounds.mergeLocal(model.getWorldBound());
        float height = Math.max(0.001f, bounds.getYExtent() * 2f);
        model.setLocalScale(2.5f / height);
        return model;
    }
}
