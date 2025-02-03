package edu.bbte.idde.prim2283.web.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeatureConfig {

    @Value("${isEnabledInsert}")
    private String isEnabledInsert;

    public String getIsEnabledInsert() {
        return isEnabledInsert;
    }
}
