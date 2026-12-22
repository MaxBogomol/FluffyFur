package mod.maxbogomol.fluffy_fur.client.particle.behavior;

import mod.maxbogomol.fluffy_fur.client.particle.data.GenericParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.data.SpinParticleData;

public class SphereParticleBehaviorBuilder extends ParticleBehaviorBuilder {
    public int longs = 16;
    public int lats = 8;
    public boolean stretch = true;

    public SphereParticleBehaviorBuilder setXSpinData(SpinParticleData xSpinData) {
        this.xSpinData = xSpinData;
        return this;
    }

    public SphereParticleBehaviorBuilder setYSpinData(SpinParticleData ySpinData) {
        this.ySpinData = ySpinData;
        return this;
    }

    public SphereParticleBehaviorBuilder setZSpinData(SpinParticleData zSpinData) {
        this.zSpinData = zSpinData;
        return this;
    }

    public SphereParticleBehaviorBuilder setXOffsetData(GenericParticleData xOffsetData) {
        this.xOffsetData = xOffsetData;
        return this;
    }

    public SphereParticleBehaviorBuilder setYOffsetData(GenericParticleData yOffsetData) {
        this.yOffsetData = yOffsetData;
        return this;
    }

    public SphereParticleBehaviorBuilder setZOffsetData(GenericParticleData zOffsetData) {
        this.zOffsetData = zOffsetData;
        return this;
    }

    public SphereParticleBehaviorBuilder setXScaleData(GenericParticleData xScaleData) {
        this.xScaleData = xScaleData;
        return this;
    }

    public SphereParticleBehaviorBuilder setYScaleData(GenericParticleData yScaleData) {
        this.yScaleData = yScaleData;
        return this;
    }

    public SphereParticleBehaviorBuilder setZScaleData(GenericParticleData zScaleData) {
        this.zScaleData = zScaleData;
        return this;
    }

    public SphereParticleBehaviorBuilder enableSided() {
        return setSided(true);
    }

    public SphereParticleBehaviorBuilder disableSided() {
        return setSided(false);
    }

    public SphereParticleBehaviorBuilder setSided(boolean side) {
        return setFirstSide(side).setSecondSide(side);
    }

    public SphereParticleBehaviorBuilder enableFirstSide() {
        return setFirstSide(true);
    }

    public SphereParticleBehaviorBuilder disableFirstSide() {
        return setFirstSide(false);
    }

    public SphereParticleBehaviorBuilder setFirstSide(boolean side) {
        this.firstSide = side;
        return this;
    }

    public SphereParticleBehaviorBuilder enableSecondSide() {
        return setSecondSide(true);
    }

    public SphereParticleBehaviorBuilder disableSecondSide() {
        return setSecondSide(false);
    }

    public SphereParticleBehaviorBuilder setSecondSide(boolean side) {
        this.secondSide = side;
        return this;
    }

    public SphereParticleBehaviorBuilder setSide(boolean firstSide, boolean secondSide) {
        return setFirstSide(firstSide).setSecondSide(secondSide);
    }

    public SphereParticleBehaviorBuilder enableCamera() {
        return setCamera(true);
    }

    public SphereParticleBehaviorBuilder disableCamera() {
        return setCamera(false);
    }

    public SphereParticleBehaviorBuilder setCamera(boolean camera) {
        this.camera = camera;
        return this;
    }

    public SphereParticleBehaviorBuilder setCameraRotation(boolean xRotCam, boolean yRotCam) {
        this.xRotCam = xRotCam;
        this.yRotCam = yRotCam;
        return this;
    }

    public SphereParticleBehaviorBuilder setSphereSize(int longs, int lats) {
        this.longs = longs;
        this.lats = lats;
        return this;
    }

    public SphereParticleBehaviorBuilder setSphereSize(int longs) {
        this.longs = longs;
        this.lats = longs;
        return this;
    }

    public SphereParticleBehaviorBuilder enableStretch() {
        return setStretch(true);
    }

    public SphereParticleBehaviorBuilder disableStretch() {
        return setStretch(false);
    }

    public SphereParticleBehaviorBuilder setStretch(boolean stretch) {
        this.stretch = stretch;
        return this;
    }

    public SphereParticleBehavior build() {
        SphereParticleBehavior behavior = new SphereParticleBehavior();
        behavior.setSpinData(xSpinData, ySpinData, zSpinData);
        behavior.setOffsetData(xOffsetData, yOffsetData, zOffsetData);
        behavior.setScaleData(xScaleData, yScaleData, zScaleData);
        behavior.setSides(firstSide, secondSide);
        behavior.setCamera(camera, xRotCam, yRotCam);
        behavior.setSphere(longs, lats, stretch);
        return behavior;
    }
}
