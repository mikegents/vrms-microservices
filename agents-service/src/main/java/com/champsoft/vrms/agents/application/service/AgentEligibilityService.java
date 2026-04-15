package com.champsoft.vrms.agents.application.service;

import com.champsoft.vrms.agents.domain.model.Agent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgentEligibilityService {

    private final AgentCrudService agentCrudService;

    public AgentEligibilityService(AgentCrudService agentCrudService) {
        this.agentCrudService = agentCrudService;
    }

    @Transactional(readOnly = true)
    public boolean isEligible(String id) {
        Agent agent = agentCrudService.getById(id);
        return agent.isEligibleForRegistration();
    }
}