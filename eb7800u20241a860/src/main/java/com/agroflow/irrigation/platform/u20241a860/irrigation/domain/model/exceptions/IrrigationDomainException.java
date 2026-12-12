package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.exceptions;

public abstract class IrrigationDomainException extends RuntimeException {
    protected IrrigationDomainException(String message) {
        super(message);
    }
}
