package caio.portfolio.design_pattern.observer_example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import caio.portfolio.design_pattern.observer_example.service.Alert;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class ObserverController {

	private final Alert alert;
	
	@GetMapping
	public void observerTest(@RequestParam String msg){
		alert.sendAlert(msg);
	}
}