package com.Minh.CauHinhapllicationproperties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class CauHinhapllicationpropertiesApplication {

	@Value("${khoahoc.ten}")
	private String ten ;

	@Value("${khoahoc.huongdan}")
	private String huongdan ;

	@Value("${khoahoc.website}")
	private String website ;


	public static void main(String[] args) {
		SpringApplication.run(CauHinhapllicationpropertiesApplication.class, args);
	}

	@GetMapping("/")
	public String index(){
		return "Xin Chao Minh";
	}

	@GetMapping("/inf")
	public String inf(){
		return "Ten : " + ten + " Huongdan  :" + huongdan + " Website : " + website;
	}


}
