package edu.mayo.lt.rtubackend.integration.sftp.component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.transformer.HeaderEnricher;
import org.springframework.stereotype.Component;

import java.util.Arrays;


@Component
@RequiredArgsConstructor
@Slf4j
public class IntegrationFlowInspector implements ApplicationListener<ApplicationReadyEvent> {

    private final ApplicationContext ctx;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {

        String[] flows = ctx.getBeanNamesForType(IntegrationFlow.class);
        String[] enrichers = ctx.getBeanNamesForType(HeaderEnricher.class);
        log.info("IntegrationFlow beans: {}", Arrays.toString(flows));
        log.info("HeaderEnricher beans: {}", Arrays.toString(enrichers));

    }
}
