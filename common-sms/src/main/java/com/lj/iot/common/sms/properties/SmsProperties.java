package com.lj.iot.common.sms.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "sms.ali")
public class SmsProperties {

    private String accessKeyId;
    private String accessKeySecret;
    private String regionId;
    private String domain = "xxx.xxx.com";

    private String signName = "奥美家智能电器";
    private String sendCodeKey = "xx";
    private String sendHelpKey = "xxx";
}
