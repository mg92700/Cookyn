package com.general.mapping;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Champ copié tel quel (même nom, type compatible) entre le DTO et l'entité.
 * Remplace com.general.mapping.MappedBy.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface MappedBy {
}
