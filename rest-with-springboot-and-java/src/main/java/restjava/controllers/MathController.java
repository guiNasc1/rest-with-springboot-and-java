package restjava.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import restjava.exception.UnsupportedMathOperationException;

import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/math")
public class MathController {

    private static final String template = "Sum = %s!";

    private final AtomicLong counter = new AtomicLong();

    // https://localhost:8080/math/sum/3/5
    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(@PathVariable("numberOne") String numberOne,
                      @PathVariable("numberTwo") String numberTwo ) throws Exception {
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a numeric value");
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    private Double convertToDouble(String numberOne) {
        if(numberOne == null || numberOne.isEmpty()) throw new UnsupportedMathOperationException("Please set a numeric value");
        return Double.parseDouble(numberOne);
    }

    private boolean isNumeric(String strumber){
        if(strumber == null || strumber.isEmpty()) return false;
            String number = strumber.replace(",", "."); //R$5,00
        return (number.matches("[-+]?[0-9]*\\.?[0-9]+"));
    }

    // https://localhost:8080/math/substraction/3/5
    // https://localhost:8080/math/division/3/5

}
