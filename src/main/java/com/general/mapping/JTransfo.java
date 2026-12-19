package com.general.mapping;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/**
 * Convertisseur DTO <-> entité, remplaçant minimal de la lib jtransfo (abandonnée, incompatible avec Spring 7).
 * <p>
 * La classe cible est donnée par {@link DomainClass} sur la classe source. Les champs de même nom et de type
 * compatible sont copiés, sauf ceux marqués {@link NotMapped} d'un côté ou de l'autre.
 */
public class JTransfo {

	public Object convert(Object source) {
		if (source == null) {
			return null;
		}
		DomainClass domainClass = source.getClass().getAnnotation(DomainClass.class);
		if (domainClass == null) {
			throw new IllegalArgumentException("Pas de @DomainClass sur " + source.getClass().getName());
		}
		try {
			Class<?> targetClass = Class.forName(domainClass.value());
			Object target = targetClass.getDeclaredConstructor().newInstance();
			copy(source, target);
			return target;
		} catch (ReflectiveOperationException e) {
			throw new IllegalStateException("Conversion impossible de " + source.getClass().getName()
					+ " vers " + domainClass.value(), e);
		}
	}

	private static void copy(Object source, Object target) throws IllegalAccessException {
		Map<String, Field> targetFields = fields(target.getClass());
		for (Field sourceField : fields(source.getClass()).values()) {
			Field targetField = targetFields.get(sourceField.getName());
			if (targetField == null || sourceField.isAnnotationPresent(NotMapped.class)
					|| targetField.isAnnotationPresent(NotMapped.class)
					|| !wrap(targetField.getType()).isAssignableFrom(wrap(sourceField.getType()))) {
				continue;
			}
			Object value = sourceField.get(source);
			if (value == null && targetField.getType().isPrimitive()) {
				continue;
			}
			targetField.set(target, value);
		}
	}

	private static Map<String, Field> fields(Class<?> type) {
		Map<String, Field> result = new HashMap<>();
		for (Class<?> c = type; c != null && c != Object.class; c = c.getSuperclass()) {
			for (Field f : c.getDeclaredFields()) {
				if (!Modifier.isStatic(f.getModifiers()) && !result.containsKey(f.getName())) {
					f.setAccessible(true);
					result.put(f.getName(), f);
				}
			}
		}
		return result;
	}

	private static Class<?> wrap(Class<?> type) {
		if (!type.isPrimitive()) {
			return type;
		}
		if (type == int.class) return Integer.class;
		if (type == long.class) return Long.class;
		if (type == boolean.class) return Boolean.class;
		if (type == double.class) return Double.class;
		if (type == float.class) return Float.class;
		if (type == short.class) return Short.class;
		if (type == byte.class) return Byte.class;
		return Character.class;
	}
}
