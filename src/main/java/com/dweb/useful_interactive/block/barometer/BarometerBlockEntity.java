package com.dweb.useful_interactive.block.barometer;

import org.jspecify.annotations.Nullable;

import com.dweb.useful_interactive.registry.blockentites.ModBlockEntites;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.WeatherData;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

@SuppressWarnings("null")
public class BarometerBlockEntity extends BlockEntity {

    public enum WeatherIcon {
        SUN(0, "sun"),
        CLOUDS(1, "clouds"),
        RAIN(2, "rain"),
        SNOW(3, "snow"),
        STORM(4, "storm");

        public final int id;
        public final String textureName;

        WeatherIcon(int id, String textureName) {
            this.id = id;
            this.textureName = textureName;
        }

        public static WeatherIcon byId(int id) {
            for (WeatherIcon icon : values()) {
                if (icon.id == id) return icon;
            }
            return SUN;
        }
    }

    private WeatherIcon currentWeather = WeatherIcon.SUN;
    private WeatherIcon nextWeather = WeatherIcon.CLOUDS;
    private float chargeProgress = 0.0f;

    private int trackedCycleMax = 0;
    private int lastStateHash = -1;

    public BarometerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntites.BAROMETER_ENTITY_TYPE, pos, state);
    }

    public WeatherIcon getCurrentWeather() {
        return currentWeather;
    }

    public WeatherIcon getNextWeather() {
        return nextWeather;
    }

    public float getChargeProgress() {
        return chargeProgress;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, BarometerBlockEntity be) {
        if (level.isClientSide() || !(level instanceof ServerLevel serverLevel)) {
            return;
        }

        if (level.getGameTime() % 20L != 0L) {
            return;
        }

        WeatherData weatherData = serverLevel.getWeatherData();
        //if (weatherData == null) return;
        

        boolean isSnowBiome = level.getBiome(pos).value().getPrecipitationAt(pos, level.getSeaLevel()) == Biome.Precipitation.SNOW;
        WeatherIcon precipIcon = isSnowBiome ? WeatherIcon.SNOW : WeatherIcon.RAIN;

        int clearTime = weatherData.getClearWeatherTime();
        int rainTime = weatherData.getRainTime();
        int thunderTime = weatherData.getThunderTime();

        WeatherIcon detectedCurrent;
        WeatherIcon detectedNext;
        int remainingTicks;
        int stateKey;

        if (serverLevel.isThundering()) {
            detectedCurrent = WeatherIcon.STORM;
            detectedNext = precipIcon;
            remainingTicks = thunderTime;
            stateKey = 3;
        } else if (serverLevel.isRaining()) {
            detectedCurrent = precipIcon;
            if (thunderTime > 0 && thunderTime < rainTime) {
                detectedNext = WeatherIcon.STORM;
                remainingTicks = thunderTime;
                stateKey = 21;
            } else {
                detectedNext = WeatherIcon.SUN;
                remainingTicks = rainTime;
                stateKey = 20;
            }
        } else {
            detectedCurrent = WeatherIcon.SUN;
            remainingTicks = clearTime > 0 ? clearTime : rainTime;
            detectedNext = (remainingTicks > 0 && remainingTicks <= 2400) ? WeatherIcon.CLOUDS : precipIcon;
            stateKey = 1;
        }

        if (stateKey != be.lastStateHash || remainingTicks > be.trackedCycleMax) {
            be.lastStateHash = stateKey;
            be.trackedCycleMax = Math.max(remainingTicks, 1);
        }

        float progress = 1.0f - ((float) remainingTicks / (float) be.trackedCycleMax);
        progress = Math.clamp(progress, 0.0f, 1.0f);

        if (be.currentWeather != detectedCurrent
                || be.nextWeather != detectedNext
                || Math.abs(be.chargeProgress - progress) >= 0.01f) {
            be.currentWeather = detectedCurrent;
            be.nextWeather = detectedNext;
            be.chargeProgress = progress;
            be.setChanged();
            level.sendBlockUpdated(pos, state, state, Block.UPDATE_CLIENTS);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("CurrentWeather", this.currentWeather.id);
        output.putInt("NextWeather", this.nextWeather.id);
        output.putFloat("ChargeProgress", this.chargeProgress);
        output.putInt("TrackedCycleMax", this.trackedCycleMax);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.currentWeather = WeatherIcon.byId(input.getIntOr("CurrentWeather", 0));
        this.nextWeather = WeatherIcon.byId(input.getIntOr("NextWeather", 1));
        this.chargeProgress = input.getFloatOr("ChargeProgress", 0.0f);
        this.trackedCycleMax = input.getIntOr("TrackedCycleMax", 0);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
