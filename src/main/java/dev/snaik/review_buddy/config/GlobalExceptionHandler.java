package dev.snaik.review_buddy.config;

import dev.snaik.review_buddy.shared.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
class GlobalExceptionHandler {
    private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    ModelAndView handle(ResourceNotFoundException e) {
        // our own message, written for the user
        return errorView("error/404", HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    ModelAndView handle(AccessDeniedException e) {
        return errorView("error/403", HttpStatus.FORBIDDEN, null);
    }

    @ExceptionHandler(Exception.class)
    ModelAndView handle(Exception e) {
        // details go to the log only; the page shows a generic message
        LOG.error("Unhandled exception", e);
        return errorView("error/500", HttpStatus.INTERNAL_SERVER_ERROR, null);
    }

    private static ModelAndView errorView(String viewName, HttpStatus httpStatus, String message) {
        var modelAndView = new ModelAndView(viewName);
        if (message != null) {
            modelAndView.addObject("message", message);
        }
        modelAndView.setStatus(httpStatus);
        return modelAndView;
    }
}
