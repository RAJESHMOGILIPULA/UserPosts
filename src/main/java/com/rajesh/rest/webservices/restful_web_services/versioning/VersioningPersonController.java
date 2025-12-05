package com.rajesh.rest.webservices.restful_web_services.versioning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersioningPersonController {
	@GetMapping(path="/v1/person")
	public PersonV1 getFirstVersionPerson() {
		return new PersonV1("Bob Charlie");
	}
	@GetMapping(path="/person/header",headers = "X-API-VERSION=2")
	public PersonV2 getSecondVersionPerson() {
		return new PersonV2(new Name("Bob","Charlie"));
	}
	@GetMapping(path="/person",params = "version=1")
	public PersonV1 getFirstVersionPersonRequestParams() {
		return new PersonV1("Bob Charlie");
	}
	@GetMapping(path="person",params = "version=2")
	public PersonV2 getSecondVersionPersonRequestParams() {
		return new PersonV2(new Name("Bob","Charlie"));
	}
	@GetMapping(path="/person/accept ",produces =  "application/vnd.company.app-v1+json")
	public PersonV2 getSecondVersionPersonAcceptHeader() {
		return new PersonV2(new Name("Bob","Charlie"));
	}
}
