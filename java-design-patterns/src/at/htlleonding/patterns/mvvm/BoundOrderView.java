package at.htlleonding.patterns.mvvm;

// View: binds to the view model's properties and prints whenever one changes. No logic.
public class BoundOrderView {

    public BoundOrderView(OrderViewModel viewModel) {
        viewModel.addPropertyChangeListener(event ->
                System.out.printf("[view] %-15s -> %s%n", event.getPropertyName(), event.getNewValue()));
    }
}
