package mod.maxbogomol.fluffy_fur.client.particle.behavior;

import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.maxbogomol.fluffy_fur.client.particle.GenericParticle;
import mod.maxbogomol.fluffy_fur.client.particle.behavior.component.ParticleBehaviorComponent;
import mod.maxbogomol.fluffy_fur.client.particle.data.GenericParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.data.SpinParticleData;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Random;

public class ParticleBehavior {
    public static final Random random = new Random();

    public SpinParticleData xSpinData;
    public SpinParticleData ySpinData;
    public SpinParticleData zSpinData;

    public GenericParticleData xOffsetData;
    public GenericParticleData yOffsetData;
    public GenericParticleData zOffsetData;

    public GenericParticleData xScaleData;
    public GenericParticleData yScaleData;
    public GenericParticleData zScaleData;

    public boolean firstSide;
    public boolean secondSide;
    public boolean camera;
    public boolean xRotCam;
    public boolean yRotCam;

    public void setSpinData(SpinParticleData xSpinData, SpinParticleData ySpinData, SpinParticleData zSpinData) {
        this.xSpinData = xSpinData;
        this.ySpinData = ySpinData;
        this.zSpinData = zSpinData;
    }

    public void setOffsetData(GenericParticleData xOffsetData, GenericParticleData yOffsetData, GenericParticleData zOffsetData) {
        this.xOffsetData = xOffsetData;
        this.yOffsetData = yOffsetData;
        this.zOffsetData = zOffsetData;
    }

    public void setScaleData(GenericParticleData xScaleData, GenericParticleData yScaleData, GenericParticleData zScaleData) {
        this.xScaleData = xScaleData;
        this.yScaleData = yScaleData;
        this.zScaleData = zScaleData;
    }

    public void setSides(boolean firstSide, boolean secondSide) {
        this.firstSide = firstSide;
        this.secondSide = secondSide;
    }

    public void setCamera(boolean camera, boolean xRotCam, boolean yRotCam) {
        this.camera = camera;
        this.xRotCam = xRotCam;
        this.yRotCam = yRotCam;
    }

    public ParticleBehavior copy() {
        ParticleBehavior behavior = new ParticleBehavior();
        behavior.setSpinData(xSpinData, ySpinData, zSpinData);
        behavior.setOffsetData(xOffsetData, yOffsetData, zOffsetData);
        behavior.setScaleData(xScaleData, yScaleData, zScaleData);
        behavior.setSides(firstSide, secondSide);
        behavior.setCamera(camera, xRotCam, yRotCam);
        return behavior;
    }

    public static ParticleBehaviorBuilder create() {
        return new ParticleBehaviorBuilder();
    }

    public ParticleBehaviorComponent getComponent() {
        return new ParticleBehaviorComponent();
    }

    public void init(GenericParticle particle) {
        particle.behaviorComponent = getComponent();
        ParticleBehaviorComponent component = particle.behaviorComponent;

        //Roll
        component.xRoll = xSpinData.spinOffset + xSpinData.startingValue;
        component.randomXSpin = (GenericParticle.pickRandomValue(0, xSpinData.rsp1, xSpinData.rsp2));
        if (random.nextBoolean()) component.randomXSpin = -component.randomXSpin;
        component.xRoll = component.xRoll + GenericParticle.pickRandomRollValue(0, xSpinData.rso1, xSpinData.rso2);

        component.yRoll = ySpinData.spinOffset + ySpinData.startingValue;
        component.randomYSpin = (GenericParticle.pickRandomValue(0, ySpinData.rsp1, ySpinData.rsp2));
        if (random.nextBoolean()) component.randomYSpin = -component.randomYSpin;
        component.yRoll = component.yRoll + GenericParticle.pickRandomRollValue(0, ySpinData.rso1, ySpinData.rso2);

        component.zRoll = zSpinData.spinOffset + zSpinData.startingValue;
        component.randomZSpin = (GenericParticle.pickRandomValue(0, zSpinData.rsp1, zSpinData.rsp2));
        if (random.nextBoolean()) component.randomZSpin = -component.randomZSpin;
        component.zRoll = component.zRoll + GenericParticle.pickRandomRollValue(0, zSpinData.rso1, zSpinData.rso2);

        component.srx = GenericParticle.pickRandomValue(xSpinData.startingValue, xSpinData.rs1, xSpinData.rs2);
        component.mrx = GenericParticle.pickRandomValue(xSpinData.middleValue, xSpinData.rm1, xSpinData.rm2);
        component.erx = GenericParticle.pickRandomValue(xSpinData.endingValue, xSpinData.re1, xSpinData.re2);

        component.sry = GenericParticle.pickRandomValue(ySpinData.startingValue, ySpinData.rs1, ySpinData.rs2);
        component.mry = GenericParticle.pickRandomValue(ySpinData.middleValue, ySpinData.rm1, ySpinData.rm2);
        component.ery = GenericParticle.pickRandomValue(ySpinData.endingValue, ySpinData.re1, ySpinData.re2);

        component.srz = GenericParticle.pickRandomValue(zSpinData.startingValue, zSpinData.rs1, zSpinData.rs2);
        component.mrz = GenericParticle.pickRandomValue(zSpinData.middleValue, zSpinData.rm1, zSpinData.rm2);
        component.erz = GenericParticle.pickRandomValue(zSpinData.endingValue, zSpinData.re1, zSpinData.re2);

        //Offset
        component.sox = GenericParticle.pickRandomValue(xOffsetData.startingValue, xOffsetData.rs1, xOffsetData.rs2);
        component.mox = GenericParticle.pickRandomValue(xOffsetData.middleValue, xOffsetData.rm1, xOffsetData.rm2);
        component.eox = GenericParticle.pickRandomValue(xOffsetData.endingValue, xOffsetData.re1, xOffsetData.re2);

        component.soy = GenericParticle.pickRandomValue(yOffsetData.startingValue, yOffsetData.rs1, yOffsetData.rs2);
        component.moy = GenericParticle.pickRandomValue(yOffsetData.middleValue, yOffsetData.rm1, yOffsetData.rm2);
        component.eoy = GenericParticle.pickRandomValue(yOffsetData.endingValue, yOffsetData.re1, yOffsetData.re2);

        component.soz = GenericParticle.pickRandomValue(zOffsetData.startingValue, zOffsetData.rs1, zOffsetData.rs2);
        component.moz = GenericParticle.pickRandomValue(zOffsetData.middleValue, zOffsetData.rm1, zOffsetData.rm2);
        component.eoz = GenericParticle.pickRandomValue(zOffsetData.endingValue, zOffsetData.re1, zOffsetData.re2);

        //Scale
        component.ssx = GenericParticle.pickRandomValue(xScaleData.startingValue, xScaleData.rs1, xScaleData.rs2);
        component.msx = GenericParticle.pickRandomValue(xScaleData.middleValue, xScaleData.rm1, xScaleData.rm2);
        component.esx = GenericParticle.pickRandomValue(xScaleData.endingValue, xScaleData.re1, xScaleData.re2);

        component.ssy = GenericParticle.pickRandomValue(yScaleData.startingValue, yScaleData.rs1, yScaleData.rs2);
        component.msy = GenericParticle.pickRandomValue(yScaleData.middleValue, yScaleData.rm1, yScaleData.rm2);
        component.esy = GenericParticle.pickRandomValue(yScaleData.endingValue, yScaleData.re1, yScaleData.re2);

        component.ssz = GenericParticle.pickRandomValue(zScaleData.startingValue, zScaleData.rs1, zScaleData.rs2);
        component.msz = GenericParticle.pickRandomValue(zScaleData.middleValue, zScaleData.rm1, zScaleData.rm2);
        component.esz = GenericParticle.pickRandomValue(zScaleData.endingValue, zScaleData.re1, zScaleData.re2);
    }

    public void updateTraits(GenericParticle particle) {
        ParticleBehaviorComponent component = particle.behaviorComponent;

        //Roll
        component.xORoll = component.xRoll;
        component.xRoll = component.xRoll + xSpinData.getValue(particle.age, particle.lifetime, component.srx, component.mrx, component.erx) + component.randomXSpin;

        component.yORoll = component.yRoll;
        component.yRoll = component.yRoll + ySpinData.getValue(particle.age, particle.lifetime, component.sry, component.mry, component.ery) + component.randomYSpin;

        component.zORoll = component.zRoll;
        component.zRoll = component.zRoll + zSpinData.getValue(particle.age, particle.lifetime, component.srz, component.mrz, component.erz) + component.randomZSpin;

        //Offset
        component.xOffset = xOffsetData.getValue(particle.age, particle.lifetime, component.sox, component.mox, component.eox);
        component.yOffset = yOffsetData.getValue(particle.age, particle.lifetime, component.soy, component.moy, component.eoy);
        component.zOffset = zOffsetData.getValue(particle.age, particle.lifetime, component.soz, component.moz, component.eoz);

        //Scale
        component.xScale = xScaleData.getValue(particle.age, particle.lifetime, component.ssx, component.msx, component.esx);
        component.yScale = yScaleData.getValue(particle.age, particle.lifetime, component.ssy, component.msy, component.esy);
        component.zScale = zScaleData.getValue(particle.age, particle.lifetime, component.ssz, component.msz, component.esz);
    }

    public void updateRenderTraits(GenericParticle particle, float partialTicks) {
        ParticleBehaviorComponent component = particle.behaviorComponent;
        float time = particle.age + partialTicks;

        //Offset
        component.xOffset = xOffsetData.getValue(time, particle.lifetime, component.sox, component.mox, component.eox);
        component.yOffset = yOffsetData.getValue(time, particle.lifetime, component.soy, component.moy, component.eoy);
        component.zOffset = zOffsetData.getValue(time, particle.lifetime, component.soz, component.moz, component.eoz);

        //Scale
        component.xScale = xScaleData.getValue(time, particle.lifetime, component.ssx, component.msx, component.esx);
        component.yScale = yScaleData.getValue(time, particle.lifetime, component.ssy, component.msy, component.esy);
        component.zScale = zScaleData.getValue(time, particle.lifetime, component.ssz, component.msz, component.esz);
    }

    public void render(GenericParticle particle, VertexConsumer vertexConsumer, Camera renderInfo, float partialTicks) {
        ParticleBehaviorComponent component = particle.behaviorComponent;

        if (particle.shouldRenderTraits) updateRenderTraits(particle, partialTicks);

        Vec3 pos = getPosition(particle, renderInfo, partialTicks);
        Quaternionf quaternionf = getRotate(particle, renderInfo, partialTicks);

        Vector3f[] avector3f = getQuad(particle, renderInfo, partialTicks);
        float f3 = particle.getQuadSize(partialTicks);

        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.mul(component.xScale, component.yScale, component.zScale);
            vector3f.add(component.xOffset, component.yOffset, component.zOffset);
            vector3f.rotate(quaternionf);
            vector3f.mul(f3);
            vector3f.add((float) pos.x(), (float) pos.y(), (float) pos.z());
        }

        float u0 = particle.getU0();
        float u1 = particle.getU1();
        float v0 = particle.getV0();
        float v1 = particle.getV1();
        int light = particle.getLightColor(partialTicks);

        if (firstSide) {
            vertexConsumer.vertex(avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).uv(u1, v1).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
            vertexConsumer.vertex(avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).uv(u1, v0).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
            vertexConsumer.vertex(avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).uv(u0, v0).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
            vertexConsumer.vertex(avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).uv(u0, v1).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
        }

        if (secondSide) {
            vertexConsumer.vertex(avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).uv(u1, v1).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
            vertexConsumer.vertex(avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).uv(u1, v0).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
            vertexConsumer.vertex(avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).uv(u0, v0).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
            vertexConsumer.vertex(avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).uv(u0, v1).color(particle.rCol, particle.gCol, particle.bCol, particle.alpha).uv2(light).endVertex();
        }
    }

    public Vec3 getPosition(GenericParticle particle, Camera renderInfo, float partialTicks) {
        Vec3 vec3 = renderInfo.getPosition();
        float x = (float) (Mth.lerp(partialTicks, particle.xo, particle.x) - vec3.x());
        float y = (float) (Mth.lerp(partialTicks, particle.yo, particle.y) - vec3.y());
        float z = (float) (Mth.lerp(partialTicks, particle.zo, particle.z) - vec3.z());
        return new Vec3(x, y, z);
    }

    public Quaternionf getRotate(GenericParticle particle, Camera renderInfo, float partialTicks) {
        Quaternionf quaternionf = new Quaternionf();
        if (camera) {
            float x = xRotCam ? renderInfo.getXRot() : 0;
            float y = yRotCam ? renderInfo.getYRot() : 0;
            quaternionf.rotationYXZ(-y * ((float)Math.PI / 180F), x * ((float)Math.PI / 180F), 0.0F);
        }

        ParticleBehaviorComponent component = particle.behaviorComponent;
        quaternionf.rotateX(Mth.lerp(partialTicks, component.xORoll, component.xRoll));
        quaternionf.rotateY(Mth.lerp(partialTicks, component.yORoll, component.yRoll));
        quaternionf.rotateZ(Mth.lerp(partialTicks, component.zORoll, component.zRoll));

        if (particle.roll != 0.0F) {
            quaternionf.rotateY(Mth.lerp(partialTicks, particle.oRoll, particle.roll));
        }

        return quaternionf;
    }

    public Vector3f[] getQuad(GenericParticle particle, Camera renderInfo, float partialTicks) {
        return new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)};
    }
}
