package edu.bbte.idde.prim2283.web.util;

import edu.bbte.idde.prim2283.service.TokenService;
import edu.bbte.idde.prim2283.web.config.FeatureConfig;
import org.springframework.stereotype.Component;

public class LoadData {

    private FeatureConfig featureConfig;
    private TokenService tokenService;


    public LoadData(FeatureConfig featureConfig) {
        this.featureConfig = featureConfig;
    }

    String isEnabledIns = featureConfig.getIsEnabledInsert();

    /*if (isEnabledIns.equals("yes"))
    {
        tokenService.load();
    }*/
}
