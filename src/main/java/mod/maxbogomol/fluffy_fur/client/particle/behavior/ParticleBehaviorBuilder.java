package mod.maxbogomol.fluffy_fur.client.particle.behavior;

import mod.maxbogomol.fluffy_fur.client.particle.data.GenericParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.data.SpinParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.options.GenericParticleOptions;

public class ParticleBehaviorBuilder {
    public SpinParticleData xSpinData = GenericParticleOptions.DEFAULT_SPIN;
    public SpinParticleData ySpinData = GenericParticleOptions.DEFAULT_SPIN;
    public SpinParticleData zSpinData = GenericParticleOptions.DEFAULT_SPIN;

    public GenericParticleData xOffsetData = GenericParticleOptions.DEFAULT_GENERIC_ZERO;
    public GenericParticleData yOffsetData = GenericParticleOptions.DEFAULT_GENERIC_ZERO;
    public GenericParticleData zOffsetData = GenericParticleOptions.DEFAULT_GENERIC_ZERO;

    public GenericParticleData xScaleData = GenericParticleOptions.DEFAULT_GENERIC_ONE;
    public GenericParticleData yScaleData = GenericParticleOptions.DEFAULT_GENERIC_ONE;
    public GenericParticleData zScaleData = GenericParticleOptions.DEFAULT_GENERIC_ONE;

    public boolean firstSide = true;
    public boolean secondSide = true;

    public boolean camera = false;
    public boolean xRotCam = true;
    public boolean yRotCam = true;

    public ParticleBehaviorBuilder setXSpinData(SpinParticleData xSpinData) {
        this.xSpinData = xSpinData;
        return this;
    }

    public ParticleBehaviorBuilder setYSpinData(SpinParticleData ySpinData) {
        this.ySpinData = ySpinData;
        return this;
    }

    public ParticleBehaviorBuilder setZSpinData(SpinParticleData zSpinData) {
        this.zSpinData = zSpinData;
        return this;
    }

    public ParticleBehaviorBuilder setXOffsetData(GenericParticleData xOffsetData) {
        this.xOffsetData = xOffsetData;
        return this;
    }

    public ParticleBehaviorBuilder setYOffsetData(GenericParticleData yOffsetData) {
        this.yOffsetData = yOffsetData;
        return this;
    }

    public ParticleBehaviorBuilder setZOffsetData(GenericParticleData zOffsetData) {
        this.zOffsetData = zOffsetData;
        return this;
    }

    public ParticleBehaviorBuilder setXScaleData(GenericParticleData xScaleData) {
        this.xScaleData = xScaleData;
        return this;
    }

    public ParticleBehaviorBuilder setYScaleData(GenericParticleData yScaleData) {
        this.yScaleData = yScaleData;
        return this;
    }

    public ParticleBehaviorBuilder setZScaleData(GenericParticleData zScaleData) {
        this.zScaleData = zScaleData;
        return this;
    }

    public ParticleBehaviorBuilder enableSided() {
        return setSided(true);
    }

    public ParticleBehaviorBuilder disableSided() {
        return setSided(false);
    }

    public ParticleBehaviorBuilder setSided(boolean side) {
        return setFirstSide(side).setSecondSide(side);
    }

    public ParticleBehaviorBuilder enableFirstSide() {
        return setFirstSide(true);
    }

    public ParticleBehaviorBuilder disableFirstSide() {
        return setFirstSide(false);
    }

    public ParticleBehaviorBuilder setFirstSide(boolean side) {
        this.firstSide = side;
        return this;
    }

    public ParticleBehaviorBuilder enableSecondSide() {
        return setSecondSide(true);
    }

    public ParticleBehaviorBuilder disableSecondSide() {
        return setSecondSide(false);
    }

    public ParticleBehaviorBuilder setSecondSide(boolean side) {
        this.secondSide = side;
        return this;
    }

    public ParticleBehaviorBuilder setSide(boolean firstSide, boolean secondSide) {
        return setFirstSide(firstSide).setSecondSide(secondSide);
    }

    public ParticleBehaviorBuilder enableCamera() {
        return setCamera(true);
    }

    public ParticleBehaviorBuilder disableCamera() {
        return setCamera(false);
    }

    public ParticleBehaviorBuilder setCamera(boolean camera) {
        this.camera = camera;
        return this;
    }

    public ParticleBehaviorBuilder setCameraRotation(boolean xRotCam, boolean yRotCam) {
        this.xRotCam = xRotCam;
        this.yRotCam = yRotCam;
        return this;
    }

    public ParticleBehavior build() {
        ParticleBehavior behavior = new ParticleBehavior();
        behavior.setSpinData(xSpinData, ySpinData, zSpinData);
        behavior.setOffsetData(xOffsetData, yOffsetData, zOffsetData);
        behavior.setScaleData(xScaleData, yScaleData, zScaleData);
        behavior.setSides(firstSide, secondSide);
        behavior.setCamera(camera, xRotCam, yRotCam);
        return behavior;
    }
}
