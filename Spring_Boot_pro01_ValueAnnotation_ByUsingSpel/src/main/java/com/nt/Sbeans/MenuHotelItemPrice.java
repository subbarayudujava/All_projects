package com.nt.Sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("menu")
@Data
public class MenuHotelItemPrice {
	@Value("${menu.dosaprice}")
	private Double dosaPrice;

	@Value("${menu.edlyprice}")
	private Double EdlyPrice;

	@Value("${menu.phprice}")
	private Double phPrice;

	@Value("${menu.vpprice}")
	private Double vdPrice;

	@Override
	public String toString() {
		return "MenuHotelItemPrice [dosaPrice=" + dosaPrice + ", EdlyPrice=" + EdlyPrice + ", phPrice=" + phPrice
				+ ", vdPrice=" + vdPrice + "]";
	}

}
