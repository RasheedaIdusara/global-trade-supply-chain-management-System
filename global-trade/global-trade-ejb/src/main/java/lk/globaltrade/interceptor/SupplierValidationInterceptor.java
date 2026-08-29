package lk.globaltrade.interceptor;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import lk.globaltrade.annotation.SupplierValidation;
import lk.globaltrade.entity.Supplier;

@SupplierValidation
@Interceptor
public class SupplierValidationInterceptor {

    @AroundInvoke
    public Object validate(InvocationContext context) throws Exception {
        Object[] parameters = context.getParameters();

        if (parameters.length < 4) {
            return context.proceed();
        }

        String companyName =
                (String) parameters[0];

        String email =
                (String) parameters[1];

        String contact =
                (String) parameters[2];

        int countryId =
                (Integer) parameters[3];


        // =========================================
        // Company Name Validation
        // =========================================

        if (companyName == null ||
                companyName.isBlank()) {

            throw new IllegalArgumentException(
                    "Supplier company name is required."
            );
        }


        // =========================================
        // Email Validation
        // =========================================

        if (email == null ||
                email.isBlank()) {

            throw new IllegalArgumentException(
                    "Supplier email is required."
            );
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new IllegalArgumentException(
                    "Invalid supplier email."
            );
        }


        // =========================================
        // Contact Validation
        // =========================================

        if (contact == null ||
                contact.isBlank()) {

            throw new IllegalArgumentException(
                    "Supplier contact number is required."
            );
        }

        if (!contact.matches(
                "^[+0-9][0-9\\s-]{7,19}$")) {

            throw new IllegalArgumentException(
                    "Invalid supplier contact number."
            );
        }


        // =========================================
        // Country Validation
        // =========================================

        if (countryId <= 0) {

            throw new IllegalArgumentException(
                    "Valid supplier country is required."
            );
        }


        // =========================================
        // Validation Passed
        // =========================================

        return context.proceed();
    }

}
