/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.dao.DuplicateKeyException
 *  org.springframework.http.HttpStatus
 *  org.springframework.stereotype.Controller
 *  org.springframework.web.bind.annotation.ExceptionHandler
 *  org.springframework.web.bind.annotation.ResponseStatus
 *  org.springframework.web.bind.annotation.RestControllerAdvice
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.ApiException;
import com.cornucopia.framework.exception.MicroException;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.framework.exception.ResponseState;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Controller
@RestControllerAdvice
public class GlobalExceptionHandler {
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @ExceptionHandler(value={MicroException.class})
    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseResult microException(MicroException ex) {
        return new ResponseResult(ex.getStatus().getState(), ex.getMessage());
    }

    @ExceptionHandler(value={ApiException.class})
    @ResponseStatus(value=HttpStatus.OK)
    public ResponseResult extException(ApiException ex) {
        return new ResponseResult(ex.getStatus().getState(), ex.getMessage());
    }

    @ExceptionHandler(value={DuplicateKeyException.class})
    @ResponseStatus(value=HttpStatus.OK)
    public ResponseResult duplicateKeyException(DuplicateKeyException ex) {
        this.log.error("\u53d1\u751f\u552f\u4e00\u7d22\u5f15\u5f02\u5e38{}", (Object)ex.getMessage());
        return new ResponseResult(ResponseState.DatabaseDataUnique.getState(), ResponseState.DatabaseDataUnique.getDesc());
    }

    @ExceptionHandler(value={SQLException.class})
    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseResult sqlException(SQLException ex) {
        this.log.error(ex.getMessage(), (Throwable)ex);
        return new ResponseResult(ResponseState.DatabaseException.getState(), ResponseState.DatabaseException.getDesc());
    }

    @ExceptionHandler(value={Exception.class})
    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseResult unknownException(Exception ex) {
        this.log.error(ex.getMessage(), (Throwable)ex);
        return new ResponseResult(500, ex.getMessage());
    }
}

