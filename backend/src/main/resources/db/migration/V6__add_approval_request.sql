CREATE SEQUENCE IF NOT EXISTS approval_request_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE approval_request
(
    id                  BIGINT                      NOT NULL,
    reference_number    UUID                        NOT NULL,
    action_type         VARCHAR(30)                 NOT NULL,
    amount              DECIMAL                     NOT NULL,
    description         VARCHAR(50),
    from_wallet_iban    VARCHAR(34),
    to_wallet_iban      VARCHAR(34),
    status              VARCHAR(30)                 NOT NULL,
    requester_id        BIGINT                      NOT NULL,
    first_approver_id   BIGINT,
    second_approver_id  BIGINT,
    created_at          TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    first_approved_at   TIMESTAMP WITHOUT TIME ZONE,
    second_approved_at  TIMESTAMP WITHOUT TIME ZONE,
    completed_at        TIMESTAMP WITHOUT TIME ZONE,
    expires_at          TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    rejection_reason    VARCHAR(255),
    CONSTRAINT pk_approval_request PRIMARY KEY (id)
);

ALTER TABLE approval_request
    ADD CONSTRAINT uc_approval_request_reference_number UNIQUE (reference_number);

ALTER TABLE approval_request
    ADD CONSTRAINT FK_APPROVAL_REQUEST_ON_REQUESTER FOREIGN KEY (requester_id) REFERENCES public."user" (id);

ALTER TABLE approval_request
    ADD CONSTRAINT FK_APPROVAL_REQUEST_ON_FIRST_APPROVER FOREIGN KEY (first_approver_id) REFERENCES public."user" (id);

ALTER TABLE approval_request
    ADD CONSTRAINT FK_APPROVAL_REQUEST_ON_SECOND_APPROVER FOREIGN KEY (second_approver_id) REFERENCES public."user" (id);

CREATE INDEX idx_approval_request_status ON approval_request (status);
CREATE INDEX idx_approval_request_requester ON approval_request (requester_id);
CREATE INDEX idx_approval_request_expires_at ON approval_request (expires_at);
