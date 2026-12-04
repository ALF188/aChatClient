package com.alfindustries.achatclient.util.AChatClient.Sessions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public record User(String id, JsonObject properties) {
    public User updateId(String id) {
        return new User(id, this.properties);
    }

    public void addProperty(String property, Object value) throws IllegalArgumentException {
        if (value instanceof String) {
            properties.addProperty(property, (String) value);
        } else if (value instanceof Boolean) {
            properties.addProperty(property, (Boolean) value);
        } else if (value instanceof Number) {
            properties.addProperty(property, (Number) value);
        } else if (value instanceof Character) {
            properties.addProperty(property, (Character) value);
        } else {
            throw new IllegalArgumentException("Invalid Object. Must be of type: String, Boolean, Number, or Character");
        }
    }

    public void removeProperty(String property) {
        properties.remove(property);
    }

    public boolean has(String property) {
        return properties.has(property);
    }

    public JsonElement get(String property) {
        return properties.get(property);
    }

    public boolean getAsBoolean(String property) {
        return properties.get(property).getAsBoolean();
    }

    public byte getAsByte(String property) {
        return properties.get(property).getAsByte();
    }

    public double getAsDouble(String property) {
        return properties.get(property).getAsDouble();
    }

    public float getAsFloat(String property) {
        return properties.get(property).getAsFloat();
    }

    public int getAsInt(String property) {
        return properties.get(property).getAsInt();
    }

    public long getAsLong(String property) {
        return properties.get(property).getAsLong();
    }

    public Number getAsNumber(String property) {
        return properties.get(property).getAsNumber();
    }

    public short getAsShort(String property) {
        return properties.get(property).getAsShort();
    }

    public String getAsString(String property) {
        return properties.get(property).getAsString();
    }

    public JsonObject getAsJsonObject(String property) {
        return properties.get(property).getAsJsonObject();
    }

    public boolean isJsonObject(String property) {
        return properties.get(property).isJsonObject();
    }
}

