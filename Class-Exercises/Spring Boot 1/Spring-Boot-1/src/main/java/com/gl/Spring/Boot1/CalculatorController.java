package com.gl.Spring.Boot1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

public class CalculatorController {

    @GetMapping("/add")
    public ResponseEntity<String> add(@RequestParam int a, @RequestParam int b) {
        int ans = a + b;
        return ResponseEntity.status(HttpStatus.OK).body("Addition Result: " + ans);
    }

    @GetMapping("/sub")
    public ResponseEntity<String> sub(@RequestParam int a, @RequestParam int b) {
        int ans = a - b;
        return ResponseEntity.status(HttpStatus.OK).body("Subtraction Result: " + ans);
    }

    @GetMapping("/mul/{a}/{b}")
    public ResponseEntity<String> mul(@PathVariable int a, @PathVariable int b) {
        int ans = a * b;
        return ResponseEntity.status(HttpStatus.OK).body("Multiplication Result: " + ans);
    }

    @GetMapping("/div")
    public ResponseEntity<String> div(@RequestParam int a, @RequestParam int b) {
        if (b == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Division by zero is not allowed!");
        }
        int ans = a / b;
        return ResponseEntity.status(HttpStatus.OK).body("Division Result: " + ans);
    }

    @GetMapping("/mod")
    public ResponseEntity<String> mod(@RequestParam int a, @RequestParam int b) {
        if (b == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Modulus by zero is not allowed!");
        }
        int ans = a % b;
        return ResponseEntity.status(HttpStatus.OK).body("Modulus Result: " + ans);
    }

    @GetMapping("/pow")
    public ResponseEntity<String> pow(@RequestParam int a, @RequestParam int b) {
        double ans = Math.pow(a, b);
        return ResponseEntity.status(HttpStatus.OK).body("Power Result: " + ans);
    }
    
    @GetMapping("/loginuser")
    
    public ResponseEntity<String> loginUser(@RequestBody LoginRequest logininfo){
    	if("admin".equals(logininfo.getUsername()) && "12345".equals(logininfo.getPassword())) {
    		return ResponseEntity.status(HttpStatus.OK).body("Login success");
    	}
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(logininfo.getUsername());
    
    }
}
