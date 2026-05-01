package org.pooya.commonsvc.dto;

import lombok.Builder;
import lombok.Data;
import org.pooya.commonsvc.model.entity.Configuration;

@Data
@Builder
public class ConfigurationDTO {
    private Long id;
    private String key;
    private String value;
    private String unit;
    private boolean active;

    // متد کمکی برای تبدیل از Entity به DTO
    public static ConfigurationDTO from(Configuration entity) {
        return builder()
                .id(entity.getId())
                .key(entity.getKey())
                .value(entity.getValue())
                .unit(entity.getUnit())
                .active(entity.isActive())
                .build();
    }

    // متد کمکی برای تبدیل به Entity
    public Configuration toEntity() {
        return Configuration.builder()
                .id(this.id)
                .key(this.key)
                .value(this.value)
                .unit(this.unit)
                .active(this.active)
                .build();
    }
}
