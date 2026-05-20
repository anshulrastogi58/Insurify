package com.Insurify.policy.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PolicyStatus {
	
	ACTIVE("Active"), PENDING("Pending Approval"), EXPIRED("Expired"), CANCELLED("Cancelled"), LAPSED("Lapse due to Non-payment");
	
	private final String displayName;

}
