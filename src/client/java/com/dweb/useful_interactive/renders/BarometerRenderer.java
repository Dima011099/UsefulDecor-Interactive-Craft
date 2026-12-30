package com.dweb.useful_interactive.renders;

import java.util.EnumMap;
import java.util.Map;

import org.joml.Matrix4f;

import com.dweb.useful_interactive.UsefulDecorMod;
import com.dweb.useful_interactive.block.barometer.BarometerBlock;
import com.dweb.useful_interactive.block.barometer.BarometerBlockEntity;
import com.dweb.useful_interactive.block.barometer.BarometerBlockEntity.WeatherIcon;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.phys.Vec3;

@SuppressWarnings("null")
public class BarometerRenderer implements BlockEntityRenderer<BarometerBlockEntity, BarometerRenderer.BarometerRenderState> {

    private static final Map<WeatherIcon, Identifier> WEATHER_TEXTURES = new EnumMap<>(WeatherIcon.class);
    private static final Identifier BATTERY_FILL_TEXTURE = Identifier.fromNamespaceAndPath(
            UsefulDecorMod.MOD_ID, "textures/block/barometer/arrow.png"
    );

    static {
        for (WeatherIcon icon : WeatherIcon.values()) {
            WEATHER_TEXTURES.put(
                    icon,
                    Identifier.fromNamespaceAndPath(UsefulDecorMod.MOD_ID, "textures/block/barometer/" + icon.textureName + ".png")
            );
        }
    }

    public BarometerRenderer(BlockEntityRendererProvider.Context context) {
    }

    public static class BarometerRenderState extends BlockEntityRenderState {
        public WeatherIcon currentWeather = WeatherIcon.SUN;
        public WeatherIcon nextWeather = WeatherIcon.CLOUDS;
        public float chargeProgress = 0.0f;
        public Direction facing = Direction.NORTH;
    }

    @Override
    public BarometerRenderState createRenderState() {
        return new BarometerRenderState();
    }

    @Override
    public void extractRenderState(BarometerBlockEntity entity, BarometerRenderState state, float partialTicks, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPos, crumblingOverlay);

        if (entity.getLevel() == null) {
            return;
        }

        state.facing = entity.getBlockState().getValue(BarometerBlock.FACING);
        state.currentWeather = entity.getCurrentWeather();
        state.nextWeather = entity.getNextWeather();
        state.chargeProgress = entity.getChargeProgress();
    }

    @Override
    public void submit(BarometerRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraRenderState) {
        Identifier leftTex = WEATHER_TEXTURES.get(state.currentWeather);
        Identifier rightTex = WEATHER_TEXTURES.get(state.nextWeather);

        // 1. Левое окошко — текущая погода
        collector.submitCustomGeometry(poseStack, RenderTypes.entityCutout(leftTex), (currentPose, consumer) -> {
            Matrix4f matrix = new Matrix4f(currentPose.pose());
            setupFrontMatrix(matrix, state);
            buildSafeQuad(matrix, consumer, -0.24f, -0.09f, -0.075f, 0.075f, 0.0f, 1.0f, 1.0f, 255, 255, 255, 255);
        });

        // 2. Правое окошко — следующая погода
        collector.submitCustomGeometry(poseStack, RenderTypes.entityCutout(rightTex), (currentPose, consumer) -> {
            Matrix4f matrix = new Matrix4f(currentPose.pose());
            setupFrontMatrix(matrix, state);
            buildSafeQuad(matrix, consumer, 0.09f, 0.24f, -0.075f, 0.075f, 0.0f,1.0f, 1.0f, 255, 255, 255, 255);
        });

        // 3. Центральная шкала-«батарейка»
        if (state.chargeProgress > 0.001f) {
            collector.submitCustomGeometry(poseStack, RenderTypes.entityCutout(BATTERY_FILL_TEXTURE), (currentPose, consumer) -> {
                Matrix4f matrix = new Matrix4f(currentPose.pose());
                setupFrontMatrix(matrix, state);

                // Точный размер центрального выреза: ширина 0.136f (от -0.068f до +0.068f), высота 0.068f (от -0.034f до +0.034f)
                float minX = -0.068f;
                float fullWidth = 0.136f;
                float currentMaxX = minX + (fullWidth * state.chargeProgress);

                float minY = -0.034f;
                float maxY = 0.034f;

                buildSafeQuad(matrix, consumer, minX, currentMaxX, minY, maxY, 0.002f, state.chargeProgress, 1.0f, 255, 255, 255, 255);
            });
        }
    }

    private void setupFrontMatrix(Matrix4f matrix, BarometerRenderState state) {
        matrix.translate(0.5f, 0.5f, 0.5f);
        switch (state.facing) {
            case NORTH -> matrix.rotate(Axis.YP.rotationDegrees(180.0f));
            case WEST -> matrix.rotate(Axis.YP.rotationDegrees(-90.0f));
            case EAST -> matrix.rotate(Axis.YP.rotationDegrees(90.0f));
            default -> { } // SOUTH смотрит на +Z без поворота
        }
        matrix.translate(0.0f, 0.0f, -0.485f);
    }
    
    private void buildSafeQuad(Matrix4f matrix, VertexConsumer consumer,
                               float minX, float maxX, float minY, float maxY,
                               float z, float uFill, float vFill, int r, int g, int b, int a) {
        float vTop = 1.0f - vFill;

        consumer.addVertex(matrix, minX, minY, z).setColor(r, g, b, a).setUv(0f, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightCoordsUtil.FULL_SKY).setNormal(0f, 0f, 1f);
        consumer.addVertex(matrix, maxX, minY, z).setColor(r, g, b, a).setUv(uFill, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightCoordsUtil.FULL_SKY).setNormal(0f, 0f, 1f);
        consumer.addVertex(matrix, maxX, maxY, z).setColor(r, g, b, a).setUv(uFill, vTop).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightCoordsUtil.FULL_SKY).setNormal(0f, 0f, 1f);
        consumer.addVertex(matrix, minX, maxY, z).setColor(r, g, b, a).setUv(0f, vTop).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightCoordsUtil.FULL_SKY).setNormal(0f, 0f, 1f);
    }

}