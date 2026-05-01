package org.pooya.transactionsvc.app.service;

import java.util.ArrayList;
import java.util.List;
import org.incn.common.dao.repository.basic.ConfigurationRepository;
import org.incn.common.dao.repository.basic.GuildCategoryRepository;
import org.incn.common.dao.repository.basic.GuildSalesRepository;
import org.incn.common.model.model.dto.ConfigurationDTO;
import org.incn.common.model.model.entity.Configuration;
import org.incn.common.model.model.entity.GuildCategory;
import org.incn.common.model.model.entity.GuildSales;
import org.incn.common.service.api.ConfigurationService;
import org.modelmapper.ModelMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

@Service
public class ConfigurationServiceImpl implements ConfigurationService {
    private final ConfigurationRepository repository;
    private final ModelMapper modelMapper;
    private final GuildSalesRepository guildSalesRepository;
    private final GuildCategoryRepository guildCategoryRepository;
    private final RedisTemplate redisTemplate;
    private List<ConfigurationDTO> configurations = new ArrayList();

    public void initBaseData() {
        this.initGuilds();
        this.initGuildSales();
        this.initConfigurations();
    }

    public ConfigurationDTO getConfigurationByKey(String key) {
        if (this.configurations.isEmpty()) {
            ValueOperations<String, List<ConfigurationDTO>> opsForValue = this.redisTemplate.opsForValue();
            this.configurations = (List)opsForValue.get("BASE_INFO_CONFIGURATION");
        }

        assert this.configurations != null;

        return (ConfigurationDTO)this.configurations.stream().filter((config) -> config.getKey().equals(key)).findFirst().orElseThrow(() -> new RuntimeException("Configuration not found"));
    }

    public String findValueByKey(String key) {
        if (this.configurations.isEmpty()) {
            ValueOperations<String, List<ConfigurationDTO>> opsForValue = this.redisTemplate.opsForValue();
            this.configurations = (List)opsForValue.get("BASE_INFO_CONFIGURATION");
        }

        assert this.configurations != null;

        ConfigurationDTO configurationDTO = (ConfigurationDTO)this.configurations.stream().filter((config) -> config.getKey().equals(key)).findFirst().orElseThrow(() -> new RuntimeException("Configuration not found"));
        return configurationDTO.getValue();
    }

    private void initConfigurations() {
        this.configurations = this.getConfiguration();
        this.redisTemplate.delete("BASE_INFO_CONFIGURATION");
        this.redisTemplate.opsForValue().set("BASE_INFO_CONFIGURATION", this.configurations);
    }

    private void initGuilds() {
        List<GuildCategory> guildCategories = this.guildCategoryRepository.findAll();
        this.redisTemplate.delete("BASE_INFO_GUILD_CATEGORY");
        this.redisTemplate.opsForValue().set("BASE_INFO_GUILD_CATEGORY", guildCategories);
    }

    private void initGuildSales() {
        List<GuildSales> allByIsActive = this.guildSalesRepository.findAllByIsActive(true);
        this.redisTemplate.delete("BASE_INFO_GUILD_SALES");
        this.redisTemplate.opsForValue().set("BASE_INFO_GUILD_SALES", allByIsActive);
    }

    private List<ConfigurationDTO> getConfiguration() {
        List<Configuration> configurations = this.repository.findAll();
        return configurations.stream().map((configuration) -> (ConfigurationDTO)this.modelMapper.map(configuration, ConfigurationDTO.class)).toList();
    }

    public ConfigurationServiceImpl(final ConfigurationRepository repository, final ModelMapper modelMapper, final GuildSalesRepository guildSalesRepository, final GuildCategoryRepository guildCategoryRepository, final RedisTemplate redisTemplate) {
        this.repository = repository;
        this.modelMapper = modelMapper;
        this.guildSalesRepository = guildSalesRepository;
        this.guildCategoryRepository = guildCategoryRepository;
        this.redisTemplate = redisTemplate;
    }
}
