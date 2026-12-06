package com.food.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;


@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	@ExceptionHandler(exception = Exception.class)
	public ResponseEntity<String> handleExc(Exception ex){
		System.out.println(ex);
		log.error("An error occured pls check... {}", ex.getMessage(), ex);
		return ResponseEntity.internalServerError().body("Internal Server error, we are working on it...");
	}
	
	@ExceptionHandler(exception = EmailAlreadyExistsException.class)
	public ResponseEntity<String> handleEmailExists(EmailAlreadyExistsException ex) {
//		System.out.println(ex);
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = PhoneAlreadyExistsException.class)
	public ResponseEntity<String> handlePhoneExists(PhoneAlreadyExistsException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>>handle(MethodArgumentNotValidException ex){
		
		Map<String, String> errors = new HashMap<String, String>();
		
		ex.getBindingResult()
		  .getFieldErrors()
		  .forEach(error-> errors.put(error.getField(), error.getDefaultMessage()));
		
		return ResponseEntity.badRequest().body(errors);
//		return ResponseEntity.badRequest().body("Validation Failed");
	}

	@ExceptionHandler(exception = UserNotFoundException.class)
	public ResponseEntity<String> handleUserNotFound(UserNotFoundException ex){
		
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = FoodNotFoundException.class)
	public ResponseEntity<String> handleFoodNotFound(FoodNotFoundException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = NotEnoughFoodAvailableException.class)
	public ResponseEntity<String> handleNotEnoughFoodAvailable(NotEnoughFoodAvailableException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = FoodUnavailableException.class)
	public ResponseEntity<String> handleFoodUnavailable(FoodUnavailableException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = FoodClaimNotFoundException.class)
	public ResponseEntity<String> handleFoodClaimNotFound(FoodClaimNotFoundException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = FoodListingNotFoundException.class)
	public ResponseEntity<String> handleFoodListingNotFound(FoodListingNotFoundException ex){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = InvalidClaimStateException.class)
	public ResponseEntity<String> handleInvalidClaimState(InvalidClaimStateException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = ObjectOptimisticLockingFailureException.class)
	public ResponseEntity<String> handleOptimisticsLock(ObjectOptimisticLockingFailureException ex){
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body("Someone else modified this food listing. Please try again.");
	}
	
	@ExceptionHandler(exception = InvalidCredentialsException.class)
	public ResponseEntity<String> handleInvalidCredential(InvalidCredentialsException ex){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = InvalidTokenException.class)
	public ResponseEntity<String> handleInvalidToken(InvalidTokenException ex){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED) 
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = TokenExpiredException.class)
	public ResponseEntity<String> handleTokenExpired(TokenExpiredException ex){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED) 
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = SortArgumentException.class)
	public ResponseEntity<String> handleSortArgument(SortArgumentException ex){
		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE) 
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = LocationArgumentException.class)
	public ResponseEntity<String> locationArgument(LocationArgumentException ex){
		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = UnauthorizedException.class)
	public ResponseEntity<String> unauthorized(UnauthorizedException ex){
		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = RoleAlreadyAssignedException.class)
	public ResponseEntity<String> roleAlreadyAssigned(RoleAlreadyAssignedException ex){
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = RoleRequestAlreadyPendingException.class)
	public ResponseEntity<String> roleRequestAlreadyPending(RoleRequestAlreadyPendingException ex){
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = InvalidRoleRequestException.class)
	public ResponseEntity<String> invalidRoleRequest(InvalidRoleRequestException ex){
		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = RoleRequestNotFoundException.class)
	public ResponseEntity<String> roleRequestNotFound(RoleRequestNotFoundException ex){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = RoleRequestNotPendingException.class)
	public ResponseEntity<String> roleRequestNotPending(RoleRequestNotPendingException ex){
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = NgoVerificationAlreadyExistsException.class)
	public ResponseEntity<String> roleRequestNotPending(NgoVerificationAlreadyExistsException ex){
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = InvalidFoodSearchCriteriaException.class)
	public ResponseEntity<String> handleInvalidFoodSearchCriteriaException(InvalidFoodSearchCriteriaException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(exception = FoodAiServiceException.class)
	public ResponseEntity<String> handleFoodAiServiceException(FoodAiServiceException ex){
		return ResponseEntity
				.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body(ex.getMessage());
	}
	
	
}
