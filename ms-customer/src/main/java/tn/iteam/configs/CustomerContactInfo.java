package tn.iteam.configs;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "customers")
public record CustomerContactInfo(String message,
                                  Map<String, String> contactDetails,
                                  List<String> onCallSupport) {
}
