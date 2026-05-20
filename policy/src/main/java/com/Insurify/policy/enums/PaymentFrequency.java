package com.Insurify.policy.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PaymentFrequency {
	
	MONTHLY("Monthly"),
	QUATERLY("Quaterly"),
	ANNUALY("Annually");
	
	private final String displayFrequency;

}
