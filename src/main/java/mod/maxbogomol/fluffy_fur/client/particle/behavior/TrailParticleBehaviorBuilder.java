package mod.maxbogomol.fluffy_fur.client.particle.behavior;

import mod.maxbogomol.fluffy_fur.client.particle.data.ColorParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.data.GenericParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.data.SpinParticleData;
import mod.maxbogomol.fluffy_fur.client.particle.options.GenericParticleOptions;

import java.util.function.Function;

public class TrailParticleBehaviorBuilder extends ParticleBehaviorBuilder {
    public ColorParticleData colorData = GenericParticleOptions.DEFAULT_COLOR;
    public GenericParticleData transparencyData = GenericParticleOptions.DEFAULT_GENERIC;
    public boolean secondColor = false;
    public int trailSize = 10;
    public Function<Float, Float> widthFunc = (f) -> f;

    public TrailParticleBehaviorBuilder setXSpinData(SpinParticleData xSpinData) {
        this.xSpinData = xSpinData;
        return this;
    }

    public TrailParticleBehaviorBuilder setYSpinData(SpinParticleData ySpinData) {
        this.ySpinData = ySpinData;
        return this;
    }

    public TrailParticleBehaviorBuilder setZSpinData(SpinParticleData zSpinData) {
        this.zSpinData = zSpinData;
        return this;
    }

    public TrailParticleBehaviorBuilder setXOffsetData(GenericParticleData xOffsetData) {
        this.xOffsetData = xOffsetData;
        return this;
    }

    public TrailParticleBehaviorBuilder setYOffsetData(GenericParticleData yOffsetData) {
        this.yOffsetData = yOffsetData;
        return this;
    }

    public TrailParticleBehaviorBuilder setZOffsetData(GenericParticleData zOffsetData) {
        this.zOffsetData = zOffsetData;
        return this;
    }

    public TrailParticleBehaviorBuilder setXScaleData(GenericParticleData xScaleData) {
        this.xScaleData = xScaleData;
        return this;
    }

    public TrailParticleBehaviorBuilder setYScaleData(GenericParticleData yScaleData) {
        this.yScaleData = yScaleData;
        return this;
    }

    public TrailParticleBehaviorBuilder setZScaleData(GenericParticleData zScaleData) {
        this.zScaleData = zScaleData;
        return this;
    }

    public TrailParticleBehaviorBuilder enableSided() {
        return setSided(true);
    }

    public TrailParticleBehaviorBuilder disableSided() {
        return setSided(false);
    }

    public TrailParticleBehaviorBuilder setSided(boolean side) {
        return setFirstSide(side).setSecondSide(side);
    }

    public TrailParticleBehaviorBuilder enableFirstSide() {
        return setFirstSide(true);
    }

    public TrailParticleBehaviorBuilder disableFirstSide() {
        return setFirstSide(false);
    }

    public TrailParticleBehaviorBuilder setFirstSide(boolean side) {
        this.firstSide = side;
        return this;
    }

    public TrailParticleBehaviorBuilder enableSecondSide() {
        return setSecondSide(true);
    }

    public TrailParticleBehaviorBuilder disableSecondSide() {
        return setSecondSide(false);
    }

    public TrailParticleBehaviorBuilder setSecondSide(boolean side) {
        this.secondSide = side;
        return this;
    }

    public TrailParticleBehaviorBuilder setSide(boolean firstSide, boolean secondSide) {
        return setFirstSide(firstSide).setSecondSide(secondSide);
    }

    public TrailParticleBehaviorBuilder enableCamera() {
        return setCamera(true);
    }

    public TrailParticleBehaviorBuilder disableCamera() {
        return setCamera(false);
    }

    public TrailParticleBehaviorBuilder setCamera(boolean camera) {
        this.camera = camera;
        return this;
    }

    public TrailParticleBehaviorBuilder setCameraRotation(boolean xRotCam, boolean yRotCam) {
        this.xRotCam = xRotCam;
        this.yRotCam = yRotCam;
        return this;
    }

    public TrailParticleBehaviorBuilder setColorData(ColorParticleData colorData) {
        this.colorData = colorData;
        return this;
    }

    public TrailParticleBehaviorBuilder setTransparencyData(GenericParticleData transparencyData) {
        this.transparencyData = transparencyData;
        return this;
    }

    public TrailParticleBehaviorBuilder enableSecondColor() {
        return setSecondColor(true);
    }

    public TrailParticleBehaviorBuilder disableSecondColor() {
        return setSecondColor(false);
    }

    public TrailParticleBehaviorBuilder setSecondColor(boolean secondColor) {
        this.secondColor = secondColor;
        return this;
    }

    public TrailParticleBehaviorBuilder setTrailSize(int trailSize) {
        this.trailSize = trailSize;
        return this;
    }

    public TrailParticleBehaviorBuilder setWidthFunction( Function<Float, Float> widthFunc) {
        this.widthFunc = widthFunc;
        return this;
    }

    public TrailParticleBehavior build() {
        TrailParticleBehavior behavior = new TrailParticleBehavior();
        behavior.setSpinData(xSpinData, ySpinData, zSpinData);
        behavior.setOffsetData(xOffsetData, yOffsetData, zOffsetData);
        behavior.setScaleData(xScaleData, yScaleData, zScaleData);
        behavior.setSides(firstSide, secondSide);
        behavior.setCamera(camera, xRotCam, yRotCam);
        behavior.setColorData(colorData);
        behavior.setTransparencyData(transparencyData);
        behavior.setSecondColor(secondColor);
        behavior.setTrailSize(trailSize);
        behavior.setWidthFunc(widthFunc);
        return behavior;
    }
}
