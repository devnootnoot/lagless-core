package me.nootnoot.registry;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Registry {

    RegistryType type();
    String commandName() default "";

    String[] aliases() default {};

}
