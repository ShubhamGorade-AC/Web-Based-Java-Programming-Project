package com.sbproject.safejourney.Exception;

public class LimitExceededException extends RuntimeException {
	public LimitExceededException(String message) {
        super(message);
    }

}
