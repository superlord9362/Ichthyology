package fuffles.ichthyology.init.brain;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.entity.ai.sensing.AdvancedNearestItemSensor;
import fuffles.ichthyology.init.RegistryRelay;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.sensing.SensorType;

public class ModSensorTypes
{
    public static final RegistryRelay<SensorType<?>> REGISTRY = new RegistryRelay<>(Registries.SENSOR_TYPE, Ichthyology::id);

    public static final SensorType<AdvancedNearestItemSensor> ADVANCED_NEAREST_ITEMS = REGISTRY.register("advanced_nearest_items", new SensorType<>(AdvancedNearestItemSensor::new));
}