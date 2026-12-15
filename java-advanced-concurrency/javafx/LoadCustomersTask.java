// Extension: a JavaFX Task. Needs the JavaFX modules on the module path, see the JavaFX deck for the setup.
// It is NOT compiled by run.sh; it shows how the Buffer and queue code hands results to a UI.
import javafx.concurrent.Task;

import java.util.ArrayList;
import java.util.List;

public class LoadCustomersTask extends Task<List<String>> {

    private final int mCount;

    public LoadCustomersTask(int count) {
        mCount = count;
    }

    @Override
    protected List<String> call() throws Exception {              // worker thread
        updateMessage("connecting ...");
        List<String> result = new ArrayList<>();
        for (int i = 0; i < mCount; i++) {
            if (isCancelled()) {                                   // cooperative, like interrupt
                updateMessage("cancelled");
                return result;
            }
            Thread.sleep(100);                                     // the database
            result.add("customer-" + i);
            updateProgress(i + 1, mCount);                         // FX thread sees it
            updateMessage("loaded " + (i + 1) + " of " + mCount);
        }
        return result;                                             // becomes getValue()
    }
}
