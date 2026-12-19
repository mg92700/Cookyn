package com.general.mapping;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Indique la classe associée (DTO ou entité) vers laquelle {@link JTransfo#convert(Object)} convertit.
 * Remplace com.general.mapping.DomainClass (lib jtransfo abandonnée, incompatible avec Spring 7).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface DomainClass {
	String value();
}
