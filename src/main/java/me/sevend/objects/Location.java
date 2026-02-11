package me.sevend.objects;

import com.hypixel.hytale.math.vector.Vector3d;

/**
 * Represents a world location with position and rotation.
 *
 * <p>This class is a lightweight, immutable wrapper used throughout
 * the jbuild plugin to store locations independently of live
 * Hytale entities.
 *
 * <p>It supports:
 * <ul>
 *     <li>Serialization to and from strings (config-friendly)</li>
 *     <li>Construction from Hytale {@link Vector3d}</li>
 *     <li>Precise position (x, y, z)</li>
 *     <li>Rotation (yaw, pitch)</li>
 * </ul>
 *
 * <p>Common use cases:
 * <ul>
 *     <li>Player spawn points</li>
 *     <li>Waiting lobby location</li>
 *     <li>Gold drop locations</li>
 *     <li>Teleport destinations</li>
 * </ul>
 */
public class Location {

    /** World identifier this location belongs to */
    private final String world;

    /** X coordinate */
    private final Double x;

    /** Y coordinate */
    private final Double y;

    /** Z coordinate */
    private final Double z;

    /** Horizontal rotation */
    private final Float yaw;

    /** Vertical rotation */
    private final Float pitch;

    /**
     * Creates a new location with full position and rotation data.
     *
     * @param world World name or UUID string
     * @param x     X coordinate
     * @param y     Y coordinate
     * @param z     Z coordinate
     * @param yaw   Yaw rotation
     * @param pitch Pitch rotation
     */
    public Location(String world, Double x, Double y, Double z, Float yaw, Float pitch) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    /**
     * Creates a location from a serialized string.
     *
     * <p>Expected format:
     * <pre>
     * world,x,y,z,yaw,pitch
     * </pre>
     *
     * <p>This constructor is mainly used for reading locations
     * from configuration files.
     *
     * @param s Serialized location string
     * @throws NumberFormatException if values cannot be parsed
     * @throws ArrayIndexOutOfBoundsException if the format is invalid
     */
    public Location(String s) {
        String[] split = s.split(",");
        this.world = split[0];
        this.x = Double.parseDouble(split[1]);
        this.y = Double.parseDouble(split[2]);
        this.z = Double.parseDouble(split[3]);
        this.yaw = Float.parseFloat(split[4]);
        this.pitch = Float.parseFloat(split[5]);
    }

    /**
     * Creates a location from a Hytale {@link Vector3d}.
     *
     * <p>Yaw and pitch are derived from the vector's float representation.
     *
     * @param world    World name or UUID string
     * @param vector3d Position and rotation vector
     */
    public Location(String world, Vector3d vector3d) {
        this.world = world;
        this.x = vector3d.getX();
        this.y = vector3d.getY();
        this.z = vector3d.getZ();
        this.yaw = vector3d.toVector3f().getYaw();
        this.pitch = vector3d.toVector3f().getPitch();
    }

    /**
     * @return World identifier
     */
    public String getWorld() {
        return world;
    }

    /**
     * @return X coordinate
     */
    public Double getX() {
        return x;
    }

    /**
     * @return Y coordinate
     */
    public Double getY() {
        return y;
    }

    /**
     * @return Z coordinate
     */
    public Double getZ() {
        return z;
    }

    /**
     * @return Yaw rotation
     */
    public Float getYaw() {
        return yaw;
    }

    /**
     * @return Pitch rotation
     */
    public Float getPitch() {
        return pitch;
    }
}