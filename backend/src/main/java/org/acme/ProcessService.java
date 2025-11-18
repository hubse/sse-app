package org.acme;

import io.smallrye.mutiny.Multi;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.Duration;

@ApplicationScoped
public class ProcessService {

    public Multi<ProcessStatus> streamProcess(String processId) {
        return Multi.createFrom()
                .ticks().every(Duration.ofSeconds(1))
                .onItem().transform(t -> {
                    int progress = Math.min((int)(t * 10), 100);
                    return new ProcessStatus(processId,
                            progress == 100 ? "COMPLETED" : "RUNNING",
                            progress);
                })
                .select().first(item -> item.progress >= 100)
                .concatWith(Multi.createFrom().empty());
    }
}

