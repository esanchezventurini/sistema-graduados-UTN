package org.sistema.graduados.graduados_backend.exception;

import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.exception.Benefit.BenefitNotFoundException;
import org.sistema.graduados.graduados_backend.exception.Chat.ChatRoomNotFoundException;
import org.sistema.graduados.graduados_backend.exception.Comment.CommentNotFoundException;
import org.sistema.graduados.graduados_backend.exception.Community.*;
import org.sistema.graduados.graduados_backend.exception.Post.*;
import org.sistema.graduados.graduados_backend.exception.Comment.ErrorAddingCommentException;
import org.sistema.graduados.graduados_backend.exception.Comment.ErrorDeletingCommentException;
import org.sistema.graduados.graduados_backend.exception.Comment.ErrorEditingCommentException;
import org.sistema.graduados.graduados_backend.exception.Event.DateOfEventIncorrectException;
import org.sistema.graduados.graduados_backend.exception.Like.ErrorLikingException;
import org.sistema.graduados.graduados_backend.exception.Like.ErrorUnlikingException;
import org.sistema.graduados.graduados_backend.exception.QR.FailToGenerateQRException;
import org.sistema.graduados.graduados_backend.exception.Token.TokenNoFoundException;
import org.sistema.graduados.graduados_backend.exception.User.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ExceptionHandlerManagement {

    @ExceptionHandler(value = NewConfigNoAdminException.class)
    public ResponseEntity<ErrorMessage> handleNewConfigNoAdminException(NewConfigNoAdminException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(403).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(403)).body(errorMessage);
    }

    @ExceptionHandler(value = NoPostFindByUserException.class)
    public ResponseEntity<ErrorMessage> handleNoPostFindByUserException(NoPostFindByUserException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = UserNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleUserNotFoundException(UserNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = ChatRoomNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleChatRoomNotFoundException(ChatRoomNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = CommunityNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleCommunityNotFoundException(CommunityNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = UserAlreadyCommunityMemberException.class)
    public ResponseEntity<ErrorMessage> handleUserAlreadyCommunityMemberException(UserAlreadyCommunityMemberException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = NotACommunityMemberException.class)
    public ResponseEntity<ErrorMessage> handleNotACommunityMemberException(NotACommunityMemberException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = NotACommunityAdminException.class)
    public ResponseEntity<ErrorMessage> handleNotACommunityAdminException(NotACommunityAdminException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = NotTheCommunityFounderException.class)
    public ResponseEntity<ErrorMessage> handleNotTheCommunityFounderException(NotTheCommunityFounderException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = PostAlreadyApproveException.class)
    public ResponseEntity<ErrorMessage> handlePostAlreadyApproveException(PostAlreadyApproveException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = PostAlreadyRejectException.class)
    public ResponseEntity<ErrorMessage> handlePostAlreadyRejectException(PostAlreadyRejectException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = ErrorLikingException.class)
    public ResponseEntity<ErrorMessage> handleErrorLikingException(ErrorLikingException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = ErrorUnlikingException.class)
    public ResponseEntity<ErrorMessage> handleErrorUnlikingException(ErrorUnlikingException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = ErrorAddingCommentException.class)
    public ResponseEntity<ErrorMessage> handleErrorAddingCommentException(ErrorAddingCommentException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = ErrorEditingCommentException.class)
    public ResponseEntity<ErrorMessage> handleErrorEditingCommentException(ErrorEditingCommentException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = ErrorDeletingCommentException.class)
    public ResponseEntity<ErrorMessage> handleErrorDeletingCommentException(ErrorDeletingCommentException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = DateOfEventIncorrectException.class)
    public ResponseEntity<ErrorMessage> handleDateOfEventIncorrectException(DateOfEventIncorrectException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(400).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(400)).body(errorMessage);
    }

    @ExceptionHandler(value = PostNotFoundException.class)
    public ResponseEntity<ErrorMessage> handlePostNotFoundException(PostNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = UserUnauthorizedException.class)
    public ResponseEntity<ErrorMessage> handleUserUnauthorizedException(UserUnauthorizedException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(401).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(401)).body(errorMessage);
    }

    @ExceptionHandler(value = CommentNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleCommentNotFoundException(CommentNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = BenefitNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleBenefitNotFoundException(BenefitNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = CantGetTokenAccessLinkedinException.class)
    public ResponseEntity<ErrorMessage> handleCantGetTokenAccessLinkedinException(CantGetTokenAccessLinkedinException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(500).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(500)).body(errorMessage);
    }

    @ExceptionHandler(value = TokenNoFoundException.class)
    public ResponseEntity<ErrorMessage> handleTokenNoFoundException(TokenNoFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }

    @ExceptionHandler(value = CantGetLinkedinUserException.class)
    public ResponseEntity<ErrorMessage> handleCantGetLinkedinUserException(CantGetLinkedinUserException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(500).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(500)).body(errorMessage);
    }

    @ExceptionHandler(value = UserAlreadyExistsException.class)
    public ResponseEntity<ErrorMessage> handleUserAlreadyExistsException(UserAlreadyExistsException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(409).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(409)).body(errorMessage);
    }

    @ExceptionHandler(value = UserIsAlreadyApproveException.class)
    public ResponseEntity<ErrorMessage> handleUserIsAlreadyApproveException(UserIsAlreadyApproveException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(409).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(409)).body(errorMessage);
    }

    @ExceptionHandler(value = FailToGenerateQRException.class)
    public ResponseEntity<ErrorMessage> handleFailToGenerateQRException(FailToGenerateQRException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(500).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(500)).body(errorMessage);
    }

    @ExceptionHandler(value = EducationHistoryNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleEducationHistoryNotFoundException(EducationHistoryNotFoundException e) {
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.valueOf(404).toString(), e.getMessage());
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(404)).body(errorMessage);
    }
}
