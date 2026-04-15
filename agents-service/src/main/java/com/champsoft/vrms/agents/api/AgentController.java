package com.champsoft.vrms.agents.api;


import com.champsoft.vrms.agents.api.dto.CreateAgentRequest;
import com.champsoft.vrms.agents.api.dto.UpdateAgentRequest;
import com.champsoft.vrms.agents.api.mapper.AgentApiMapper;
import com.champsoft.vrms.agents.application.service.AgentCrudService;
import com.champsoft.vrms.agents.application.service.AgentEligibilityService;
import com.champsoft.vrms.agents.domain.exception.InvalidAgentNameException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agents")
public class AgentController {


    private final AgentCrudService service;
    private final AgentEligibilityService eligibilityService;

    public AgentController(AgentCrudService service, AgentEligibilityService eligibilityService) {
        this.service = service;
        this.eligibilityService = eligibilityService;
    }

    @GetMapping("/{id}/eligibility")
    public boolean isEligible(@PathVariable String id) {
        return eligibilityService.isEligible(id);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid CreateAgentRequest req) throws InvalidAgentNameException {
        var a = service.create(req.name(), req.role());
        return ResponseEntity.ok(AgentApiMapper.toResponse(a));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable String id) {
        return ResponseEntity.ok(AgentApiMapper.toResponse(service.getById(id)));
    }

    @GetMapping
    public ResponseEntity<?> list() { return ResponseEntity.ok(service.list().stream().map(AgentApiMapper::toResponse).toList()); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid UpdateAgentRequest req) throws InvalidAgentNameException {
        var a = service.update(id, req.name(), req.role());
        return ResponseEntity.ok(AgentApiMapper.toResponse(a));
    }

    @PostMapping("/{id}/activate")
    public ResponseEntity<?> activate(@PathVariable String id) {
        var a = service.activate(id);
        return ResponseEntity.ok(AgentApiMapper.toResponse(a));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}