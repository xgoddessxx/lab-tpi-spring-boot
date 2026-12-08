package com.example.TPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
public class ConversionController {

    private final ConversionRepository repository;

    public ConversionController(ConversionRepository repository) {
        this.repository = repository;
}
@GetMapping("/api/convert")
public String convertTemperature(@RequestParam double celsius) {
double fahrenheit = (celsius * 9 / 5) + 32;
repository.save(new ConversionRecord(celsius, fahrenheit));
return "Valoarea de " + celsius + " °C este egală cu " + fahrenheit + " °F (salvat în baza de date H2!).";
}
@GetMapping("/api/history")
public List<ConversionRecord> getHistory() {
return repository.findAll();
}
}
