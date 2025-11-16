package me.nootnoot.registry;

import lombok.*;

public enum RegistryType {

	COMMAND("Command"),
	LISTENER("Listener");

	@Getter private final String name;

	RegistryType(String name){
		this.name = name;
	}


}
