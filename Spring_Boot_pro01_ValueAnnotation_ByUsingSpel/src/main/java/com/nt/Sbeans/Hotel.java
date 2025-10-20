package com.nt.Sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("hotel")
public class Hotel {
	@Value("195489")
	private Integer hotelId;
	@Value("${hotel.name}")
	private String hotelName;
	@Value("${hotel.addr}")
	private String hoteladdr;
	@Value("${hotel.contractNo}")
	private String contractNo;
	@Value("${hotel.customerName}")
	private String cuStomerName;
	@Value("#{menu.dosaPrice+menu.EdlyPrice}")
	private Float billAmount;

	@Value("${os.name}")
	private String osName;

	@Value("${user.name}")
	private String WindowsUserName;

	@Value("${Path}")
	private String pathData;

	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + ", hotelName=" + hotelName + ", hoteladdr=" + hoteladdr + ", contractNo="
				+ contractNo + ", cuStomerName=" + cuStomerName + ", billAmount=" + billAmount + ", osName=" + osName
				+ ", WindowsUserName=" + WindowsUserName + ", pathData=" + pathData + "]";
	}

}
