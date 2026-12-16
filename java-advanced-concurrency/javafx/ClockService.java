// Extension: a ScheduledService for the registry app of the JavaFX exercise. Copy this class into its
// at.htlleonding.registry.view package (add the package line). It is NOT compiled by run.sh, it needs JavaFX.
//
// Wiring, in RegistryPane or App:
//   ClockService clock = new ClockService();
//   clockLabel.textProperty().bind(clock.lastValueProperty().asString());
//   clock.start();
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

import javafx.concurrent.ScheduledService;
import javafx.concurrent.Task;
import javafx.util.Duration;

public class ClockService extends ScheduledService<LocalTime> {

    public ClockService() {
        setPeriod(Duration.seconds(1));                          // rerun createTask() every second
        setRestartOnFailure(true);
    }

    @Override
    protected Task<LocalTime> createTask() {                     // a fresh Task per run
        return new Task<>() {
            @Override
            protected LocalTime call() {                         // worker thread
                return LocalTime.now().truncatedTo(ChronoUnit.SECONDS);
            }
        };
    }
}
