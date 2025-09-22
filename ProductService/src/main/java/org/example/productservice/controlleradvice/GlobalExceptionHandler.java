package org.example.productservice.controlleradvice;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.dtos.ExecptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
   @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ExecptionDto> handleArithmeticException() {
       ExecptionDto execptionDto = new ExecptionDto();
       execptionDto.setMessage("Arithmetic Exception");
       execptionDto.setSolution("Please check the arithmetic operation");

       ResponseEntity<ExecptionDto> responseEntity = new ResponseEntity<>(execptionDto, HttpStatus.FORBIDDEN);
       return responseEntity;
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> handleNullPointerException() {
        ResponseEntity<String> responseEntity = new ResponseEntity<>("Null Pointer Exeption", HttpStatus.BAD_REQUEST);
        return responseEntity;
    }

    public ResponseEntity<String> handleArrayIndexOfBoundException() {
        ResponseEntity<String> responseEntity = new ResponseEntity<>("ArrayIndexOfBoundException ", HttpStatus.NOT_FOUND);
        return responseEntity;
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ExecptionDto> handleProductNotFoundException(ProductNotFoundException exception) {
        ExecptionDto execptionDto = new ExecptionDto();
        execptionDto.setMessage(exception.getMessage());
        execptionDto.setSolution("Please check the product id");

        ResponseEntity<ExecptionDto> responseEntity = new ResponseEntity<>(execptionDto, HttpStatus.NOT_FOUND);
        return responseEntity;
    }

}
