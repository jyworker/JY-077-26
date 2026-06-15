package com.github.yildizmy.common;

/**
 * Keeps all message keys in one place.
 */
public final class MessageKeys {

    private MessageKeys() {
        throw new UnsupportedOperationException();
    }

    // info messages
    public static final String INFO_USER_LOGIN = "info.user.login";
    public static final String INFO_USER_CREATED = "info.user.created";
    public static final String INFO_WALLET_CREATED = "info.wallet.created";
    public static final String INFO_TRANSACTION_CREATED = "info.transaction.created";
    public static final String INFO_WALLET_UPDATED = "info.wallet.updated";
    public static final String INFO_WALLET_DELETED = "info.wallet.deleted";
    public static final String INFO_WALLET_BALANCE_UPDATED = "info.wallet.balance.updated";
    public static final String INFO_WALLET_BALANCES_UPDATED = "info.wallet.balances.updated";

    // approval info messages
    public static final String INFO_APPROVAL_REQUEST_CREATED = "info.approval.request.created";
    public static final String INFO_APPROVAL_AUTO_APPROVED = "info.approval.auto.approved";
    public static final String INFO_APPROVAL_FIRST_APPROVED = "info.approval.first.approved";
    public static final String INFO_APPROVAL_SECOND_APPROVED = "info.approval.second.approved";
    public static final String INFO_APPROVAL_APPROVED = "info.approval.approved";
    public static final String INFO_APPROVAL_REJECTED = "info.approval.rejected";
    public static final String INFO_APPROVAL_CANCELLED = "info.approval.cancelled";
    public static final String INFO_APPROVAL_EXPIRED = "info.approval.expired";

    // exception messages
    public static final String ERROR_UNKNOWN = "error.unknown";
    public static final String ERROR_UNAUTHORIZED = "error.unauthorized";
    public static final String ERROR_UNAUTHORIZED_DETAILS = "error.unauthorized.details";
    public static final String ERROR_AUTH_SETUP = "error.auth.setup";
    public static final String ERROR_USERNAME_NOT_FOUND = "error.username.not.found";
    public static final String ERROR_JWT_INVALID_SIGNATURE = "error.jwt.invalid.signature";
    public static final String ERROR_JWT_INVALID_TOKEN = "error.jwt.invalid.token";
    public static final String ERROR_JWT_EXPIRED = "error.jwt.expired";
    public static final String ERROR_JWT_UNSUPPORTED = "error.jwt.unsupported";
    public static final String ERROR_JWT_EMPTY_CLAIMS = "error.jwt.empty.claims";
    public static final String ERROR_VALIDATION = "error.validation";
    public static final String ERROR_METHOD_ARGUMENT = "error.method.argument";
    public static final String ERROR_FIELD_VALIDATION = "error.field.validation";
    public static final String ERROR_ALREADY_EXISTS = "error.already.exists";
    public static final String ERROR_USERNAME_EXISTS = "error.username.exists";
    public static final String ERROR_EMAIL_EXISTS = "error.email.exists";
    public static final String ERROR_WALLET_IBAN_EXISTS = "error.wallet.iban.exists";
    public static final String ERROR_WALLET_NAME_EXISTS = "error.wallet.name.exists";
    public static final String ERROR_NOT_FOUND = "error.not.found";
    public static final String ERROR_NO_RECORDS = "error.no.records";
    public static final String ERROR_WALLET_NOT_FOUND = "error.wallet.not.found";
    public static final String ERROR_TRANSACTION_NOT_FOUND = "error.transaction.not.found";
    public static final String ERROR_INSUFFICIENT_FUNDS = "error.insufficient.funds";

    // approval exception messages
    public static final String ERROR_APPROVAL_REQUEST_NOT_FOUND = "error.approval.request.not.found";
    public static final String ERROR_APPROVAL_INVALID_STATUS = "error.approval.invalid.status";
    public static final String ERROR_APPROVAL_EXPIRED = "error.approval.expired";
    public static final String ERROR_APPROVAL_SELF_APPROVAL = "error.approval.self.approval";
    public static final String ERROR_APPROVAL_DUPLICATE_APPROVER = "error.approval.duplicate.approver";
    public static final String ERROR_APPROVAL_CANNOT_CANCEL = "error.approval.cannot.cancel";
    public static final String ERROR_APPROVAL_CANCEL_NOT_AUTHORIZED = "error.approval.cancel.not.authorized";
}
