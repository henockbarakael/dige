package org.epstesige.models;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

public class FormUtils {
    public static String getString(Map<String, Object> map, String key) {
        if (map == null || key == null) return null;
        Object value = map.get(key);
        return value != null ? value.toString() : null;
    }

    public static Long getLong(Map<String, Object> map, String key) {
        String value = getString(map, key);
        if (value == null) return null;
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }


    public static Double getDouble(Map<String, Object> map, String key) {
        String value = getString(map, key);
        if (value == null) return null;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Boolean getBoolean(Map<String, Object> map, String key) {
        String value = getString(map, key);
        return value != null ? Boolean.parseBoolean(value) : null;
    }

    public static Integer getInteger(Map<String, Object> map, String key) {
        String value = getString(map, key);
        if (value == null) return null;
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static void setIfPresent(Object entity, String fieldName, String value) {
        if (value == null || entity == null || fieldName == null) return;
        try {
            String camelCaseField = toCamelCase(fieldName);
            String setterName = "set" + capitalize(camelCaseField);
            Method setter = entity.getClass().getMethod(setterName, String.class);
            setter.invoke(entity, value);
        } catch (Exception e) {
            System.err.println("⚠️ Impossible d'appeler le setter pour : " + fieldName + " → " + e.getMessage());
        }
    }

    public static void setIfPresent(Object entity, String fieldName, Integer value) {
        if (value == null || entity == null || fieldName == null) return;
        try {
            String camelCaseField = toCamelCase(fieldName);
            String setterName = "set" + capitalize(camelCaseField);
            Method setter = entity.getClass().getMethod(setterName, Integer.class);
            setter.invoke(entity, value);
        } catch (Exception e) {
            System.err.println("⚠️ Impossible d'appeler le setter pour : " + fieldName + " → " + e.getMessage());
        }
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    private static String toCamelCase(String str) {
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = false;
        for (char c : str.toCharArray()) {
            if (c == '_') {
                capitalizeNext = true;
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    @SuppressWarnings("unchecked")
    public static List<Map<String, Object>> getListOfMap(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value instanceof List<?>) {
            try {
                return (List<Map<String, Object>>) value;
            } catch (ClassCastException e) {
                System.err.println("⚠️ Erreur de cast dans getListOfMap pour la clé : " + key);
                return null;
            }
        }
        return null;
    }
}
