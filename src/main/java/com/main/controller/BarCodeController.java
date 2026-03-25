package com.main.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.google.zxing.NotFoundException;
import com.google.zxing.WriterException;
import com.main.barcode.BarCodeGeneration;

@RestController
public class BarCodeController {

	
	private static final String BAR_CODE_PATH="./src/main/resources/BarCode.png";
	
	
	
	
	@GetMapping("/generatebarcode/{codeText}/{width}/{height}")
	public void generatebarcode(@PathVariable("codeText")String codeText,@PathVariable("width")int width,@PathVariable("height")int height) throws WriterException, IOException
	{
		
		BarCodeGeneration.generateBarCode(codeText, width, height, BAR_CODE_PATH);
		
	}
	
	@GetMapping("/readbarcode")
	public String readbarcode() throws WriterException, IOException, NotFoundException
	{
		
		return BarCodeGeneration.readBarCode(BAR_CODE_PATH);
		
	}	
	
	
}
