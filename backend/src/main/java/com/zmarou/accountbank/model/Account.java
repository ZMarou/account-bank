package com.zmarou.accountbank.model;

import javax.persistence.Entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Account extends GenericAccount{
	
	private double amountOverdraft;

}
