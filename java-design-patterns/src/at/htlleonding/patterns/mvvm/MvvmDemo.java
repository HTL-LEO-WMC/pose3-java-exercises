package at.htlleonding.patterns.mvvm;

import at.htlleonding.patterns.mvc.Order;

public class MvvmDemo {

    public static void main(String[] args) {
        OrderViewModel viewModel = new OrderViewModel(new Order());
        new BoundOrderView(viewModel);              // the view only subscribes

        viewModel.checkout();                       // nothing to pay yet
        viewModel.addDrink("espresso");
        viewModel.addDrink("tea");
        viewModel.checkout();

        // the view model is testable without any view
        OrderViewModel silent = new OrderViewModel(new Order());
        silent.addDrink("tea");
        System.out.println("test: itemCount is 1: " + (silent.getItemCount() == 1));
        System.out.println("test: totalText is 3.20 EUR: " + silent.getTotalText().equals("3.20 EUR"));
        System.out.println("test: checkout enabled: " + silent.isCheckoutEnabled());
    }
}
