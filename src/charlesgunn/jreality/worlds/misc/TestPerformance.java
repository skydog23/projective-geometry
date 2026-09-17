package charlesgunn.jreality.worlds.misc;

import charlesgunn.jreality.viewer.Assignment;
import de.jreality.geometry.SphereUtility;
import de.jreality.scene.Appearance;
import de.jreality.scene.SceneGraphComponent;
import de.jreality.shader.CommonAttributes;
import de.jreality.util.SceneGraphUtility;

public class TestPerformance extends Assignment {

	@Override
	public SceneGraphComponent getContent() {
		SceneGraphComponent world = SceneGraphUtility.createFullSceneGraphComponent("world");
		world.setGeometry(SphereUtility.tessellatedIcosahedronSphere(5));
		Appearance ap = world.getAppearance();
		ap.setAttribute(CommonAttributes.FACE_DRAW, false);
		return world;
	}
	public static void main(String[] args) {
		new TestPerformance().display();
	}

}
