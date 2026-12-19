package com.svalero.stockcontrol.util;

import com.google.gson.Gson;
import com.svalero.stockcontrol.domain.ErrorResponse;

import okhttp3.ResponseBody;
import retrofit2.Response;

public class ErrorUtils {

    public static String getErrorMessage(Response<?> response) {
        try (ResponseBody errorBody = response.errorBody()) {
            if (errorBody != null) {
                ErrorResponse error = new Gson().fromJson(errorBody.charStream(), ErrorResponse.class);
                if (error != null && error.getErrorMessage() != null) {
                    String message = error.getErrorMessage();
                    if (error.getErrors() != null && !error.getErrors().isEmpty()) {
                        message += ": " + String.join(", ", error.getErrors().values());
                    }
                    return message;
                }
            }
        } catch (Exception e) {
            // The body is not an ErrorResponse: use the generic message below
        }
        return "Error " + response.code();
    }
}
