package com.Insurify.policy.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum InsuranceType {
	
	AUTO("Auto Insurance"),
	LIFE("Life Insurance"),
	HEALTH("Health Insurance"),
	HOME("Home Insurance");
	
	private final String displayType;

}
