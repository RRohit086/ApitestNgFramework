package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlace;
import pojo.Location;

public class TestDataBuild {
//this class is responsible to build data for testing
	public AddPlace addPlacePayload(String address,String language,String name) {
		AddPlace  p = new AddPlace();
			p.setAccuracy(50);
			p.setAddress(address);
			p.setLanguage(language);
			p.setPhone_number("(+91) 983 893 3937");
			p.setWebsite("https://rahulshettyacademy.com");
			p.setName(name);

			List<String> types = new ArrayList<>();
			types.add("shoe park");
			types.add("shop");
			p.setTypes(types);

			Location location = new Location();
			location.setLat(-38.383494);
			location.setLng(33.427362);
			p.setLocation(location);
			return p;
	}
	public String deletedataPayload(String place_Id) {
		return "{\r\n"
				+ "    \"place_id\":\""+place_Id+"\"\r\n"
				+ "}";
	}
}
