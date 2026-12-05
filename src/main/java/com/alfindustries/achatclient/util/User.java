package com.alfindustries.achatclient.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/**
 * User object to hold client information
 * @param id ID generated when client first connected
 * @param properties Any custom properties to attach to the client
 */
public record User(String id, JsonObject properties) {
    /**
     * Returns a new {@link User} object with updated id and old properties
     * @param id Updated id
     */
    public User updateId(String id) {
        return new User(id, this.properties);
    }

    /**
     * Adds custom property to client
     * @param property Property name to add
     * @param value Property data to add, must be of type {@link String}, {@link Boolean}, {@link Number}, {@link Character}, or {@link JsonElement}
     * @throws IllegalArgumentException If value isn't a valid type
     */
    public void addProperty(String property, Object value) throws IllegalArgumentException {
        switch (value) {
            case String s -> properties.addProperty(property, s);
            case Boolean b -> properties.addProperty(property, b);
            case Number number -> properties.addProperty(property, number);
            case Character c -> properties.addProperty(property, c);
            case JsonElement jsonElement -> properties.add(property, jsonElement);
            case null, default ->
                    throw new IllegalArgumentException("Invalid Object. Must be of type: String, Boolean, Number, or Character");
        }
    }

    /**
     * Remove property
     * @param property Name of property
     */
    public void removeProperty(String property) {
        properties.remove(property);
    }

    /**
     * Checks if User has a property
     * @param property Name of property
     * @return If User has property
     */
    public boolean has(String property) {
        return properties.has(property);
    }

    /**
     * Gets User property data
     * @param property Name of property
     * @return Data in property as {@link JsonElement}
     */
    public JsonElement get(String property) {
        return properties.get(property);
    }

    /**
     * Gets User property data as boolean
     * @param property Name of property
     * @return Data in property as boolean
     */
    public boolean getAsBoolean(String property) {
        return properties.get(property).getAsBoolean();
    }

    /**
     * Gets User property data as byte
     * @param property Name of property
     * @return Data in property as byte
     */
    public byte getAsByte(String property) {
        return properties.get(property).getAsByte();
    }

    /**
     * Gets User property data as double
     * @param property Name of property
     * @return Data in property as double
     */
    public double getAsDouble(String property) {
        return properties.get(property).getAsDouble();
    }

    /**
     * Gets User property data as float
     * @param property Name of property
     * @return Data in property as float
     */
    public float getAsFloat(String property) {
        return properties.get(property).getAsFloat();
    }

    /**
     * Gets User property data as integer
     * @param property Name of property
     * @return Data in property as integer
     */
    public int getAsInt(String property) {
        return properties.get(property).getAsInt();
    }

    /**
     * Gets User property data as long
     * @param property Name of property
     * @return Data in property as long
     */
    public long getAsLong(String property) {
        return properties.get(property).getAsLong();
    }

    /**
     * Gets User property data as Number
     * @param property Name of property
     * @return Data in property as {@link Number}
     */
    public Number getAsNumber(String property) {
        return properties.get(property).getAsNumber();
    }

    /**
     * Gets User property data as short
     * @param property Name of property
     * @return Data in property as short
     */
    public short getAsShort(String property) {
        return properties.get(property).getAsShort();
    }

    /**
     * Gets User property data as String
     * @param property Name of property
     * @return Data in property as {@link String}
     */
    public String getAsString(String property) {
        return properties.get(property).getAsString();
    }

    /**
     * Gets User property data as JsonObject
     * @param property Name of property
     * @return Data in property as {@link JsonObject}
     */
    public JsonObject getAsJsonObject(String property) {
        return properties.get(property).getAsJsonObject();
    }

    /**
     * Checks if property is a {@link JsonObject}
     * @param property Name of property
     * @return If property is a {@link JsonObject}
     */
    public boolean isJsonObject(String property) {
        return properties.get(property).isJsonObject();
    }
}

