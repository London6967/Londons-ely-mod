import com.london.ely.core.wings.*;
import com.london.ely.core.geom.*;
import com.london.ely.core.fx.RocketStyle;

public class CoreCheck {
    public static void main(String[] args) {
        int cases = 0;
        for (WingStyle style : WingStyle.values()) {
            for (int color = 0; color < 4; color++) {
                WingAnimator animator = new WingAnimator();
                for (boolean flying : new boolean[]{false, true}) {
                    for (int i = 0; i < 60; i++) animator.update(1f / 60, flying, false, false, 1f);
                    WingMesh mesh = WingBuilder.build(style, color, 1f, animator, new Pose());
                    int vertices = 0;
                    for (Mesh layer : new Mesh[]{mesh.solid, mesh.glass, mesh.bright, mesh.glow}) {
                        vertices += layer.vertices;
                        for (int i = 0; i < layer.vertices * Mesh.STRIDE; i++) {
                            if (!Float.isFinite(layer.data[i])) throw new AssertionError(style);
                        }
                    }
                    if (vertices == 0) throw new AssertionError(style);
                    cases++;
                }
            }
        }
        System.out.printf("%d wing styles, %d mesh checks passed, %d rocket styles loaded%n",
                WingStyle.values().length, cases, RocketStyle.values().length);
    }
}
