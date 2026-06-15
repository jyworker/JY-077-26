package com.github.yildizmy.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Data
@Configuration
@ConfigurationProperties(prefix = "app.approval")
public class ApprovalProperties {

    private BigDecimal autoApprovalThreshold = new BigDecimal("1000.00");
    private BigDecimal dualApprovalThreshold = new BigDecimal("10000.00");
    private int expirationHours = 24;
}
