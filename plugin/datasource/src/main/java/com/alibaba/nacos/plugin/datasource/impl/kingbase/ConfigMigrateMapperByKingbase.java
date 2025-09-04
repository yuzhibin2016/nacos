package com.alibaba.nacos.plugin.datasource.impl.kingbase;

import com.alibaba.nacos.plugin.datasource.constants.DataSourceConstant;
import com.alibaba.nacos.plugin.datasource.mapper.ConfigMigrateMapper;

public class ConfigMigrateMapperByKingbase extends AbstractKingbaseMapper implements ConfigMigrateMapper {

    @Override
    public String getDataSource() {
        return DataSourceConstant.KINGBASE;
    }

}
