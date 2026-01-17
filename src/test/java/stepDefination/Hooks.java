package stepDefination;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	//hooks are use to set preconditon and post condition data in cucumber framwork
@Before("@DeletePlace")
public void beforescenario() throws IOException {
	//write a code that will give you place id
	//excecute this only when place id is null
	
	StepDefination m=new StepDefination();
	if(StepDefination.place_Id==null) {
	m.add_place_payload_with("Noida", "hindi", "Rohit");
	m.the_user_calls_with_a_post_http_request("AddPlaceAPI", "POST");
	m.verify_place_id_created_map_to_using("Rohit", "GetPlaceAPI");
}
}}
